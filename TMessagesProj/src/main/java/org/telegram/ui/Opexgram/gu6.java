package org.telegram.ui.Opexgram;
import org.telegram.tgnet.ConnectionsManager;

public final class gu6 {
    public static final int[] e = {31892, 34236, 39577, 42195, 48118, 51042, 55367, 58893, 63784, 68472, 70749, 76311, 79154, 84390, 87683, 92361, 96236, 102084, 102881, 110507, 110734, 117786, 119615, 126325, 127568, 133589, 136944, 141498, 145311, 150283, 152622, 158308, 161089, 167017};
    public static final gu6[] f = a();
    public final byte a;
    public final int[] b;
    public final ap7[] c;
    public final int d;

    /* JADX WARN: Multi-variable type inference failed */
    public gu6(int i, int[] iArr, ap7... ap7VarArr) {
        this.a = (byte) i;
        this.b = iArr;
        this.c = ap7VarArr;
        ap7 ap7Var = ap7VarArr[0];
        byte b = ap7Var.a;
        int i2 = 0;
        for (fu6 fu6Var : (fu6[]) ap7Var.b) {
            i2 += (fu6Var.b + b) * fu6Var.a;
        }
        this.d = i2;
    }

    public static gu6[] a() {
        int i = 10;
        gu6 gu6Var = new gu6(1, new int[0], new ap7(7, new fu6[]{new fu6(1, 19)}), new ap7(i, new fu6[]{new fu6(1, 16)}), new ap7(13, new fu6[]{new fu6(1, 13)}), new ap7(17, new fu6[]{new fu6(1, 9)}));
        int i2 = 22;
        gu6 gu6Var2 = new gu6(2, new int[]{6, 18}, new ap7(i, new fu6[]{new fu6(1, 34)}), new ap7(16, new fu6[]{new fu6(1, 28)}), new ap7(i2, new fu6[]{new fu6(1, 22)}), new ap7(28, new fu6[]{new fu6(1, 16)}));
        int i3 = 26;
        gu6 gu6Var3 = new gu6(3, new int[]{6, 22}, new ap7(15, new fu6[]{new fu6(1, 55)}), new ap7(i3, new fu6[]{new fu6(1, 44)}), new ap7(18, new fu6[]{new fu6(2, 17)}), new ap7(i2, new fu6[]{new fu6(2, 13)}));
        gu6 gu6Var4 = new gu6(4, new int[]{6, 26}, new ap7(20, new fu6[]{new fu6(1, 80)}), new ap7(18, new fu6[]{new fu6(2, 32)}), new ap7(i3, new fu6[]{new fu6(2, 24)}), new ap7(16, new fu6[]{new fu6(4, 9)}));
        gu6 gu6Var5 = new gu6(5, new int[]{6, 30}, new ap7(i3, new fu6[]{new fu6(1, 108)}), new ap7(24, new fu6[]{new fu6(2, 43)}), new ap7(18, new fu6[]{new fu6(2, 15), new fu6(2, 16)}), new ap7(22, new fu6[]{new fu6(2, 11), new fu6(2, 12)}));
        gu6 gu6Var6 = new gu6(6, new int[]{6, 34}, new ap7(18, new fu6[]{new fu6(2, 68)}), new ap7(16, new fu6[]{new fu6(4, 27)}), new ap7(24, new fu6[]{new fu6(4, 19)}), new ap7(28, new fu6[]{new fu6(4, 15)}));
        gu6 gu6Var7 = new gu6(7, new int[]{6, 22, 38}, new ap7(20, new fu6[]{new fu6(2, 78)}), new ap7(18, new fu6[]{new fu6(4, 31)}), new ap7(18, new fu6[]{new fu6(2, 14), new fu6(4, 15)}), new ap7(26, new fu6[]{new fu6(4, 13), new fu6(1, 14)}));
        int i4 = 22;
        gu6 gu6Var8 = new gu6(8, new int[]{6, 24, 42}, new ap7(24, new fu6[]{new fu6(2, 97)}), new ap7(i4, new fu6[]{new fu6(2, 38), new fu6(2, 39)}), new ap7(i4, new fu6[]{new fu6(4, 18), new fu6(2, 19)}), new ap7(26, new fu6[]{new fu6(4, 14), new fu6(2, 15)}));
        gu6 gu6Var9 = new gu6(9, new int[]{6, 26, 46}, new ap7(30, new fu6[]{new fu6(2, 116)}), new ap7(22, new fu6[]{new fu6(3, 36), new fu6(2, 37)}), new ap7(20, new fu6[]{new fu6(4, 16), new fu6(4, 17)}), new ap7(24, new fu6[]{new fu6(4, 12), new fu6(4, 13)}));
        gu6 gu6Var10 = new gu6(10, new int[]{6, 28, 50}, new ap7(18, new fu6[]{new fu6(2, 68), new fu6(2, 69)}), new ap7(26, new fu6[]{new fu6(4, 43), new fu6(1, 44)}), new ap7(24, new fu6[]{new fu6(6, 19), new fu6(2, 20)}), new ap7(28, new fu6[]{new fu6(6, 15), new fu6(2, 16)}));
        gu6 gu6Var11 = new gu6(11, new int[]{6, 30, 54}, new ap7(20, new fu6[]{new fu6(4, 81)}), new ap7(30, new fu6[]{new fu6(1, 50), new fu6(4, 51)}), new ap7(28, new fu6[]{new fu6(4, 22), new fu6(4, 23)}), new ap7(24, new fu6[]{new fu6(3, 12), new fu6(8, 13)}));
        gu6 gu6Var12 = new gu6(12, new int[]{6, 32, 58}, new ap7(24, new fu6[]{new fu6(2, 92), new fu6(2, 93)}), new ap7(22, new fu6[]{new fu6(6, 36), new fu6(2, 37)}), new ap7(26, new fu6[]{new fu6(4, 20), new fu6(6, 21)}), new ap7(28, new fu6[]{new fu6(7, 14), new fu6(4, 15)}));
        gu6 gu6Var13 = new gu6(13, new int[]{6, 34, 62}, new ap7(26, new fu6[]{new fu6(4, 107)}), new ap7(22, new fu6[]{new fu6(8, 37), new fu6(1, 38)}), new ap7(24, new fu6[]{new fu6(8, 20), new fu6(4, 21)}), new ap7(22, new fu6[]{new fu6(12, 11), new fu6(4, 12)}));
        gu6 gu6Var14 = new gu6(14, new int[]{6, 26, 46, 66}, new ap7(30, new fu6[]{new fu6(3, 115), new fu6(1, 116)}), new ap7(24, new fu6[]{new fu6(4, 40), new fu6(5, 41)}), new ap7(20, new fu6[]{new fu6(11, 16), new fu6(5, 17)}), new ap7(24, new fu6[]{new fu6(11, 12), new fu6(5, 13)}));
        gu6 gu6Var15 = new gu6(15, new int[]{6, 26, 48, 70}, new ap7(22, new fu6[]{new fu6(5, 87), new fu6(1, 88)}), new ap7(24, new fu6[]{new fu6(5, 41), new fu6(5, 42)}), new ap7(30, new fu6[]{new fu6(5, 24), new fu6(7, 25)}), new ap7(24, new fu6[]{new fu6(11, 12), new fu6(7, 13)}));
        gu6 gu6Var16 = new gu6(16, new int[]{6, 26, 50, 74}, new ap7(24, new fu6[]{new fu6(5, 98), new fu6(1, 99)}), new ap7(28, new fu6[]{new fu6(7, 45), new fu6(3, 46)}), new ap7(24, new fu6[]{new fu6(15, 19), new fu6(2, 20)}), new ap7(30, new fu6[]{new fu6(3, 15), new fu6(13, 16)}));
        gu6 gu6Var17 = new gu6(17, new int[]{6, 30, 54, 78}, new ap7(28, new fu6[]{new fu6(1, 107), new fu6(5, 108)}), new ap7(28, new fu6[]{new fu6(10, 46), new fu6(1, 47)}), new ap7(28, new fu6[]{new fu6(1, 22), new fu6(15, 23)}), new ap7(28, new fu6[]{new fu6(2, 14), new fu6(17, 15)}));
        gu6 gu6Var18 = new gu6(18, new int[]{6, 30, 56, 82}, new ap7(30, new fu6[]{new fu6(5, 120), new fu6(1, 121)}), new ap7(26, new fu6[]{new fu6(9, 43), new fu6(4, 44)}), new ap7(28, new fu6[]{new fu6(17, 22), new fu6(1, 23)}), new ap7(28, new fu6[]{new fu6(2, 14), new fu6(19, 15)}));
        gu6 gu6Var19 = new gu6(19, new int[]{6, 30, 58, 86}, new ap7(28, new fu6[]{new fu6(3, 113), new fu6(4, 114)}), new ap7(26, new fu6[]{new fu6(3, 44), new fu6(11, 45)}), new ap7(26, new fu6[]{new fu6(17, 21), new fu6(4, 22)}), new ap7(26, new fu6[]{new fu6(9, 13), new fu6(16, 14)}));
        int i5 = 28;
        gu6 gu6Var20 = new gu6(20, new int[]{6, 34, 62, 90}, new ap7(28, new fu6[]{new fu6(3, 107), new fu6(5, 108)}), new ap7(26, new fu6[]{new fu6(3, 41), new fu6(13, 42)}), new ap7(30, new fu6[]{new fu6(15, 24), new fu6(5, 25)}), new ap7(i5, new fu6[]{new fu6(15, 15), new fu6(10, 16)}));
        gu6 gu6Var21 = new gu6(21, new int[]{6, 28, 50, 72, 94}, new ap7(i5, new fu6[]{new fu6(4, 116), new fu6(4, 117)}), new ap7(26, new fu6[]{new fu6(17, 42)}), new ap7(28, new fu6[]{new fu6(17, 22), new fu6(6, 23)}), new ap7(30, new fu6[]{new fu6(19, 16), new fu6(6, 17)}));
        int i6 = 28;
        int i7 = 28;
        return new gu6[]{gu6Var, gu6Var2, gu6Var3, gu6Var4, gu6Var5, gu6Var6, gu6Var7, gu6Var8, gu6Var9, gu6Var10, gu6Var11, gu6Var12, gu6Var13, gu6Var14, gu6Var15, gu6Var16, gu6Var17, gu6Var18, gu6Var19, gu6Var20, gu6Var21, new gu6(22, new int[]{6, 26, 50, 74, 98}, new ap7(i6, new fu6[]{new fu6(2, 111), new fu6(7, 112)}), new ap7(i6, new fu6[]{new fu6(17, 46)}), new ap7(30, new fu6[]{new fu6(7, 24), new fu6(16, 25)}), new ap7(24, new fu6[]{new fu6(34, 13)})), new gu6(23, new int[]{6, 30, 54, 78, 102}, new ap7(30, new fu6[]{new fu6(4, 121), new fu6(5, 122)}), new ap7(28, new fu6[]{new fu6(4, 47), new fu6(14, 48)}), new ap7(30, new fu6[]{new fu6(11, 24), new fu6(14, 25)}), new ap7(30, new fu6[]{new fu6(16, 15), new fu6(14, 16)})), new gu6(24, new int[]{6, 28, 54, 80, 106}, new ap7(30, new fu6[]{new fu6(6, 117), new fu6(4, 118)}), new ap7(28, new fu6[]{new fu6(6, 45), new fu6(14, 46)}), new ap7(30, new fu6[]{new fu6(11, 24), new fu6(16, 25)}), new ap7(30, new fu6[]{new fu6(30, 16), new fu6(2, 17)})), new gu6(25, new int[]{6, 32, 58, 84, 110}, new ap7(26, new fu6[]{new fu6(8, 106), new fu6(4, 107)}), new ap7(28, new fu6[]{new fu6(8, 47), new fu6(13, 48)}), new ap7(30, new fu6[]{new fu6(7, 24), new fu6(22, 25)}), new ap7(30, new fu6[]{new fu6(22, 15), new fu6(13, 16)})), new gu6(26, new int[]{6, 30, 58, 86, 114}, new ap7(i7, new fu6[]{new fu6(10, 114), new fu6(2, 115)}), new ap7(i7, new fu6[]{new fu6(19, 46), new fu6(4, 47)}), new ap7(28, new fu6[]{new fu6(28, 22), new fu6(6, 23)}), new ap7(30, new fu6[]{new fu6(33, 16), new fu6(4, 17)})), new gu6(27, new int[]{6, 34, 62, 90, 118}, new ap7(30, new fu6[]{new fu6(8, 122), new fu6(4, 123)}), new ap7(28, new fu6[]{new fu6(22, 45), new fu6(3, 46)}), new ap7(30, new fu6[]{new fu6(8, 23), new fu6(26, 24)}), new ap7(30, new fu6[]{new fu6(12, 15), new fu6(28, 16)})), new gu6(28, new int[]{6, 26, 50, 74, 98, 122}, new ap7(30, new fu6[]{new fu6(3, 117), new fu6(10, 118)}), new ap7(28, new fu6[]{new fu6(3, 45), new fu6(23, 46)}), new ap7(30, new fu6[]{new fu6(4, 24), new fu6(31, 25)}), new ap7(30, new fu6[]{new fu6(11, 15), new fu6(31, 16)})), new gu6(29, new int[]{6, 30, 54, 78, 102, 126}, new ap7(30, new fu6[]{new fu6(7, 116), new fu6(7, 117)}), new ap7(28, new fu6[]{new fu6(21, 45), new fu6(7, 46)}), new ap7(30, new fu6[]{new fu6(1, 23), new fu6(37, 24)}), new ap7(30, new fu6[]{new fu6(19, 15), new fu6(26, 16)})), new gu6(30, new int[]{6, 26, 52, 78, 104, 130}, new ap7(30, new fu6[]{new fu6(5, 115), new fu6(10, 116)}), new ap7(28, new fu6[]{new fu6(19, 47), new fu6(10, 48)}), new ap7(30, new fu6[]{new fu6(15, 24), new fu6(25, 25)}), new ap7(30, new fu6[]{new fu6(23, 15), new fu6(25, 16)})), new gu6(31, new int[]{6, 30, 56, 82, 108, 134}, new ap7(30, new fu6[]{new fu6(13, 115), new fu6(3, 116)}), new ap7(28, new fu6[]{new fu6(2, 46), new fu6(29, 47)}), new ap7(30, new fu6[]{new fu6(42, 24), new fu6(1, 25)}), new ap7(30, new fu6[]{new fu6(23, 15), new fu6(28, 16)})), new gu6(32, new int[]{6, 34, 60, 86, 112, 138}, new ap7(30, new fu6[]{new fu6(17, 115)}), new ap7(28, new fu6[]{new fu6(10, 46), new fu6(23, 47)}), new ap7(30, new fu6[]{new fu6(10, 24), new fu6(35, 25)}), new ap7(30, new fu6[]{new fu6(19, 15), new fu6(35, 16)})), new gu6(33, new int[]{6, 30, 58, 86, 114, 142}, new ap7(30, new fu6[]{new fu6(17, 115), new fu6(1, 116)}), new ap7(28, new fu6[]{new fu6(14, 46), new fu6(21, 47)}), new ap7(30, new fu6[]{new fu6(29, 24), new fu6(19, 25)}), new ap7(30, new fu6[]{new fu6(11, 15), new fu6(46, 16)})), new gu6(34, new int[]{6, 34, 62, 90, 118, 146}, new ap7(30, new fu6[]{new fu6(13, 115), new fu6(6, 116)}), new ap7(28, new fu6[]{new fu6(14, 46), new fu6(23, 47)}), new ap7(30, new fu6[]{new fu6(44, 24), new fu6(7, 25)}), new ap7(30, new fu6[]{new fu6(59, 16), new fu6(1, 17)})), new gu6(35, new int[]{6, 30, 54, 78, 102, 126, 150}, new ap7(30, new fu6[]{new fu6(12, 121), new fu6(7, 122)}), new ap7(28, new fu6[]{new fu6(12, 47), new fu6(26, 48)}), new ap7(30, new fu6[]{new fu6(39, 24), new fu6(14, 25)}), new ap7(30, new fu6[]{new fu6(22, 15), new fu6(41, 16)})), new gu6(36, new int[]{6, 24, 50, 76, 102, ConnectionsManager.RequestFlagNeedQuickAck, 154}, new ap7(30, new fu6[]{new fu6(6, 121), new fu6(14, 122)}), new ap7(28, new fu6[]{new fu6(6, 47), new fu6(34, 48)}), new ap7(30, new fu6[]{new fu6(46, 24), new fu6(10, 25)}), new ap7(30, new fu6[]{new fu6(2, 15), new fu6(64, 16)})), new gu6(37, new int[]{6, 28, 54, 80, 106, 132, 158}, new ap7(30, new fu6[]{new fu6(17, 122), new fu6(4, 123)}), new ap7(28, new fu6[]{new fu6(29, 46), new fu6(14, 47)}), new ap7(30, new fu6[]{new fu6(49, 24), new fu6(10, 25)}), new ap7(30, new fu6[]{new fu6(24, 15), new fu6(46, 16)})), new gu6(38, new int[]{6, 32, 58, 84, 110, 136, 162}, new ap7(30, new fu6[]{new fu6(4, 122), new fu6(18, 123)}), new ap7(28, new fu6[]{new fu6(13, 46), new fu6(32, 47)}), new ap7(30, new fu6[]{new fu6(48, 24), new fu6(14, 25)}), new ap7(30, new fu6[]{new fu6(42, 15), new fu6(32, 16)})), new gu6(39, new int[]{6, 26, 54, 82, 110, 138, 166}, new ap7(30, new fu6[]{new fu6(20, 117), new fu6(4, 118)}), new ap7(28, new fu6[]{new fu6(40, 47), new fu6(7, 48)}), new ap7(30, new fu6[]{new fu6(43, 24), new fu6(22, 25)}), new ap7(30, new fu6[]{new fu6(10, 15), new fu6(67, 16)})), new gu6(40, new int[]{6, 30, 58, 86, 114, 142, 170}, new ap7(30, new fu6[]{new fu6(19, 118), new fu6(6, 119)}), new ap7(28, new fu6[]{new fu6(18, 47), new fu6(31, 48)}), new ap7(30, new fu6[]{new fu6(34, 24), new fu6(34, 25)}), new ap7(30, new fu6[]{new fu6(20, 15), new fu6(61, 16)}))};
    }

    public static gu6 b(int i) {
        int i2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        int i3 = 0;
        for (int i4 = 0; i4 < 34; i4++) {
            int i5 = e[i4];
            if (i5 == i) {
                return c(i4 + 7);
            }
            int bitCount = Integer.bitCount(i5 ^ i);
            if (bitCount < i2) {
                i3 = i4 + 7;
                i2 = bitCount;
            }
        }
        if (i2 <= 3) {
            return c(i3);
        }
        return null;
    }

    public static gu6 c(int i) {
        if (i >= 1 && i <= 40) {
            return f[i - 1];
        }
        eu4.f();
        return null;
    }

    public final String toString() {
        return String.valueOf((int) this.a);
    }
}
