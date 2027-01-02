package org.telegram.ui.Opexgram;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Future;
import java.util.concurrent.locks.ReentrantLock;
import org.telegram.tgnet.ConnectionsManager;

public final class va7 implements bb7 {
    public final qi E;
    public final bm2 F;
    public final db7 a;
    public final ReentrantLock b;
    public final Context c;
    public final k82 d;
    public sz0 e;
    public int f;
    public int l;
    public zu5 r;
    public boolean s;
    public boolean t;
    public boolean v;
    public gh2 w;
    public boolean x;
    public boolean y;
    public final ny0 z;
    public boolean h = false;
    public final Bundle n = new Bundle();
    public final HashSet p = new HashSet();
    public final ArrayList G = new ArrayList();

    public va7(db7 db7Var, ny0 ny0Var, qi qiVar, k82 k82Var, bm2 bm2Var, ReentrantLock reentrantLock, Context context) {
        this.a = db7Var;
        this.z = ny0Var;
        this.E = qiVar;
        this.d = k82Var;
        this.F = bm2Var;
        this.b = reentrantLock;
        this.c = context;
    }

    @Override // bb7
    public final wu b(wu wuVar) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    @Override // bb7
    public final void c() {
        db7 db7Var = this.a;
        HashMap hashMap = db7Var.i;
        qi qiVar = db7Var.f;
        hashMap.clear();
        this.t = false;
        this.e = null;
        this.h = false;
        this.s = true;
        this.v = false;
        this.x = false;
        HashMap hashMap2 = new HashMap();
        qi qiVar2 = this.E;
        Iterator it = ((oi) qiVar2.keySet()).iterator();
        while (it.hasNext()) {
            ve veVar = (ve) it.next();
            f82 f82Var = (f82) qiVar.get(veVar.b);
            vy8.h(f82Var);
            boolean booleanValue = ((Boolean) qiVar2.get(veVar)).booleanValue();
            if (f82Var.w()) {
                this.t = true;
                if (booleanValue) {
                    this.p.add(veVar.b);
                } else {
                    this.s = false;
                }
            }
            hashMap2.put(f82Var, new qa7(this, veVar, booleanValue));
        }
        if (this.t) {
            ny0 ny0Var = this.z;
            vy8.h(ny0Var);
            bm2 bm2Var = this.F;
            vy8.h(bm2Var);
            ya7 ya7Var = db7Var.o;
            ny0Var.h = Integer.valueOf(System.identityHashCode(ya7Var));
            ua7 ua7Var = new ua7(this);
            this.r = (zu5) bm2Var.a(this.c, ya7Var.h, ny0Var, (bv5) ny0Var.f, ua7Var, ua7Var);
        }
        this.l = qiVar.c;
        this.G.add(eb7.a.submit(new sa7(this, hashMap2, (byte) 0)));
    }

    public final void d() {
        if (this.l == 0) {
            if (!this.t || this.v) {
                ArrayList arrayList = new ArrayList();
                this.h = true;
                db7 db7Var = this.a;
                qi qiVar = db7Var.f;
                this.l = qiVar.c;
                Iterator it = ((oi) qiVar.keySet()).iterator();
                while (it.hasNext()) {
                    ue ueVar = (ue) it.next();
                    if (!db7Var.i.containsKey(ueVar)) {
                        arrayList.add((f82) qiVar.get(ueVar));
                    } else if (l()) {
                        e();
                    }
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                this.G.add(eb7.a.submit(new sa7(this, arrayList, (byte) 1)));
            }
        }
    }

    public final void e() {
        db7 db7Var = this.a;
        db7Var.a.lock();
        try {
            db7Var.o.f();
            db7Var.m = new pa7(db7Var);
            db7Var.m.c();
            db7Var.b.signalAll();
            db7Var.a.unlock();
            eb7.a.execute(new cn2(this, (byte) 19));
            zu5 zu5Var = this.r;
            if (zu5Var != null) {
                if (this.x) {
                    gh2 gh2Var = this.w;
                    vy8.h(gh2Var);
                    boolean z = this.y;
                    try { if (false) OpexgramThrow.declare(RemoteException.class);
                        ec7 ec7Var = (ec7) zu5Var.k();
                        Integer num = zu5Var.I;
                        vy8.h(num);
                        int intValue = num.intValue();
                        Parcel c = ec7Var.c();
                        rb7.c(c, gh2Var);
                        c.writeInt(intValue);
                        c.writeInt(z ? 1 : 0);
                        ec7Var.d(c, 9);
                    } catch (RemoteException unused) {
                        Log.w("SignInClientImpl", "Remote service probably died when saveDefaultAccount is called");
                    }
                }
                j(false);
            }
            Iterator it = db7Var.i.keySet().iterator();
            while (it.hasNext()) {
                f82 f82Var = (f82) db7Var.f.get((ue) it.next());
                vy8.h(f82Var);
                f82Var.c();
            }
            Bundle bundle = this.n;
            if (true == bundle.isEmpty()) {
                bundle = null;
            }
            db7Var.p.r(bundle);
        } catch (Throwable th) {
            db7Var.a.unlock();
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0013, code lost:

        if (r2.d.a(null, r3.b, null) != null) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(sz0 sz0Var, ve veVar, boolean z) {
        bm2 bm2Var = veVar.a;
        if (z && !sz0Var.b()) {
        }
        if (this.e == null || Integer.MAX_VALUE < this.f) {
            this.e = sz0Var;
            this.f = ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        this.a.i.put(veVar.b, sz0Var);
    }

    public final void g() {
        this.t = false;
        db7 db7Var = this.a;
        db7Var.o.x = Collections.EMPTY_SET;
        Iterator it = this.p.iterator();
        while (it.hasNext()) {
            ue ueVar = (ue) it.next();
            HashMap hashMap = db7Var.i;
            if (!hashMap.containsKey(ueVar)) {
                hashMap.put(ueVar, new sz0(17, null, null));
            }
        }
    }

    @Override // bb7
    public final void h(Bundle bundle) {
        if (k(1)) {
            if (bundle != null) {
                this.n.putAll(bundle);
            }
            if (l()) {
                e();
            }
        }
    }

    public final void i(sz0 sz0Var) {
        ArrayList arrayList = this.G;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((Future) arrayList.get(i)).cancel(true);
        }
        arrayList.clear();
        j(!sz0Var.b());
        db7 db7Var = this.a;
        db7Var.h();
        db7Var.p.d(sz0Var);
    }

    public final void j(boolean z) {
        zu5 zu5Var = this.r;
        if (zu5Var != null) {
            if (zu5Var.q() && z) {
                try { if (false) OpexgramThrow.declare(RemoteException.class);
                    ec7 ec7Var = (ec7) zu5Var.k();
                    Integer num = zu5Var.I;
                    vy8.h(num);
                    int intValue = num.intValue();
                    Parcel c = ec7Var.c();
                    c.writeInt(intValue);
                    ec7Var.d(c, 7);
                } catch (RemoteException unused) {
                    Log.w("SignInClientImpl", "Remote service probably died when clearAccountFromSessionStore is called");
                }
            }
            zu5Var.c();
            vy8.h(this.z);
            this.w = null;
        }
    }

    public final boolean k(int i) {
        if ((this.h ? 1 : 0) == i) {
            return true;
        }
        ya7 ya7Var = this.a.o;
        ya7Var.getClass();
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        printWriter.append((CharSequence) "").append((CharSequence) "mContext=").println(ya7Var.f);
        printWriter.append((CharSequence) "").append((CharSequence) "mResuming=").print(ya7Var.n);
        printWriter.append((CharSequence) " mWorkQueue.size()=").print(ya7Var.l.size());
        printWriter.append((CharSequence) " mUnconsumedApiCalls.size()=").println(((Set) ya7Var.I.b).size());
        mb7 mb7Var = ya7Var.d;
        if (mb7Var != null) {
            mb7Var.e("", null, printWriter, null);
        }
        Log.w("GACConnecting", stringWriter.toString());
        Log.w("GACConnecting", "Unexpected callback in ".concat(toString()));
        int i2 = this.l;
        StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 22);
        sb.append("mRemainingConnections=");
        sb.append(i2);
        Log.w("GACConnecting", sb.toString());
        String str = this.h ? "STEP_GETTING_REMOTE_SERVICE" : "STEP_SERVICE_BINDINGS_AND_SIGN_IN";
        String str2 = i != 0 ? "STEP_GETTING_REMOTE_SERVICE" : "STEP_SERVICE_BINDINGS_AND_SIGN_IN";
        StringBuilder sb2 = new StringBuilder(str2.length() + str.length() + 70);
        sb2.append("GoogleApiClient connecting is in step ");
        sb2.append(str);
        sb2.append(" but received callback for step ");
        sb2.append(str2);
        Log.e("GACConnecting", sb2.toString(), new Exception());
        i(new sz0(8, null, null));
        return false;
    }

    public final boolean l() {
        db7 db7Var = this.a;
        int i = this.l - 1;
        this.l = i;
        if (i > 0) {
            return false;
        }
        if (i >= 0) {
            sz0 sz0Var = this.e;
            if (sz0Var == null) {
                return true;
            }
            db7Var.n = this.f;
            i(sz0Var);
            return false;
        }
        ya7 ya7Var = db7Var.o;
        ya7Var.getClass();
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        printWriter.append((CharSequence) "").append((CharSequence) "mContext=").println(ya7Var.f);
        printWriter.append((CharSequence) "").append((CharSequence) "mResuming=").print(ya7Var.n);
        printWriter.append((CharSequence) " mWorkQueue.size()=").print(ya7Var.l.size());
        printWriter.append((CharSequence) " mUnconsumedApiCalls.size()=").println(((Set) ya7Var.I.b).size());
        mb7 mb7Var = ya7Var.d;
        if (mb7Var != null) {
            mb7Var.e("", null, printWriter, null);
        }
        Log.w("GACConnecting", stringWriter.toString());
        Log.wtf("GACConnecting", "GoogleApiClient received too many callbacks for the given step. Clients may be in an unexpected state; GoogleApiClient will now disconnect.", new Exception());
        i(new sz0(8, null, null));
        return false;
    }

    @Override // bb7
    public final void n(int i) {
        i(new sz0(8, null, null));
    }

    @Override // bb7
    public final boolean s() {
        ArrayList arrayList = this.G;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((Future) arrayList.get(i)).cancel(true);
        }
        arrayList.clear();
        j(true);
        this.a.h();
        return true;
    }

    @Override // bb7
    public final void t(sz0 sz0Var, ve veVar, boolean z) {
        if (k(1)) {
            f(sz0Var, veVar, z);
            if (l()) {
                e();
            }
        }
    }

    @Override // bb7
    public final void a() {
    }
}
