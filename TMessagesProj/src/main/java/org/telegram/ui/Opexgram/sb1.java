package org.telegram.ui.Opexgram;
import android.media.DeniedByServerException;
import android.media.MediaDrm;
import android.media.MediaDrmResetException;
import android.media.NotProvisionedException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Pair;
import java.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

public final class sb1 implements dl1 {
    public final List a;
    public final fr1 b;
    public final ni3 c;
    public final zd7 d;
    public final boolean e;
    public final boolean f;
    public final HashMap g;
    public final o21 h;
    public final kf9 i;
    public final ey4 j;
    public final ax1 k;
    public final UUID l;
    public final Looper m;
    public final bl n;
    public final Object o;
    public byte p;
    public int q;
    public HandlerThread r;
    public qb1 s;
    public p32 t;
    public cl1 u;
    public byte[] v;
    public byte[] w;
    public dr1 x;
    public j53 y;
    public er1 z;

    public sb1(UUID uuid, fr1 fr1Var, ni3 ni3Var, zd7 zd7Var, List list, boolean z, boolean z2, byte[] bArr, HashMap hashMap, ax1 ax1Var, Looper looper, kf9 kf9Var, ey4 ey4Var) {
        this.l = uuid;
        this.c = ni3Var;
        this.d = zd7Var;
        this.b = fr1Var;
        this.e = z;
        this.f = z2;
        if (bArr != null) {
            this.w = bArr;
            this.a = null;
        } else {
            list.getClass();
            this.a = DesugarCollections.unmodifiableList(list);
        }
        this.g = hashMap;
        this.k = ax1Var;
        this.h = new o21();
        this.i = kf9Var;
        this.j = ey4Var;
        this.p = (byte) 2;
        this.m = looper;
        this.n = new bl(this, looper, (byte) 1);
        this.o = new Object();
    }

    @Override // dl1
    public final UUID a() {
        o();
        return this.l;
    }

    @Override // dl1
    public final boolean b() {
        o();
        return this.e;
    }

    @Override // dl1
    public final void c(gl1 gl1Var) {
        o();
        int i = this.q;
        if (i <= 0) {
            ak7.c("DefaultDrmSession", "release() called on a session that's already fully released.");
            return;
        }
        int i2 = i - 1;
        this.q = i2;
        if (i2 == 0) {
            this.p = (byte) 0;
            bl blVar = this.n;
            String str = et6.a;
            blVar.removeCallbacksAndMessages(null);
            this.s.b();
            this.s = null;
            this.r.quit();
            this.r = null;
            this.t = null;
            this.u = null;
            this.x = null;
            synchronized (this.o) {
                this.y = null;
            }
            this.z = null;
            byte[] bArr = this.v;
            if (bArr != null) {
                this.b.i(bArr);
                this.v = null;
            }
        }
        if (gl1Var != null) {
            this.h.i(gl1Var);
            if (this.h.g(gl1Var) == 0) {
                gl1Var.e();
            }
        }
        zd7 zd7Var = this.d;
        int i3 = this.q;
        vb1 vb1Var = (vb1) zd7Var.a;
        if (i3 == 1 && vb1Var.w > 0 && vb1Var.r != -9223372036854775807L) {
            vb1Var.v.add(this);
            Handler handler = vb1Var.F;
            handler.getClass();
            handler.postAtTime(new i31(this, (byte) 8), this, SystemClock.uptimeMillis() + vb1Var.r);
        } else if (i3 == 0) {
            vb1Var.s.remove(this);
            if (vb1Var.y == this) {
                vb1Var.y = null;
            }
            if (vb1Var.z == this) {
                vb1Var.z = null;
            }
            ni3 ni3Var = vb1Var.l;
            HashSet hashSet = (HashSet) ni3Var.b;
            hashSet.remove(this);
            if (((sb1) ni3Var.c) == this) {
                ni3Var.c = null;
                if (!hashSet.isEmpty()) {
                    sb1 sb1Var = (sb1) hashSet.iterator().next();
                    ni3Var.c = sb1Var;
                    er1 c = sb1Var.b.c();
                    sb1Var.z = c;
                    qb1 qb1Var = sb1Var.s;
                    String str2 = et6.a;
                    c.getClass();
                    qb1Var.getClass();
                    qb1Var.obtainMessage(1, new rb1(my2.h.getAndIncrement(), true, SystemClock.elapsedRealtime(), c)).sendToTarget();
                }
            }
            if (vb1Var.r != -9223372036854775807L) {
                Handler handler2 = vb1Var.F;
                handler2.getClass();
                handler2.removeCallbacksAndMessages(this);
                vb1Var.v.remove(this);
            }
        }
        vb1Var.k();
    }

    @Override // dl1
    public final void d(gl1 gl1Var) {
        o();
        if (this.q < 0) {
            ak7.c("DefaultDrmSession", "Session reference count less than zero: " + this.q);
            this.q = 0;
        }
        if (gl1Var != null) {
            o21 o21Var = this.h;
            synchronized (o21Var.a) {
                ArrayList arrayList = new ArrayList(o21Var.d);
                arrayList.add(gl1Var);
                o21Var.d = DesugarCollections.unmodifiableList(arrayList);
                Integer num = (Integer) o21Var.b.get(gl1Var);
                if (num == null) {
                    HashSet hashSet = new HashSet(o21Var.c);
                    hashSet.add(gl1Var);
                    o21Var.c = DesugarCollections.unmodifiableSet(hashSet);
                }
                o21Var.b.put(gl1Var, Integer.valueOf(num != null ? num.intValue() + 1 : 1));
            }
        }
        int i = this.q + 1;
        this.q = i;
        if (i == 1) {
            wy8.p(this.p == 2);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.r = handlerThread;
            handlerThread.start();
            this.s = new qb1(this, this.r.getLooper());
            if (m()) {
                i(true);
            }
        } else if (gl1Var != null && j() && this.h.g(gl1Var) == 1) {
            gl1Var.c(this.p);
        }
        vb1 vb1Var = (vb1) this.d.a;
        if (vb1Var.r != -9223372036854775807L) {
            vb1Var.v.remove(this);
            Handler handler = vb1Var.F;
            handler.getClass();
            handler.removeCallbacksAndMessages(this);
        }
    }

    @Override // dl1
    public final boolean e(String str) {
        o();
        byte[] bArr = this.v;
        bArr.getClass();
        return this.b.o(str, bArr);
    }

    @Override // dl1
    public final cl1 f() {
        o();
        if (this.p == 1) {
            return this.u;
        }
        return null;
    }

    @Override // dl1
    public final p32 g() {
        o();
        return this.t;
    }

    @Override // dl1
    public final int getState() {
        o();
        return this.p;
    }

    public final void h(m01 m01Var) {
        Set set;
        o21 o21Var = this.h;
        synchronized (o21Var.a) {
            set = o21Var.c;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            m01Var.accept((gl1) it.next());
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:40|41|42|(6:44|45|46|47|(1:49)|51)|54|45|46|47|(0)|51) */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0070 A[Catch: NumberFormatException -> 0x0074, TRY_LEAVE, TryCatch #2 {NumberFormatException -> 0x0074, blocks: (B:47:0x0068, B:49:0x0070), top: B:46:0x0068 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(boolean z) {
        long min;
        long j;
        String str;
        String str2;
        Set set;
        if (this.f) {
            return;
        }
        byte[] bArr = this.v;
        String str3 = et6.a;
        boolean z2 = true;
        if (this.w == null) {
            n(1, z, bArr);
            return;
        }
        if (this.p != 4) {
            try {
                this.b.h(this.v, this.w);
            } catch (Exception | NoSuchMethodError e) {
                k(1, e);
                z2 = false;
            }
            if (!z2) {
                return;
            }
        }
        if (u60.e.equals(this.l)) {
            o();
            byte[] bArr2 = this.v;
            Pair pair = null;
            Map a = bArr2 == null ? null : this.b.a(bArr2);
            if (a != null) {
                long j2 = -9223372036854775807L;
                try {
                    str2 = (String) a.get("LicenseDurationRemaining");
                } catch (NumberFormatException unused) {
                }
                if (str2 != null) {
                    j = Long.parseLong(str2);
                    Long valueOf = Long.valueOf(j);
                    str = (String) a.get("PlaybackDurationRemaining");
                    if (str != null) {
                        j2 = Long.parseLong(str);
                    }
                    pair = new Pair(valueOf, Long.valueOf(j2));
                }
                j = -9223372036854775807L;
                Long valueOf2 = Long.valueOf(j);
                str = (String) a.get("PlaybackDurationRemaining");
                if (str != null) {
                }
                pair = new Pair(valueOf2, Long.valueOf(j2));
            }
            pair.getClass();
            min = Math.min(((Long) pair.first).longValue(), ((Long) pair.second).longValue());
        } else {
            min = Long.MAX_VALUE;
        }
        if (min <= 60) {
            ak7.b("DefaultDrmSession", "Offline license has expired or will expire soon. Remaining seconds: " + min);
            n(2, z, bArr);
            return;
        }
        if (min <= 0) {
            k(2, new mq2());
            return;
        }
        this.p = (byte) 4;
        o21 o21Var = this.h;
        synchronized (o21Var.a) {
            set = o21Var.c;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((gl1) it.next()).b();
        }
    }

    public final boolean j() {
        byte b = this.p;
        return b == 3 || b == 4;
    }

    public final void k(int i, Throwable th) {
        int i2;
        Set set;
        if (th instanceof MediaDrm.MediaDrmStateException) {
            i2 = et6.A(et6.B(((MediaDrm.MediaDrmStateException) th).getDiagnosticInfo()));
        } else {
            if (!(th instanceof MediaDrmResetException)) {
                if (!(th instanceof NotProvisionedException) && !vk8.b(th)) {
                    if (th instanceof DeniedByServerException) {
                        i2 = 6007;
                    } else if (th instanceof hs6) {
                        i2 = 6001;
                    } else if (th instanceof tb1) {
                        i2 = 6003;
                    } else if (th instanceof mq2) {
                        i2 = 6008;
                    } else if (i != 1) {
                        if (i == 2) {
                            i2 = 6004;
                        } else if (i != 3) {
                            eu4.f();
                            return;
                        }
                    }
                }
                i2 = 6002;
            }
            i2 = 6006;
        }
        this.u = new cl1(i2, th);
        ak7.d("DefaultDrmSession", "DRM session error", th);
        if (th instanceof Exception) {
            o21 o21Var = this.h;
            synchronized (o21Var.a) {
                set = o21Var.c;
            }
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((gl1) it.next()).d((Exception) th);
            }
        } else if (!(th instanceof Error)) {
            cn1.g("Unexpected Throwable subclass", th);
            return;
        } else if (!vk8.c(th) && !vk8.b(th)) {
            throw ((Error) th);
        }
        if (this.p != 4) {
            this.p = (byte) 1;
        }
    }

    public final void l(Throwable th, boolean z) {
        if ((th instanceof NotProvisionedException) || vk8.b(th)) {
            this.c.C(this);
        } else {
            k(z ? 1 : 2, th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m() {
        Set set;
        if (j()) {
            return true;
        }
        try {
            byte[] f = this.b.f();
            this.v = f;
            this.b.n(f, this.j);
            this.t = this.b.e(this.v);
            this.p = (byte) 3;
            o21 o21Var = this.h;
            synchronized (o21Var.a) {
                set = o21Var.c;
            }
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((gl1) it.next()).c(3);
            }
            this.v.getClass();
            return true;
        } catch (NotProvisionedException unused) {
            this.c.C(this);
            return false;
        } catch (Exception e) {
            e = e;
            if (vk8.b(e)) {
                k(1, e);
                return false;
            }
            this.c.C(this);
            return false;
        } catch (NoSuchMethodError e2) {
            e = e2;
            if (vk8.b(e)) {
            }
        }
    }

    public final void n(int i, boolean z, byte[] bArr) {
        try {
            synchronized (this.o) {
                this.y = new j53((byte) 18);
                List list = this.a;
                if (list != null) {
                    sj2.q(list);
                }
            }
            dr1 l = this.b.l(bArr, this.a, i, this.g);
            this.x = l;
            qb1 qb1Var = this.s;
            String str = et6.a;
            l.getClass();
            qb1Var.getClass();
            qb1Var.obtainMessage(2, new rb1(my2.h.getAndIncrement(), z, SystemClock.elapsedRealtime(), l)).sendToTarget();
        } catch (Exception | NoSuchMethodError e) {
            l(e, true);
        }
    }

    public final void o() {
        Thread currentThread = Thread.currentThread();
        Looper looper = this.m;
        if (currentThread != looper.getThread()) {
            ak7.g("DefaultDrmSession", "DefaultDrmSession accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + looper.getThread().getName(), new IllegalStateException());
        }
    }
}
