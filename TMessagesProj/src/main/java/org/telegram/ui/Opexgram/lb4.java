package org.telegram.ui.Opexgram;

import android.content.SharedPreferences;
import android.os.SystemClock;
import android.text.TextUtils;

import org.json.JSONArray;
import org.json.JSONObject;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.UserConfig;
import org.telegram.messenger.Utilities;

import java.io.File;
import java.io.FileOutputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Locale;

public abstract class lb4 {

    public static final int[] a = new int[]{500, 1500, 7500};
    public static volatile kb4 b = new kb4(new m33(), 0L, "", "", new int[0], 64);
    public static volatile int c;
    public static final ArrayList<Runnable> d = new ArrayList<>();
    public static long e;
    public static boolean f;

    public static void a(kb4 state) {
        b = state;
        c++;
        for (int i = 0; i < 5; i++) {
            if (UserConfig.getInstance(i).isClientActivated()) {
                NotificationCenter.getInstance(i).postNotificationName(
                        NotificationCenter.updateInterfaces,
                        MessagesController.UPDATE_MASK_EMOJI_STATUS
                );
            }
        }
        int size = d.size();
        for (int i = 0; i < size; i++) {
            try {
                d.get(i).run();
            } catch (Throwable t) {
                FileLog.e(t, false);
            }
        }
    }

    public static void b(long userId, ib4 badge) {
        kb4 current = b;
        m33 map = new m33(current.a.m() + 1);
        int size = current.a.m();
        for (int i = 0; i < size; i++) {
            map.put(current.a.j(i), (ib4) current.a.n(i));
        }
        map.put(userId, badge);
        a(new kb4(map, current.b, current.c, current.d, current.e, current.f));
    }

    public static ib4 c(kb4 state, long userId) {
        if (userId == 0L) {
            return null;
        }
        ib4 badge = (ib4) state.a.f(userId);
        if (badge == null) {
            return null;
        }
        if (badge.c == 0 || badge.c > System.currentTimeMillis() / 1000L) {
            return badge;
        }
        return null;
    }

    public static void d(int tier, Utilities.Callback<String> onSuccess, Utilities.Callback<String> onError) {
        String url = e(tier);
        if (j() && !TextUtils.isEmpty(url) && !i()) {
            Utilities.externalNetworkQueue.postRunnable(new b04(onSuccess, url, onError, (byte) 15));
            return;
        }
        onSuccess.run(url);
    }

    public static String e(int tier) {
        String buyUrl = b.d;
        if (TextUtils.isEmpty(buyUrl)) {
            return "";
        }
        return buyUrl + tier;
    }

    public static void f(boolean force) {
        Exception e = null;
        long now = SystemClock.elapsedRealtime();
        if (!force && e != 0L && now - e < 1800000L) {
            return;
        }
        String url = r("/v1/badges");
        String etag = mb4.a().getString("etag", null);
        gg resp = cy8.b("GET", url, etag, null, null, null, null, 15000);
        if (resp == null) {
            return;
        }
        int code = resp.b;
        if (code == 304) {
            e = now;
            return;
        }
        byte[] body = (byte[]) resp.c;
        if (body == null || code / 100 != 2) {
            return;
        }
        kb4 parsed = l(body);
        if (parsed == null) {
            return;
        }
        e = now;
        File dir = ApplicationLoader.getFilesDirFixed("opexgram");
        File file = dir != null ? new File(dir, "badges.json") : null;
        if (file != null) {
            File tmp = new File(file.getParentFile(), "badges.json.tmp");
            try {
                try (FileOutputStream fos = new FileOutputStream(tmp)) {
                    fos.write(body);
                }
                if (!tmp.renameTo(file)) {
                    file.delete();
                    if (!tmp.renameTo(file)) {
                        tmp.delete();
                    }
                }
            } catch (Throwable t) {
                FileLog.e(t, false);
                tmp.delete();
            }
        }
        String newEtag = (String) resp.d;
        mb4.a().edit().putString("etag", newEtag).apply();
        if (!mb4.a().getBoolean("snapshot_seen", false)) {
            mb4.a().edit().putBoolean("snapshot_seen", true).apply();
        }
        AndroidUtilities.runOnUIThread(new gb4(parsed, (byte) 1));
    }

    public static String g(int tier) {
        int[] prices = b.e;
        int cents = 0;
        if (tier >= 1 && tier <= prices.length) {
            cents = prices[tier - 1];
        }
        if (cents <= 0) {
            if (tier >= 1 && tier <= a.length) {
                cents = a[tier - 1];
            } else {
                cents = 0;
            }
        }
        if (cents % 100 == 0) {
            return "$" + (cents / 100);
        }
        return String.format(Locale.US, "$%.2f", cents / 100.0f);
    }

    public static long h(long userId) {
        kb4 state = b;
        ib4 badge = c(state, userId);
        if (badge == null) {
            return 0L;
        }
        if (badge.a == 1) {
            return state.b;
        }
        return badge.b;
    }

    public static boolean i() {
        return !TextUtils.isEmpty(q());
    }

    public static boolean j() {
        return !TextUtils.isEmpty("https://badges.mk69.dev");
    }

    public static JSONObject k(byte[] bytes) throws Exception {
        return new JSONObject(new String(bytes, StandardCharsets.UTF_8));
    }

    public static kb4 l(byte[] bytes) {
        try {
            JSONObject obj = k(bytes);
            long tier1DocId = obj.optLong("tier1_document_id", 0L);
            String infoUrl = obj.optString("info_url", "");
            String buyUrl = obj.optString("buy_url", "");
            JSONArray pricesArr = obj.optJSONArray("prices");
            int pricesLen = pricesArr == null ? 0 : pricesArr.length();
            int[] prices = new int[pricesLen];
            for (int i = 0; i < pricesLen; i++) {
                prices[i] = pricesArr.optInt(i);
            }
            int captionMax = obj.optInt("caption_max", 64);
            JSONArray badgesArr = obj.optJSONArray("badges");
            int badgesLen = badgesArr == null ? 0 : badgesArr.length();
            m33 map = new m33(badgesLen);
            for (int i = 0; i < badgesLen; i++) {
                JSONArray entry = badgesArr.optJSONArray(i);
                if (entry != null && entry.length() >= 4) {
                    long uid = entry.optLong(0);
                    if (uid != 0L) {
                        int tier = entry.optInt(1);
                        long docId = entry.optLong(2);
                        int expires = entry.optInt(3);
                        String caption = entry.length() > 4 ? entry.optString(4) : "";
                        map.put(uid, new ib4(tier, expires, docId, caption));
                    }
                }
            }
            return new kb4(map, tier1DocId, infoUrl, buyUrl, prices, captionMax);
        } catch (Throwable t) {
            FileLog.e(t, false);
            return null;
        }
    }

    public static void m(int attempt, String nonce, Utilities.Callback<Boolean> callback) {
        if (i()) {
            AndroidUtilities.runOnUIThread(new dz(callback, (byte) 25));
            return;
        }
        if (attempt >= 60) {
            AndroidUtilities.runOnUIThread(new dz(callback, (byte) 23));
            return;
        }
        gg resp = cy8.b("GET", r("/v1/link/poll?nonce=" + nonce), null, null, null, null, null, 15000);
        if (resp != null && resp.b / 100 == 2) {
            byte[] body = (byte[]) resp.c;
            if (body != null) {
                try {
                    JSONObject obj = k(body);
                    String token = obj.optString("token");
                    long userId = obj.optLong("user_id");
                    if (!TextUtils.isEmpty(token) && userId != 0L) {
                        mb4.b(userId, token);
                        AndroidUtilities.runOnUIThread(new dz(callback, (byte) 24));
                        return;
                    }
                } catch (Throwable t) {
                    FileLog.e(t, false);
                }
            }
        }
        Utilities.externalNetworkQueue.postRunnable(new ua3(nonce, attempt, callback, (byte) 19), 2000L);
    }

    public static void n(boolean force) {
        if (!j()) {
            return;
        }
        Utilities.externalNetworkQueue.postRunnable(new ti1((byte) 4, force));
    }

    public static int o() {
        long uid = UserConfig.getInstance(UserConfig.selectedAccount).getClientUserId();
        ib4 badge = c(b, uid);
        if (badge == null) {
            return 0;
        }
        return badge.a;
    }

    public static String[] p() {
        gg resp = cy8.b("POST", r("/v1/link/start"), null, null, null, null, "{}", 15000);
        if (resp != null && resp.b / 100 == 2) {
            byte[] body = (byte[]) resp.c;
            if (body != null) {
                try {
                    JSONObject obj = k(body);
                    String nonce = obj.optString("nonce");
                    if (TextUtils.isEmpty(nonce)) {
                        return new String[]{null, "parse"};
                    }
                    String deeplink = obj.optString("deeplink");
                    return new String[]{nonce, deeplink};
                } catch (Throwable t) {
                    FileLog.e(t, false);
                    return new String[]{null, "parse"};
                }
            }
        }
        String err = resp == null ? "network" : "http " + resp.b;
        return new String[]{null, err};
    }

    public static String q() {
        long uid = UserConfig.getInstance(UserConfig.selectedAccount).getClientUserId();
        SharedPreferences prefs = mb4.a();
        return prefs.getString("token_" + uid, null);
    }

    public static String r(String path) {
        String base = "https://badges.mk69.dev";
        if (base.endsWith("/")) {
            base = base.substring(0, base.length() - 1);
        }
        return base.concat(path);
    }
}
