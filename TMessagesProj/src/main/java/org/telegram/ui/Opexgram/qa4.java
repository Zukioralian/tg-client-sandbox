package org.telegram.ui.Opexgram;
import android.content.SharedPreferences;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;
import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.FileLog;

public abstract class qa4 {
    public static final String[] a;
    public static final String[] b;
    public static final String[] c;
    public static final String[] d;

    static {
        a = new String[]{"opexgram_settings", "opexgram_ai", "opexgram_app_bar", "opexgram_avatar_shape", "opexgram_camera", "opexgram_chat_box", "opexgram_chat_header", "opexgram_chatexport", "opexgram_chats_header", "opexgram_double_tap", "opexgram_folder_icons", "opexgram_font", "opexgram_glass", "opexgram_glass_messages", "opexgram_haptics", "opexgram_icon_colors", "opexgram_lock", "opexgram_lyrics", "opexgram_main_tabs", "opexgram_media_glow", "opexgram_message_focus", "opexgram_message_menu", "opexgram_player", "opexgram_proxy_vpn", "opexgram_quick_reactions", "opexgram_rounding", "opexgram_scroll_motion", "opexgram_settings_menu", "opexgram_stories", "opexgram_swipe_actions", "opexgram_text_animation", "opexgram_updates"};
        b = new String[]{"opexgram_ai_factcheck", "opexgram_badges", "opexgram_community", "opexgram_font_guard", "opexgram_global_names", "opexgram_log_overlay", "opexgram_scheduled_gifts"};
        c = new String[]{"api_key", "transcribe_key", "token_", "takeout_", "test_ok", "test_ms", "test_error", "etag", "locked_dialogs", "suspended", "dismissed_version"};
        d = new String[]{"md3Sections", "md3ChatList", "md3Controls", "md3Menus", "md3NavigationStyle", "md3NavigationBar", "foldersStyle", "md3Folders", "md3ProfileTabs", "md3Player", "md3PlayerWaveSpeed", "md3PlayerScrubber", "md3PlayerScrubberApplyToMedia", "md3MediaLoader", "md3MediaLoaderStyle", "md3MediaLoaderThickness", "md3MediaLoaderGap", "md3MediaLoaderWave", "md3MediaLoaderWaveHeight", "md3MediaLoaderWaveLength", "md3MediaLoaderWaveSpeed", "md3MediaLoaderDot", "popupGlass"};
    }

    public static JSONObject a() {
        try {
        String a2;
        boolean z;
        uf4.e();
        pe4.d();
        xl4.i();
        nh4.f();
        fj4.c();
        fp4.e();
        gh4.b();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("format", 1);
        jSONObject.put("app", "opexgram");
        String a3 = "version";
        try {
            a2 = ApplicationLoader.applicationContext.getPackageManager().getPackageInfo(ApplicationLoader.applicationContext.getPackageName(), 0).versionName;
        } catch (Throwable unused) {
            a2 = "";
        }
        jSONObject.put(a3, a2);
        jSONObject.put("created", System.currentTimeMillis() / 1000);
        JSONObject jSONObject2 = new JSONObject();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Collections.addAll(linkedHashSet, a);
        try {
            File[] listFiles = new File(ApplicationLoader.applicationContext.getFilesDir().getParentFile(), "shared_prefs").listFiles();
            if (listFiles != null) {
                for (File file : listFiles) {
                    String name = file.getName();
                    if (name.endsWith(".xml")) {
                        String substring = name.substring(0, name.length() - 4);
                        if (substring.startsWith("opexgram_")) {
                            String[] strArr = b;
                            int length = strArr.length;
                            int i = 0;
                            while (true) {
                                if (i >= length) {
                                    z = false;
                                    break;
                                }
                                if (substring.startsWith(strArr[i])) {
                                    z = true;
                                    break;
                                }
                                i++;
                            }
                            if (!z) {
                                linkedHashSet.add(substring);
                            }
                        }
                    }
                }
            }
        } catch (Throwable th) {
            FileLog.e("OpexgramBackup: listing the settings failed", th);
        }
        ArrayList arrayList = new ArrayList(linkedHashSet);
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            String str = (String) obj;
            jSONObject2.put(str, b(ApplicationLoader.applicationContext.getSharedPreferences(str, 0).getAll(), false));
        }
        String a4 = "mainconfig";
        Map<String, ?> all = ApplicationLoader.applicationContext.getSharedPreferences("mainconfig", 0).getAll();
        HashMap hashMap = new HashMap();
        for (String str2 : d) {
            Object obj2 = all.get(str2);
            if (obj2 != null) {
                hashMap.put(str2, obj2);
            }
        }
        jSONObject2.put(a4, b(hashMap, true));
        jSONObject.put("prefs", jSONObject2);
        return jSONObject;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public static JSONObject b(Map map, boolean z) {
        try {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        JSONObject jSONObject4 = new JSONObject();
        JSONObject jSONObject5 = new JSONObject();
        JSONObject jSONObject6 = new JSONObject();
        for (Map.Entry entry : ((Map<?, ?>) map).entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (str != null && value != null && (z || !c(str))) {
                if (value instanceof Boolean) {
                    jSONObject.put(str, value);
                } else if (value instanceof Integer) {
                    jSONObject2.put(str, value);
                } else if (value instanceof Long) {
                    jSONObject3.put(str, value);
                } else if (value instanceof Float) {
                    jSONObject4.put(str, ((Float) value).doubleValue());
                } else if (value instanceof String) {
                    jSONObject5.put(str, value);
                } else if (value instanceof Set) {
                    JSONArray jSONArray = new JSONArray();
                    for (Object obj : (Set) value) {
                        if (obj != null) {
                            jSONArray.put(String.valueOf(obj));
                        }
                    }
                    jSONObject6.put(str, jSONArray);
                }
            }
        }
        JSONObject jSONObject7 = new JSONObject();
        jSONObject7.put("bool", jSONObject);
        jSONObject7.put("int", jSONObject2);
        jSONObject7.put("long", jSONObject3);
        jSONObject7.put("float", jSONObject4);
        jSONObject7.put("string", jSONObject5);
        jSONObject7.put("set", jSONObject6);
        return jSONObject7;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public static boolean c(String str) {
        for (String str2 : c) {
            if (str.startsWith(str2)) {
                return true;
            }
        }
        return false;
    }

    public static void d(SharedPreferences.Editor editor, String str, Object obj) {
        if (obj instanceof Boolean) {
            editor.putBoolean(str, ((Boolean) obj).booleanValue());
            return;
        }
        if (obj instanceof Integer) {
            editor.putInt(str, ((Integer) obj).intValue());
            return;
        }
        if (obj instanceof Long) {
            editor.putLong(str, ((Long) obj).longValue());
            return;
        }
        if (obj instanceof Float) {
            editor.putFloat(str, ((Float) obj).floatValue());
        } else if (obj instanceof String) {
            editor.putString(str, (String) obj);
        } else if (obj instanceof Set) {
            editor.putStringSet(str, new HashSet((Set) obj));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0020, code lost:

        r10 = new org.json.JSONObject(new java.lang.String(r1.toByteArray(), "UTF-8"));
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0051, code lost:

        if ("opexgram".equals(r10.optString("app")) == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0061, code lost:

        if (r10.optInt("format") != 1) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0063, code lost:

        r1 = r10.optJSONObject("prefs");
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0070, code lost:

        if (r1 == null) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0076, code lost:

        if (r1.length() == 0) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0078, code lost:

        r3 = r10.optLong("created") * 1000;
        r5 = r10.optString("version");
        r6 = r1.keys();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x009f, code lost:

        if (r6.hasNext() == false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00a1, code lost:

        r7 = r1.optJSONObject(r6.next());
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00ab, code lost:

        if (r7 == null) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00ad, code lost:

        r8 = r7.keys();
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00b5, code lost:

        if (r8.hasNext() == false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00b7, code lost:

        r9 = r7.optJSONObject(r8.next());
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00c1, code lost:

        if (r9 == null) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00c3, code lost:

        r9.length();
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00c7, code lost:

        r2 = new bo();
        r2.b = r10;
        r2.a = r3;
        r2.c = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00d0, code lost:

        return r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static bo e(InputStream inputStream) {
        if (inputStream != null) {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[8192];
                while (true) {
                    int read = inputStream.read(bArr);
                    if (read <= 0) {
                        JSONObject jSONObject = new JSONObject(new String(byteArrayOutputStream.toByteArray(), "UTF-8"));
                        if (!"opexgram".equals(jSONObject.optString("app"))) {
                            return null;
                        }
                        if (jSONObject.optInt("format") != 1) {
                            return null;
                        }
                        JSONObject optJSONObject = jSONObject.optJSONObject("prefs");
                        if (optJSONObject == null || optJSONObject.length() == 0) {
                            return null;
                        }
                        long optLong = jSONObject.optLong("created") * 1000;
                        String optString = jSONObject.optString("version");
                        Iterator<String> keys = optJSONObject.keys();
                        while (keys.hasNext()) {
                            JSONObject optJSONObject2 = optJSONObject.optJSONObject(keys.next());
                            if (optJSONObject2 != null) {
                                Iterator<String> keys2 = optJSONObject2.keys();
                                while (keys2.hasNext()) {
                                    JSONObject optJSONObject3 = optJSONObject2.optJSONObject(keys2.next());
                                    if (optJSONObject3 != null) {
                                        optJSONObject3.length();
                                    }
                                }
                            }
                        }
                        bo boVar = new bo();
                        boVar.b = jSONObject;
                        boVar.a = optLong;
                        boVar.c = optString;
                        return boVar;
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                    if (byteArrayOutputStream.size() > 4194304) {
                        return null;
                    }
                }
            } catch (Throwable th) {
                FileLog.e("OpexgramBackup: parsing the file failed", th);
                return null;
            }
        }
        return null;
    }

    public static HashMap f(JSONObject jSONObject) {
        HashMap hashMap = new HashMap();
        g(jSONObject.optJSONObject("bool"), hashMap, "bool");
        g(jSONObject.optJSONObject("int"), hashMap, "int");
        g(jSONObject.optJSONObject("long"), hashMap, "long");
        g(jSONObject.optJSONObject("float"), hashMap, "float");
        g(jSONObject.optJSONObject("string"), hashMap, "string");
        g(jSONObject.optJSONObject("set"), hashMap, "set");
        return hashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00ad A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0006 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void g(JSONObject jSONObject, HashMap hashMap, String str) {
        if (jSONObject == null) {
            return;
        }
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            if (c(next)) {
                continue;
            }
            if ("bool".equals(str)) {
                hashMap.put(next, Boolean.valueOf(jSONObject.optBoolean(next)));
            } else if ("int".equals(str)) {
                hashMap.put(next, Integer.valueOf(jSONObject.optInt(next)));
            } else if ("long".equals(str)) {
                hashMap.put(next, Long.valueOf(jSONObject.optLong(next)));
            } else if ("float".equals(str)) {
                hashMap.put(next, Float.valueOf((float) jSONObject.optDouble(next)));
            } else if ("string".equals(str)) {
                hashMap.put(next, jSONObject.optString(next));
            } else {
                JSONArray optJSONArray = jSONObject.optJSONArray(next);
                if (optJSONArray != null) {
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    for (int i = 0; i < optJSONArray.length(); i++) {
                        linkedHashSet.add(optJSONArray.optString(i));
                    }
                    hashMap.put(next, linkedHashSet);
                }
            }
        }
    }
}
