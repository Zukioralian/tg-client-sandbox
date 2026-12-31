package org.telegram.ui.Opexgram;

public final class bo implements qo9 {
    public long a;
    public Object b;
    public Object c;

    public final co a() {
        kg6 timeline = (kg6) this.b;
        if (!timeline.p() && this.c != null) {
            wy8.g(timeline.b(this.c) != -1);
        }
        return new co(this);
    }

    public static String b(long timestamp, String token, String appVersion) {
        try {
            return new org.json.JSONObject()
                    .put("token", token)
                    .put("appVersion", appVersion)
                    .put("timestamp", timestamp)
                    .toString();
        } catch (org.json.JSONException e) {
            android.util.Log.w("FirebaseMessaging", "Failed to encode token: " + e);
            return null;
        }
    }

    @Override
    public zk zza() {
        pw8 owner = (pw8) this.b;
        sk6 event = new sk6();
        event.c = re9.b;
        nv8 payload = new nv8();
        payload.c = owner.e.a();
        payload.a = (if9) this.c;
        payload.b = Long.valueOf((android.os.SystemClock.elapsedRealtime() - this.a) & Long.MAX_VALUE);
        event.e = new il9(payload);
        return new zk(event, 0);
    }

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
}
