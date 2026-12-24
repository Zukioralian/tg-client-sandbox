package org.telegram.ui.Opexgram;
import java.util.Iterator;
import android.media.ResourceBusyException;
import android.media.UnsupportedSchemeException;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;
import java.util.UUID;

public final class vb1 implements jl1 {
    public Looper E;
    public Handler F;
    public byte[] G;
    public ey4 H;
    public volatile bl I;
    public final UUID a;
    public final h12 b;
    public final ax1 c;
    public final HashMap d;
    public final boolean e;
    public final int[] f;
    public final boolean h;
    public final ni3 l;
    public final kf9 n;
    public final zd7 p;
    public final int r;
    public final ArrayList s;
    public final Set t;
    public final Set v;
    public int w;
    public fr1 x;
    public sb1 y;
    public sb1 z;

    public vb1(UUID uuid, ax1 ax1Var, HashMap hashMap, boolean z, int[] iArr, boolean z2, kf9 kf9Var) {
        uuid.getClass();
        wy8.f("Use C.CLEARKEY_UUID instead", !u60.c.equals(uuid));
        this.a = uuid;
        this.b = r32.d;
        this.c = ax1Var;
        this.d = hashMap;
        this.e = z;
        this.f = iArr;
        this.h = z2;
        this.n = kf9Var;
        this.l = new ni3((byte) 23);
        this.p = new zd7(this);
        this.s = new ArrayList();
        this.t = Collections.newSetFromMap(new IdentityHashMap());
        this.v = Collections.newSetFromMap(new IdentityHashMap());
        this.r = 300000;
    }

    public static boolean c(sb1 sb1Var) {
        sb1Var.o();
        if (sb1Var.p != 1) {
            return false;
        }
        cl1 f = sb1Var.f();
        f.getClass();
        Throwable cause = f.getCause();
        return (cause instanceof ResourceBusyException) || vk8.c(cause);
    }

    public static ArrayList j(bl1 bl1Var, UUID uuid, boolean z) {
        ArrayList arrayList = new ArrayList(bl1Var.d);
        for (int i = 0; i < bl1Var.d; i++) {
            al1 al1Var = bl1Var.a[i];
            if ((al1Var.a(uuid) || (u60.d.equals(uuid) && al1Var.a(u60.c))) && (al1Var.e != null || z)) {
                arrayList.add(al1Var);
            }
        }
        return arrayList;
    }

    private static <T extends Throwable> void throwUnchecked(Throwable throwable) throws T {
        throw (T) throwable;
    }

    @Override // jl1
    public final void a() {
        fr1 wf8Var;
        l(true);
        int i = this.w;
        this.w = i + 1;
        if (i != 0) {
            return;
        }
        if (this.x == null) {
            UUID uuid = this.a;
            this.b.getClass();
            try {
                try {
                    wf8Var = new r32(uuid);
                } catch (hs6 unused) {
                    ak7.c("FrameworkMediaDrm", "Failed to instantiate a FrameworkMediaDrm for uuid: " + uuid + ".");
                    wf8Var = new wf8((byte) 17);
                }
                this.x = wf8Var;
                wf8Var.d(new j53(this, (byte) 11));
                return;
            } catch (UnsupportedSchemeException e) {
                vb1.<RuntimeException>throwUnchecked(new hs6().initCause(e));
                return;
            } catch (Exception e2) {
                vb1.<RuntimeException>throwUnchecked(new hs6().initCause(e2));
                return;
            }
        }
        if (this.r == -9223372036854775807L) {
            return;
        }
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.s;
            if (i2 >= arrayList.size()) {
                return;
            }
            ((sb1) arrayList.get(i2)).d(null);
            i2++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0027, code lost:

        if (p32.c == false) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final dl1 b(Looper looper, gl1 gl1Var, t02 t02Var, boolean z) {
        ArrayList arrayList;
        if (this.I == null) {
            this.I = new bl(this, looper, (byte) 2);
        }
        bl1 bl1Var = t02Var.x;
        int i = 0;
        sb1 sb1Var = null;
        if (bl1Var == null) {
            int h = ev3.h(t02Var.t);
            fr1 fr1Var = this.x;
            fr1Var.getClass();
            if (fr1Var.m() == 2) {
                HashSet hashSet = ae3.a;
            }
            int[] iArr = this.f;
            while (true) {
                if (i >= iArr.length) {
                    i = -1;
                    break;
                }
                if (iArr[i] == h) {
                    break;
                }
                i++;
            }
            if (i != -1 && fr1Var.m() != 1) {
                sb1 sb1Var2 = this.y;
                if (sb1Var2 == null) {
                    qj2 qj2Var = sj2.b;
                    sb1 i2 = i(gb5.e, true, null, z);
                    this.s.add(i2);
                    this.y = i2;
                } else {
                    sb1Var2.d(null);
                }
                return this.y;
            }
            return null;
        }
        if (this.G == null) {
            arrayList = j(bl1Var, this.a, false);
            if (arrayList.isEmpty()) {
                tb1 tb1Var = new tb1();
                ak7.d("DefaultDrmSessionMgr", "DRM error", tb1Var);
                if (gl1Var != null) {
                    gl1Var.d(tb1Var);
                }
                return new zp1(new cl1(6003, tb1Var));
            }
        } else {
            arrayList = null;
        }
        if (this.e) {
            ArrayList arrayList2 = this.s;
            int size = arrayList2.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size) {
                    break;
                }
                Object obj = arrayList2.get(i3);
                i3++;
                sb1 sb1Var3 = (sb1) obj;
                if (Objects.equals(sb1Var3.a, arrayList)) {
                    sb1Var = sb1Var3;
                    break;
                }
            }
        } else {
            sb1Var = this.z;
        }
        if (sb1Var != null) {
            sb1Var.d(gl1Var);
            return sb1Var;
        }
        sb1 i4 = i(arrayList, false, gl1Var, z);
        if (!this.e) {
            this.z = i4;
        }
        this.s.add(i4);
        return i4;
    }

    @Override // jl1
    public final dl1 d(gl1 gl1Var, t02 t02Var) {
        l(false);
        wy8.p(this.w > 0);
        this.E.getClass();
        return b(this.E, gl1Var, t02Var, true);
    }

    @Override // jl1
    public final il1 e(gl1 gl1Var, t02 t02Var) {
        wy8.p(this.w > 0);
        this.E.getClass();
        ub1 ub1Var = new ub1(this, gl1Var);
        Handler handler = this.F;
        handler.getClass();
        handler.post(new i51(ub1Var, t02Var, (byte) 8));
        return ub1Var;
    }

    public final sb1 f(List list, boolean z, gl1 gl1Var) {
        this.x.getClass();
        boolean z2 = this.h | z;
        fr1 fr1Var = this.x;
        byte[] bArr = this.G;
        Looper looper = this.E;
        looper.getClass();
        ey4 ey4Var = this.H;
        ey4Var.getClass();
        sb1 sb1Var = new sb1(this.a, fr1Var, this.l, this.p, list, z2, z, bArr, this.d, this.c, looper, this.n, ey4Var);
        sb1Var.d(gl1Var);
        if (this.r != -9223372036854775807L) {
            sb1Var.d(null);
        }
        return sb1Var;
    }

    @Override // jl1
    public final void g(Looper looper, ey4 ey4Var) {
        synchronized (this) {
            Looper looper2 = this.E;
            if (looper2 == null) {
                this.E = looper;
                this.F = new Handler(looper);
            } else {
                wy8.p(looper2 == looper);
                this.F.getClass();
            }
        }
        this.H = ey4Var;
    }

    @Override // jl1
    public final int h(t02 t02Var) {
        l(false);
        fr1 fr1Var = this.x;
        fr1Var.getClass();
        int m = fr1Var.m();
        bl1 bl1Var = t02Var.x;
        if (bl1Var == null) {
            int h = ev3.h(t02Var.t);
            int i = 0;
            while (true) {
                int[] iArr = this.f;
                if (i >= iArr.length) {
                    i = -1;
                    break;
                }
                if (iArr[i] == h) {
                    break;
                }
                i++;
            }
            if (i == -1) {
                return 0;
            }
        } else if (this.G == null) {
            UUID uuid = this.a;
            if (j(bl1Var, uuid, true).isEmpty()) {
                if (bl1Var.d == 1 && bl1Var.a[0].a(u60.c)) {
                    ak7.f("DefaultDrmSessionMgr", "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + uuid);
                }
                return 1;
            }
            String str = bl1Var.c;
            if (str != null && !"cenc".equals(str) && (!"cbcs".equals(str) ? "cbc1".equals(str) || "cens".equals(str) : Build.VERSION.SDK_INT < 25)) {
                return 1;
            }
        }
        return m;
    }

    public final sb1 i(List list, boolean z, gl1 gl1Var, boolean z2) {
        sb1 f = f(list, z, gl1Var);
        boolean c = c(f);
        int i = this.r;
        Set set = this.v;
        if (c && !set.isEmpty()) {
            Iterator it = ek2.q(set).iterator();
            while (it.hasNext()) {
                ((dl1) it.next()).c(null);
            }
            f.c(gl1Var);
            if (i != -9223372036854775807L) {
                f.c(null);
            }
            f = f(list, z, gl1Var);
        }
        if (c(f) && z2) {
            Set set2 = this.t;
            if (!set2.isEmpty()) {
                Iterator it2 = ek2.q(set2).iterator();
                while (it2.hasNext()) {
                    ((ub1) it2.next()).release();
                }
                if (!set.isEmpty()) {
                    Iterator it3 = ek2.q(set).iterator();
                    while (it3.hasNext()) {
                        ((dl1) it3.next()).c(null);
                    }
                }
                f.c(gl1Var);
                if (i != -9223372036854775807L) {
                    f.c(null);
                }
                return f(list, z, gl1Var);
            }
        }
        return f;
    }

    public final void k() {
        if (this.x != null && this.w == 0 && this.s.isEmpty() && this.t.isEmpty()) {
            fr1 fr1Var = this.x;
            fr1Var.getClass();
            fr1Var.release();
            this.x = null;
        }
    }

    public final void l(boolean z) {
        if (z && this.E == null) {
            ak7.g("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed before setPlayer(), possibly on the wrong thread.", new IllegalStateException());
            return;
        }
        Thread currentThread = Thread.currentThread();
        Looper looper = this.E;
        looper.getClass();
        if (currentThread != looper.getThread()) {
            ak7.g("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.E.getThread().getName(), new IllegalStateException());
        }
    }

    @Override // jl1
    public final void release() {
        l(true);
        int i = this.w - 1;
        this.w = i;
        if (i != 0) {
            return;
        }
        if (this.r != -9223372036854775807L) {
            ArrayList arrayList = new ArrayList(this.s);
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((sb1) arrayList.get(i2)).c(null);
            }
        }
        Iterator it = ek2.q(this.t).iterator();
        while (it.hasNext()) {
            ((ub1) it.next()).release();
        }
        k();
    }
}
