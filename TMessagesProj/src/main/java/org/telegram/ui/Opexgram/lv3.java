package org.telegram.ui.Opexgram;

public final class lv3 {
    public final uv3 a;
    public final int b;
    public final int c;
    public final byte d;
    public final lv3 e;
    public final int f;

    /* JADX WARN: Multi-variable type inference failed */
    public lv3(ax1 ax1Var, uv3 uv3Var, int i, int i2, int i3, lv3 lv3Var, gu6 gu6Var) {
        this.a = uv3Var;
        this.b = i;
        uv3 uv3Var2 = uv3.h;
        int i4 = (uv3Var == uv3Var2 || lv3Var == null) ? i2 : lv3Var.c;
        this.c = i4;
        this.d = (byte) i3;
        this.e = lv3Var;
        boolean z = false;
        int i5 = lv3Var != null ? lv3Var.f : 0;
        if ((uv3Var == uv3Var2 && lv3Var == null && i4 != 0) || (lv3Var != null && i4 != lv3Var.c)) {
            z = true;
        }
        i5 = (lv3Var == null || uv3Var != lv3Var.a || z) ? i5 + uv3Var.a(gu6Var) + 4 : i5;
        int ordinal = uv3Var.ordinal();
        if (ordinal != 1) {
            if (ordinal == 2) {
                i5 += i3 != 1 ? 11 : 6;
            } else if (ordinal == 4) {
                i5 += ((String) ax1Var.b).substring(i, i3 + i).getBytes(((om1) ax1Var.c).a[i2].charset()).length << 3;
                if (z) {
                    i5 += 12;
                }
            } else if (ordinal == 6) {
                i5 += 13;
            }
        } else {
            i5 += i3 != 1 ? i3 == 2 ? 7 : 10 : 4;
        }
        this.f = i5;
    }
}
