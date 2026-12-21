package org.telegram.ui.Opexgram;
import android.content.Context;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.HashMap;

public final class so9 {
    public static gn7 k;
    public static final yn7 l;
    public final String a;
    public final String b;
    public final no9 c;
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
        l = new yn7(objArr);
    }

    public so9(Context context, du5 du5Var, no9 no9Var) {
        this.a = context.getPackageName();
        this.b = kw0.a(context);
        this.d = du5Var;
        this.c = no9Var;
        cp9.c();
        this.g = "subject-segmentation";
        j53.m();
        this.e = j53.t(new yv3(this, (byte) 9));
        j53.m();
        du5Var.getClass();
        this.f = j53.t(new b79(du5Var, (byte) 4));
        yn7 yn7Var = l;
        this.h = yn7Var.containsKey("subject-segmentation") ? mm1.d(context, (String) yn7Var.get("subject-segmentation"), false) : -1;
    }

    public static long a(ArrayList arrayList, double d) {
        return ((Long) arrayList.get(Math.max(((int) Math.ceil((d / 100.0d) * arrayList.size())) - 1, 0))).longValue();
    }

    public final void b(qo9 qo9Var, lf9 lf9Var) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (d(lf9Var, elapsedRealtime)) {
            this.i.put(lf9Var, Long.valueOf(elapsedRealtime));
            s47.a(1, new ka0(this, qo9Var.zza(), lf9Var, c(), (byte) 5));
        }
    }

    public final String c() {
        Task task = this.e;
        if (task.isSuccessful()) {
            return (String) task.getResult();
        }
        return du2.c.a(this.g);
    }

    public final boolean d(lf9 lf9Var, long j) {
        HashMap hashMap = this.i;
        return hashMap.get(lf9Var) == null || j - ((Long) hashMap.get(lf9Var)).longValue() > 30000;
    }
}
