package org.telegram.ui.Opexgram;

import android.content.SharedPreferences;

import org.telegram.messenger.ApplicationLoader;

import java.util.HashSet;
import java.util.Set;

/** Port of ai4.java (opexgram_lock). */
public final class OpexgramLock {

    public static final int[] GRACE_OPTIONS = {0, 60, 300, 900, 3600};
    private static SharedPreferences prefs;
    private static volatile boolean loaded;
    public static boolean lockArchive;
    public static boolean lockSecret;
    public static boolean lockSaved;
    public static boolean biometryDelete;
    public static int graceSeconds;
    private static final HashSet<String> lockedDialogs = new HashSet<>();

    public static void ensureLoaded() {
        if (loaded) {
            return;
        }
        synchronized (OpexgramLock.class) {
            if (loaded) {
                return;
            }
            try {
                SharedPreferences p = getPrefs();
                lockArchive = p.getBoolean("lock_archive", false);
                lockSecret = p.getBoolean("lock_secret", false);
                lockSaved = p.getBoolean("lock_saved", false);
                biometryDelete = p.getBoolean("biometry_delete", false);
                graceSeconds = Math.max(0, p.getInt("grace_seconds", 0));
                Set<String> set = p.getStringSet("locked_dialogs", null);
                if (set != null) {
                    lockedDialogs.addAll(set);
                }
                loaded = true;
            } catch (Throwable ignore) {
            }
        }
    }

    public static synchronized SharedPreferences getPrefs() {
        if (prefs == null) {
            prefs = ApplicationLoader.applicationContext.getSharedPreferences("opexgram_lock", 0);
        }
        return prefs;
    }

    public static boolean isDialogLocked(int account, long dialogId) {
        ensureLoaded();
        synchronized (lockedDialogs) {
            return lockedDialogs.contains(account + ":" + dialogId);
        }
    }

    public static void setDialogLocked(int account, long dialogId, boolean locked) {
        ensureLoaded();
        String key = account + ":" + dialogId;
        synchronized (lockedDialogs) {
            if (locked == lockedDialogs.contains(key)) {
                return;
            }
            if (locked) {
                lockedDialogs.add(key);
            } else {
                lockedDialogs.remove(key);
            }
            getPrefs().edit().putStringSet("locked_dialogs", new HashSet<>(lockedDialogs)).apply();
        }
    }

    public static void setBool(String key, boolean value) {
        ensureLoaded();
        if ("lock_archive".equals(key)) {
            lockArchive = value;
        } else if ("lock_secret".equals(key)) {
            lockSecret = value;
        } else if ("lock_saved".equals(key)) {
            lockSaved = value;
        } else if ("biometry_delete".equals(key)) {
            biometryDelete = value;
        }
        getPrefs().edit().putBoolean(key, value).apply();
    }

    public static void setGraceSeconds(int seconds) {
        ensureLoaded();
        graceSeconds = Math.max(0, seconds);
        getPrefs().edit().putInt("grace_seconds", graceSeconds).apply();
    }
}
