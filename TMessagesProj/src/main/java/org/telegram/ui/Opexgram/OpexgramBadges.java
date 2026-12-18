package org.telegram.ui.Opexgram;

import android.content.SharedPreferences;

import org.json.JSONObject;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.UserConfig;
import org.telegram.messenger.Utilities;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;

/** Read-only supporter badge fetcher/cache from badges.mk69.dev. */
public final class OpexgramBadges {

    public static final class Badge {
        public final long userId;
        public final int tier;
        public final String text;
        public final long emojiDocumentId;

        public Badge(long userId, int tier, String text, long emojiDocumentId) {
            this.userId = userId;
            this.tier = tier;
            this.text = text;
            this.emojiDocumentId = emojiDocumentId;
        }
    }

    private static final String BASE_URL = "https://badges.mk69.dev/api/v1/badges/";
    private static final ConcurrentHashMap<Long, Badge> cache = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<Long, Boolean> inFlight = new ConcurrentHashMap<>();
    private static SharedPreferences prefs;
    private static final ArrayList<Runnable> tierListeners = new ArrayList<>();

    private static synchronized SharedPreferences getPrefs() {
        if (prefs == null) {
            prefs = ApplicationLoader.applicationContext.getSharedPreferences("opexgram_badges", 0);
        }
        return prefs;
    }

    public static boolean isEnabled() {
        return getPrefs().getBoolean("enabled", true);
    }

    public static void setEnabled(boolean value) {
        getPrefs().edit().putBoolean("enabled", value).apply();
    }

    public static Badge getCached(long userId) {
        if (!isEnabled() || userId <= 0) {
            return null;
        }
        return cache.get(userId);
    }

    public static synchronized void addTierListener(Runnable listener) {
        if (listener != null && !tierListeners.contains(listener)) {
            tierListeners.add(listener);
        }
    }

    public static synchronized void removeTierListener(Runnable listener) {
        tierListeners.remove(listener);
    }

    public static int getCachedTierForSelectedAccount() {
        try {
            long userId = UserConfig.getInstance(UserConfig.selectedAccount).getClientUserId();
            Badge badge = getCached(userId);
            return badge == null ? 0 : badge.tier;
        } catch (Throwable ignore) {
            return 0;
        }
    }

    private static void notifyTierListeners() {
        ArrayList<Runnable> copy;
        synchronized (OpexgramBadges.class) {
            copy = new ArrayList<>(tierListeners);
        }
        AndroidUtilities.runOnUIThread(() -> {
            for (Runnable listener : copy) {
                try {
                    listener.run();
                } catch (Throwable ignore) {
                }
            }
        });
    }

    public static void fetch(long userId, Runnable onLoaded) {
        if (!isEnabled() || userId <= 0 || cache.containsKey(userId)) {
            return;
        }
        if (inFlight.putIfAbsent(userId, Boolean.TRUE) != null) {
            return;
        }
        Utilities.globalQueue.postRunnable(() -> {
            try {
                HttpURLConnection conn = (HttpURLConnection) new URL(BASE_URL + userId).openConnection();
                conn.setConnectTimeout(5000);
                conn.setReadTimeout(5000);
                conn.setRequestMethod("GET");
                if (conn.getResponseCode() == 200) {
                    try (BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()))) {
                        StringBuilder sb = new StringBuilder();
                        String line;
                        while ((line = reader.readLine()) != null) {
                            sb.append(line);
                        }
                        JSONObject json = new JSONObject(sb.toString());
                        int tier = json.optInt("tier", 0);
                        String text = json.optString("text", "");
                        long emojiId = json.optLong("emoji_document_id", 0L);
                        if (tier > 0 || emojiId != 0) {
                            cache.put(userId, new Badge(userId, tier, text, emojiId));
                            notifyTierListeners();
                            if (onLoaded != null) {
                                AndroidUtilities.runOnUIThread(onLoaded);
                            }
                        }
                    }
                }
                conn.disconnect();
            } catch (Throwable ignore) {
            } finally {
                inFlight.remove(userId);
            }
        });
    }
}
