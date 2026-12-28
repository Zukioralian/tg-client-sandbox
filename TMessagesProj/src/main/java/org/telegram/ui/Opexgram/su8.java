package org.telegram.ui.Opexgram;
import java.util.List;

public abstract class su8 {
    public static long[] a(b43 b43Var) {
        if (b43Var == null) {
            return null;
        }
        List list = b43Var.a;
        if (!b43Var.a()) {
            return null;
        }
        int size = list.size();
        long[] jArr = new long[size];
        int i = b43Var.f;
        long j = 0;
        long j2 = i > 0 ? i * 1000 : 0L;
        int i2 = size - 1;
        long j3 = Long.MIN_VALUE;
        while (i2 >= 0) {
            a43 a43Var = (a43) list.get(i2);
            long j4 = a43Var.a;
            if (j3 > j4) {
                j = j3;
            }
            long j5 = a43Var.b;
            if (j5 <= j4) {
                j5 = j > j4 ? j : j2 > j4 ? j2 : 5000 + j4;
            }
            jArr[i2] = Math.max(j5, 400 + j4);
            i2--;
            j3 = j4;
        }
        return jArr;
    }

    public static void b(a43 a43Var, long j, int[] iArr, int i, long[] jArr) {
        int i2;
        long j2 = a43Var.a;
        long max = Math.max(1 + j2, j);
        long[] jArr2 = a43Var.d;
        int i3 = 0;
        jArr[0] = j2;
        jArr[i] = max;
        while (i3 < i) {
            i2 = i;
            if (jArr2 != null) {
                for (int next = i3 + 1; next < i && next < jArr2.length; next++) {
                    long j3 = jArr2[next];
                    if (j3 > jArr[i3] && j3 < max) {
                        i2 = next;
                        break;
                    }
                }
            }
            long j4 = jArr[i3];
            long end = i2 == i ? max : jArr2[i2];
            jArr[i2] = end;
            float f = 0.0f;
            float f2 = 0.0f;
            for (int i4 = i3; i4 < i2; i4++) {
                int i5 = i4 << 1;
                f2 += (iArr[i5 + 1] - iArr[i5]) + 0.6f;
            }
            while (i3 < i2 - 1) {
                int i6 = i3 << 1;
                f += (iArr[i6 + 1] - iArr[i6]) + 0.6f;
                i3++;
                jArr[i3] = ((long) ((f / f2) * (end - j4))) + j4;
            }
            i3 = i2;
        }
    }
}
