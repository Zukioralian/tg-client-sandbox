package org.telegram.ui.Opexgram;
import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseIntArray;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;

public final class hb7 implements l82, m82 {
    public final f82 b;
    public final cf c;
    public final by5 d;
    public final int i;
    public final vb7 j;
    public boolean k;
    public final /* synthetic */ o82 o;
    public final LinkedList a = new LinkedList();
    public final HashSet e = new HashSet();
    public final HashMap f = new HashMap();
    public final ArrayList l = new ArrayList();
    public sz0 m = null;
    public int n = 0;

    public hb7(o82 o82Var, i82 i82Var) {
        this.o = o82Var;
        Looper looper = o82Var.t.getLooper();
        di a = i82Var.a();
        ri riVar = (ri) a.b;
        String str = (String) a.c;
        String str2 = (String) a.d;
        bv5 bv5Var = bv5.a;
        ny0 ny0Var = new ny0(riVar, null, str, str2, bv5Var);
        f82 a2 = i82Var.d.a.a(i82Var.a, looper, ny0Var, i82Var.e, this, this);
        pl plVar = i82Var.c;
        if (plVar == null || !(a2 instanceof uu)) {
            String str3 = i82Var.b;
            if (str3 != null && (a2 instanceof uu)) {
                a2.x = str3;
            }
        } else {
            a2.y = plVar;
        }
        this.b = a2;
        this.c = i82Var.f;
        this.d = new by5((byte) 8);
        this.i = i82Var.h;
        if (!a2.w()) {
            this.j = null;
            return;
        }
        Context context = o82Var.e;
        ya5 ya5Var = o82Var.t;
        di a3 = i82Var.a();
        this.j = new vb7(context, ya5Var, new ny0((ri) a3.b, null, (String) a3.c, (String) a3.d, bv5Var));
    }

    public final void a() {
        f82 f82Var = this.b;
        o82 o82Var = this.o;
        vy8.d(o82Var.t);
        this.m = null;
        i(sz0.f);
        if (this.k) {
            ya5 ya5Var = o82Var.t;
            cf cfVar = this.c;
            ya5Var.removeMessages(11, cfVar);
            o82Var.t.removeMessages(9, cfVar);
            this.k = false;
        }
        Iterator it = this.f.values().iterator();
        while (it.hasNext()) {
            ub7 ub7Var = ((tb7) it.next()).a;
            if (j(ub7Var.b) != null) {
                it.remove();
            } else {
                try { if (false) OpexgramThrow.declare(RemoteException.class); if (false) OpexgramThrow.declare(DeadObjectException.class);
                    ub7Var.e.a.accept(f82Var, new TaskCompletionSource());
                } catch (DeadObjectException unused) {
                    onConnectionSuspended(3);
                    f82Var.d("DeadObjectException thrown while calling register listener method.");
                } catch (RemoteException e) {
                    Log.e("GoogleApiManager", "Failed to register listener on re-connection.", e);
                    it.remove();
                } catch (RuntimeException e2) {
                    Log.e("GoogleApiManager", "Failed to register listener on re-connection.", e2);
                    it.remove();
                }
            }
        }
        d();
        h();
    }

    public final void b(int i) {
        vy8.d(this.o.t);
        this.m = null;
        this.k = true;
        String str = this.b.f;
        by5 by5Var = this.d;
        by5Var.getClass();
        StringBuilder sb = new StringBuilder("The connection to Google Play services was lost");
        if (i == 1) {
            sb.append(" due to service disconnection.");
        } else if (i == 3) {
            sb.append(" due to dead object exception.");
        }
        if (str != null) {
            sb.append(" Last reason for disconnect: ");
            sb.append(str);
        }
        by5Var.j(new Status(20, sb.toString()), true);
        cf cfVar = this.c;
        o82 o82Var = this.o;
        ya5 ya5Var = o82Var.t;
        ya5Var.sendMessageDelayed(Message.obtain(ya5Var, 9, cfVar), 5000L);
        ya5 ya5Var2 = o82Var.t;
        ya5Var2.sendMessageDelayed(Message.obtain(ya5Var2, 11, cfVar), 120000L);
        SparseIntArray sparseIntArray = (SparseIntArray) o82Var.h.b;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        Iterator it = this.f.values().iterator();
        while (it.hasNext()) {
            ((tb7) it.next()).getClass();
        }
    }

    public final boolean c(sz0 sz0Var) {
        synchronized (o82.y) {
            this.o.getClass();
        }
        return false;
    }

    public final void d() {
        LinkedList linkedList = this.a;
        ArrayList arrayList = new ArrayList(linkedList);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            mc7 mc7Var = (mc7) arrayList.get(i);
            if (!this.b.q()) {
                return;
            }
            if (e(mc7Var)) {
                linkedList.remove(mc7Var);
            }
        }
    }

    public final boolean e(mc7 mc7Var) {
        if (!(mc7Var instanceof pb7)) {
            by5 by5Var = this.d;
            f82 f82Var = this.b;
            mc7Var.c(by5Var, f82Var.w());
            try { if (false) OpexgramThrow.declare(DeadObjectException.class);
                mc7Var.d(this);
                return true;
            } catch (DeadObjectException unused) {
                onConnectionSuspended(1);
                f82Var.d("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        pb7 pb7Var = (pb7) mc7Var;
        nt1 j = j(pb7Var.f(this));
        if (j == null) {
            by5 by5Var2 = this.d;
            f82 f82Var2 = this.b;
            mc7Var.c(by5Var2, f82Var2.w());
            try { if (false) OpexgramThrow.declare(DeadObjectException.class);
                mc7Var.d(this);
                return true;
            } catch (DeadObjectException unused2) {
                onConnectionSuspended(1);
                f82Var2.d("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        String name = this.b.getClass().getName();
        String str = j.a;
        long b = j.b();
        int length = name.length();
        StringBuilder sb = new StringBuilder(length + 53 + String.valueOf(str).length() + 2 + String.valueOf(b).length() + 2);
        of4.v(sb, name, " could not execute call because it requires feature (", str, ", ");
        sb.append(b);
        sb.append(").");
        Log.w("GoogleApiManager", sb.toString());
        o82 o82Var = this.o;
        if (!o82Var.v || !pb7Var.g(this)) {
            pb7Var.b(new gs6(j));
            return true;
        }
        int h = pb7Var.h(this);
        ib7 ib7Var = new ib7(this.c, j);
        ArrayList arrayList = this.l;
        int indexOf = arrayList.indexOf(ib7Var);
        if (indexOf >= 0) {
            ib7 ib7Var2 = (ib7) arrayList.get(indexOf);
            o82Var.t.removeMessages(15, ib7Var2);
            o82Var.t.sendMessageDelayed(Message.obtain(o82Var.t, 15, ib7Var2), 5000L);
            return false;
        }
        arrayList.add(ib7Var);
        o82Var.t.sendMessageDelayed(Message.obtain(o82Var.t, 15, ib7Var), 5000L);
        o82Var.t.sendMessageDelayed(Message.obtain(o82Var.t, 16, ib7Var), 120000L);
        sz0 sz0Var = new sz0(1, 2, null, null, Integer.valueOf(h));
        if (c(sz0Var)) {
            String str2 = j.a;
            long b2 = j.b();
            StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 61 + String.valueOf(b2).length());
            sb2.append("A dialog should be displayed for missing feature: ");
            sb2.append(str2);
            sb2.append(", version: ");
            sb2.append(b2);
            Log.w("GoogleApiManager", sb2.toString());
            return false;
        }
        if (!o82Var.g(sz0Var, this.i)) {
            return false;
        }
        String str3 = j.a;
        long b3 = j.b();
        StringBuilder sb3 = new StringBuilder(String.valueOf(str3).length() + 55 + String.valueOf(b3).length());
        sb3.append("Notification displayed for missing feature: ");
        sb3.append(str3);
        sb3.append(", version: ");
        sb3.append(b3);
        Log.w("GoogleApiManager", sb3.toString());
        return false;
    }

    public final void f(Status status, RuntimeException runtimeException, boolean z) {
        vy8.d(this.o.t);
        if ((status == null) == (runtimeException == null)) {
            bq2.j("Status XOR exception should be null");
            return;
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            mc7 mc7Var = (mc7) it.next();
            if (!z || mc7Var.a == 2) {
                if (status != null) {
                    mc7Var.a(status);
                } else {
                    mc7Var.b(runtimeException);
                }
                it.remove();
            }
        }
    }

    public final void g(Status status) {
        vy8.d(this.o.t);
        f(status, null, false);
    }

    public final void h() {
        o82 o82Var = this.o;
        ya5 ya5Var = o82Var.t;
        cf cfVar = this.c;
        ya5Var.removeMessages(12, cfVar);
        ya5 ya5Var2 = o82Var.t;
        ya5Var2.sendMessageDelayed(ya5Var2.obtainMessage(12, cfVar), o82Var.a);
    }

    public final void i(sz0 sz0Var) {
        HashSet hashSet = this.e;
        Iterator it = hashSet.iterator();
        if (!it.hasNext()) {
            hashSet.clear();
            return;
        }
        if (it.next() != null) {
            be4.c();
            return;
        }
        if (rx8.a(sz0Var, sz0.f)) {
            f82 f82Var = this.b;
            if (!f82Var.q() || f82Var.g == null) {
                h12.h("Failed to connect when checking package");
                return;
            }
        }
        throw null;
    }

    public final nt1 j(nt1[] nt1VarArr) {
        if (nt1VarArr != null && nt1VarArr.length != 0) {
            rw8 rw8Var = this.b.B;
            nt1[] nt1VarArr2 = rw8Var == null ? null : rw8Var.b;
            if (nt1VarArr2 == null) {
                nt1VarArr2 = new nt1[0];
            }
            qi qiVar = new qi(nt1VarArr2.length);
            for (nt1 nt1Var : nt1VarArr2) {
                qiVar.put(nt1Var.a, Long.valueOf(nt1Var.b()));
            }
            for (nt1 nt1Var2 : nt1VarArr) {
                Long l = (Long) qiVar.get(nt1Var2.a);
                if (l == null || l.longValue() < nt1Var2.b()) {
                    return nt1Var2;
                }
            }
        }
        return null;
    }

    public final void k(sz0 sz0Var) {
        vy8.d(this.o.t);
        f82 f82Var = this.b;
        String name = f82Var.getClass().getName();
        String valueOf = String.valueOf(sz0Var);
        StringBuilder sb = new StringBuilder(name.length() + 25 + valueOf.length());
        sb.append("onSignInFailed for ");
        sb.append(name);
        sb.append(" with ");
        sb.append(valueOf);
        f82Var.d(sb.toString());
        l(sz0Var, null);
    }

    public final void l(sz0 sz0Var, RuntimeException runtimeException) {
        zu5 zu5Var;
        o82 o82Var = this.o;
        vy8.d(o82Var.t);
        vb7 vb7Var = this.j;
        if (vb7Var != null && (zu5Var = vb7Var.j) != null) {
            zu5Var.c();
        }
        vy8.d(this.o.t);
        this.m = null;
        SparseIntArray sparseIntArray = (SparseIntArray) o82Var.h.b;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        i(sz0Var);
        if ((this.b instanceof zc7) && sz0Var.b != 24) {
            o82Var.b = true;
            ya5 ya5Var = o82Var.t;
            ya5Var.sendMessageDelayed(ya5Var.obtainMessage(19), 300000L);
        }
        int i = sz0Var.b;
        if (i == 4) {
            g(o82.x);
            return;
        }
        if (i == 25) {
            g(o82.d(this.c, sz0Var));
            return;
        }
        LinkedList linkedList = this.a;
        if (linkedList.isEmpty()) {
            this.m = sz0Var;
            return;
        }
        if (runtimeException != null) {
            vy8.d(o82Var.t);
            f(null, runtimeException, false);
            return;
        }
        boolean z = o82Var.v;
        cf cfVar = this.c;
        if (!z) {
            g(o82.d(cfVar, sz0Var));
            return;
        }
        f(o82.d(cfVar, sz0Var), null, true);
        if (linkedList.isEmpty() || c(sz0Var) || o82Var.g(sz0Var, this.i)) {
            return;
        }
        if (sz0Var.b == 18) {
            this.k = true;
        }
        if (!this.k) {
            g(o82.d(cfVar, sz0Var));
        } else {
            ya5 ya5Var2 = o82Var.t;
            ya5Var2.sendMessageDelayed(Message.obtain(ya5Var2, 9, cfVar), 5000L);
        }
    }

    public final void m(mc7 mc7Var) {
        vy8.d(this.o.t);
        boolean q = this.b.q();
        LinkedList linkedList = this.a;
        if (q) {
            if (e(mc7Var)) {
                h();
                return;
            } else {
                linkedList.add(mc7Var);
                return;
            }
        }
        linkedList.add(mc7Var);
        sz0 sz0Var = this.m;
        if (sz0Var == null || !sz0Var.b()) {
            o();
        } else {
            l(this.m, null);
        }
    }

    public final void n() {
        o82 o82Var = this.o;
        vy8.d(o82Var.t);
        Status status = o82.w;
        g(status);
        this.d.j(status, false);
        for (ix2 ix2Var : (ix2[]) this.f.keySet().toArray(new ix2[0])) {
            m(new fc7(ix2Var, new TaskCompletionSource()));
        }
        i(new sz0(4, null, null));
        if (this.b.q()) {
            o82Var.t.post(new cn2((Object) new vn5((Object) this, (byte) 7), (byte) 21));
        }
    }

    public final void o() {
        o82 o82Var = this.o;
        vy8.d(o82Var.t);
        f82 f82Var = this.b;
        if (f82Var.q() || f82Var.r()) {
            return;
        }
        try {
            int h = o82Var.h.h(o82Var.e, f82Var);
            if (h != 0) {
                sz0 sz0Var = new sz0(h, null, null);
                String name = f82Var.getClass().getName();
                String sz0Var2 = sz0Var.toString();
                StringBuilder sb = new StringBuilder(name.length() + 35 + sz0Var2.length());
                sb.append("The service for ");
                sb.append(name);
                sb.append(" is not available: ");
                sb.append(sz0Var2);
                Log.w("GoogleApiManager", sb.toString());
                l(sz0Var, null);
                return;
            }
            jb7 jb7Var = new jb7(o82Var, f82Var, this.c);
            if (f82Var.w()) {
                vb7 vb7Var = this.j;
                vy8.h(vb7Var);
                zu5 zu5Var = vb7Var.j;
                if (zu5Var != null) {
                    zu5Var.c();
                }
                ny0 ny0Var = vb7Var.i;
                ny0Var.h = Integer.valueOf(System.identityHashCode(vb7Var));
                bm2 bm2Var = vb7Var.e;
                Context context = vb7Var.c;
                ya5 ya5Var = vb7Var.d;
                vb7Var.j = (zu5) bm2Var.a(context, ya5Var.getLooper(), ny0Var, (bv5) ny0Var.f, vb7Var, vb7Var);
                vb7Var.k = jb7Var;
                Set set = vb7Var.f;
                if (set == null || set.isEmpty()) {
                    ya5Var.post(new cn2(vb7Var));
                } else {
                    zu5 zu5Var2 = vb7Var.j;
                    zu5Var2.getClass();
                    zu5Var2.a(new tu(zu5Var2));
                }
            }
            try {
                f82Var.a(jb7Var);
            } catch (SecurityException e) {
                l(new sz0(10, null, null), e);
            }
        } catch (IllegalStateException e2) {
            l(new sz0(10, null, null), e2);
        }
    }

    @Override // l82
    public final void onConnected(Bundle bundle) {
        o82 o82Var = this.o;
        if (Looper.myLooper() == o82Var.t.getLooper()) {
            a();
        } else {
            o82Var.t.post(new cn2((Object) this, (byte) 20));
        }
    }

    @Override // m82
    public final void onConnectionFailed(sz0 sz0Var) {
        l(sz0Var, null);
    }

    @Override // l82
    public final void onConnectionSuspended(int i) {
        o82 o82Var = this.o;
        if (Looper.myLooper() == o82Var.t.getLooper()) {
            b(i);
        } else {
            o82Var.t.post(new gb7(this, i, (byte) 0));
        }
    }
}
