package org.telegram.ui.Opexgram;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.util.Collections;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.locks.ReentrantLock;

public final class bd7 implements mb7 {
    public final Context a;
    public final ya7 b;
    public final Looper c;
    public final db7 d;
    public final db7 e;
    public final Map f;
    public final f82 j;
    public Bundle k;
    public final ReentrantLock o;
    public final Set i = Collections.newSetFromMap(new WeakHashMap());
    public sz0 l = null;
    public sz0 m = null;
    public boolean n = false;
    public byte p = 0;

    public bd7(Context context, ya7 ya7Var, ReentrantLock reentrantLock, Looper looper, k82 k82Var, qi qiVar, qi qiVar2, ny0 ny0Var, bm2 bm2Var, f82 f82Var, ArrayList arrayList, ArrayList arrayList2, qi qiVar3, qi qiVar4) {
        this.a = context;
        this.b = ya7Var;
        this.o = reentrantLock;
        this.c = looper;
        this.j = f82Var;
        this.d = new db7(context, ya7Var, reentrantLock, looper, k82Var, qiVar2, null, qiVar4, null, arrayList2, new k95((Object) this, (byte) 11));
        this.e = new db7(context, ya7Var, reentrantLock, looper, k82Var, qiVar, ny0Var, qiVar3, bm2Var, arrayList, new a76((Object) this, (byte) 5));
        qi qiVar5 = new qi(0);
        Iterator it = ((oi) qiVar2.keySet()).iterator();
        while (it.hasNext()) {
            qiVar5.put((ue) it.next(), this.d);
        }
        Iterator it2 = ((oi) qiVar.keySet()).iterator();
        while (it2.hasNext()) {
            qiVar5.put((ue) it2.next(), this.e);
        }
        this.f = Collections.unmodifiableMap(qiVar5);
    }

    @Override // mb7
    public final void a() {
        this.p = (byte) 2;
        this.n = false;
        this.m = null;
        this.l = null;
        this.d.a();
        this.e.a();
    }

    @Override // mb7
    public final wu b(wu wuVar) {
        db7 db7Var = (db7) this.f.get(wuVar.o);
        vy8.i(db7Var, "GoogleApiClient is not configured to use the API required for this call.");
        if (db7Var != this.e) {
            db7 db7Var2 = this.d;
            db7Var2.getClass();
            wuVar.zak();
            return db7Var2.m.b(wuVar);
        }
        if (i()) {
            f82 f82Var = this.j;
            wuVar.o(new Status(4, null, f82Var == null ? null : PendingIntent.getActivity(this.a, System.identityHashCode(this.b), f82Var.m(), qc7.a | 134217728), null));
            return wuVar;
        }
        db7 db7Var3 = this.e;
        db7Var3.getClass();
        wuVar.zak();
        return db7Var3.m.b(wuVar);
    }

    @Override // mb7
    public final boolean c(md7 md7Var) {
        ReentrantLock reentrantLock;
        this.o.lock();
        try {
            reentrantLock = this.o;
            reentrantLock.lock();
            try {
                boolean z = true;
                boolean z2 = this.p == 2;
                reentrantLock.unlock();
                if (z2 || g()) {
                    db7 db7Var = this.e;
                    if (!(db7Var.m instanceof pa7)) {
                        this.i.add(md7Var);
                        if (this.p == 0) {
                            this.p = (byte) 1;
                        }
                        this.m = null;
                        db7Var.a();
                        return z;
                    }
                }
                z = false;
                return z;
            } finally {
                reentrantLock.unlock();
            }
        } finally {
            reentrantLock = this.o;
        }
    }

    @Override // mb7
    public final void d() {
        this.m = null;
        this.l = null;
        this.p = (byte) 0;
        this.d.d();
        this.e.d();
        h();
    }

    @Override // mb7
    public final void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("authClient").println(":");
        this.e.e(str.concat("  "), fileDescriptor, printWriter, strArr);
        printWriter.append((CharSequence) str).append("anonClient").println(":");
        this.d.e(str.concat("  "), fileDescriptor, printWriter, strArr);
    }

    @Override // mb7
    public final void f() {
        ReentrantLock reentrantLock = this.o;
        reentrantLock.lock();
        try {
            reentrantLock.lock();
            boolean z = this.p == 2;
            reentrantLock.unlock();
            this.e.d();
            this.m = new sz0(4, null, null);
            if (z) {
                new ya5(this.c, (byte) 1).post(new cn2(this, (byte) 24));
            } else {
                h();
            }
        } catch (Throwable th) {
            throw th;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001f, code lost:

        if (r3.p == 1) goto L11;
     */
    @Override // mb7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g() {
        this.o.lock();
        try {
            boolean z = false;
            if (this.d.m instanceof pa7) {
                if (!(this.e.m instanceof pa7) && !i()) {
                }
                z = true;
            }
            return z;
        } finally {
            this.o.unlock();
        }
    }

    public final void h() {
        Set set = this.i;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((md7) it.next()).i.release();
        }
        set.clear();
    }

    public final boolean i() {
        sz0 sz0Var = this.m;
        return sz0Var != null && sz0Var.b == 4;
    }

    public final void j() {
        sz0 sz0Var;
        sz0 sz0Var2;
        sz0 sz0Var3 = this.l;
        db7 db7Var = this.d;
        if (sz0Var3 == null || !sz0Var3.c()) {
            sz0 sz0Var4 = this.l;
            db7 db7Var2 = this.e;
            if (sz0Var4 != null && (sz0Var2 = this.m) != null && sz0Var2.c()) {
                db7Var2.d();
                sz0 sz0Var5 = this.l;
                vy8.h(sz0Var5);
                k(sz0Var5);
                return;
            }
            sz0 sz0Var6 = this.l;
            if (sz0Var6 == null || (sz0Var = this.m) == null) {
                return;
            }
            if (db7Var2.n < db7Var.n) {
                sz0Var6 = sz0Var;
            }
            k(sz0Var6);
            return;
        }
        sz0 sz0Var7 = this.m;
        if ((sz0Var7 == null || !sz0Var7.c()) && !i()) {
            sz0 sz0Var8 = this.m;
            if (sz0Var8 != null) {
                if (this.p == 1) {
                    h();
                    return;
                } else {
                    k(sz0Var8);
                    db7Var.d();
                    return;
                }
            }
            return;
        }
        byte b = this.p;
        if (b != 1) {
            if (b != 2) {
                Log.wtf("CompositeGAC", "Attempted to call success callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new AssertionError());
                this.p = (byte) 0;
            } else {
                ya7 ya7Var = this.b;
                vy8.h(ya7Var);
                ya7Var.r(this.k);
            }
        }
        h();
        this.p = (byte) 0;
    }

    public final void k(sz0 sz0Var) {
        byte b = this.p;
        if (b != 1) {
            if (b != 2) {
                Log.wtf("CompositeGAC", "Attempted to call failure callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new Exception());
                this.p = (byte) 0;
            }
            this.b.d(sz0Var);
        }
        h();
        this.p = (byte) 0;
    }
}
