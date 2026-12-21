package org.telegram.ui.Opexgram;
import android.content.Context;
import com.google.mlkit.common.internal.MlKitComponentDiscoveryService;
import java.util.ArrayList;
import java.util.concurrent.Executor;

public final class ov3 {
    public static final Object b = new Object();
    public static ov3 c;
    public ny0 a;

    public static ov3 c() {
        ov3 ov3Var;
        synchronized (b) {
            vy8.j("MlKitContext has not been initialized", c != null);
            ov3Var = c;
            vy8.h(ov3Var);
        }
        return ov3Var;
    }

    public static ov3 d(Context context, Executor executor) {
        ov3 ov3Var;
        synchronized (b) {
            vy8.j("MlKitContext is already initialized", c == null);
            ov3 ov3Var2 = new ov3();
            c = ov3Var2;
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            ArrayList k = new ni3((Object) context, (Object) new vg5((Object) MlKitComponentDiscoveryService.class, (byte) 10), (byte) 18).k();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            bw0 bw0Var = ky0.j;
            arrayList.addAll(k);
            arrayList2.add(zx0.c(context, Context.class, new Class[0]));
            arrayList2.add(zx0.c(ov3Var2, ov3.class, new Class[0]));
            ny0 ny0Var = new ny0(executor, arrayList, arrayList2, bw0Var);
            ov3Var2.a = ny0Var;
            ny0Var.k(true);
            ov3Var = c;
        }
        return ov3Var;
    }

    public final Object a(Class cls) {
        vy8.j("MlKitContext has been deleted", c == this);
        vy8.h(this.a);
        return this.a.a(cls);
    }

    public final Context b() {
        return (Context) a(Context.class);
    }
}
