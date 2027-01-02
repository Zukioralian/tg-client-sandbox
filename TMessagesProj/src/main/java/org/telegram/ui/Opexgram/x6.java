package org.telegram.ui.Opexgram;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class x6 extends ev {
    public final gb1 h;
    public final long i;
    public final long j;
    public final long k;
    public final short l;
    public final short m;
    public final float n;
    public final float o;
    public final sj2 p;
    public final ac6 q;
    public float r;
    public int s;
    public int t;
    public long u;
    public j83 v;

    public x6(bm6 bm6Var, int[] iArr, gb1 gb1Var, sj2 sj2Var) {
        super(0, bm6Var, iArr);
        this.h = gb1Var;
        this.i = 10000000L;
        this.j = 25000000L;
        this.k = 25000000L;
        this.l = (short) 1279;
        this.m = (short) 719;
        this.n = 0.7f;
        this.o = 0.75f;
        this.p = sj2.q(sj2Var);
        this.q = qu0.a;
        this.r = 1.0f;
        this.t = 0;
        this.u = -9223372036854775807L;
    }

    public static void u(ArrayList arrayList, long[] jArr) {
        long j = 0;
        for (long j2 : jArr) {
            j += j2;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            pj2 pj2Var = (pj2) arrayList.get(i);
            if (pj2Var != null) {
                pj2Var.c(new w6(j, jArr[i]));
            }
        }
    }

    public static long x(List list) {
        if (!list.isEmpty()) {
            j83 j83Var = (j83) is8.b(list);
            long j = j83Var.h;
            if (j != -9223372036854775807L) {
                long j2 = j83Var.l;
                if (j2 != -9223372036854775807L) {
                    return j2 - j;
                }
            }
        }
        return -9223372036854775807L;
    }

    @Override // is1
    public final void b(long j, long j2, long j3, List list, k83[] k83VarArr) {
        long x;
        this.q.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        int i = this.s;
        if (i >= k83VarArr.length || !k83VarArr[i].next()) {
            int length = k83VarArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    x = x(list);
                    break;
                }
                k83 k83Var = k83VarArr[i2];
                if (k83Var.next()) {
                    x = k83Var.c() - k83Var.a();
                    break;
                }
                i2++;
            }
        } else {
            k83 k83Var2 = k83VarArr[this.s];
            x = k83Var2.c() - k83Var2.a();
        }
        long j4 = x;
        long w = w(j4);
        int i3 = this.t;
        if (i3 == 0) {
            this.t = 1;
            this.s = v(0, elapsedRealtime, w);
            return;
        }
        int i4 = this.s;
        int e = list.isEmpty() ? -1 : e(((j83) is8.b(list)).d);
        if (e != -1) {
            i3 = ((j83) is8.b(list)).e;
            i4 = e;
        }
        int v = v(1, elapsedRealtime, w);
        if (v != i4 && !a(i4, elapsedRealtime)) {
            long j5 = this.i;
            if (j3 != -9223372036854775807L) {
                if (j4 != -9223372036854775807L) {
                    j3 -= j4;
                }
                j5 = Math.min((long) (j3 * this.o), j5);
            }
            if ((v < i4 && j2 < j5) || (v > i4 && j2 >= this.j)) {
                v = i4;
            }
        }
        if (v != i4) {
            i3 = 3;
        }
        this.t = i3;
        this.s = v;
    }

    @Override // is1
    public final int d() {
        return this.s;
    }

    @Override // ev, is1
    public final void disable() {
        this.v = null;
    }

    @Override // ev, is1
    public final void enable() {
        this.u = -9223372036854775807L;
        this.v = null;
    }

    @Override // ev, is1
    public final int k(long j, List list) {
        int i;
        int i2;
        this.q.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j2 = this.u;
        if (j2 != -9223372036854775807L && elapsedRealtime - j2 < 1000 && (list.isEmpty() || ((j83) is8.b(list)).equals(this.v))) {
            return list.size();
        }
        this.u = elapsedRealtime;
        this.v = list.isEmpty() ? null : (j83) is8.b(list);
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        long H = et6.H(this.r, ((j83) list.get(size - 1)).h - j);
        long j3 = this.k;
        if (H >= j3) {
            t02 t02Var = this.d[v(-1, elapsedRealtime, w(x(list)))];
            for (int i3 = 0; i3 < size; i3++) {
                j83 j83Var = (j83) list.get(i3);
                t02 t02Var2 = j83Var.d;
                if (et6.H(this.r, j83Var.h - j) >= j3 && t02Var2.k < t02Var.k && (i = t02Var2.B) != -1 && i <= this.m && (i2 = t02Var2.A) != -1 && i2 <= this.l && i < t02Var.B) {
                    return i3;
                }
            }
        }
        return size;
    }

    @Override // is1
    public final int n() {
        return this.t;
    }

    @Override // ev, is1
    public final void p(float f) {
        this.r = f;
    }

    @Override // is1
    public final Object q() {
        return null;
    }

    public final int v(int i, long j, long j2) {
        t02[] t02VarArr;
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int i4 = this.b;
            t02VarArr = this.d;
            if (i3 >= i4) {
                break;
            }
            if (j == Long.MIN_VALUE || !a(i3, j)) {
                t02 t02Var = t02VarArr[i3];
                int max = Math.max(t02Var.A, t02Var.B);
                if (hashMap.containsKey(Integer.valueOf(max))) {
                    Integer num = (Integer) hashMap.get(Integer.valueOf(max));
                    t02 t02Var2 = t02VarArr[num.intValue()];
                    boolean z = t02Var2.o;
                    if ((!z || t02Var.o) && ((!z && t02Var.o) || t02Var.k < t02Var2.k)) {
                        hashMap.put(Integer.valueOf(max), Integer.valueOf(i3));
                        arrayList.remove(num);
                        arrayList.add(Integer.valueOf(i3));
                    }
                } else {
                    hashMap.put(Integer.valueOf(max), Integer.valueOf(i3));
                    arrayList.add(Integer.valueOf(i3));
                }
            }
            i3++;
        }
        if (i == 0) {
            int size = arrayList.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList.get(i5);
                i5++;
                int intValue = ((Integer) obj).intValue();
                if (t02VarArr[intValue].o) {
                    return intValue;
                }
            }
        }
        int size2 = arrayList.size();
        int i6 = 0;
        while (i6 < size2) {
            Object obj2 = arrayList.get(i6);
            i6++;
            i2 = ((Integer) obj2).intValue();
            t02 t02Var3 = t02VarArr[i2];
            int i7 = t02Var3.k;
            if (t02Var3.o || i7 <= j2) {
                break;
            }
        }
        return i2;
    }

    public final long w(long j) {
        long b = (long) (((long) (this.h.b() * this.n)) / this.r);
        sj2 sj2Var = this.p;
        if (sj2Var.isEmpty()) {
            return b;
        }
        int i = 1;
        while (i < sj2Var.size() - 1 && ((w6) sj2Var.get(i)).a < b) {
            i++;
        }
        w6 w6Var = (w6) sj2Var.get(i - 1);
        w6 w6Var2 = (w6) sj2Var.get(i);
        long j2 = w6Var.a;
        float f = (b - j2) / (w6Var2.a - j2);
        long r0 = w6Var.b;
        return r0 + ((long) (f * (w6Var2.b - r0)));
    }
}
