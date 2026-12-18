package org.telegram.ui.Opexgram;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;

import org.json.JSONException;
import org.json.JSONObject;

public final class bo implements qo9 {
    public long a;
    public Object b;
    public Object c;

    public bo() {
        this.a = 0L;
        this.b = kg6.a;
        this.c = null;
    }

    public /* synthetic */ bo(long j, Object obj, Object obj2) {
        this.b = obj;
        this.c = obj2;
        this.a = j;
    }

    public static String b(long j, String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("token", str);
            jSONObject.put("appVersion", str2);
            jSONObject.put("timestamp", j);
            return jSONObject.toString();
        } catch (JSONException e) {
            Log.w("FirebaseMessaging", "Failed to encode token: " + e);
            return null;
        }
    }

    public static bo c(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (!str.startsWith("{")) {
            return new bo(0L, str, null);
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            return new bo(jSONObject.getLong("timestamp"), jSONObject.getString("token"), jSONObject.getString("appVersion"));
        } catch (JSONException e) {
            Log.w("FirebaseMessaging", "Failed to parse token: " + e);
            return null;
        }
    }

    public co a() {
        if (!((kg6) this.b).p() && this.c != null) {
            wy8.g(((kg6) this.b).b(this.c) != -1);
        }
        return new co(this);
    }

    @Override
    public zk zza() {
        pw8 pw8Var = (pw8) this.b;
        if9 if9Var = (if9) this.c;
        long j = this.a;
        sk6 sk6Var = new sk6();
        sk6Var.c = re9.b;
        nv8 nv8Var = new nv8();
        nv8Var.c = pw8Var.e.a();
        nv8Var.a = if9Var;
        nv8Var.b = Long.valueOf((SystemClock.elapsedRealtime() - j) & Long.MAX_VALUE);
        sk6Var.e = new il9(nv8Var);
        return new zk(sk6Var, 0);
    }
}
