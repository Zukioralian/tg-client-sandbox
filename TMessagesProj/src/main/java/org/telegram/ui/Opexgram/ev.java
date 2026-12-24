package org.telegram.ui.Opexgram;
import android.os.SystemClock;
import java.util.Arrays;
import java.util.List;

public abstract class ev implements is1 {
    public static final mm g = new mm((byte) (3));
    public final bm6 a;
    public final int b;
    public final int[] c;
    public final t02[] d;
    public final long[] e;
    public int f;

    public ev(int i, bm6 bm6Var, int[] iArr) {
        t02[] t02VarArr;
        int i2 = 0;
        wy8.p(iArr.length > 0);
        bm6Var.getClass();
        this.a = bm6Var;
        int length = iArr.length;
        this.b = length;
        this.d = new t02[length];
        int i3 = 0;
        while (true) {
            int length2 = iArr.length;
            t02VarArr = this.d;
            if (i3 >= length2) {
                break;
            }
            t02VarArr[i3] = bm6Var.d[iArr[i3]];
            i3++;
        }
        Arrays.sort(t02VarArr, g);
        this.c = new int[this.b];
        while (true) {
            int i4 = this.b;
            if (i2 >= i4) {
                this.e = new long[i4];
                return;
            } else {
                this.c[i2] = bm6Var.a(this.d[i2]);
                i2++;
            }
        }
    }

    @Override // is1
    public final boolean a(int i, long j) {
        return this.e[i] > j;
    }

    @Override // is1
    public final bm6 c() {
        return this.a;
    }

    @Override // is1
    public final int e(t02 t02Var) {
        for (int i = 0; i < this.b; i++) {
            if (this.d[i] == t02Var) {
                return i;
            }
        }
        return -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            ev evVar = (ev) obj;
            if (this.a.equals(evVar.a) && Arrays.equals(this.c, evVar.c)) {
                return true;
            }
        }
        return false;
    }

    @Override // is1
    public final void f() {
        Arrays.fill(this.e, 0L);
    }

    @Override // is1
    public final boolean g(long j, bt0 bt0Var, List list) {
        return false;
    }

    public final int hashCode() {
        int i = this.f;
        if (i != 0) {
            return i;
        }
        int hashCode = Arrays.hashCode(this.c) + (System.identityHashCode(this.a) * 31);
        this.f = hashCode;
        return hashCode;
    }

    @Override // is1
    public final t02 i(int i) {
        return this.d[i];
    }

    @Override // is1
    public final int j(int i) {
        return this.c[i];
    }

    @Override // is1
    public int k(long j, List list) {
        return list.size();
    }

    @Override // is1
    public final int l() {
        return this.c[d()];
    }

    @Override // is1
    public final int length() {
        return this.c.length;
    }

    @Override // is1
    public final t02 m() {
        return this.d[d()];
    }

    @Override // is1
    public final boolean o(int i, long j) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean a = a(i, elapsedRealtime);
        int i2 = 0;
        while (i2 < this.b && !a) {
            a = (i2 == i || a(i2, elapsedRealtime)) ? false : true;
            i2++;
        }
        if (!a) {
            return false;
        }
        long[] jArr = this.e;
        jArr[i] = Math.max(jArr[i], et6.a(elapsedRealtime, j));
        return true;
    }

    @Override // is1
    public final void r() {
    }

    @Override // is1
    public final void s() {
    }

    @Override // is1
    public final int t(int i) {
        for (int i2 = 0; i2 < this.b; i2++) {
            if (this.c[i2] == i) {
                return i2;
            }
        }
        return -1;
    }

    @Override // is1
    public void disable() {
    }

    @Override // is1
    public void enable() {
    }

    @Override // is1
    public final void h(boolean z) {
    }

    @Override // is1
    public void p(float f) {
    }
}
