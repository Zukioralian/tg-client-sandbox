package org.telegram.ui.Opexgram;

public final class zd7 implements z45 {
    public static zd7 b;
    public static final to9 d = new to9((byte) 1);
    public Object a;

    public zd7(Object obj) {
        this.a = obj;
    }

    public final void b(ar5 stream) {
        jg2 wrapper = (jg2) stream;
        jf2 period = (jf2) this.a;
        period.y.b(period);
    }

    public final void t() {
        jf2 period = (jf2) this.a;
        period.z--;
        if (period.z > 0) {
            return;
        }
        int count = 0;
        for (jg2 wrapper : period.F) {
            wrapper.b();
            count += wrapper.U.a;
        }
        bm6[] groups = new bm6[count];
        int index = 0;
        for (jg2 wrapper : period.F) {
            wrapper.b();
            int wrapperCount = wrapper.U.a;
            for (int group = 0; group < wrapperCount; group++) {
                wrapper.b();
                groups[index++] = wrapper.U.a(group);
            }
        }
        period.E = new cm6(groups);
        period.y.a(period);
    }

    public zd7(com.google.android.gms.cast.MediaInfo mediaInfo) {
        ye3 item = new ye3(mediaInfo, 0, true, Double.NaN, Double.POSITIVE_INFINITY, 0.0d, null, null);
        if (mediaInfo == null) {
            bq2.j("media cannot be null.");
            throw null;
        }
        this.a = item;
    }

    public zd7(org.json.JSONObject json) throws org.json.JSONException {
        this.a = new ye3(json);
    }

    public final ye3 g() {
        ye3 item = (ye3) this.a;
        if (item.a == null) {
            bq2.j("media cannot be null.");
            return null;
        }
        if (!Double.isNaN(item.d) && item.d < 0.0d) {
            bq2.j("startTime cannot be negative or NaN.");
            return null;
        }
        if (Double.isNaN(item.e)) {
            bq2.j("playbackDuration cannot be NaN.");
            return null;
        }
        if (Double.isNaN(item.f) || item.f < 0.0d) {
            bq2.j("preloadTime cannot be negative or Nan.");
            return null;
        }
        return item;
    }

    public zd7(byte state) {
        this(state == 2 ? new bq9(to9.b, descriptorMessageInfoFactory()) : state == 13 ? new j56(xq6.b) : Byte.valueOf(state));
    }

    private static eq9 descriptorMessageInfoFactory() {
        try {
            Class<?> factoryClass = Class.forName("com.google.protobuf.DescriptorMessageInfoFactory");
            java.lang.reflect.Method getInstance = factoryClass.getDeclaredMethod("getInstance");
            return (eq9) getInstance.invoke(null);
        } catch (Exception ignored) {
            return d;
        }
    }

    public static zd7 D(android.content.Context context) {
        return F(context.getApplicationContext());
    }

    public static zd7 F(android.content.Context context) {
        if (b == null) {
            b = new zd7(context);
        }
        return b;
    }

    public zd7(android.content.Context context) {
        this.a = x66.a(context);
    }

    public synchronized void E() {
        x66 preferences = (x66) this.a;
        preferences.a.lock();
        try {
            preferences.b.edit().clear().apply();
        } finally {
            preferences.a.unlock();
        }
    }

    public static String B(String key) {
        return key.startsWith("gcm.n.") ? key.substring(6) : key;
    }

    public static boolean s(android.os.Bundle bundle) {
        String enabled = bundle.getString("gcm.n.e");
        if ("1".equals(enabled)) {
            return true;
        }
        return "1".equals(bundle.getString("gcm.notification.e"));
    }
    @Override
    public Object get() {
        String packageName = ((android.content.Context) ((nl2) this.a).a).getPackageName();
        if (packageName == null) {
            throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
        }
        return packageName;
    }

    public h56 l() {
        j56 flow = (j56) this.a;
        Object state = ak.a.getObjectVolatile(flow, j56.e);
        if (state == qk7.c) {
            state = null;
        }
        return (h56) state;
    }
    public void A(h56 update) {
        update.getClass();
        j56 flow = (j56) this.a;
        while (true) {
            Object rawState = ak.a.getObjectVolatile(flow, j56.e);
            Object currentState = rawState == qk7.c ? null : rawState;
            h56 current = (h56) currentState;
            h56 next;
            if (current instanceof r85 || em2.a(current, xq6.b) || current instanceof xw1) {
                next = update;
            } else if (current instanceof u71) {
                next = update.a > current.a ? update : current;
            } else {
                throw new vx0();
            }
            Object expected = rawState == null ? qk7.c : rawState;
            if (flow.d(expected, next)) {
                return;
            }
        }
    }

    public boolean k(String key) {
        String value = q(key);
        return "1".equals(value) || Boolean.parseBoolean(value);
    }

    public String q(String key) {
        android.os.Bundle bundle = (android.os.Bundle) this.a;
        if (!bundle.containsKey(key) && key.startsWith("gcm.n.")) {
            String alternateKey = key.replace("gcm.n.", "gcm.notification.");
            if (bundle.containsKey(alternateKey)) {
                key = alternateKey;
            }
        }
        return bundle.getString(key);
    }
}
