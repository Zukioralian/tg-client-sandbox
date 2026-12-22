package org.telegram.ui.Opexgram;

public final class zd7 {
    public Object a;

    public zd7(Object obj) {
        this.a = obj;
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
