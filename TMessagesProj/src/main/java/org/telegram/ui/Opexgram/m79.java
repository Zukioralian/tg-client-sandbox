package org.telegram.ui.Opexgram;
import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;

public final class m79 {
    public static sr9 j;
    public static final sf7 k;
    public final String a;
    public final String b;
    public final s69 c;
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
        k = new sf7(objArr);
    }

    public m79(Context context, du5 du5Var, s69 s69Var, String str) {
        this.a = context.getPackageName();
        this.b = kw0.a(context);
        this.d = du5Var;
        this.c = s69Var;
        b99.n();
        this.g = str;
        j53.m();
        this.e = j53.t(new yv3(this, (byte) 5));
        j53.m();
        du5Var.getClass();
        this.f = j53.t(new b79(du5Var, (byte) 0));
        sf7 sf7Var = k;
        this.h = sf7Var.containsKey(str) ? mm1.d(context, (String) sf7Var.get(str), false) : -1;
    }
}
