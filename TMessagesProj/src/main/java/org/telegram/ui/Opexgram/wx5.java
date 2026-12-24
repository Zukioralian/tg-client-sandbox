package org.telegram.ui.Opexgram;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class wx5 extends v09 {
    public final sr4 a = new sr4();
    public final cb0 b = new cb0();
    public qg6 c;

    @Override // org.telegram.ui.Opexgram.v09
    public final tu3 b(vu3 vu3Var, ByteBuffer byteBuffer) {
        su3 yx5Var;
        long j;
        qg6 qg6Var = this.c;
        if (qg6Var == null || vu3Var.n != qg6Var.e()) {
            qg6 qg6Var2 = new qg6(vu3Var.e);
            this.c = qg6Var2;
            qg6Var2.a(vu3Var.e - vu3Var.n);
        }
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        sr4 sr4Var = this.a;
        sr4Var.L(limit, array);
        cb0 cb0Var = this.b;
        cb0Var.j(limit, array);
        cb0Var.n(39);
        long f = (cb0Var.f(1) << 32) | cb0Var.f(32);
        cb0Var.n(20);
        int f2 = cb0Var.f(12);
        int f3 = cb0Var.f(8);
        sr4Var.O(14);
        if (f3 == 0) {
            yx5Var = new yx5();
        } else if (f3 != 255) {
            byte b = 22;
            if (f3 == 4) {
                int A = sr4Var.A();
                ArrayList arrayList = new ArrayList(A);
                for (int i = 0; i < A; i++) {
                    sr4Var.C();
                    boolean z = (sr4Var.A() & 128) != 0;
                    ArrayList arrayList2 = new ArrayList();
                    if (!z) {
                        int A2 = sr4Var.A();
                        boolean z2 = (A2 & 64) != 0;
                        boolean z3 = (A2 & 32) != 0;
                        if (z2) {
                            sr4Var.C();
                        } else {
                            int A3 = sr4Var.A();
                            ArrayList arrayList3 = new ArrayList(A3);
                            for (int i2 = 0; i2 < A3; i2++) {
                                sr4Var.A();
                                sr4Var.C();
                                arrayList3.add(new dc9(b));
                            }
                            arrayList2 = arrayList3;
                        }
                        if (z3) {
                            sr4Var.A();
                            sr4Var.C();
                        }
                        sr4Var.H();
                        sr4Var.A();
                        sr4Var.A();
                    }
                    arrayList.add(new vn5(arrayList2));
                }
                yx5Var = new zx5(arrayList);
            } else if (f3 == 5) {
                qg6 qg6Var3 = this.c;
                sr4Var.C();
                boolean z4 = (sr4Var.A() & 128) != 0;
                List list = Collections.EMPTY_LIST;
                if (z4) {
                    j = -9223372036854775807L;
                } else {
                    int A4 = sr4Var.A();
                    boolean z5 = (A4 & 64) != 0;
                    boolean z6 = (A4 & 32) != 0;
                    boolean z7 = (A4 & 16) != 0;
                    long d = (!z5 || z7) ? -9223372036854775807L : e15.d(f, sr4Var);
                    if (!z5) {
                        int A5 = sr4Var.A();
                        ArrayList arrayList4 = new ArrayList(A5);
                        for (int i3 = 0; i3 < A5; i3++) {
                            sr4Var.A();
                            qg6Var3.b(!z7 ? e15.d(f, sr4Var) : -9223372036854775807L);
                            arrayList4.add(new b99((byte) 22));
                        }
                        list = arrayList4;
                    }
                    if (z6) {
                        sr4Var.A();
                        sr4Var.C();
                    }
                    sr4Var.H();
                    sr4Var.A();
                    sr4Var.A();
                    j = d;
                }
                yx5Var = new xx5(j, qg6Var3.b(j), list);
            } else if (f3 != 6) {
                yx5Var = null;
            } else {
                qg6 qg6Var4 = this.c;
                long d2 = e15.d(f, sr4Var);
                yx5Var = new e15(d2, qg6Var4.b(d2), (byte) 1);
            }
        } else {
            long C = sr4Var.C();
            int i4 = f2 - 4;
            sr4Var.k(0, i4, new byte[i4]);
            yx5Var = new e15(C, f, (byte) 0);
        }
        return yx5Var == null ? new tu3(new su3[0]) : new tu3(yx5Var);
    }
}
