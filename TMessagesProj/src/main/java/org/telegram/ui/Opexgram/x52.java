package org.telegram.ui.Opexgram;
import org.scilab.forge.jlatexmath.FontInfo;
import org.telegram.tgnet.ConnectionsManager;

public final class x52 {
    public static final x52 h = new x52(4201, 4096, 1);
    public static final x52 i = new x52(1033, ConnectionsManager.RequestFlagDoNotWaitFloodWait, 1);
    public static final x52 j = new x52(67, 64, 1);
    public static final x52 k = new x52(19, 16, 1);
    public static final x52 l = new x52(285, FontInfo.NUMBER_OF_CHAR_CODES, 0);
    public static final x52 m = new x52(301, FontInfo.NUMBER_OF_CHAR_CODES, 1);
    public final int[] a;
    public final int[] b;
    public final y52 c;
    public final y52 d;
    public final short e;
    public final short f;
    public final boolean g;

    /* JADX WARN: Multi-variable type inference failed */
    public x52(int i2, int i3, int i4) {
        this.f = (short) i2;
        this.e = (short) i3;
        this.g = i4 != 0;
        this.a = new int[i3];
        this.b = new int[i3];
        int i5 = 1;
        for (int i6 = 0; i6 < i3; i6++) {
            this.a[i6] = i5;
            i5 <<= 1;
            if (i5 >= i3) {
                i5 = (i5 ^ i2) & (i3 - 1);
            }
        }
        for (int i7 = 0; i7 < i3 - 1; i7++) {
            this.b[this.a[i7]] = i7;
        }
        this.c = new y52(this, new int[]{0});
        this.d = new y52(this, new int[]{1});
    }

    public final y52 a(int i2, int i3) {
        if (i2 < 0) {
            eu4.f();
            return null;
        }
        if (i3 == 0) {
            return this.c;
        }
        int[] iArr = new int[i2 + 1];
        iArr[0] = i3;
        return new y52(this, iArr);
    }

    public final int b(int i2) {
        if (i2 == 0) {
            throw new ArithmeticException();
        }
        return this.a[(this.e - this.b[i2]) - 1];
    }

    public final int c(int i2, int i3) {
        if (i2 == 0 || i3 == 0) {
            return 0;
        }
        int[] iArr = this.b;
        return this.a[(iArr[i2] + iArr[i3]) % (this.e - 1)];
    }

    public final String toString() {
        return "GF(0x" + Integer.toHexString(this.f) + ',' + ((int) this.e) + ')';
    }
}
