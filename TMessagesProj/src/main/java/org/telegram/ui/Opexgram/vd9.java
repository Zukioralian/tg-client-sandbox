package org.telegram.ui.Opexgram;
import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.HashMap;

public final class vd9 {
    public static uo7 k;
    public static final tp7 l;
    public final String a;
    public final String b;
    public final jd9 c;
    public final du5 d;
    public final Task e;
    public final Task f;
    public final String g;
    public final int h;
    public final HashMap i = new HashMap();
    public final HashMap j = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        objArr[0].getClass();
        objArr[1].getClass();
        l = new tp7(objArr);
    }

    public vd9(Context context, du5 du5Var, jd9 jd9Var) {
        this.a = context.getPackageName();
        this.b = kw0.a(context);
        this.d = du5Var;
        this.c = jd9Var;
        kf9.q();
        this.g = "play-services-mlkit-image-labeling";
        j53.m();
        this.e = j53.t(new yv3(this, (byte) 7));
        j53.m();
        du5Var.getClass();
        this.f = j53.t(new b79(du5Var, (byte) 2));
        tp7 tp7Var = l;
        this.h = tp7Var.containsKey("play-services-mlkit-image-labeling") ? mm1.d(context, (String) tp7Var.get("play-services-mlkit-image-labeling"), false) : -1;
    }

    public static long a(ArrayList arrayList, double d) {
        return ((Long) arrayList.get(Math.max(((int) Math.ceil((d / 100.0d) * arrayList.size())) - 1, 0))).longValue();
    }

    public final String b() {
        Task task = this.e;
        return task.isSuccessful() ? (String) task.getResult() : du2.c.a(this.g);
    }

    public final boolean c(x29 x29Var, long j) {
        HashMap hashMap = this.i;
        return hashMap.get(x29Var) == null || j - ((Long) hashMap.get(x29Var)).longValue() > 30000;
    }
}
