package org.telegram.ui.Opexgram;

import org.json.JSONArray;
import org.telegram.messenger.ApplicationLoader;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

public final class OpexgramAccountAge {

    private static final ArrayList<long[]> table = new ArrayList<>();
    private static boolean loaded = false;

    private static synchronized void ensureLoaded() {
        if (loaded) {
            return;
        }
        loaded = true;
        try (InputStream is = ApplicationLoader.applicationContext.getAssets().open("opexgram/account_age_table.json")) {
            byte[] buf = new byte[is.available()];
            int read = is.read(buf);
            if (read > 0) {
                JSONArray arr = new JSONArray(new String(buf, 0, read, StandardCharsets.UTF_8));
                for (int i = 0; i < arr.length(); i++) {
                    JSONArray entry = arr.optJSONArray(i);
                    if (entry != null && entry.length() >= 2) {
                        table.add(new long[]{entry.optLong(0), entry.optLong(1)});
                    }
                }
            }
        } catch (Throwable ignore) {
        }
    }

    /** Returns estimated creation unix timestamp (seconds) for a Telegram user ID, or 0 if unavailable. */
    public static long estimateCreationDate(long userId) {
        if (userId <= 0) {
            return 0;
        }
        ensureLoaded();
        if (table.isEmpty()) {
            return 0;
        }
        if (userId <= table.get(0)[0]) {
            return table.get(0)[1];
        }
        int last = table.size() - 1;
        if (userId >= table.get(last)[0]) {
            return table.get(last)[1];
        }
        for (int i = 1; i < table.size(); i++) {
            long[] prev = table.get(i - 1);
            long[] curr = table.get(i);
            if (userId <= curr[0]) {
                double ratio = (double) (userId - prev[0]) / Math.max(1L, curr[0] - prev[0]);
                return Math.round(prev[1] + ratio * (curr[1] - prev[1]));
            }
        }
        return 0;
    }
}
