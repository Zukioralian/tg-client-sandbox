package org.telegram.ui.Opexgram;
import java.util.List;

public final class ty0 implements ar5 {
    public final gb5 a;
    public long b;

    public ty0(List list, List list2) {
        pj2 p = sj2.p();
        wy8.g(list.size() == list2.size());
        for (int i = 0; i < list.size(); i++) {
            p.c(new sy0((ar5) list.get(i), (List) list2.get(i)));
        }
        this.a = p.f();
        this.b = -9223372036854775807L;
    }

    @Override // ar5
    public final long g() {
        int i = 0;
        long j = Long.MAX_VALUE;
        while (true) {
            gb5 gb5Var = this.a;
            if (i >= gb5Var.d) {
                break;
            }
            long g = ((sy0) gb5Var.get(i)).a.g();
            if (g != Long.MIN_VALUE) {
                j = Math.min(j, g);
            }
            i++;
        }
        if (j == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return j;
    }

    @Override // ar5
    public final boolean isLoading() {
        int i = 0;
        while (true) {
            gb5 gb5Var = this.a;
            if (i >= gb5Var.d) {
                return false;
            }
            if (((sy0) gb5Var.get(i)).a.isLoading()) {
                return true;
            }
            i++;
        }
    }

    @Override // ar5
    public final boolean s(zy2 zy2Var) {
        boolean z;
        boolean z2 = false;
        do {
            long g = g();
            if (g == Long.MIN_VALUE) {
                return z2;
            }
            int i = 0;
            z = false;
            while (true) {
                gb5 gb5Var = this.a;
                if (i >= gb5Var.d) {
                    break;
                }
                long g2 = ((sy0) gb5Var.get(i)).a.g();
                boolean z3 = g2 != Long.MIN_VALUE && g2 <= zy2Var.a;
                if (g2 == g || z3) {
                    z |= ((sy0) gb5Var.get(i)).a.s(zy2Var);
                }
                i++;
            }
            z2 |= z;
        } while (z);
        return z2;
    }

    @Override // ar5
    public final long t() {
        int i = 0;
        long j = Long.MAX_VALUE;
        long j2 = Long.MAX_VALUE;
        while (true) {
            gb5 gb5Var = this.a;
            if (i >= gb5Var.d) {
                break;
            }
            sy0 sy0Var = (sy0) gb5Var.get(i);
            long t = sy0Var.a.t();
            sj2 sj2Var = sy0Var.b;
            if ((sj2Var.contains(1) || sj2Var.contains(2) || sj2Var.contains(4)) && t != Long.MIN_VALUE) {
                j = Math.min(j, t);
            }
            if (t != Long.MIN_VALUE) {
                j2 = Math.min(j2, t);
            }
            i++;
        }
        if (j != Long.MAX_VALUE) {
            this.b = j;
            return j;
        }
        if (j2 == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        long j3 = this.b;
        return j3 != -9223372036854775807L ? j3 : j2;
    }

    @Override // ar5
    public final void u(long j) {
        int i = 0;
        while (true) {
            gb5 gb5Var = this.a;
            if (i >= gb5Var.d) {
                return;
            }
            ((sy0) gb5Var.get(i)).u(j);
            i++;
        }
    }
}
