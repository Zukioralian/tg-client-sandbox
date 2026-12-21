package org.telegram.ui.Opexgram;

public abstract class lv7 {
    public static final int a(ri riVar, Object obj, int i) {
        int i2 = riVar.c;
        if (i2 == 0) {
            return -1;
        }
        try {
            int b = jq6.b(i2, i, riVar.a);
            if (b < 0 || em2.a(obj, riVar.b[b])) {
                return b;
            }
            int i3 = b + 1;
            while (i3 < i2 && riVar.a[i3] == i) {
                if (em2.a(obj, riVar.b[i3])) {
                    return i3;
                }
                i3++;
            }
            for (int i4 = b - 1; i4 >= 0 && riVar.a[i4] == i; i4--) {
                if (em2.a(obj, riVar.b[i4])) {
                    return i4;
                }
            }
            return ~i3;
        } catch (IndexOutOfBoundsException unused) {
            za.c();
            return 0;
        }
    }
}
