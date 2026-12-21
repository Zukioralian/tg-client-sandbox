package org.telegram.ui.Opexgram;
import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;

public final class za9 {
    public static lp9 j;
    public static final bs9 k;
    public final String a;
    public final String b;
    public final qa9 c;
    public final du5 d;
    public final Task e;
    public final Task f;
    public final String g;
    public final int h;
    public final HashMap i = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        objArr[0].getClass();
        objArr[1].getClass();
        k = new bs9(objArr);
    }

    public za9(Context context, du5 du5Var, qa9 qa9Var) {
        this.a = context.getPackageName();
        this.b = kw0.a(context);
        this.d = du5Var;
        this.c = qa9Var;
        dc9.k();
        this.g = "vision-common";
        j53.m();
        this.e = j53.t(new yv3(this, (byte) 6));
        j53.m();
        du5Var.getClass();
        this.f = j53.t(new b79(du5Var, (byte) 1));
        bs9 bs9Var = k;
        this.h = bs9Var.containsKey("vision-common") ? mm1.d(context, (String) bs9Var.get("vision-common"), false) : -1;
    }
}
