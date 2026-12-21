package org.telegram.ui.Opexgram;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;

public final class ya7 extends n82 implements lb7 {
    public final bm2 E;
    public final vg5 F;
    public final ArrayList G;
    public Integer H;
    public final ni3 I;
    public final ReentrantLock b;
    public final sc7 c;
    public mb7 d;
    public final int e;
    public final Context f;
    public final Looper h;
    public final LinkedList l;
    public volatile boolean n;
    public final int p;
    public final short r;
    public final wa7 s;
    public final j82 t;
    public ub6 v;
    public final qi w;
    public Set x;
    public final ny0 y;
    public final qi z;

    public ya7(Context context, ReentrantLock reentrantLock, Looper looper, ny0 ny0Var, qi qiVar, ArrayList arrayList, ArrayList arrayList2, qi qiVar2, int i, ArrayList arrayList3) {
        j82 j82Var = j82.e;
        bm2 bm2Var = ac7.a;
        this.d = null;
        this.l = new LinkedList();
        this.p = 120000;
        this.r = (short) 5000;
        this.x = new HashSet();
        this.F = new vg5((byte) 24);
        this.H = null;
        a76 a76Var = new a76((Object) this, (byte) 3);
        this.f = context;
        this.b = reentrantLock;
        this.c = new sc7(looper, a76Var);
        this.h = looper;
        int i2 = 0;
        this.s = new wa7(this, looper, (byte) 0);
        this.t = j82Var;
        this.e = -1;
        this.z = qiVar;
        this.w = qiVar2;
        this.G = arrayList3;
        this.I = new ni3((byte) 3);
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            l82 l82Var = (l82) obj;
            sc7 sc7Var = this.c;
            sc7Var.getClass();
            vy8.h(l82Var);
            synchronized (sc7Var.n) {
                ArrayList arrayList4 = sc7Var.b;
                if (arrayList4.contains(l82Var)) {
                    String valueOf = String.valueOf(l82Var);
                    StringBuilder sb = new StringBuilder(valueOf.length() + 62);
                    sb.append("registerConnectionCallbacks(): listener ");
                    sb.append(valueOf);
                    sb.append(" is already registered");
                    Log.w("GmsClientEvents", sb.toString());
                } else {
                    arrayList4.add(l82Var);
                }
            }
            if (sc7Var.a.f()) {
                ya5 ya5Var = sc7Var.l;
                ya5Var.sendMessage(ya5Var.obtainMessage(1, l82Var));
            }
        }
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            this.c.a((m82) obj2);
        }
        this.y = ny0Var;
        this.E = bm2Var;
    }

    public static int g(Collection collection, boolean z) {
        Iterator it = collection.iterator();
        boolean z2 = false;
        boolean z3 = false;
        while (it.hasNext()) {
            f82 f82Var = (f82) it.next();
            z2 |= f82Var.w();
            z3 |= f82Var instanceof qd7;
        }
        if (z2) {
            return (z3 && z) ? 2 : 1;
        }
        return 3;
    }

    @Override // n82
    public final void a() {
        ReentrantLock reentrantLock = this.b;
        reentrantLock.lock();
        try {
            int i = this.e;
            Integer num = this.H;
            int i2 = 2;
            boolean z = false;
            if (i >= 0) {
                vy8.j("Sign-in mode should have been set explicitly by auto-manage.", num != null);
            } else if (num == null) {
                this.H = Integer.valueOf(g(this.w.values(), false));
            } else if (num.intValue() == 2) {
                throw new IllegalStateException("Cannot call connect() when SignInMode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
            }
            Integer num2 = this.H;
            vy8.h(num2);
            int intValue = num2.intValue();
            reentrantLock.lock();
            if (intValue == 3 || intValue == 1) {
                i2 = intValue;
            } else if (intValue != 2) {
                i2 = intValue;
                StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 22);
                sb.append("Illegal sign-in mode: ");
                sb.append(i2);
                vy8.a(sb.toString(), z);
                i(i2);
                j();
                reentrantLock.unlock();
            }
            z = true;
            StringBuilder sb2 = new StringBuilder(String.valueOf(i2).length() + 22);
            sb2.append("Illegal sign-in mode: ");
            sb2.append(i2);
            vy8.a(sb2.toString(), z);
            i(i2);
            j();
            reentrantLock.unlock();
        } catch (Throwable th) {
            throw th;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // n82
    public final void b() {
        ReentrantLock reentrantLock = this.b;
        reentrantLock.lock();
        try {
            this.I.M();
            mb7 mb7Var = this.d;
            if (mb7Var != null) {
                mb7Var.d();
            }
            Set set = (Set) this.F.b;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((kx2) it.next()).b = null;
            }
            set.clear();
            LinkedList<wu> linkedList = this.l;
            for (wu wuVar : linkedList) {
                wuVar.g.set(null);
                wuVar.c();
            }
            linkedList.clear();
            if (this.d != null) {
                f();
                sc7 sc7Var = this.c;
                sc7Var.e = false;
                sc7Var.f.incrementAndGet();
            }
            reentrantLock.unlock();
        } catch (Throwable th) {
            this.b.unlock();
            throw th;
        }
    }

    @Override // n82
    public final boolean c(md7 md7Var) {
        mb7 mb7Var = this.d;
        return mb7Var != null && mb7Var.c(md7Var);
    }

    @Override // lb7
    public final void d(sz0 sz0Var) {
        j82 j82Var = this.t;
        Context context = this.f;
        int i = sz0Var.b;
        j82Var.getClass();
        int i2 = w82.e;
        if (!(i == 18 ? true : i == 1 ? w82.d(context) : false)) {
            f();
        }
        if (this.n) {
            return;
        }
        sc7 sc7Var = this.c;
        ya5 ya5Var = sc7Var.l;
        if (Looper.myLooper() != ya5Var.getLooper()) {
            le6.f("onConnectionFailure must only be called on the Handler thread");
            return;
        }
        ya5Var.removeMessages(1);
        synchronized (sc7Var.n) {
            ArrayList arrayList = sc7Var.d;
            ArrayList arrayList2 = new ArrayList(arrayList);
            AtomicInteger atomicInteger = sc7Var.f;
            int i3 = atomicInteger.get();
            int size = arrayList2.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList2.get(i4);
                i4++;
                m82 m82Var = (m82) obj;
                if (!sc7Var.e || atomicInteger.get() != i3) {
                    break;
                } else if (arrayList.contains(m82Var)) {
                    m82Var.onConnectionFailed(sz0Var);
                }
            }
        }
        sc7Var.e = false;
        sc7Var.f.incrementAndGet();
    }

    @Override // n82
    public final void e() {
        mb7 mb7Var = this.d;
        if (mb7Var != null) {
            mb7Var.f();
        }
    }

    public final boolean f() {
        if (!this.n) {
            return false;
        }
        this.n = false;
        wa7 wa7Var = this.s;
        wa7Var.removeMessages(2);
        wa7Var.removeMessages(1);
        ub6 ub6Var = this.v;
        if (ub6Var != null) {
            ub6Var.b();
            this.v = null;
        }
        return true;
    }

    public final /* synthetic */ void h() {
        this.b.lock();
        try {
            if (this.n) {
                j();
            }
        } finally {
            this.b.unlock();
        }
    }

    public final void i(int i) {
        ReentrantLock reentrantLock;
        Integer num = this.H;
        if (num == null) {
            this.H = Integer.valueOf(i);
        } else if (num.intValue() != i) {
            int intValue = this.H.intValue();
            String str = intValue != 1 ? intValue != 2 ? intValue != 3 ? "UNKNOWN" : "SIGN_IN_MODE_NONE" : "SIGN_IN_MODE_OPTIONAL" : "SIGN_IN_MODE_REQUIRED";
            String str2 = i != 1 ? i != 2 ? i != 3 ? "UNKNOWN" : "SIGN_IN_MODE_NONE" : "SIGN_IN_MODE_OPTIONAL" : "SIGN_IN_MODE_REQUIRED";
            StringBuilder sb = new StringBuilder(str.length() + str2.length() + 51);
            sb.append("Cannot use sign-in mode: ");
            sb.append(str2);
            sb.append(". Mode was already set to ");
            sb.append(str);
            throw new IllegalStateException(sb.toString());
        }
        if (this.d != null) {
            return;
        }
        qi qiVar = this.w;
        Iterator it = ((ki) qiVar.values()).iterator();
        boolean z = false;
        boolean z2 = false;
        while (it.hasNext()) {
            f82 f82Var = (f82) it.next();
            z |= f82Var.w();
            z2 |= f82Var instanceof qd7;
        }
        int intValue2 = this.H.intValue();
        ArrayList arrayList = this.G;
        ReentrantLock reentrantLock2 = this.b;
        if (intValue2 == 1) {
            reentrantLock = reentrantLock2;
            if (!z) {
                le6.f("SIGN_IN_MODE_REQUIRED cannot be used on a GoogleApiClient that does not contain any authenticated APIs. Use connect() instead.");
                return;
            } else {
                if (z2) {
                    le6.f("Cannot use SIGN_IN_MODE_REQUIRED with GOOGLE_SIGN_IN_API. Use connect(SIGN_IN_MODE_OPTIONAL) instead.");
                    return;
                }
                qiVar = qiVar;
            }
        } else {
            if (intValue2 == 2 && z) {
                qi qiVar2 = new qi(0);
                qi qiVar3 = new qi(0);
                Iterator it2 = ((mi) qiVar.entrySet()).iterator();
                f82 f82Var2 = null;
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    f82 f82Var3 = (f82) entry.getValue();
                    f82 f82Var4 = f82Var3;
                    f82Var4.getClass();
                    if (true == (f82Var4 instanceof qd7)) {
                        f82Var2 = f82Var3;
                    }
                    if (f82Var3.w()) {
                        qiVar2.put((ue) entry.getKey(), f82Var3);
                    } else {
                        qiVar3.put((ue) entry.getKey(), f82Var3);
                    }
                }
                vy8.j("CompositeGoogleApiClient should not be used without any APIs that require sign-in.", !qiVar2.isEmpty());
                qi qiVar4 = new qi(0);
                qi qiVar5 = new qi(0);
                qi qiVar6 = this.z;
                Iterator it3 = ((oi) qiVar6.keySet()).iterator();
                while (it3.hasNext()) {
                    ve veVar = (ve) it3.next();
                    ue ueVar = veVar.b;
                    if (qiVar2.containsKey(ueVar)) {
                        qiVar4.put(veVar, (Boolean) qiVar6.get(veVar));
                    } else {
                        if (!qiVar3.containsKey(ueVar)) {
                            le6.f("Each API in the isOptionalMap must have a corresponding client in the clients map.");
                            return;
                        }
                        qiVar5.put(veVar, (Boolean) qiVar6.get(veVar));
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    yc7 yc7Var = (yc7) arrayList.get(i2);
                    ve veVar2 = yc7Var.a;
                    if (qiVar4.containsKey(veVar2)) {
                        arrayList2.add(yc7Var);
                    } else {
                        if (!qiVar5.containsKey(veVar2)) {
                            le6.f("Each ClientCallbacks must have a corresponding API in the isOptionalMap");
                            return;
                        }
                        arrayList3.add(yc7Var);
                    }
                }
                this.d = new bd7(this.f, this, reentrantLock2, this.h, this.t, qiVar2, qiVar3, this.y, this.E, f82Var2, arrayList2, arrayList3, qiVar4, qiVar5);
                return;
            }
            reentrantLock = reentrantLock2;
        }
        this.d = new db7(this.f, this, reentrantLock, this.h, this.t, qiVar, this.y, this.z, this.E, arrayList, this);
    }

    public final void j() {
        this.c.e = true;
        mb7 mb7Var = this.d;
        vy8.h(mb7Var);
        mb7Var.a();
    }

    @Override // lb7
    public final void m(int i) {
        if (i == 1) {
            if (!this.n) {
                this.n = true;
                if (this.v == null) {
                    try {
                        j82 j82Var = this.t;
                        Context applicationContext = this.f.getApplicationContext();
                        xa7 xa7Var = new xa7(this);
                        j82Var.getClass();
                        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
                        intentFilter.addDataScheme("package");
                        ub6 ub6Var = new ub6(xa7Var);
                        fi.n(applicationContext, ub6Var, intentFilter, 2);
                        ub6Var.b = applicationContext;
                        if (!w82.d(applicationContext)) {
                            xa7Var.a();
                            ub6Var.b();
                            ub6Var = null;
                        }
                        this.v = ub6Var;
                    } catch (SecurityException unused) {
                    }
                }
                wa7 wa7Var = this.s;
                wa7Var.sendMessageDelayed(wa7Var.obtainMessage(1), this.p);
                wa7Var.sendMessageDelayed(wa7Var.obtainMessage(2), this.r);
            }
            i = 1;
        }
        for (BasePendingResult basePendingResult : (BasePendingResult[]) ((Set) this.I.b).toArray(new BasePendingResult[0])) {
            basePendingResult.e(ni3.h);
        }
        sc7 sc7Var = this.c;
        ya5 ya5Var = sc7Var.l;
        if (Looper.myLooper() != ya5Var.getLooper()) {
            le6.f("onUnintentionalDisconnection must only be called on the Handler thread");
            return;
        }
        ya5Var.removeMessages(1);
        synchronized (sc7Var.n) {
            sc7Var.h = true;
            ArrayList arrayList = sc7Var.b;
            ArrayList arrayList2 = new ArrayList(arrayList);
            AtomicInteger atomicInteger = sc7Var.f;
            int i2 = atomicInteger.get();
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                l82 l82Var = (l82) obj;
                if (!sc7Var.e || atomicInteger.get() != i2) {
                    break;
                } else if (arrayList.contains(l82Var)) {
                    l82Var.onConnectionSuspended(i);
                }
            }
            sc7Var.c.clear();
            sc7Var.h = false;
        }
        sc7Var.e = false;
        sc7Var.f.incrementAndGet();
        if (i == 2) {
            j();
        }
    }

    @Override // lb7
    public final void r(Bundle bundle) {
        while (true) {
            LinkedList linkedList = this.l;
            if (linkedList.isEmpty()) {
                sc7 sc7Var = this.c;
                ya5 ya5Var = sc7Var.l;
                if (Looper.myLooper() != ya5Var.getLooper()) {
                    le6.f("onConnectionSuccess must only be called on the Handler thread");
                    return;
                }
                synchronized (sc7Var.n) {
                    vy8.k(!sc7Var.h);
                    ya5Var.removeMessages(1);
                    sc7Var.h = true;
                    ArrayList arrayList = sc7Var.c;
                    vy8.k(arrayList.isEmpty());
                    ArrayList arrayList2 = new ArrayList(sc7Var.b);
                    AtomicInteger atomicInteger = sc7Var.f;
                    int i = atomicInteger.get();
                    int size = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList2.get(i2);
                        i2++;
                        l82 l82Var = (l82) obj;
                        if (!sc7Var.e || !sc7Var.a.f() || atomicInteger.get() != i) {
                            break;
                        } else if (!arrayList.contains(l82Var)) {
                            l82Var.onConnected(bundle);
                        }
                    }
                    arrayList.clear();
                    sc7Var.h = false;
                }
                return;
            }
            wu wuVar = (wu) linkedList.remove();
            qi qiVar = this.w;
            ve veVar = wuVar.p;
            boolean containsKey = qiVar.containsKey(wuVar.o);
            String str = veVar != null ? veVar.c : "the API";
            StringBuilder sb = new StringBuilder(str.length() + 65);
            sb.append("GoogleApiClient is not configured to use ");
            sb.append(str);
            sb.append(" required for this call.");
            vy8.a(sb.toString(), containsKey);
            ReentrantLock reentrantLock = this.b;
            reentrantLock.lock();
            try {
                mb7 mb7Var = this.d;
                if (mb7Var == null) {
                    throw new IllegalStateException("GoogleApiClient is not connected yet.");
                }
                if (this.n) {
                    LinkedList linkedList2 = this.l;
                    linkedList2.add(wuVar);
                    while (!linkedList2.isEmpty()) {
                        wu wuVar2 = (wu) linkedList2.remove();
                        ni3 ni3Var = this.I;
                        ((Set) ni3Var.b).add(wuVar2);
                        wuVar2.g.set((xb7) ni3Var.c);
                        wuVar2.o(Status.h);
                    }
                    reentrantLock.unlock();
                } else {
                    mb7Var.b(wuVar);
                }
            } finally {
                this.b.unlock();
            }
        }
    }
}
