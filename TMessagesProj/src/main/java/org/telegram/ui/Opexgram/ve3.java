package org.telegram.ui.Opexgram;
import android.os.Looper;
import android.util.SparseIntArray;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Collections;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

public final class ve3 {
    public long b;
    public final sb5 c;
    public final zk9 f;
    public final t85 j;
    public BasePendingResult k;
    public BasePendingResult l;
    public final Set m = Collections.synchronizedSet(new HashSet());
    public final y03 a = new y03("MediaQueue", null);
    public List d = new ArrayList();
    public final SparseIntArray e = new SparseIntArray();
    public final ArrayList g = new ArrayList();
    public final ArrayDeque h = new ArrayDeque(20);
    public final ya5 i = new ya5(Looper.getMainLooper(), (byte) 3);

    public ve3(sb5 sb5Var) {
        this.c = sb5Var;
        byte b = 1;
        this.j = new t85(this, b);
        sb5Var.p(new yk9(this, b));
        this.f = new zk9(this);
        this.b = d();
        c();
    }

    public static /* bridge */ /* synthetic */ void a(ve3 ve3Var) {
        SparseIntArray sparseIntArray = ve3Var.e;
        sparseIntArray.clear();
        for (int i = 0; i < ve3Var.d.size(); i++) {
            sparseIntArray.put(((Integer) ve3Var.d.get(i)).intValue(), i);
        }
    }

    public final void b() {
        h();
        this.d.clear();
        this.e.clear();
        this.f.evictAll();
        this.g.clear();
        this.i.removeCallbacks(this.j);
        this.h.clear();
        BasePendingResult basePendingResult = this.l;
        if (basePendingResult != null) {
            basePendingResult.cancel();
            this.l = null;
        }
        BasePendingResult basePendingResult2 = this.k;
        if (basePendingResult2 != null) {
            basePendingResult2.cancel();
            this.k = null;
        }
        f();
        e();
    }

    public final void c() {
        BasePendingResult basePendingResult;
        BasePendingResult basePendingResult2;
        vy8.e("Must be called from the main thread.");
        if (this.b == 0 || (basePendingResult = this.l) != null) {
            return;
        }
        if (basePendingResult != null) {
            basePendingResult.cancel();
            this.l = null;
        }
        BasePendingResult basePendingResult3 = this.k;
        if (basePendingResult3 != null) {
            basePendingResult3.cancel();
            this.k = null;
        }
        sb5 sb5Var = this.c;
        sb5Var.getClass();
        vy8.e("Must be called from the main thread.");
        if (sb5Var.w()) {
            of7 of7Var = new of7(sb5Var);
            sb5.x(of7Var);
            basePendingResult2 = of7Var;
        } else {
            basePendingResult2 = sb5.t();
        }
        this.l = basePendingResult2;
        basePendingResult2.setResultCallback(new gf9(this, (byte) 0));
    }

    public final long d() {
        jl3 e = this.c.e();
        if (e == null) {
            return 0L;
        }
        MediaInfo mediaInfo = e.a;
        int i = mediaInfo == null ? -1 : mediaInfo.getStreamType();
        int i2 = e.e;
        int i3 = e.f;
        int i4 = e.s;
        if (i2 == 1) {
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        return 0L;
                    }
                } else if (i != 2) {
                    return 0L;
                }
            }
            if (i4 == 0) {
                return 0L;
            }
        }
        return e.b;
    }

    public final void e() {
        synchronized (this.m) {
            Iterator it = this.m.iterator();
            if (it.hasNext()) {
                if (it.next() != null) {
                    throw new ClassCastException();
                }
                throw null;
            }
        }
    }

    public final void f() {
        synchronized (this.m) {
            Iterator it = this.m.iterator();
            if (it.hasNext()) {
                if (it.next() != null) {
                    throw new ClassCastException();
                }
                throw null;
            }
        }
    }

    public final void g() {
        synchronized (this.m) {
            Iterator it = this.m.iterator();
            if (it.hasNext()) {
                if (it.next() != null) {
                    throw new ClassCastException();
                }
                throw null;
            }
        }
    }

    public final void h() {
        synchronized (this.m) {
            Iterator it = this.m.iterator();
            if (it.hasNext()) {
                if (it.next() != null) {
                    throw new ClassCastException();
                }
                throw null;
            }
        }
    }
}
