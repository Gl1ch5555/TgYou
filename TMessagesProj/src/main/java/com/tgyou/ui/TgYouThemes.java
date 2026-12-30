package com.tgyou.ui;

import org.telegram.tlgen.*;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.MediaDataController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

import java.util.ArrayList;

/**
 * Список «Цветовая тема» в настройках чатов строится из account.getThemes("android"), и сервер может
 * вернуть его пустым. Тогда берём цветовые темы из account.getChatThemes (те же, что в выборе темы чата).
 */
public final class TgYouThemes {
    private TgYouThemes() {}

    /** @return true, если запрос запущен и список будет собран позже */
    public static boolean fallback(int account) {
        TLMethod_account_getChatThemes request = new TLMethod_account_getChatThemes();
        ConnectionsManager.getInstance(account).sendRequestTyped(request, (response, error) -> {
            if (!(response instanceof TLGen_account_Themes_themes)) {
                return;
            }
            ArrayList<TLRPC.TL_theme> list = new ArrayList<>(((TLGen_account_Themes_themes) response).themes);
            if (list.isEmpty()) {
                return;
            }
            AndroidUtilities.runOnUIThread(() -> MediaDataController.getInstance(account).generateEmojiPreviewThemes(list, account));
        });
        return true;
    }
}
