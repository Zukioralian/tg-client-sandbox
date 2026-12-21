package org.telegram.ui.Opexgram;
import android.graphics.Bitmap;
import android.graphics.Rect;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.zip.Inflater;

public final class lz6 implements wa6 {
    public static final p61 e;
    public final sr4 a = new sr4();
    public final sr4 b = new sr4();
    public final kz6 c;
    public Inflater d;

    static {
        qj2 qj2Var = sj2.b;
        e = new p61(-9223372036854775807L, -9223372036854775807L, gb5.e);
    }

    public lz6(List list) {
        int i;
        kz6 kz6Var = new kz6();
        this.c = kz6Var;
        String trim = new String((byte[]) list.get(0), StandardCharsets.UTF_8).trim();
        String str = et6.a;
        for (String str2 : trim.split("\\r?\\n", -1)) {
            if (str2.startsWith("palette: ")) {
                String[] split = str2.substring(9).split(",", -1);
                kz6Var.f = new int[split.length];
                for (int i2 = 0; i2 < split.length; i2++) {
                    int[] iArr = kz6Var.f;
                    try {
                        i = Integer.parseInt(split[i2].trim(), 16);
                    } catch (RuntimeException e2) {
                        ak7.g("VobsubParser", "Parsing color failed", e2);
                        i = 0;
                    }
                    iArr[i2] = i;
                }
            } else if (str2.startsWith("size: ")) {
                String[] split2 = str2.substring(6).trim().split("x", -1);
                if (split2.length != 2) {
                    ak7.f("VobsubParser", "Ignoring malformed IDX size line: '" + str2 + "'");
                } else {
                    try {
                        kz6Var.g = Integer.parseInt(split2[0]);
                        kz6Var.h = Integer.parseInt(split2[1]);
                        kz6Var.d = true;
                    } catch (RuntimeException e3) {
                        ak7.g("VobsubParser", "Parsing IDX failed", e3);
                    }
                }
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:76:0x00b7. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0276  */
    @Override // wa6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C(byte[] bArr, int i, int i2, va6 va6Var, m01 m01Var) {
        p61 p61Var;
        boolean z;
        long j;
        boolean z2;
        boolean z3;
        m61 m61Var;
        long j2;
        long j3;
        gb5 gb5Var;
        Rect rect;
        sr4 sr4Var = this.a;
        sr4Var.L(i + i2, bArr);
        sr4Var.N(i);
        Inflater inflater = this.d;
        if (inflater == null) {
            inflater = new Inflater();
            this.d = inflater;
        }
        sr4 sr4Var2 = this.b;
        if (et6.R(sr4Var, sr4Var2, inflater)) {
            sr4Var.L(sr4Var2.c, sr4Var2.a);
        }
        kz6 kz6Var = this.c;
        long j4 = -9223372036854775807L;
        kz6Var.b = -9223372036854775807L;
        kz6Var.c = -9223372036854775807L;
        boolean z4 = false;
        kz6Var.e = false;
        kz6Var.i = null;
        kz6Var.j = -1;
        kz6Var.k = -1;
        int a = sr4Var.a();
        if (a < 2 || sr4Var.H() != a) {
            p61Var = e;
        } else {
            if (kz6Var.f == null) {
                ak7.f("VobsubParser", "Skipping SPU (no palette)");
            } else if (kz6Var.d) {
                int i3 = sr4Var.b - 2;
                sr4Var.N(sr4Var.H() + i3);
                while (true) {
                    if (sr4Var.a() < 4) {
                        j = j4;
                        z2 = z4;
                        z = z2;
                    } else {
                        int i4 = sr4Var.b;
                        int H = sr4Var.H() * 10000;
                        int H2 = sr4Var.H() + i3;
                        z = (H2 == i4 || H2 >= sr4Var.c) ? z4 : true;
                        int i5 = z ? H2 : sr4Var.c;
                        j = j4;
                        boolean z5 = true;
                        while (sr4Var.b < i5 && z5) {
                            long j5 = H;
                            int[] iArr = kz6Var.a;
                            boolean z6 = z4;
                            int A = sr4Var.A();
                            if (A != 255) {
                                switch (A) {
                                    case 0:
                                        z3 = true;
                                        break;
                                    case 1:
                                        kz6Var.b = j5;
                                        z3 = true;
                                        break;
                                    case 2:
                                        kz6Var.c = j5;
                                        z3 = true;
                                        break;
                                    case 3:
                                        if (sr4Var.a() >= 2) {
                                            int A2 = sr4Var.A();
                                            int A3 = sr4Var.A();
                                            iArr[3] = kz6.a(A2 >> 4, kz6Var.f);
                                            iArr[2] = kz6.a(A2 & 15, kz6Var.f);
                                            iArr[1] = kz6.a(A3 >> 4, kz6Var.f);
                                            iArr[z6 ? 1 : 0] = kz6.a(A3 & 15, kz6Var.f);
                                            kz6Var.e = true;
                                            z3 = true;
                                            break;
                                        } else {
                                            ak7.f("VobsubParser", "Incomplete color command");
                                            break;
                                        }
                                    case 4:
                                        if (sr4Var.a() >= 2) {
                                            if (!kz6Var.e) {
                                                ak7.f("VobsubParser", "Ignoring alpha command before color command");
                                                break;
                                            } else {
                                                int A4 = sr4Var.A();
                                                int A5 = sr4Var.A();
                                                iArr[3] = kz6.c(iArr[3], A4 >> 4);
                                                iArr[2] = kz6.c(iArr[2], A4 & 15);
                                                iArr[1] = kz6.c(iArr[1], A5 >> 4);
                                                iArr[z6 ? 1 : 0] = kz6.c(iArr[z6 ? 1 : 0], A5 & 15);
                                                z3 = true;
                                                break;
                                            }
                                        } else {
                                            ak7.f("VobsubParser", "Incomplete alpha command");
                                            break;
                                        }
                                    case 5:
                                        if (sr4Var.a() >= 6) {
                                            int A6 = sr4Var.A();
                                            int A7 = sr4Var.A();
                                            int i6 = (A6 << 4) | (A7 >> 4);
                                            int A8 = ((A7 & 15) << 8) | sr4Var.A();
                                            int A9 = sr4Var.A();
                                            int A10 = sr4Var.A();
                                            kz6Var.i = new Rect(i6, (A9 << 4) | (A10 >> 4), A8 + 1, (((A10 & 15) << 8) | sr4Var.A()) + 1);
                                            z3 = true;
                                            break;
                                        } else {
                                            ak7.f("VobsubParser", "Incomplete area command");
                                            break;
                                        }
                                    case 6:
                                        if (sr4Var.a() >= 4) {
                                            kz6Var.j = sr4Var.H();
                                            kz6Var.k = sr4Var.H();
                                            z3 = true;
                                            break;
                                        } else {
                                            ak7.f("VobsubParser", "Incomplete offsets command");
                                            break;
                                        }
                                    default:
                                        yz4.t(A, "Unrecognized command: ", "VobsubParser");
                                        break;
                                }
                                z4 = z6 ? 1 : 0;
                                z5 = z3;
                            }
                            z3 = z6 ? 1 : 0;
                            z4 = z6 ? 1 : 0;
                            z5 = z3;
                        }
                        z2 = z4;
                        if (z) {
                            sr4Var.N(H2);
                        }
                    }
                    if (z) {
                        j4 = j;
                        z4 = z2;
                    } else {
                        if (kz6Var.f != null || !kz6Var.d || !kz6Var.e || (rect = kz6Var.i) == null || kz6Var.j == -1 || kz6Var.k == -1 || rect.width() < 2 || kz6Var.i.height() < 2) {
                            m61Var = null;
                        } else {
                            Rect rect2 = kz6Var.i;
                            int[] iArr2 = new int[rect2.height() * rect2.width()];
                            cb0 cb0Var = new cb0();
                            sr4Var.N(kz6Var.j);
                            cb0Var.k(sr4Var);
                            kz6Var.b(cb0Var, true, rect2, iArr2);
                            sr4Var.N(kz6Var.k);
                            cb0Var.k(sr4Var);
                            kz6Var.b(cb0Var, z2, rect2, iArr2);
                            m61Var = new m61(null, null, null, Bitmap.createBitmap(iArr2, rect2.width(), rect2.height(), Bitmap.Config.ARGB_8888), rect2.top / kz6Var.h, 0, 0, rect2.left / kz6Var.g, 0, Integer.MIN_VALUE, -3.4028235E38f, rect2.width() / kz6Var.g, rect2.height() / kz6Var.h, false, -16777216, Integer.MIN_VALUE, 0.0f, 0);
                        }
                        j2 = kz6Var.c;
                        if (j2 == j) {
                            long j6 = kz6Var.b;
                            if (j6 != j && j2 > j6) {
                                j2 -= j6;
                            }
                            j3 = j2;
                        } else {
                            j3 = j;
                        }
                        if (m61Var == null) {
                            gb5Var = sj2.u(m61Var);
                        } else {
                            qj2 qj2Var = sj2.b;
                            gb5Var = gb5.e;
                        }
                        p61Var = new p61(kz6Var.b, j3, gb5Var);
                    }
                }
            } else {
                ak7.f("VobsubParser", "Skipping SPU (no plane)");
            }
            j = -9223372036854775807L;
            z2 = false;
            if (kz6Var.f != null) {
            }
            m61Var = null;
            j2 = kz6Var.c;
            if (j2 == j) {
            }
            if (m61Var == null) {
            }
            p61Var = new p61(kz6Var.b, j3, gb5Var);
        }
        m01Var.accept(p61Var);
    }

    @Override // wa6
    public final int F() {
        return 2;
    }

    @Override // wa6
    public final void reset() {
    }

    @Override // wa6
    public final /* synthetic */ ma6 t(int i, int i2, byte[] bArr) {
        return rq5.d(this, bArr, i2);
    }
}
