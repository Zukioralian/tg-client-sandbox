package org.telegram.ui.Opexgram;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.UserConfig;
import org.telegram.tgnet.ConnectionsManager;

public abstract class ec4 {
    public static final ArrayList a;
    public static final long[] b;

    static {
        a = new ArrayList();
        b = new long[5];
        for (int i = 0; i < 5; i++) {
            a.add(new ArrayList());
        }
    }

    public static boolean a(int i) {
        if (i < 0 || i >= 5 || !nb4.a(i)) {
            return false;
        }
        long clientUserId = UserConfig.getInstance(i).getClientUserId();
        long[] jArr = b;
        if (jArr[i] == clientUserId) {
            return true;
        }
        jArr[i] = clientUserId;
        ArrayList arrayList = (ArrayList) a.get(i);
        arrayList.clear();
        try {
            JSONArray jSONArray = new JSONArray(ApplicationLoader.applicationContext.getSharedPreferences("opexgram_bot_business", 0).getString("connections_" + clientUserId, "[]"));
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i2);
                String optString = optJSONObject != null ? optJSONObject.optString("id") : null;
                if (!TextUtils.isEmpty(optString)) {
                    dc4 dc4Var = new dc4(optString);
                    dc4Var.b = optJSONObject.optLong("user");
                    dc4Var.c = optJSONObject.optInt("date");
                    dc4Var.d = optJSONObject.optBoolean("disabled");
                    dc4Var.e = optJSONObject.optInt("rights");
                    arrayList.add(dc4Var);
                }
            }
            return true;
        } catch (Exception unused) {
            return true;
        }
    }

    public static dc4 b(int i, String str, boolean z) {
        ArrayList arrayList = (ArrayList) a.get(i);
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            dc4 dc4Var = (dc4) obj;
            if (dc4Var.a.equals(str)) {
                return dc4Var;
            }
        }
        if (!z) {
            return null;
        }
        dc4 dc4Var2 = new dc4(str);
        arrayList.add(0, dc4Var2);
        return dc4Var2;
    }

    public static List<dc4> c(int i) {
        if (!a(i)) {
            return Collections.EMPTY_LIST;
        }
        ArrayList<dc4> arrayList = new ArrayList<>();
        ArrayList arrayList2 = (ArrayList) a.get(i);
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            dc4 dc4Var = (dc4) obj;
            if (dc4Var.b != 0) {
                arrayList.add(dc4Var);
            }
        }
        return arrayList;
    }

    public static void d(int i) {
        if (a(i)) {
            ArrayList arrayList = new ArrayList((Collection) a.get(i));
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                String str = ((dc4) obj).a;
                qb4 qb4Var = new qb4();
                qb4Var.a = str;
                ConnectionsManager.getInstance(i).sendRequest(qb4Var, new bl0(i, str));
            }
        }
    }

    public static void e(int i) {
        long j = b[i];
        if (j != 0) {
            JSONArray jSONArray = new JSONArray();
            try {
                ArrayList arrayList = (ArrayList) a.get(i);
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    dc4 dc4Var = (dc4) obj;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("id", dc4Var.a);
                    jSONObject.put("user", dc4Var.b);
                    jSONObject.put("date", dc4Var.c);
                    jSONObject.put("disabled", dc4Var.d);
                    jSONObject.put("rights", dc4Var.e);
                    jSONArray.put(jSONObject);
                }
                ApplicationLoader.applicationContext.getSharedPreferences("opexgram_bot_business", 0).edit().putString("connections_" + j, jSONArray.toString()).apply();
            } catch (Exception unused) {
            }
        }
    }
}
