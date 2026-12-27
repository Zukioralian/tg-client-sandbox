package org.telegram.ui.Opexgram;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;

public final class md1 {
    public static final mp h = new mp((byte) (2));
    public static final Random i = new Random();
    public pe3 d;
    public String f;
    public final jg6 a = new jg6();
    public final hg6 b = new hg6();
    public final HashMap c = new HashMap();
    public kg6 e = kg6.a;
    public long g = -1;

    public final void a(ld1 ld1Var) {
        long j = ld1Var.c;
        if (j != -1 && ld1Var.e) {
            this.g = j;
        }
        this.f = null;
    }

    public final synchronized void b(wc wcVar) {
        pe3 pe3Var;
        String str = this.f;
        if (str != null) {
            ld1 ld1Var = (ld1) this.c.get(str);
            ld1Var.getClass();
            a(ld1Var);
        }
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            ld1 ld1Var2 = (ld1) it.next();
            it.remove();
            if (ld1Var2.e && (pe3Var = this.d) != null) {
                pe3Var.s(wcVar, ld1Var2.a);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0048, code lost:
    
        if (r12 == (-1)) goto L14;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x009d A[ADDED_TO_REGION, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ld1 c(int i2, uk3 uk3Var) {
        long j;
        long j2;
        long j3;
        HashMap hashMap = this.c;
        ld1 ld1Var = null;
        long j4 = Long.MAX_VALUE;
        for (Object value : hashMap.values()) {
            ld1 ld1Var2 = (ld1) value;
            long j5 = ld1Var2.c;
            uk3 uk3Var2 = ld1Var2.d;
            if (j5 == -1 && i2 == ld1Var2.b && uk3Var != null) {
                long j6 = uk3Var.d;
                md1 md1Var = ld1Var2.g;
                j = -1;
                ld1 ld1Var3 = (ld1) md1Var.c.get(md1Var.f);
                if (ld1Var3 != null) {
                    j3 = ld1Var3.c;
                }
                j3 = md1Var.g + 1;
                if (j6 >= j3) {
                    ld1Var2.c = j6;
                }
            } else {
                j = -1;
            }
            if (uk3Var != null) {
                long j7 = uk3Var.d;
                if (j7 != j) {
                    if (uk3Var2 == null) {
                        if (!uk3Var.c() && j7 == ld1Var2.c) {
                            j2 = ld1Var2.c;
                            if (j2 == j || j2 < j4) {
                                ld1Var = ld1Var2;
                                j4 = j2;
                            } else if (j2 == j4) {
                                String str = et6.a;
                                if (ld1Var.d != null && uk3Var2 != null) {
                                    ld1Var = ld1Var2;
                                }
                            }
                        }
                    } else if (j7 == uk3Var2.d && uk3Var.b == uk3Var2.b && uk3Var.c == uk3Var2.c) {
                        j2 = ld1Var2.c;
                        if (j2 == j) {
                        }
                        ld1Var = ld1Var2;
                        j4 = j2;
                    }
                }
            }
            if (i2 == ld1Var2.b) {
                j2 = ld1Var2.c;
                if (j2 == j) {
                }
                ld1Var = ld1Var2;
                j4 = j2;
            }
        }
        if (ld1Var != null) {
            return ld1Var;
        }
        String str2 = (String) h.get();
        ld1 ld1Var4 = new ld1(this, str2, i2, uk3Var);
        hashMap.put(str2, ld1Var4);
        return ld1Var4;
    }

    public final synchronized String d(kg6 kg6Var, uk3 uk3Var) {
        return c(kg6Var.g(uk3Var.a, this.b).c, uk3Var).a;
    }

    public final void e(wc wcVar) {
        uk3 uk3Var;
        kg6 kg6Var = wcVar.b;
        int i2 = wcVar.c;
        uk3 uk3Var2 = wcVar.d;
        boolean p = kg6Var.p();
        String str = this.f;
        HashMap hashMap = this.c;
        if (p) {
            if (str != null) {
                ld1 ld1Var = (ld1) hashMap.get(str);
                ld1Var.getClass();
                a(ld1Var);
                return;
            }
            return;
        }
        ld1 ld1Var2 = (ld1) hashMap.get(str);
        this.f = c(i2, uk3Var2).a;
        f(wcVar);
        if (uk3Var2 != null) {
            long j = uk3Var2.d;
            if (uk3Var2.c()) {
                if (ld1Var2 != null && ld1Var2.c == j && (uk3Var = ld1Var2.d) != null && uk3Var.b == uk3Var2.b && uk3Var.c == uk3Var2.c) {
                    return;
                }
                c(i2, new uk3(j, uk3Var2.a));
                this.d.getClass();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x002c, code lost:
    
        if (r4 == (-1)) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void f(wc wcVar) {
        long j;
        this.d.getClass();
        if (wcVar.b.p()) {
            return;
        }
        uk3 uk3Var = wcVar.d;
        if (uk3Var != null) {
            long j2 = uk3Var.d;
            if (j2 != -1) {
                ld1 ld1Var = (ld1) this.c.get(this.f);
                if (ld1Var != null) {
                    j = ld1Var.c;
                }
                j = this.g + 1;
                if (j2 < j) {
                    return;
                }
            }
            ld1 ld1Var2 = (ld1) this.c.get(this.f);
            if (ld1Var2 != null && ld1Var2.c == -1 && ld1Var2.b != wcVar.c) {
                return;
            }
        }
        ld1 c = c(wcVar.c, wcVar.d);
        if (this.f == null) {
            this.f = c.a;
        }
        uk3 uk3Var2 = wcVar.d;
        if (uk3Var2 != null && uk3Var2.c()) {
            uk3 uk3Var3 = wcVar.d;
            ld1 c2 = c(wcVar.c, new uk3(uk3Var3.a, uk3Var3.d, uk3Var3.b));
            if (!c2.e) {
                c2.e = true;
                wcVar.b.g(wcVar.d.a, this.b);
                this.b.d(wcVar.d.b);
                String str = et6.a;
                this.d.getClass();
            }
        }
        if (!c.e) {
            c.e = true;
            this.d.getClass();
        }
        if (c.a.equals(this.f) && !c.f) {
            c.f = true;
            this.d.p(wcVar, c.a);
        }
    }

    public final synchronized void g(wc wcVar, int i2) {
        this.d.getClass();
        boolean z = i2 == 0;
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            ld1 ld1Var = (ld1) it.next();
            if (ld1Var.a(wcVar)) {
                it.remove();
                boolean equals = ld1Var.a.equals(this.f);
                if (equals) {
                    a(ld1Var);
                }
                if (ld1Var.e) {
                    if (z && equals) {
                        boolean z2 = ld1Var.f;
                    }
                    this.d.s(wcVar, ld1Var.a);
                }
            }
        }
        e(wcVar);
    }
}
