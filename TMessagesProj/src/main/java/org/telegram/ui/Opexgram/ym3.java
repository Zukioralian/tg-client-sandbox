package org.telegram.ui.Opexgram;
import java.util.ArrayList;

public final class ym3 implements o61 {
    public static final wy0 b = new wy0(new i60(new m50((byte) 14), gz3.b), new i60(new m50((byte) 15), gz3.c));
    public final ArrayList a = new ArrayList();

    @Override // o61
    public final long a(long j) {
        int i = 0;
        long j2 = -9223372036854775807L;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                break;
            }
            long j3 = ((p61) arrayList.get(i)).b;
            long j4 = ((p61) arrayList.get(i)).d;
            if (j < j3) {
                j2 = j2 == -9223372036854775807L ? j3 : Math.min(j2, j3);
            } else {
                if (j < j4) {
                    j2 = j2 == -9223372036854775807L ? j4 : Math.min(j2, j4);
                }
                i++;
            }
        }
        if (j2 != -9223372036854775807L) {
            return j2;
        }
        return Long.MIN_VALUE;
    }

    @Override // o61
    public final boolean b(p61 p61Var, long j) {
        long j2 = p61Var.b;
        wy8.g(j2 != -9223372036854775807L);
        wy8.g(p61Var.c != -9223372036854775807L);
        boolean z = j2 <= j && j < p61Var.d;
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (j2 >= ((p61) arrayList.get(size)).b) {
                arrayList.add(size + 1, p61Var);
                return z;
            }
        }
        arrayList.add(0, p61Var);
        return z;
    }

    @Override // o61
    public final sj2 c(long j) {
        ArrayList arrayList = this.a;
        if (!arrayList.isEmpty()) {
            if (j >= ((p61) arrayList.get(0)).b) {
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    p61 p61Var = (p61) arrayList.get(i);
                    if (j >= p61Var.b && j < p61Var.d) {
                        arrayList2.add(p61Var);
                    }
                    if (j < p61Var.b) {
                        break;
                    }
                }
                gb5 w = sj2.w(b, arrayList2);
                pj2 p = sj2.p();
                for (int i2 = 0; i2 < w.d; i2++) {
                    p.d(((p61) w.get(i2)).a);
                }
                return p.f();
            }
        }
        qj2 qj2Var = sj2.b;
        return gb5.e;
    }

    @Override // o61
    public final void clear() {
        this.a.clear();
    }

    @Override // o61
    public final long d(long j) {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty()) {
            return -9223372036854775807L;
        }
        if (j < ((p61) arrayList.get(0)).b) {
            return -9223372036854775807L;
        }
        long j2 = ((p61) arrayList.get(0)).b;
        for (int i = 0; i < arrayList.size(); i++) {
            long j3 = ((p61) arrayList.get(i)).b;
            long j4 = ((p61) arrayList.get(i)).d;
            if (j4 > j) {
                if (j3 > j) {
                    break;
                }
                j2 = Math.max(j2, j3);
            } else {
                j2 = Math.max(j2, j4);
            }
        }
        return j2;
    }

    @Override // o61
    public final void e(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                return;
            }
            long j2 = ((p61) arrayList.get(i)).b;
            if (j > j2 && j > ((p61) arrayList.get(i)).d) {
                arrayList.remove(i);
                i--;
            } else if (j < j2) {
                return;
            }
            i++;
        }
    }
}
