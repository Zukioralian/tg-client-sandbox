package org.telegram.ui.Opexgram;
import java.util.ArrayList;

public final class my1 implements o61 {
    public final ArrayList a;

    public my1(byte b) {
        switch (b) {
            case 1:
                this.a = new ArrayList();
                break;
            default:
                this.a = new ArrayList();
                break;
        }
    }

    @Override // o61
    public final long a(long j) {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty()) {
            return Long.MIN_VALUE;
        }
        if (j < ((p61) arrayList.get(0)).b) {
            return ((p61) arrayList.get(0)).b;
        }
        for (int i = 1; i < arrayList.size(); i++) {
            long j2 = ((p61) arrayList.get(i)).b;
            if (j < j2) {
                long j3 = ((p61) arrayList.get(i - 1)).d;
                return (j3 == -9223372036854775807L || j3 <= j || j3 >= j2) ? j2 : j3;
            }
        }
        long j4 = ((p61) is8.b(arrayList)).d;
        if (j4 == -9223372036854775807L || j >= j4) {
            return Long.MIN_VALUE;
        }
        return j4;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002d  */
    @Override // o61
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(p61 p61Var, long j) {
        boolean z;
        int size = 0;
        long j2 = p61Var.b;
        wy8.g(j2 != -9223372036854775807L);
        if (j2 <= j) {
            long j3 = p61Var.d;
            if (j3 == -9223372036854775807L || j < j3) {
                z = true;
                ArrayList arrayList = this.a;
                for (size = arrayList.size() - 1; size >= 0; size--) {
                    if (j2 >= ((p61) arrayList.get(size)).b) {
                        arrayList.add(size + 1, p61Var);
                        return z;
                    }
                    if (((p61) arrayList.get(size)).b <= j) {
                        z = false;
                    }
                }
                arrayList.add(0, p61Var);
                return z;
            }
        }
        z = false;
        ArrayList arrayList2 = this.a;
        while (size >= 0) {
        }
        arrayList2.add(0, p61Var);
        return z;
    }

    @Override // o61
    public final sj2 c(long j) {
        int f = f(j);
        if (f == 0) {
            qj2 qj2Var = sj2.b;
            return gb5.e;
        }
        p61 p61Var = (p61) this.a.get(f - 1);
        long j2 = p61Var.d;
        if (j2 == -9223372036854775807L || j < j2) {
            return p61Var.a;
        }
        qj2 qj2Var2 = sj2.b;
        return gb5.e;
    }

    @Override // o61
    public final void clear() {
        this.a.clear();
    }

    @Override // o61
    public final long d(long j) {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty() || j < ((p61) arrayList.get(0)).b) {
            return -9223372036854775807L;
        }
        for (int i = 1; i < arrayList.size(); i++) {
            long j2 = ((p61) arrayList.get(i)).b;
            if (j == j2) {
                return j2;
            }
            if (j < j2) {
                p61 p61Var = (p61) arrayList.get(i - 1);
                long j3 = p61Var.d;
                return (j3 == -9223372036854775807L || j3 > j) ? p61Var.b : j3;
            }
        }
        p61 p61Var2 = (p61) is8.b(arrayList);
        long j4 = p61Var2.d;
        return (j4 == -9223372036854775807L || j < j4) ? p61Var2.b : j4;
    }

    @Override // o61
    public final void e(long j) {
        int f = f(j);
        if (f == 0) {
            return;
        }
        ArrayList arrayList = this.a;
        long j2 = ((p61) arrayList.get(f - 1)).d;
        if (j2 == -9223372036854775807L || j2 >= j) {
            f--;
        }
        arrayList.subList(0, f).clear();
    }

    public final int f(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                return arrayList.size();
            }
            if (j < ((p61) arrayList.get(i)).b) {
                return i;
            }
            i++;
        }
    }
}
