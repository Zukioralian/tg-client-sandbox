package org.telegram.ui.Opexgram;
import android.content.Context;
import java.util.Objects;

public final class gn9 {
    public static final ki7 b = ki7.b(1, new Object[]{"optional-module-barcode", "com.google.android.gms.vision.barcode"}, null);
    public final String a;

    public gn9(Context context, du5 du5Var) {
        context.getPackageName();
        kw0.a(context);
        synchronized (do9.class) {
            if (do9.a == null) {
                do9.a = new do9();
            }
        }
        this.a = "common";
        j53.m();
        j53.t(new yv3(this, (byte) 8));
        j53.m();
        Objects.requireNonNull(du5Var);
        j53.t(new b79(du5Var, (byte) 3));
        ki7 ki7Var = b;
        if (ki7Var.containsKey("common")) {
            mm1.d(context, (String) ki7Var.get("common"), false);
        }
    }
}
