package org.telegram.ui.Opexgram;

import android.content.SharedPreferences;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ApplicationLoader;

import java.util.concurrent.atomic.AtomicLong;

public final class OpexgramQuotePrefs {

    public static final int HIDE_NAME = 1;
    public static final int HIDE_AVATAR = 2;
    public static final int HIDE_MEDIA = 4;
    public static final int HIDE_REACTIONS = 8;
    public static final int HIDE_TIME = 16;
    public static final int HIDE_STATUS = 32;

    private static SharedPreferences prefs;
    private static SharedPreferences.Editor editor;
    private static volatile boolean loaded;
    public static final AtomicLong version = new AtomicLong(1L);

    public static int background = 0;
    public static int backgroundColor = -15261397;
    public static int hidden = 0;
    public static int mask = 0;
    public static boolean selectionButton = false;

    private static final Runnable applyRunnable = OpexgramQuotePrefs::flush;

    private static synchronized SharedPreferences getPrefs() {
        if (prefs == null) {
            prefs = ApplicationLoader.applicationContext.getSharedPreferences("opexgram_quote", 0);
        }
        return prefs;
    }

    private static synchronized SharedPreferences.Editor getEditor() {
        if (editor == null) {
            editor = getPrefs().edit();
        }
        return editor;
    }

    public static void ensureLoaded() {
        if (loaded) {
            return;
        }
        synchronized (OpexgramQuotePrefs.class) {
            if (loaded) {
                return;
            }
            try {
                SharedPreferences p = getPrefs();
                int bg = p.getInt("background", 0);
                background = (bg >= 0 && bg < 3) ? bg : 0;
                backgroundColor = p.getInt("background_color", -15261397) | 0xFF000000;
                hidden = p.getInt("hidden", 0) & 63;
                int m = p.getInt("mask", 0);
                mask = (m >= 0 && m < 4) ? m : 0;
                selectionButton = p.getInt("selection_button", 0) == 1;
                loaded = true;
            } catch (Throwable ignore) {
            }
        }
    }

    public static void scheduleFlush() {
        version.incrementAndGet();
        AndroidUtilities.cancelRunOnUIThread(applyRunnable);
        AndroidUtilities.runOnUIThread(applyRunnable, 250L);
    }

    public static synchronized void flush() {
        AndroidUtilities.cancelRunOnUIThread(applyRunnable);
        if (editor != null) {
            editor.apply();
            editor = null;
        }
    }

    public static void toggleHidden(int flag) {
        ensureLoaded();
        hidden = (hidden ^ flag) & 63;
        getEditor().putInt("hidden", hidden);
        scheduleFlush();
    }

    public static void setBackground(int value) {
        ensureLoaded();
        background = (value >= 0 && value < 3) ? value : 0;
        getEditor().putInt("background", background);
        scheduleFlush();
    }

    public static void setBackgroundColor(int color) {
        ensureLoaded();
        backgroundColor = color | 0xFF000000;
        getEditor().putInt("background_color", backgroundColor);
        scheduleFlush();
    }

    public static void setMask(int value) {
        ensureLoaded();
        mask = (value >= 0 && value < 4) ? value : 0;
        getEditor().putInt("mask", mask);
        scheduleFlush();
    }

    public static void setSelectionButton(boolean value) {
        ensureLoaded();
        selectionButton = value;
        getEditor().putInt("selection_button", value ? 1 : 0);
        scheduleFlush();
    }
}
