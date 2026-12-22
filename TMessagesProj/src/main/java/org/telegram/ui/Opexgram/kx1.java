package org.telegram.ui.Opexgram;
import android.app.Application;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Trace;
import android.util.Log;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.components.ComponentDiscoveryService;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.provider.FirebaseInitProvider;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

public final class kx1 {
    public static final Object j = new Object();
    public static final qi k = new qi(0);
    public final Context a;
    public final String b;
    public final vx1 c;
    public final ny0 d;
    public final AtomicBoolean e;
    public final AtomicBoolean f;
    public final ut2 g;
    public final a55 h;
    public final CopyOnWriteArrayList i;

    public kx1(Context context, String str, vx1 vx1Var) {
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.e = atomicBoolean;
        this.f = new AtomicBoolean();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.i = copyOnWriteArrayList;
        this.a = context;
        vy8.f(str);
        this.b = str;
        this.c = vx1Var;
        xr xrVar = startupTime();
        Trace.beginSection("Firebase");
        Trace.beginSection("ComponentDiscovery");
        ArrayList k2 = new ni3((Object) context, (Object) new vg5((Object) ComponentDiscoveryService.class, (byte) 10), (byte) 18).k();
        Trace.endSection();
        Trace.beginSection("Runtime");
        uq6 uq6Var = uq6.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList.addAll(k2);
        arrayList.add(new iy0(new FirebaseCommonRegistrar(), (byte) 1));
        arrayList.add(new iy0(new ExecutorsRegistrar(), (byte) 1));
        arrayList2.add(zx0.c(context, Context.class, new Class[0]));
        arrayList2.add(zx0.c(this, kx1.class, new Class[0]));
        arrayList2.add(zx0.c(vx1Var, vx1.class, new Class[0]));
        b99 b99Var = new b99((byte) 14);
        if ((Build.VERSION.SDK_INT >= 24 ? sv.i(context) : true) && providerInitializationInProgress()) {
            arrayList2.add(zx0.c(xrVar, xr.class, new Class[0]));
        }
        ny0 ny0Var = new ny0(uq6Var, arrayList, arrayList2, b99Var);
        this.d = ny0Var;
        Trace.endSection();
        this.g = new ut2(new my0(this, context, (byte) 2));
        this.h = ny0Var.c(gc1.class);
        hx1 hx1Var = new hx1(this);
        a();
        if (atomicBoolean.get()) {
            ct.e.a.get();
        }
        copyOnWriteArrayList.add(hx1Var);
        Trace.endSection();
    }

    private static xr startupTime() {
        try {
            return (xr) FirebaseInitProvider.class.getField("a").get(null);
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException(e);
        }
    }

    private static boolean providerInitializationInProgress() {
        try {
            return ((AtomicBoolean) FirebaseInitProvider.class.getField("b").get(null)).get();
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException(e);
        }
    }

    public static kx1 c() {
        kx1 kx1Var;
        synchronized (j) {
            kx1Var = (kx1) k.get("[DEFAULT]");
            if (kx1Var == null) {
                throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + bf.e() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
            }
            ((gc1) kx1Var.h.get()).c();
        }
        return kx1Var;
    }

    public static kx1 f(Context context) {
        synchronized (j) {
            if (k.containsKey("[DEFAULT]")) {
                return c();
            }
            vx1 a = vx1.a(context);
            if (a == null) {
                Log.w("FirebaseApp", "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                return null;
            }
            return g(context, a);
        }
    }

    public static kx1 g(Context context, vx1 vx1Var) {
        kx1 kx1Var;
        AtomicReference atomicReference = ix1.a;
        if (context.getApplicationContext() instanceof Application) {
            Application application = (Application) context.getApplicationContext();
            AtomicReference atomicReference2 = ix1.a;
            if (atomicReference2.get() == null) {
                ix1 ix1Var = new ix1();
                while (true) {
                    if (atomicReference2.compareAndSet(null, ix1Var)) {
                        ct.b(application);
                        ct.e.a(ix1Var);
                        break;
                    }
                    if (atomicReference2.get() != null) {
                        break;
                    }
                }
            }
        }
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        synchronized (j) {
            qi qiVar = k;
            vy8.j("FirebaseApp name [DEFAULT] already exists!", !qiVar.containsKey("[DEFAULT]"));
            vy8.i(context, "Application context cannot be null.");
            kx1Var = new kx1(context, "[DEFAULT]", vx1Var);
            qiVar.put("[DEFAULT]", kx1Var);
        }
        kx1Var.e();
        return kx1Var;
    }

    public final void a() {
        vy8.j("FirebaseApp was deleted", !this.f.get());
    }

    public final Object b(Class cls) {
        a();
        return this.d.a(cls);
    }

    public final String d() {
        StringBuilder sb = new StringBuilder();
        a();
        sb.append(xv7.b(this.b.getBytes(Charset.defaultCharset())));
        sb.append("+");
        a();
        sb.append(xv7.b(this.c.b.getBytes(Charset.defaultCharset())));
        return sb.toString();
    }

    public final void e() {
        int i = Build.VERSION.SDK_INT;
        Context context = this.a;
        boolean i2 = i >= 24 ? sv.i(context) : true;
        String str = this.b;
        if (i2) {
            StringBuilder sb = new StringBuilder("Device unlocked: initializing all Firebase APIs for app ");
            a();
            sb.append(str);
            Log.i("FirebaseApp", sb.toString());
            a();
            this.d.k("[DEFAULT]".equals(str));
            ((gc1) this.h.get()).c();
            return;
        }
        StringBuilder sb2 = new StringBuilder("Device in Direct Boot Mode: postponing initialization of Firebase APIs for app ");
        a();
        sb2.append(str);
        Log.i("FirebaseApp", sb2.toString());
        AtomicReference atomicReference = jx1.b;
        if (atomicReference.get() == null) {
            jx1 jx1Var = new jx1(context);
            while (!atomicReference.compareAndSet(null, jx1Var)) {
                if (atomicReference.get() != null) {
                    return;
                }
            }
            context.registerReceiver(jx1Var, new IntentFilter("android.intent.action.USER_UNLOCKED"));
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof kx1)) {
            return false;
        }
        kx1 kx1Var = (kx1) obj;
        kx1Var.a();
        return this.b.equals(kx1Var.b);
    }

    public final boolean h() {
        boolean z;
        a();
        z71 z71Var = (z71) this.g.get();
        synchronized (z71Var) {
            z = z71Var.a;
        }
        return z;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        pr1 pr1Var = new pr1((Object) this);
        pr1Var.o(this.b, "name");
        pr1Var.o(this.c, "options");
        return pr1Var.toString();
    }
}
