package org.telegram.ui.Opexgram;

public final class zd7 implements z45 {
    public Object a;

    public zd7(Object obj) {
        this.a = obj;
    }

    public zd7(byte state) {
        this(state == 13 ? new j56(xq6.b) : Byte.valueOf(state));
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
