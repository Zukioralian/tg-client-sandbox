package org.telegram.ui.Opexgram;

import android.content.SharedPreferences;
import android.text.TextUtils;

import org.telegram.messenger.ApplicationLoader;

/** AI configuration preferences, ported from the Opexgram 13.4.6-beta11 decompile. */
public abstract class p74 {
    public static SharedPreferences a;

    public static void A() {
        try {
            n().edit().putBoolean("unread_summary", !K()).apply();
        } catch (Throwable ignored) {
        }
    }

    public static boolean B() {
        if (F()) {
            mk model = x94.f();
            return model != null && rk.f(model.f) && rk.g(pk.b());
        }
        return !TextUtils.isEmpty(J()) && !TextUtils.isEmpty(D()) && !TextUtils.isEmpty(H());
    }

    public static String C() {
        int I = I();
        String x = x("transcribe_endpoint" + y(I), "");
        return TextUtils.isEmpty(x) ? x("endpoint" + y(I), c(I)) : x;
    }

    public static String D() {
        int I = I();
        String b = b(x("transcribe_key" + y(I), ""));
        return TextUtils.isEmpty(b) ? b(x("api_key" + y(I), "")) : b;
    }

    public static boolean E() {
        return TextUtils.isEmpty(b(x("transcribe_key" + y(I()), "")));
    }

    public static boolean F() {
        return G() == 2;
    }

    public static int G() {
        int i = -1;
        try {
            i = n().getInt("transcribe_provider", -1);
        } catch (Throwable ignored) {
        }
        if (i == 0 || i == 1 || i == 2) {
            return i;
        }
        return -1;
    }

    public static String H() {
        int I = I();
        return x("transcribe_model" + y(I), d(I));
    }

    public static int I() {
        int G = G();
        return (G == -1 || G == 2) ? o() : G;
    }

    public static String J() {
        int I = I();
        String m = m(C());
        if (m.isEmpty()) {
            return "";
        }
        if (I != 1) {
            if (m.endsWith("/chat/completions")) {
                m = m.substring(0, m.length() - "/chat/completions".length());
            }
            if (m.endsWith("/audio/transcriptions")) {
                return m;
            }
            return m + "/audio/transcriptions";
        }
        String H = H();
        if (TextUtils.isEmpty(H)) {
            return "";
        }
        if (m.contains(":generateContent")) {
            return m;
        }
        return m + "/models/" + H + ":generateContent";
    }

    public static boolean K() {
        try {
            return n().getBoolean("unread_summary", true);
        } catch (Throwable ignored) {
            return true;
        }
    }

    public static boolean L() {
        return h("voice_transcript");
    }

    public static String a() {
        return b(x("api_key" + y(o()), ""));
    }

    public static String b(String str) {
        if (str == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder(str.length());
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (c > ' ' && c != 127 && !Character.isSpaceChar(c) && Character.getType(c) != 16) {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    public static String c(int i) {
        return i == 1 ? "https://generativelanguage.googleapis.com/v1beta" : "https://api.openai.com/v1";
    }

    public static String d(int i) {
        if (i != 1) {
            return "whisper-1";
        }
        String x = x("model_gemini", "gemini-3.6-flash");
        return TextUtils.isEmpty(x) ? "gemini-3.6-flash" : x;
    }

    public static void e() {
        String y = y(o());
        try {
            n().edit()
                    .remove("test_ok" + y)
                    .remove("test_ms" + y)
                    .remove("test_error" + y)
                    .apply();
        } catch (Throwable ignored) {
        }
    }

    public static String f() {
        int o = o();
        return x("endpoint" + y(o), c(o));
    }

    public static boolean g() {
        return h("fact_check");
    }

    public static boolean h(String str) {
        try {
            return n().getBoolean(str, true);
        } catch (Throwable ignored) {
            return true;
        }
    }

    public static int i() {
        int i;
        try {
            i = n().getInt("fx_glow", 1);
        } catch (Throwable ignored) {
            i = 1;
        }
        if (i == 0 || i == 2) {
            return i;
        }
        return 1;
    }

    public static String j(String str) {
        String s = str == null ? "" : str.trim();
        int idx = s.indexOf("://");
        if (idx >= 0) {
            s = s.substring(idx + 3);
        }
        int slash = s.indexOf('/');
        return slash > 0 ? s.substring(0, slash) : s;
    }

    public static boolean k() {
        return !TextUtils.isEmpty(q()) && !TextUtils.isEmpty(a()) && !TextUtils.isEmpty(l());
    }

    public static String l() {
        int o = o();
        return x("model" + y(o), o == 1 ? "gemini-3.6-flash" : "gpt-4o-mini");
    }

    public static String m(String str) {
        String s = str == null ? "" : str.trim();
        while (s.endsWith("/")) {
            s = s.substring(0, s.length() - 1);
        }
        if (s.isEmpty()) {
            return "";
        }
        if (!s.startsWith("http://") && !s.startsWith("https://")) {
            s = "https://" + s;
        }
        return s;
    }

    public static synchronized SharedPreferences n() {
        synchronized (p74.class) {
            if (a == null) {
                a = ApplicationLoader.applicationContext.getSharedPreferences("opexgram_ai", 0);
            }
            return a;
        }
    }

    public static int o() {
        try {
            return n().getInt("provider", 0) == 1 ? 1 : 0;
        } catch (Throwable ignored) {
            return 0;
        }
    }

    public static void p(String str, String str2) {
        try {
            n().edit().putString(str, str2 == null ? "" : str2.trim()).apply();
        } catch (Throwable ignored) {
        }
    }

    public static String q() {
        String m = m(f());
        if (m.isEmpty()) {
            return "";
        }
        if (o() == 1) {
            String l = l();
            if (TextUtils.isEmpty(l)) {
                return "";
            }
            if (m.contains(":generateContent")) {
                return m;
            }
            return m + "/models/" + l + ":generateContent";
        }
        if (!m.endsWith("/chat/completions")) {
            return m + "/chat/completions";
        }
        return m;
    }

    public static void r(int i, String str) {
        String y = y(o());
        boolean ok = TextUtils.isEmpty(str);
        try {
            n().edit()
                    .putBoolean("test_ok" + y, ok)
                    .putInt("test_ms" + y, ok ? Math.max(0, i) : 0)
                    .putString("test_error" + y, ok ? "" : str)
                    .apply();
        } catch (Throwable ignored) {
        }
    }

    public static int s() {
        if (o() == 1) {
            return 1;
        }
        String host = j(f()).toLowerCase();
        if (host.equals("api.openai.com") || host.endsWith(".api.openai.com")) {
            return 2;
        }
        if (host.equals("openrouter.ai") || host.endsWith(".openrouter.ai")) {
            return 3;
        }
        return 0;
    }

    public static boolean t() {
        try {
            return n().getBoolean("selection_summary", true);
        } catch (Throwable ignored) {
            return true;
        }
    }

    public static void M(int i) {
        try {
            n().edit().putInt("transcribe_provider", i).apply();
        } catch (Throwable ignored) {
        }
    }

    public static void N(String str) {
        p("transcribe_model" + y(I()), str);
    }

    public static void O(String str) {
        p("transcribe_endpoint" + y(I()), str);
    }

    public static void P(String str) {
        p("transcribe_key" + y(I()), b(str));
    }

    public static void u(String str) {
        String b = b(str);
        if (!b.equals(a())) {
            e();
        }
        p("api_key" + y(o()), b);
    }

    public static void v(String str, boolean z) {
        try {
            n().edit().putBoolean(str, z).apply();
        } catch (Throwable ignored) {
        }
    }

    public static void w(String str) {
        p("transcribe_error", str == null ? "" : str);
    }

    public static String x(String str, String str2) {
        try {
            String string = n().getString(str, str2);
            return string == null ? "" : string.trim();
        } catch (Throwable ignored) {
            return str2;
        }
    }

    public static String y(int i) {
        return i == 1 ? "_gemini" : "";
    }

    public static boolean z() {
        try {
            return n().getBoolean("test_ok" + y(o()), false);
        } catch (Throwable ignored) {
            return false;
        }
    }
}
