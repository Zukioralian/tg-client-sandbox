package org.telegram.ui.Opexgram;
import android.content.SharedPreferences;
import java.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLong;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ApplicationLoader;

public abstract class uf4 {
    public static final AtomicLong a;
    public static final ConcurrentHashMap b;
    public static final ArrayList c;
    public static SharedPreferences d;
    public static volatile boolean e;
    public static final tf4 f;

    static {
        a = new AtomicLong(1L);
        b = new ConcurrentHashMap();
        c = new ArrayList();
        f = new tf4((byte) 0);
    }

    public static void A(int i) {
        int M = M();
        String a2 = "slider_gap";
        String a3 = "slider_gap_expressive";
        if (M == 1) {
            a2 = a3;
        }
        z(b(i, 0, 12), a2);
    }

    public static void B(int i) {
        int M = M();
        String a2 = "slider_handle_height";
        String a3 = "slider_handle_height_expressive";
        if (M == 1) {
            a2 = a3;
        }
        z(b(i, 12, 44), a2);
    }

    public static void C(int i) {
        int M = M();
        String a2 = "slider_handle_width";
        String a3 = "slider_handle_width_expressive";
        if (M == 1) {
            a2 = a3;
        }
        z(b(i, 2, 12), a2);
    }

    public static void D(int i) {
        int M = M();
        String a2 = "slider_stop";
        String a3 = "slider_stop_expressive";
        if (M == 1) {
            a2 = a3;
        }
        z(b(i, 0, 8), a2);
    }

    public static void E(int i) {
        int M = M();
        String a2 = "slider_track";
        String a3 = "slider_track_expressive";
        if (M == 1) {
            a2 = a3;
        }
        z(b(i, 2, 20), a2);
    }

    public static boolean F() {
        return i("show_peer_id", false);
    }

    public static int G(int i) {
        String a2 = "slider_gap";
        String a3 = "slider_gap_expressive";
        if (i == 1) {
            a2 = a3;
        }
        return b(j(g73.d[i], a2), 0, 12);
    }

    public static int H(int i) {
        String a2 = "slider_handle_height";
        String a3 = "slider_handle_height_expressive";
        if (i == 1) {
            a2 = a3;
        }
        return b(j(g73.b[i], a2), 12, 44);
    }

    public static int I() {
        return J(M());
    }

    public static int J(int i) {
        String a2 = "slider_handle_width";
        String a3 = "slider_handle_width_expressive";
        if (i == 1) {
            a2 = a3;
        }
        return b(j(g73.c[i], a2), 2, 12);
    }

    public static boolean K() {
        int M = M();
        return (O(M) == g73.a[M] && H(M) == g73.b[M] && J(M) == g73.c[M] && G(M) == g73.d[M] && L(M) == g73.e[M]) ? false : true;
    }

    public static int L(int i) {
        String a2 = "slider_stop";
        String a3 = "slider_stop_expressive";
        if (i == 1) {
            a2 = a3;
        }
        return b(j(g73.e[i], a2), 0, 8);
    }

    public static int M() {
        return of4.h(0, 0, 1, -140292832499240L);
    }

    public static int N() {
        return O(M());
    }

    public static int O(int i) {
        String a2 = "slider_track";
        String a3 = "slider_track_expressive";
        if (i == 1) {
            a2 = a3;
        }
        return b(j(g73.a[i], a2), 2, 20);
    }

    public static boolean P() {
        return i("slowmode_queue", true);
    }

    public static int Q(int i) {
        return b(Math.round(i / 2.0f) << 1, 2, 20);
    }

    public static float R() {
        return S() / 100.0f;
    }

    public static int S() {
        return of4.h(100, 50, 150, -143273539802664L);
    }

    public static void T() {
        y("open_archive_on_pull", !i("open_archive_on_pull", true));
        e();
    }

    public static void U() {
        y("show_peer_id", !F());
        e();
    }

    public static boolean a() {
        return i("bubble_tails", true);
    }

    public static int b(int i, int i2, int i3) {
        return i < i2 ? i2 : Math.min(i, i3);
    }

    public static void c() {
        if (e) {
            return;
        }
        synchronized (uf4.class) {
            if (e) {
                return;
            }
            n();
            e = true;
        }
    }

    public static boolean d() {
        return i("selection_fast", true);
    }

    public static synchronized void e() {
        synchronized (uf4.class) {
            AndroidUtilities.cancelRunOnUIThread(f);
            if (c.isEmpty()) {
                return;
            }
            SharedPreferences.Editor edit = s().edit();
            int i = 0;
            while (true) {
                ArrayList arrayList = c;
                if (i >= arrayList.size()) {
                    arrayList.clear();
                    edit.apply();
                    return;
                }
                String str = (String) arrayList.get(i);
                Object obj = b.get(str);
                if (obj instanceof Boolean) {
                    edit.putBoolean(str, ((Boolean) obj).booleanValue());
                } else if (obj instanceof Float) {
                    edit.putFloat(str, ((Float) obj).floatValue());
                } else if (obj instanceof Number) {
                    edit.putInt(str, ((Number) obj).intValue());
                } else {
                    edit.remove(str);
                }
                i++;
            }
        }
    }

    public static boolean f() {
        return i("folder_swipe", true);
    }

    public static int g() {
        return of4.h(2, 0, 2, -145103195870760L);
    }

    public static int h() {
        return of4.h(0, 0, 2, -143462518363688L);
    }

    public static boolean i(String str, boolean z) {
        c();
        Object obj = b.get(str);
        return obj instanceof Boolean ? ((Boolean) obj).booleanValue() : z;
    }

    public static int j(int i, String str) {
        c();
        Object obj = b.get(str);
        return obj instanceof Number ? ((Number) obj).intValue() : i;
    }

    public static float k() {
        return Math.max(0, m() - 100) / 30.0f;
    }

    public static float l() {
        return m() / 100.0f;
    }

    public static int m() {
        return of4.h(100, 50, 130, -143385208952360L);
    }

    /* JADX WARN: Code restructure failed: missing block: B:3:0x02be, code lost:

        if (r9 != false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void n() {
        SharedPreferences s = s();
        String a2 = "bulk_gifts";
        Boolean u = u(s, "bulk_gifts", false);
        ConcurrentHashMap concurrentHashMap = b;
        concurrentHashMap.put(a2, u);
        concurrentHashMap.put("scheduled_gifts", u(s, "scheduled_gifts", false));
        concurrentHashMap.put("hide_account_phone", u(s, "hide_account_phone", false));
        concurrentHashMap.put("profile_name_switch", u(s, "profile_name_switch", true));
        concurrentHashMap.put("show_peer_id", u(s, "show_peer_id", false));
        concurrentHashMap.put("open_archive_on_pull", u(s, "open_archive_on_pull", true));
        concurrentHashMap.put("remember_last_folder", u(s, "remember_last_folder", true));
        concurrentHashMap.put("tab_contacts", u(s, "tab_contacts", true));
        concurrentHashMap.put("tab_news", u(s, "tab_news", true));
        concurrentHashMap.put("tab_profile", u(s, "tab_profile", true));
        concurrentHashMap.put("tab_settings", u(s, "tab_settings", true));
        concurrentHashMap.put("hide_all_chats_folder", u(s, "hide_all_chats_folder", false));
        concurrentHashMap.put("big_reactions", u(s, "big_reactions", false));
        concurrentHashMap.put("weekday_in_date", u(s, "weekday_in_date", false));
        concurrentHashMap.put("swipe_hide_keyboard", u(s, "swipe_hide_keyboard", false));
        concurrentHashMap.put("sticker_size", v(s, "sticker_size", 100));
        concurrentHashMap.put("gif_size", v(s, "gif_size", 100));
        concurrentHashMap.put("folder_tabs_style", v(s, "folder_tabs_style", 0));
        concurrentHashMap.put("delete_effect", v(s, "delete_effect", 0));
        concurrentHashMap.put("pinned_downloads", u(s, "pinned_downloads", false));
        concurrentHashMap.put("compact_camera", u(s, "compact_camera", false));
        concurrentHashMap.put("bubble_tails", u(s, "bubble_tails", true));
        concurrentHashMap.put("chat_edge_blur", u(s, "chat_edge_blur", false));
        concurrentHashMap.put("folder_counters", u(s, "folder_counters", true));
        concurrentHashMap.put("folder_swipe", u(s, "folder_swipe", true));
        int intValue = v(s, "folder_swipe_shrink", 8).intValue();
        int i = 2;
        int intValue2 = v(s, "folder_swipe_motion", 2).intValue();
        boolean contains = s.contains("folder_swipe_scale");
        boolean contains2 = s.contains("folder_swipe_spring");
        if (contains) {
            if (!s.contains("folder_swipe_shrink")) {
                intValue = 100 - v(s, "folder_swipe_scale", 92).intValue();
            }
        }
        if (contains2 && !s.contains("folder_swipe_motion")) {
            int intValue3 = v(s, "folder_swipe_spring", 0).intValue();
            if (intValue3 == 3) {
                i = 1;
            } else if (intValue3 == 4) {
                i = 0;
            }
            intValue2 = i;
        }
        intValue = Q(intValue);
        try {
            s.edit().putInt("folder_swipe_shrink", intValue).putInt("folder_swipe_motion", intValue2).remove("folder_swipe_scale").remove("folder_swipe_spring").apply();
        } catch (Throwable unused) {
        }
        concurrentHashMap.put("folder_swipe_shrink", Integer.valueOf(intValue));
        concurrentHashMap.put("folder_swipe_motion", Integer.valueOf(intValue2));
        concurrentHashMap.put("time_seconds", u(s, "time_seconds", false));
        concurrentHashMap.put("forward_time", u(s, "forward_time", true));
        concurrentHashMap.put("autoplay_voice", u(s, "autoplay_voice", true));
        concurrentHashMap.put("autoplay_round", u(s, "autoplay_round", true));
        concurrentHashMap.put("autoplay_music", u(s, "autoplay_music", true));
        concurrentHashMap.put("selection_no_limit", u(s, "selection_no_limit", false));
        concurrentHashMap.put("selection_fast", u(s, "selection_fast", true));
        concurrentHashMap.put("selection_speed", v(s, "selection_speed", 4));
        concurrentHashMap.put("slowmode_queue", u(s, "slowmode_queue", true));
        concurrentHashMap.put("poll_results_preview", u(s, "poll_results_preview", true));
        concurrentHashMap.put("poll_peek_warned", u(s, "poll_peek_warned", false));
        concurrentHashMap.put("sticker_pack_owner", u(s, "sticker_pack_owner", true));
        concurrentHashMap.put("forwards_counter", u(s, "forwards_counter", true));
        concurrentHashMap.put("join_date", u(s, "join_date", true));
        concurrentHashMap.put("chat_page_up_button", u(s, "chat_page_up_button", u(s, "chat_start_button", true).booleanValue()));
        concurrentHashMap.put("main_tabs_radius", v(s, "main_tabs_radius", 28));
        concurrentHashMap.put("main_tabs_fab_inline", u(s, "main_tabs_fab_inline", true));
        concurrentHashMap.put("main_tabs_fab_shaped", u(s, "main_tabs_fab_shaped", true));
        int intValue4 = v(s, "main_tabs_fab_shape", -1).intValue();
        int intValue5 = v(s, "shapes_version", 1).intValue();
        boolean z = intValue5 < 3;
        concurrentHashMap.put("main_tabs_fab_shape", Integer.valueOf(intValue4 < 0 ? 25 : ga4.c(intValue4, intValue5)));
        if (z) {
            try {
                s.edit().putInt("shapes_version", 3).putInt("main_tabs_fab_shape", ((Integer) concurrentHashMap.get("main_tabs_fab_shape")).intValue()).apply();
            } catch (Throwable unused2) {
            }
        }
        concurrentHashMap.put("section_gap", v(s, "section_gap", 3));
        concurrentHashMap.put("md3_search", u(s, "md3_search", true));
        concurrentHashMap.put("predictive_back", u(s, "predictive_back", true));
        concurrentHashMap.put("predictive_back_motion", v(s, "predictive_back_motion", 1));
        concurrentHashMap.put("menu_style", v(s, "menu_style", 0));
        concurrentHashMap.put("slider_style", v(s, "slider_style", 0));
        o(s, 0, "slider_track", "slider_handle_height", "slider_handle_width", "slider_gap", "slider_stop");
        o(s, 1, "slider_track_expressive", "slider_handle_height_expressive", "slider_handle_width_expressive", "slider_gap_expressive", "slider_stop_expressive");
    }

    public static void o(SharedPreferences sharedPreferences, int i, String str, String str2, String str3, String str4, String str5) {
        Integer v = v(sharedPreferences, str, g73.a[i]);
        ConcurrentHashMap concurrentHashMap = b;
        concurrentHashMap.put(str, v);
        concurrentHashMap.put(str2, v(sharedPreferences, str2, g73.b[i]));
        concurrentHashMap.put(str3, v(sharedPreferences, str3, g73.c[i]));
        concurrentHashMap.put(str4, v(sharedPreferences, str4, g73.d[i]));
        concurrentHashMap.put(str5, v(sharedPreferences, str5, g73.e[i]));
    }

    public static int p() {
        if (!i("main_tabs_fab_shaped", true)) {
            return 0;
        }
        int j = j(25, "main_tabs_fab_shape");
        for (int i : ga4.d) {
            if (i == j) {
                return j;
            }
        }
        return 25;
    }

    public static boolean q() {
        return i("md3_search", true);
    }

    public static int r() {
        return of4.h(0, 0, 1, -140198343218728L);
    }

    public static synchronized SharedPreferences s() {
        SharedPreferences sharedPreferences;
        synchronized (uf4.class) {
            sharedPreferences = d;
            if (sharedPreferences == null) {
                sharedPreferences = ApplicationLoader.applicationContext.getSharedPreferences("opexgram_settings", 0);
                d = sharedPreferences;
            }
        }
        return sharedPreferences;
    }

    public static synchronized void t(Object obj, String str) {
        synchronized (uf4.class) {
            c();
            ConcurrentHashMap concurrentHashMap = b;
            if (obj.equals(concurrentHashMap.get(str))) {
                return;
            }
            concurrentHashMap.put(str, obj);
            ArrayList arrayList = c;
            if (!arrayList.contains(str)) {
                arrayList.add(str);
            }
            a.incrementAndGet();
            tf4 tf4Var = f;
            AndroidUtilities.cancelRunOnUIThread(tf4Var);
            AndroidUtilities.runOnUIThread(tf4Var, 250L);
        }
    }

    public static Boolean u(SharedPreferences sharedPreferences, String str, boolean z) {
        try {
            return Boolean.valueOf(sharedPreferences.getBoolean(str, z));
        } catch (Throwable unused) {
            return Boolean.valueOf(z);
        }
    }

    public static Integer v(SharedPreferences sharedPreferences, String str, int i) {
        try {
            return Integer.valueOf(sharedPreferences.getInt(str, i));
        } catch (Throwable unused) {
            return Integer.valueOf(i);
        }
    }

    public static void w() {
        int M = M();
        E(g73.a[M]);
        B(g73.b[M]);
        C(g73.c[M]);
        A(g73.d[M]);
        D(g73.e[M]);
        e();
    }

    public static boolean x() {
        return i("scheduled_gifts", false);
    }

    public static void y(String str, boolean z) {
        t(Boolean.valueOf(z), str);
    }

    public static void z(int i, String str) {
        t(Integer.valueOf(i), str);
    }
}
