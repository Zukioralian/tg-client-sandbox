package org.telegram.ui.Opexgram;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.util.Objects;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

public final class lm6 implements hm5 {
    public final /* synthetic */ byte a;
    public int b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public lm6(zn6 zn6Var, int i) {
        this.a = (byte) 2;
        this.f = zn6Var;
        this.c = new cb0(new byte[5], 5);
        this.d = new SparseArray();
        this.e = new SparseIntArray();
        this.b = i;
    }

    @Override // hm5
    public final void a(sr4 sr4Var) {
        qg6 qg6Var;
        qg6 qg6Var2;
        SparseArray sparseArray;
        int i;
        cb0 cb0Var;
        int i2;
        int i3;
        qg6 qg6Var3;
        SparseArray sparseArray2 = (SparseArray) this.d;
        SparseIntArray sparseIntArray = (SparseIntArray) this.e;
        cb0 cb0Var2 = (cb0) this.c;
        zn6 zn6Var = (zn6) this.f;
        SparseArray sparseArray3 = zn6Var.h;
        SparseBooleanArray sparseBooleanArray = zn6Var.i;
        i8 i8Var = zn6Var.f;
        List list = zn6Var.c;
        byte b = zn6Var.a;
        if (sr4Var.A() == 2) {
            if (b == 1 || b == 2 || zn6Var.n == 1) {
                qg6Var = (qg6) list.get(0);
            } else {
                qg6Var = new qg6(((qg6) list.get(0)).d());
                list.add(qg6Var);
            }
            if ((sr4Var.A() & ConnectionsManager.RequestFlagNeedQuickAck) != 0) {
                sr4Var.O(1);
                int H = sr4Var.H();
                sr4Var.O(3);
                sr4Var.k(0, 2, cb0Var2.b);
                cb0Var2.l(0);
                cb0Var2.n(3);
                zn6Var.t = cb0Var2.f(13);
                sr4Var.k(0, 2, cb0Var2.b);
                cb0Var2.l(0);
                cb0Var2.n(4);
                sr4Var.O(cb0Var2.f(12));
                if (b == 2 && zn6Var.r == null) {
                    co6 e = i8Var.e(21, new l55(21, null, 0, null, et6.b));
                    zn6Var.r = e;
                    if (e != null) {
                        e.b(qg6Var, zn6Var.m, new bo6(H, 21, 8192));
                    }
                }
                sparseArray2.clear();
                sparseIntArray.clear();
                int a = sr4Var.a();
                while (a > 0) {
                    sr4Var.k(0, 5, cb0Var2.b);
                    cb0Var2.l(0);
                    int f = cb0Var2.f(8);
                    cb0Var2.n(3);
                    int f2 = cb0Var2.f(13);
                    cb0Var2.n(4);
                    int f3 = cb0Var2.f(12);
                    int i4 = sr4Var.b;
                    int i5 = i4 + f3;
                    int i6 = -1;
                    String str = null;
                    ArrayList arrayList = null;
                    int i7 = 0;
                    int i8 = a;
                    while (true) {
                        if (sr4Var.b >= i5) {
                            cb0Var = cb0Var2;
                            break;
                        }
                        int A = sr4Var.A();
                        cb0Var = cb0Var2;
                        int A2 = sr4Var.b + sr4Var.A();
                        if (A2 > i5) {
                            break;
                        }
                        SparseArray sparseArray4 = sparseArray3;
                        if (A == 5) {
                            long C = sr4Var.C();
                            if (C == 1094921523) {
                                i6 = 129;
                            } else if (C == 1161904947) {
                                i6 = 135;
                            } else {
                                if (C != 1094921524) {
                                    if (C == 1212503619) {
                                        i6 = 36;
                                    }
                                }
                                i6 = 172;
                            }
                            i2 = A2;
                            i3 = H;
                            qg6Var3 = qg6Var;
                        } else if (A == 106) {
                            i2 = A2;
                            i3 = H;
                            qg6Var3 = qg6Var;
                            i6 = 129;
                        } else if (A == 122) {
                            i3 = H;
                            qg6Var3 = qg6Var;
                            i6 = 135;
                            i2 = A2;
                        } else {
                            if (A == 127) {
                                int A3 = sr4Var.A();
                                if (A3 != 21) {
                                    if (A3 == 14) {
                                        i6 = 136;
                                    } else if (A3 == 33) {
                                        i6 = 139;
                                    }
                                }
                                i6 = 172;
                            } else if (A == 123) {
                                i6 = 138;
                            } else if (A == 10) {
                                str = sr4Var.y(3, StandardCharsets.UTF_8).trim();
                                i2 = A2;
                                i7 = sr4Var.A();
                                i3 = H;
                                qg6Var3 = qg6Var;
                            } else if (A == 89) {
                                ArrayList arrayList2 = new ArrayList();
                                while (sr4Var.b < A2) {
                                    String trim = sr4Var.y(3, StandardCharsets.UTF_8).trim();
                                    sr4Var.A();
                                    qg6 qg6Var4 = qg6Var;
                                    byte[] bArr = new byte[4];
                                    sr4Var.k(0, 4, bArr);
                                    arrayList2.add(new ao6(trim, bArr));
                                    qg6Var = qg6Var4;
                                    A2 = A2;
                                    H = H;
                                }
                                i2 = A2;
                                i3 = H;
                                qg6Var3 = qg6Var;
                                arrayList = arrayList2;
                                i6 = 89;
                            } else {
                                i2 = A2;
                                i3 = H;
                                qg6Var3 = qg6Var;
                                if (A == 111) {
                                    i6 = 257;
                                }
                            }
                            i2 = A2;
                            i3 = H;
                            qg6Var3 = qg6Var;
                        }
                        sr4Var.O(i2 - sr4Var.b);
                        qg6Var = qg6Var3;
                        cb0Var2 = cb0Var;
                        sparseArray3 = sparseArray4;
                        H = i3;
                    }
                    SparseArray sparseArray5 = sparseArray3;
                    int i9 = H;
                    qg6 qg6Var5 = qg6Var;
                    sr4Var.N(i5);
                    l55 l55Var = new l55(i6, str, i7, arrayList, Arrays.copyOfRange(sr4Var.a, i4, i5));
                    if (f == 6 || f == 5) {
                        f = i6;
                    }
                    int i10 = i8 - (f3 + 5);
                    int i11 = b == 2 ? f : f2;
                    if (!sparseBooleanArray.get(i11)) {
                        co6 e2 = (b == 2 && f == 21) ? zn6Var.r : i8Var.e(f, l55Var);
                        if (b != 2 || f2 < sparseIntArray.get(i11, 8192)) {
                            sparseIntArray.put(i11, f2);
                            sparseArray2.put(i11, e2);
                        }
                    }
                    a = i10;
                    qg6Var = qg6Var5;
                    cb0Var2 = cb0Var;
                    sparseArray3 = sparseArray5;
                    H = i9;
                }
                SparseArray sparseArray6 = sparseArray3;
                int i12 = H;
                qg6 qg6Var6 = qg6Var;
                int size = sparseIntArray.size();
                int i13 = 0;
                while (i13 < size) {
                    int keyAt = sparseIntArray.keyAt(i13);
                    int valueAt = sparseIntArray.valueAt(i13);
                    sparseBooleanArray.put(keyAt, true);
                    zn6Var.j.put(valueAt, true);
                    co6 co6Var = (co6) sparseArray2.valueAt(i13);
                    if (co6Var != null) {
                        if (co6Var != zn6Var.r) {
                            i = i12;
                            qg6Var2 = qg6Var6;
                            co6Var.b(qg6Var2, zn6Var.m, new bo6(i, keyAt, 8192));
                        } else {
                            qg6Var2 = qg6Var6;
                            i = i12;
                        }
                        sparseArray = sparseArray6;
                        sparseArray.put(valueAt, co6Var);
                    } else {
                        qg6Var2 = qg6Var6;
                        sparseArray = sparseArray6;
                        i = i12;
                    }
                    i13++;
                    sparseArray6 = sparseArray;
                    i12 = i;
                    qg6Var6 = qg6Var2;
                }
                SparseArray sparseArray7 = sparseArray6;
                if (b == 2) {
                    if (zn6Var.o) {
                        return;
                    }
                    zn6Var.m.endTracks();
                    zn6Var.n = 0;
                    zn6Var.o = true;
                    return;
                }
                sparseArray7.remove(this.b);
                int i14 = b == 1 ? 0 : zn6Var.n - 1;
                zn6Var.n = i14;
                if (i14 == 0) {
                    zn6Var.m.endTracks();
                    zn6Var.o = true;
                }
            }
        }
    }

    public final boolean c(lm6 lm6Var, int i) {
        return Objects.equals(((fc5[]) this.c)[i], ((fc5[]) lm6Var.c)[i]) && Objects.equals(((is1[]) this.d)[i], ((is1[]) lm6Var.d)[i]);
    }

    public final boolean d(int i) {
        return ((fc5[]) this.c)[i] != null;
    }

    public final String toString() {
        switch (this.a) {
            case 1:
                StringBuilder sb = new StringBuilder(200);
                sb.append("<<\n mode: ");
                sb.append((uv3) this.c);
                sb.append("\n ecLevel: ");
                sb.append((xp1) this.d);
                sb.append("\n version: ");
                sb.append((gu6) this.e);
                sb.append("\n maskPattern: ");
                sb.append(this.b);
                if (((m60) this.f) == null) {
                    sb.append("\n matrix: null\n");
                } else {
                    sb.append("\n matrix:\n");
                    sb.append((m60) this.f);
                }
                sb.append(">>\n");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public lm6(fc5[] fc5VarArr, is1[] is1VarArr, nm6 nm6Var, gf gfVar) {
        this.a = (byte) 0;
        wy8.g(fc5VarArr.length == is1VarArr.length);
        this.c = fc5VarArr;
        this.d = (is1[]) is1VarArr.clone();
        this.e = nm6Var;
        this.f = gfVar;
        this.b = fc5VarArr.length;
    }

    public /* synthetic */ lm6() {
        this.a = (byte) 1;
    }

    @Override // hm5
    public final void b(qg6 qg6Var, zs1 zs1Var, bo6 bo6Var) {
    }
}
