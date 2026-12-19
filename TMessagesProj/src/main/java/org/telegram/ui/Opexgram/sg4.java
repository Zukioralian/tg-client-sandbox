package org.telegram.ui.Opexgram;
import android.content.SharedPreferences;
import java.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import org.telegram.messenger.ApplicationLoader;

public abstract class sg4 {
    public static volatile boolean a;
    public static volatile String b;
    public static volatile List c;

    static {
        b = "system";
        c = Collections.EMPTY_LIST;
    }

    public static SharedPreferences.Editor a() {
        SharedPreferences.Editor putString = ApplicationLoader.applicationContext.getSharedPreferences("opexgram_font", 0).edit().putString("font", b);
        String a2 = "custom";
        List<rg4> list = c;
        JSONArray jSONArray = new JSONArray();
        try {
            for (rg4 rg4Var : list) {
                jSONArray.put(new JSONObject().put("id", rg4Var.a).put("name", rg4Var.b).put("wmin", rg4Var.c).put("wmax", rg4Var.d));
            }
        } catch (Throwable unused) {
        }
        return putString.putString(a2, jSONArray.toString());
    }

    public static void b() {
        if (a) {
            return;
        }
        synchronized (sg4.class) {
            if (a) {
                return;
            }
            try {
                SharedPreferences sharedPreferences = ApplicationLoader.applicationContext.getSharedPreferences("opexgram_font", 0);
                String string = sharedPreferences.getString("font", "system");
                if (string == null) {
                    string = "system";
                }
                b = string;
                c = c(sharedPreferences.getString("custom", null));
                a = true;
            } catch (Throwable unused) {
            }
        }
    }

    public static List c(String str) {
        ArrayList arrayList = new ArrayList();
        if (str == null) {
            return DesugarCollections.unmodifiableList(arrayList);
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i);
                if (optJSONObject != null && optJSONObject.has("id")) {
                    arrayList.add(new rg4(optJSONObject.getString("id"), optJSONObject.optString("name", ""), optJSONObject.optInt("wmin"), optJSONObject.optInt("wmax")));
                }
            }
        } catch (Throwable unused) {
        }
        return DesugarCollections.unmodifiableList(arrayList);
    }

    public static void d(String str) {
        b();
        if (str == null) {
            str = "system";
        }
        if (str.equals(b)) {
            return;
        }
        b = str;
        try {
            a().apply();
        } catch (Throwable unused) {
        }
    }
}
