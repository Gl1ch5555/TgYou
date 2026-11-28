package com.tgyou.core;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.SharedConfig;
import org.telegram.tgnet.ConnectionsManager;

/**
 * «Не использовать прокси при VPN»: пока активна VPN-сеть, прокси Telegram временно отключается,
 * а после выключения VPN включается обратно. Настройка прокси пользователя не меняется.
 */
public final class TgYouVpn {

    public static final String KEY = "net.no_proxy_on_vpn";

    private static boolean started;
    private static volatile boolean vpn;
    private static volatile boolean suspended;

    private TgYouVpn() {
    }

    public static synchronized void start(Context context) {
        if (started || context == null) {
            return;
        }
        started = true;
        try {
            ConnectivityManager cm = (ConnectivityManager) context.getSystemService(Context.CONNECTIVITY_SERVICE);
            if (cm != null) {
                vpn = detectVpn(cm);
                ConnectivityManager.NetworkCallback cb = new ConnectivityManager.NetworkCallback() {
                    @Override
                    public void onAvailable(Network network) {
                        recheck(cm);
                    }

                    @Override
                    public void onCapabilitiesChanged(Network network, NetworkCapabilities caps) {
                        recheck(cm);
                    }

                    @Override
                    public void onLost(Network network) {
                        recheck(cm);
                    }
                };
                cm.registerDefaultNetworkCallback(cb);
                try {
                    NetworkRequest vpnReq = new NetworkRequest.Builder()
                            .addTransportType(NetworkCapabilities.TRANSPORT_VPN)
                            .removeCapability(NetworkCapabilities.NET_CAPABILITY_NOT_VPN)
                            .build();
                    cm.registerNetworkCallback(vpnReq, cb);
                } catch (Throwable ignore) {
                }
            }
        } catch (Throwable t) {
            FileLog.e("tgyou: vpn watcher failed", t);
        }
        AndroidUtilities.runOnUIThread(TgYouVpn::apply);
    }

    private static boolean detectVpn(ConnectivityManager cm) {
        if (cm == null) {
            return false;
        }
        try {
            Network active = cm.getActiveNetwork();
            if (isVpn(cm, active)) {
                return true;
            }
            Network[] all = cm.getAllNetworks();
            if (all != null) {
                for (Network n : all) {
                    if (isVpn(cm, n)) {
                        return true;
                    }
                }
            }
        } catch (Throwable ignore) {
        }
        return false;
    }

    private static boolean isVpn(ConnectivityManager cm, Network network) {
        if (network == null) {
            return false;
        }
        NetworkCapabilities caps = cm.getNetworkCapabilities(network);
        return caps != null && caps.hasTransport(NetworkCapabilities.TRANSPORT_VPN);
    }

    private static void recheck(ConnectivityManager cm) {
        update(detectVpn(cm));
    }

    private static void update(boolean value) {
        if (vpn == value) {
            return;
        }
        vpn = value;
        AndroidUtilities.runOnUIThread(TgYouVpn::apply);
    }

    public static boolean isEnabled() {
        return TgYouPrefs.bool(KEY, false);
    }

    public static void setEnabled(boolean value) {
        TgYouPrefs.setBool(KEY, value);
        refresh();
    }

    public static boolean isVpnActive() {
        if (!started) {
            Context ctx = ApplicationLoader.applicationContext;
            if (ctx != null) {
                ConnectivityManager cm = (ConnectivityManager) ctx.getSystemService(Context.CONNECTIVITY_SERVICE);
                vpn = detectVpn(cm);
            }
        }
        return vpn;
    }

    public static boolean shouldBlockProxy() {
        return isEnabled() && isVpnActive();
    }

    /** Re-evaluates the state; call after the setting changes. */
    public static void refresh() {
        Context ctx = ApplicationLoader.applicationContext;
        if (ctx != null) {
            ConnectivityManager cm = (ConnectivityManager) ctx.getSystemService(Context.CONNECTIVITY_SERVICE);
            if (cm != null) {
                vpn = detectVpn(cm);
            }
        }
        AndroidUtilities.runOnUIThread(TgYouVpn::apply);
    }

    /** True while the proxy is switched off because a VPN is active. */
    public static boolean suspended() {
        return suspended || (shouldBlockProxy() && SharedConfig.isProxyEnabled());
    }

    private static synchronized void apply() {
        try {
            boolean wantOff = shouldBlockProxy();
            boolean changed = false;
            if (wantOff && (!suspended || SharedConfig.isProxyEnabled())) {
                if (SharedConfig.isProxyEnabled()) {
                    suspended = true;
                    ConnectionsManager.setProxySettings(false, null);
                    changed = true;
                } else if (suspended) {
                    suspended = false;
                    changed = true;
                }
            } else if (!wantOff && suspended) {
                suspended = false;
                if (SharedConfig.isProxyEnabled() && SharedConfig.currentProxy != null) {
                    ConnectionsManager.setProxySettings(true, SharedConfig.currentProxy.settings);
                }
                changed = true;
            }
            if (changed) {
                NotificationCenter.getGlobalInstance().postNotificationName(NotificationCenter.proxySettingsChanged);
            }
        } catch (Throwable t) {
            FileLog.e("tgyou: vpn proxy switch failed", t);
        }
    }
}
