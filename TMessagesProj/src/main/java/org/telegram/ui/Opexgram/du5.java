package org.telegram.ui.Opexgram;
import android.content.Context;
import java.util.UUID;

public final class du5 {
    public static final zx0 b;
    public final Context a;

    static {
        yx0 b2 = zx0.b(du5.class);
        b2.a(nf1.a(ov3.class));
        b2.a(nf1.a(Context.class));
        b2.f = new su0((byte) 29);
        b = b2.b();
    }

    public du5(Context context) {
        this.a = context;
    }

    public final synchronized String a() {
        String string = this.a.getSharedPreferences("com.google.mlkit.internal", 0).getString("ml_sdk_instance_id", null);
        if (string != null) {
            return string;
        }
        String uuid = UUID.randomUUID().toString();
        this.a.getSharedPreferences("com.google.mlkit.internal", 0).edit().putString("ml_sdk_instance_id", uuid).apply();
        return uuid;
    }
}
