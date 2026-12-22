package org.telegram.ui.Opexgram;
import androidx.car.app.navigation.model.Maneuver;
import org.scilab.forge.jlatexmath.FontInfo;
import org.telegram.tgnet.ConnectionsManager;

public abstract class ln8 {
    public static boolean a(sr4 sr4Var, jy1 jy1Var, int i, hy1 hy1Var) {
        long C = sr4Var.C();
        long j = C >>> 16;
        if (j != i) {
            return false;
        }
        boolean z = (j & 1) == 1;
        int i2 = (int) ((C >> 12) & 15);
        int i3 = (int) ((C >> 8) & 15);
        int i4 = (int) ((C >> 4) & 15);
        int i5 = (int) ((C >> 1) & 7);
        boolean z2 = (C & 1) == 1;
        if (i4 <= 7) {
            if (i4 != jy1Var.g - 1) {
                return false;
            }
        } else if (i4 > 10 || jy1Var.g != 2) {
            return false;
        }
        if ((i5 != 0 && i5 != jy1Var.i) || z2) {
            return false;
        }
        try {
            long I = sr4Var.I();
            if (!z) {
                I *= jy1Var.b;
            }
            long j2 = jy1Var.j;
            if (j2 != 0 && I > j2) {
                return false;
            }
            hy1Var.a = I;
            int b = b(sr4Var, i2);
            long j3 = jy1Var.j;
            boolean z3 = j3 == 0 || I + ((long) b) >= j3;
            if (b == -1) {
                return false;
            }
            if ((!z3 && b < jy1Var.a) || b > jy1Var.b) {
                return false;
            }
            int i6 = jy1Var.e;
            if (i3 != 0) {
                if (i3 <= 11) {
                    if (i3 != jy1Var.f) {
                        return false;
                    }
                } else if (i3 != 12) {
                    if (i3 > 14) {
                        return false;
                    }
                    int H = sr4Var.H();
                    if (i3 == 14) {
                        H *= 10;
                    }
                    if (H != i6) {
                        return false;
                    }
                } else if (sr4Var.A() * 1000 != i6) {
                    return false;
                }
            }
            int A = sr4Var.A();
            int i7 = sr4Var.b;
            byte[] bArr = sr4Var.a;
            int i8 = i7 - 1;
            int i9 = 0;
            for (int i10 = sr4Var.b; i10 < i8; i10++) {
                i9 = et6.l[i9 ^ (bArr[i10] & 255)];
            }
            String str = et6.a;
            if (A != i9) {
                return false;
            }
            if (sr4Var.a() != 0) {
                int j4 = sr4Var.j();
                if ((j4 & ConnectionsManager.RequestFlagNeedQuickAck) != 0) {
                    return false;
                }
                int i11 = (j4 & 126) >> 1;
                if ((i11 >= 2 && i11 <= 7) || (i11 >= 13 && i11 <= 31)) {
                    ak7.e("FlacFrameReader", "Ignoring frame where first subframe has a reserved type: " + i11);
                    return false;
                }
            }
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public static int b(sr4 sr4Var, int i) {
        switch (i) {
            case 1:
                return 192;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i - 2);
            case 6:
                return sr4Var.A() + 1;
            case 7:
                return sr4Var.H() + 1;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                return FontInfo.NUMBER_OF_CHAR_CODES << (i - 8);
            default:
                return -1;
        }
    }
}
