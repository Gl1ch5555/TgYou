package com.tgyou;

import android.app.Activity;
import android.app.Instrumentation;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Environment;
import android.os.SystemClock;
import android.view.Gravity;
import android.view.View;
import android.widget.FrameLayout;

import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.platform.app.InstrumentationRegistry;

import com.tgyou.core.TgYouPillStack;
import com.tgyou.core.TgYouPrefs;
import com.tgyou.ui.ChatsScreen;
import com.tgyou.ui.PillStackScreen;
import com.tgyou.ui.TgYouSettingsActivity;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.FragmentSearchField;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProxyListActivity;

import java.io.File;
import java.io.FileOutputStream;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/**
 * UI screenshot tests for TgYou screens. Run via connectedAfatDebugAndroidTest on CI emulator.
 */
@RunWith(AndroidJUnit4.class)
public class ScreenshotTests {

    private Instrumentation instrumentation;
    private File shotsDir;

    @Before
    public void setUp() {
        instrumentation = InstrumentationRegistry.getInstrumentation();
        File ext = instrumentation.getTargetContext().getExternalFilesDir("shots");
        if (ext != null) {
            shotsDir = ext;
        } else {
            File dl = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
            shotsDir = new File(dl, "tgyou-shots");
        }
        if (!shotsDir.exists()) {
            shotsDir.mkdirs();
        }
    }

    @Test
    public void captureTgYouScreens() throws Exception {
        Context target = instrumentation.getTargetContext();
        Intent intent = new Intent(target, LaunchActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        target.startActivity(intent);

        LaunchActivity activity = null;
        for (int i = 0; i < 60; i++) {
            activity = LaunchActivity.instance;
            if (activity != null && !activity.isFinishing()) {
                break;
            }
            SystemClock.sleep(500);
        }
        if (activity == null) {
            throw new IllegalStateException("LaunchActivity did not start within 30s");
        }
        SystemClock.sleep(2500);

        capture("01_launch");

        // 1. TgYouSettingsActivity
        showFragment(activity, new TgYouSettingsActivity());
        capture("02_tgyou_settings");

        // 2. ProxyListActivity (with "Не использовать прокси при VPN" + status)
        showFragment(activity, new ProxyListActivity());
        capture("03_proxy_list");

        // 3. ChatsScreen (with "Отправлять длинный текст файлом")
        showFragment(activity, new ChatsScreen());
        capture("04_chats_screen");

        // 4. PillStackScreen + live FragmentSearchField with PillStack preview
        showFragment(activity, new PillStackScreen());
        capture("05_pill_stack_screen");

        // 5. Render FragmentSearchField with PillStack in a container to verify pill sizing & alignment
        final Activity actRef = activity;
        runOnUi(activity, () -> {
            TgYouPrefs.listAdd(TgYouPillStack.PILLS, "proxy");
            FrameLayout root = (FrameLayout) actRef.getWindow().getDecorView().findViewById(android.R.id.content);
            FragmentSearchField field = new FragmentSearchField(actRef, null);
            field.setHintText("Поиск", false);
            field.setSectionBackground();
            TgYouPillStack.attach(field);
            FrameLayout overlay = new FrameLayout(actRef);
            overlay.setBackgroundColor(Theme.getColor(Theme.key_windowBackgroundWhite));
            overlay.setPadding(32, 120, 32, 32);
            overlay.addView(field, LayoutHelper.createFrame(LayoutHelper.MATCH_PARENT, 48, Gravity.TOP));
            root.addView(overlay, new FrameLayout.LayoutParams(FrameLayout.LayoutParams.MATCH_PARENT, FrameLayout.LayoutParams.MATCH_PARENT));
        });
        SystemClock.sleep(1000);
        capture("06_pill_stack_search_bar");
    }

    private void showFragment(Activity activity, BaseFragment fragment) throws InterruptedException {
        runOnUi(activity, () -> {
            if (activity instanceof LaunchActivity) {
                ((LaunchActivity) activity).presentFragment(fragment, false, true);
            }
        });
        SystemClock.sleep(1000);
    }

    private void runOnUi(Activity activity, Runnable action) throws InterruptedException {
        CountDownLatch latch = new CountDownLatch(1);
        activity.runOnUiThread(() -> {
            try {
                action.run();
            } finally {
                latch.countDown();
            }
        });
        latch.await(10, TimeUnit.SECONDS);
    }

    private void capture(String name) throws Exception {
        Bitmap bmp = instrumentation.getUiAutomation().takeScreenshot();
        if (bmp == null) {
            return;
        }
        File out = new File(shotsDir, name + ".png");
        try (FileOutputStream fos = new FileOutputStream(out)) {
            bmp.compress(Bitmap.CompressFormat.PNG, 100, fos);
        } finally {
            bmp.recycle();
        }
    }
}
