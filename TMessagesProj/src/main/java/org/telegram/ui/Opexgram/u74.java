package org.telegram.ui.Opexgram;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;

import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;
import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.*;
import org.telegram.ui.ActionBar.Theme;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public abstract class u74 {
    public static final Pattern a = Pattern.compile("\"confidence\"\\s*:\\s*\"?(\\d{1,3})");
    public static final Pattern b = Pattern.compile("\\{[^{}]*");
    public static final Pattern c = Pattern.compile("(?<!\\\\)\"");
    public static final HashMap d = new HashMap();
    public static SharedPreferences e;
    public static boolean f;

    public static void a(ArrayList arrayList, z84 z84Var) {
        if (z84Var == null) {
            return;
        }
        String str = z84Var.b;
        if (!str.startsWith("http://") && !str.startsWith("https://")) {
            return;
        }
        if (arrayList.size() < 6) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (((z84) arrayList.get(i)).b.equals(str)) {
                    return;
                }
            }
            arrayList.add(z84Var);
        }
    }

    public static void b(t74 t74Var) {
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        String str = t74Var.d;
        if (str.length() > 140) {
            int lastIndexOf = str.lastIndexOf(32, 140);
            str = str.substring(0, lastIndexOf > 70 ? lastIndexOf : 140).trim() + "…";
        }
        tL_textWithEntities.text = str;
        t74Var.text = tL_textWithEntities;
    }

    public static boolean c(MessageObject messageObject) {
        return p74.g() && p74.k() && messageObject != null && messageObject.isFactCheckable() && !TextUtils.isEmpty(r(messageObject));
    }

    public static String d(TLGen_FactCheck tL_factCheck) {
        if (!(tL_factCheck instanceof t74)) {
            return "";
        }
        t74 t74Var = (t74) tL_factCheck;
        ArrayList arrayList = t74Var.l;
        StringBuilder sb = new StringBuilder();
        sb.append(LocaleController.formatString(R.string.OpexgramAiFactCheckFooter, TextUtils.isEmpty(t74Var.e) ? "AI" : t74Var.e));
        if (!arrayList.isEmpty()) {
            sb.append(" · ");
            sb.append(LocaleController.formatPluralString("OpexgramAiFactCheckSources", arrayList.size()));
        }
        if (t74Var.i) {
            sb.append(" · ");
            sb.append(LocaleController.getString(R.string.OpexgramAiFactCheckSearchUnavailable));
        } else if (arrayList.isEmpty() && !t74Var.f) {
            sb.append(" · ");
            sb.append(LocaleController.getString(R.string.OpexgramAiFactCheckNoSearch));
        }
        return sb.toString();
    }

    public static String e(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return str.replace("**", "").replace("\n", " ").trim();
    }

    public static int f(int i) {
        if (i == 0 || i == 1) {
            return Theme.key_color_green;
        }
        if (i == 2) {
            return Theme.key_color_orange;
        }
        if (i == 3) {
            return Theme.key_color_red;
        }
        return Theme.key_color_blue;
    }

    public static String g(int i, String str) {
        if (str.length() <= i) {
            return str;
        }
        return str.substring(0, i).concat("…");
    }

    public static int h(int i, String str) {
        while (i < str.length()) {
            char charAt = str.charAt(i);
            if (charAt == '\\') {
                i++;
            } else if (charAt == '"') {
                int i2 = i + 1;
                while (i2 < str.length() && Character.isWhitespace(str.charAt(i2))) {
                    i2++;
                }
                if (i2 >= str.length() || str.charAt(i2) == ',' || str.charAt(i2) == '}' || str.charAt(i2) == ']') {
                    return i;
                }
            }
            i++;
        }
        return str.length();
    }

    public static void i() {
        if (!f) {
            f = true;
            try {
                String string = m().getString("items", "");
                if (!TextUtils.isEmpty(string)) {
                    JSONArray jSONArray = new JSONArray(string);
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONObject optJSONObject = jSONArray.optJSONObject(i);
                        if (optJSONObject != null) {
                            String optString = optJSONObject.optString("key", "");
                            if (!TextUtils.isEmpty(optString)) {
                                t74 t74Var = new t74();
                                t74Var.need_check = false;
                                t74Var.country = "";
                                t74Var.a = optJSONObject.optInt("verdict", 4);
                                t74Var.b = optJSONObject.optInt("confidence", 0);
                                t74Var.c = p("headline", optJSONObject);
                                t74Var.d = p("summary", optJSONObject);
                                t74Var.e = optJSONObject.optString("model", "");
                                t74Var.f = optJSONObject.optBoolean("searched", false);
                                t74Var.i = optJSONObject.optBoolean("searchFailed", false);
                                t74Var.j = optJSONObject.optInt("date", 0);
                                JSONArray optJSONArray = optJSONObject.optJSONArray("details");
                                if (optJSONArray != null) {
                                    for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                                        String str = optJSONArray.isNull(i2) ? "" : optJSONArray.optString(i2, "");
                                        if (!TextUtils.isEmpty(str) && !"null".equals(str)) {
                                            t74Var.k.add(str);
                                        }
                                    }
                                }
                                JSONArray optJSONArray2 = optJSONObject.optJSONArray("sources");
                                if (optJSONArray2 != null) {
                                    for (int i3 = 0; i3 < optJSONArray2.length(); i3++) {
                                        JSONObject optJSONObject2 = optJSONArray2.optJSONObject(i3);
                                        if (optJSONObject2 != null) {
                                            a(t74Var.l, new z84(p("title", optJSONObject2), optJSONObject2.optString("url", "")));
                                        }
                                    }
                                }
                                j(t74Var);
                                b(t74Var);
                                d.put(optString, t74Var);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                FileLog.e(th, false);
            }
        }
    }

    public static void j(t74 t74Var) {
        if (TextUtils.isEmpty(t74Var.d)) {
            t74Var.d = TextUtils.isEmpty(t74Var.c) ? String.valueOf(u(t74Var.a)) : t74Var.c;
        }
        if (TextUtils.isEmpty(t74Var.c)) {
            t74Var.c = String.valueOf(u(t74Var.a));
        }
    }

    public static String k(int i, int i2, long j) {
        return i + ":" + j + ":" + i2;
    }

    public static t74 l(int i, MessageObject messageObject) {
        if (messageObject != null && messageObject.getId() > 0) {
            i();
            HashMap hashMap = d;
            if (!hashMap.isEmpty() && p74.g()) {
                return (t74) hashMap.get(k(i, messageObject.getId(), messageObject.getDialogId()));
            }
        }
        return null;
    }

    public static synchronized SharedPreferences m() {
        SharedPreferences sharedPreferences;
        synchronized (u74.class) {
            sharedPreferences = e;
            if (sharedPreferences == null) {
                sharedPreferences = ApplicationLoader.applicationContext.getSharedPreferences("opexgram_ai_factcheck", 0);
                e = sharedPreferences;
            }
        }
        return sharedPreferences;
    }

    public static void n() {
        try {
            JSONArray jSONArray = new JSONArray();
            for (Map.Entry entry : ((Map<?, ?>) d).entrySet()) {
                t74 t74Var = (t74) entry.getValue();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("key", entry.getKey());
                int i = t74Var.a;
                ArrayList arrayList = t74Var.k;
                ArrayList arrayList2 = t74Var.l;
                jSONObject.put("verdict", i);
                jSONObject.put("confidence", t74Var.b);
                jSONObject.put("headline", t74Var.c);
                jSONObject.put("summary", t74Var.d);
                jSONObject.put("model", t74Var.e);
                jSONObject.put("searched", t74Var.f);
                jSONObject.put("searchFailed", t74Var.i);
                jSONObject.put("date", t74Var.j);
                JSONArray jSONArray2 = new JSONArray();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    jSONArray2.put(arrayList.get(i2));
                }
                jSONObject.put("details", jSONArray2);
                JSONArray jSONArray3 = new JSONArray();
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    jSONArray3.put(new JSONObject().put("title", ((z84) arrayList2.get(i3)).a).put("url", ((z84) arrayList2.get(i3)).b));
                }
                jSONObject.put("sources", jSONArray3);
                jSONArray.put(jSONObject);
            }
            m().edit().putString("items", jSONArray.toString()).apply();
        } catch (Throwable th) {
            FileLog.e(th, false);
        }
    }

    public static String o(String str, String str2, String str3) {
        int indexOf = str.indexOf("\"" + str2 + "\"");
        if (indexOf < 0) {
            return "";
        }
        int indexOf2 = str3 == null ? -1 : str.indexOf("\"" + str3 + "\"", indexOf);
        if (indexOf2 < 0) {
            return str.substring(indexOf);
        }
        return str.substring(indexOf, indexOf2);
    }

    public static String p(String str, JSONObject jSONObject) {
        String t = t(str, jSONObject);
        return "null".equals(t) ? "" : t;
    }

    public static String q(String str, String str2) {
        Matcher matcher = Pattern.compile("\"" + str2 + "\"\\s*:\\s*\"").matcher(str);
        if (!matcher.find()) {
            return null;
        }
        int end = matcher.end();
        return s(str.substring(end, h(end, str)));
    }

    public static String r(MessageObject messageObject) {
        if (messageObject != null && messageObject.messageOwner != null) {
            String str = messageObject.messageOwner.message;
            if (TextUtils.isEmpty(str) && messageObject.messageText != null) {
                str = messageObject.messageText.toString();
            }
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            return str.trim();
        }
        return null;
    }

    public static String s(String str) {
        try {
            Object nextValue = new JSONTokener("\"" + c.matcher(str).replaceAll("\\\"") + "\"").nextValue();
            if (nextValue instanceof String) {
                return (String) nextValue;
            }
        } catch (Throwable unused) {
        }
        return str.replace("\\\"", "\"").replace("\\n", " ");
    }

    public static String t(String str, JSONObject jSONObject) {
        if (jSONObject.isNull(str)) {
            return "";
        }
        return jSONObject.optString(str, "");
    }

    public static String u(int i) {
        if (i == 0) {
            return LocaleController.getString(R.string.OpexgramAiVerdictTrue);
        }
        if (i == 1) {
            return LocaleController.getString(R.string.OpexgramAiVerdictMostly);
        }
        if (i == 2) {
            return LocaleController.getString(R.string.OpexgramAiVerdictMixed);
        }
        if (i == 3) {
            return LocaleController.getString(R.string.OpexgramAiVerdictFalse);
        }
        return LocaleController.getString(R.string.OpexgramAiVerdictUnknown);
    }
}
