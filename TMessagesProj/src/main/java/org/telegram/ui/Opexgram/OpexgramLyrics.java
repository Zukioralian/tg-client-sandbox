package org.telegram.ui.Opexgram;

import org.json.JSONObject;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.Utilities;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.concurrent.ConcurrentHashMap;

/** Fetches synced/plain lyrics from lrclib.net. */
public final class OpexgramLyrics {

    public interface Callback {
        void onResult(String syncedLyrics, String plainLyrics);
    }

    private static final ConcurrentHashMap<String, String[]> cache = new ConcurrentHashMap<>();

    public static void fetch(String artist, String title, int durationSec, Callback callback) {
        if (title == null || title.trim().isEmpty()) {
            if (callback != null) {
                callback.onResult(null, null);
            }
            return;
        }
        String key = (artist != null ? artist : "") + "|" + title + "|" + durationSec;
        String[] cached = cache.get(key);
        if (cached != null) {
            if (callback != null) {
                callback.onResult(cached[0], cached[1]);
            }
            return;
        }
        Utilities.globalQueue.postRunnable(() -> {
            String synced = null;
            String plain = null;
            try {
                StringBuilder urlStr = new StringBuilder("https://lrclib.net/api/get?track_name=")
                        .append(URLEncoder.encode(title.trim(), "UTF-8"));
                if (artist != null && !artist.trim().isEmpty()) {
                    urlStr.append("&artist_name=").append(URLEncoder.encode(artist.trim(), "UTF-8"));
                }
                if (durationSec > 0) {
                    urlStr.append("&duration=").append(durationSec);
                }
                HttpURLConnection conn = (HttpURLConnection) new URL(urlStr.toString()).openConnection();
                conn.setConnectTimeout(6000);
                conn.setReadTimeout(6000);
                conn.setRequestProperty("User-Agent", "Opexgram-FOSS");
                if (conn.getResponseCode() == 200) {
                    try (BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()))) {
                        StringBuilder sb = new StringBuilder();
                        String line;
                        while ((line = reader.readLine()) != null) {
                            sb.append(line);
                        }
                        JSONObject json = new JSONObject(sb.toString());
                        synced = json.optString("syncedLyrics", null);
                        plain = json.optString("plainLyrics", null);
                    }
                }
                conn.disconnect();
            } catch (Throwable ignore) {
            }
            cache.put(key, new String[]{synced, plain});
            final String finalSynced = synced;
            final String finalPlain = plain;
            if (callback != null) {
                AndroidUtilities.runOnUIThread(() -> callback.onResult(finalSynced, finalPlain));
            }
        });
    }
}
