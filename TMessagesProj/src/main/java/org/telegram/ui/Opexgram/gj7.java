package org.telegram.ui.Opexgram;

public abstract class gj7 {
    public static final int[] a = {4, 6, 6, 8, 8, 8, 8, 8, 8, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12};

    public static void a(rx rxVar, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3 += 2) {
            int i4 = i - i3;
            int i5 = i4;
            while (true) {
                int i6 = i + i3;
                if (i5 <= i6) {
                    rxVar.c(i5, i4);
                    rxVar.c(i5, i6);
                    rxVar.c(i4, i5);
                    rxVar.c(i6, i5);
                    i5++;
                }
            }
        }
        int i7 = i - i2;
        rxVar.c(i7, i7);
        int i8 = i7 + 1;
        rxVar.c(i8, i7);
        rxVar.c(i7, i8);
        int i9 = i + i2;
        rxVar.c(i9, i7);
        rxVar.c(i9, i8);
        rxVar.c(i9, i9 - 1);
    }

    public static qx b(qx qxVar, int i, int i2) {
        x52 x52Var;
        int i3 = qxVar.b / i2;
        if (i2 == 4) {
            x52Var = x52.k;
        } else if (i2 == 6) {
            x52Var = x52.j;
        } else if (i2 == 8) {
            x52Var = x52.m;
        } else if (i2 == 10) {
            x52Var = x52.i;
        } else {
            if (i2 != 12) {
                bq2.j(rq5.o(i2, "Unsupported word size "));
                return null;
            }
            x52Var = x52.h;
        }
        pr1 pr1Var = new pr1(x52Var);
        int i4 = i / i2;
        int[] iArr = new int[i4];
        int i5 = qxVar.b / i2;
        for (int i6 = 0; i6 < i5; i6++) {
            int i7 = 0;
            for (int i8 = 0; i8 < i2; i8++) {
                i7 |= qxVar.d((i6 * i2) + i8) ? 1 << ((i2 - i8) - 1) : 0;
            }
            iArr[i6] = i7;
        }
        pr1Var.E(i4 - i3, iArr);
        qx qxVar2 = new qx();
        qxVar2.b(0, i % i2);
        for (int i9 = 0; i9 < i4; i9++) {
            qxVar2.b(iArr[i9], i2);
        }
        return qxVar2;
    }

    public static qx c(qx qxVar, int i) {
        qx qxVar2 = new qx();
        int i2 = qxVar.b;
        int i3 = (1 << i) - 2;
        int i4 = 0;
        while (i4 < i2) {
            int i5 = 0;
            for (int i6 = 0; i6 < i; i6++) {
                int i7 = i4 + i6;
                if (i7 >= i2 || qxVar.d(i7)) {
                    i5 |= 1 << ((i - 1) - i6);
                }
            }
            int i8 = i5 & i3;
            if (i8 == i3) {
                qxVar2.b(i8, i);
            } else if (i8 == 0) {
                qxVar2.b(i5 | 1, i);
            } else {
                qxVar2.b(i5, i);
                i4 += i;
            }
            i4--;
            i4 += i;
        }
        return qxVar2;
    }
}
