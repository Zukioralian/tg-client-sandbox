package org.telegram.ui.Opexgram;
import android.graphics.Bitmap;
import android.graphics.Color;

public abstract class gy8 {
    public static int a(Bitmap bitmap) {
        int i;
        int i2;
        int[] iArr = new int[2304];
        bitmap.getPixels(iArr, 0, 48, 0, 0, 48, 48);
        double[] dArr = new double[24];
        double[] dArr2 = new double[24];
        double[] dArr3 = new double[24];
        double[] dArr4 = new double[24];
        int i3 = 0;
        int i4 = 0;
        while (i4 < 2304) {
            int i5 = iArr[i4];
            if ((i5 >>> 24) >= 128) {
                double[] n = kw3.n(i5);
                double d = n[i3];
                if (d >= 18.0d && d <= 88.0d) {
                    double d2 = n[1];
                    double d3 = d2 * d2;
                    if (d3 >= 36.0d) {
                        int min = Math.min(23, (int) (n[2] / 15.0d));
                        dArr[min] = dArr[min] + d3;
                        i = i3;
                        i2 = i4;
                        dArr2[min] = (Color.red(i5) * d3) + dArr2[min];
                        dArr3[min] = (Color.green(i5) * d3) + dArr3[min];
                        dArr4[min] = (Color.blue(i5) * d3) + dArr4[min];
                        i4 = i2 + 1;
                        i3 = i;
                    }
                }
            }
            i = i3;
            i2 = i4;
            i4 = i2 + 1;
            i3 = i;
        }
        int i6 = i3;
        int i7 = -1;
        for (int i8 = i6; i8 < 24; i8++) {
            double d4 = dArr[i8];
            if (d4 > 0.0d && (i7 < 0 || d4 > dArr[i7])) {
                i7 = i8;
            }
        }
        if (i7 < 0) {
            return i6;
        }
        double d5 = dArr[i7];
        return Color.rgb(Math.max(i6, Math.min(255, (int) Math.round(dArr2[i7] / d5))), Math.max(i6, Math.min(255, (int) Math.round(dArr3[i7] / d5))), Math.max(i6, Math.min(255, (int) Math.round(dArr4[i7] / d5))));
    }
}
