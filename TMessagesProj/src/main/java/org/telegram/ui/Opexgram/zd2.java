package org.telegram.ui.Opexgram;

import java.lang.reflect.Array;

/* loaded from: classes.dex */
public abstract class zd2 {
    public static final double[][] b;
    public static final double d;
    public static final double e;
    public static final double f;
    public static final double g;
    public static final double h;
    public static final double i;
    public static final double[] j;
    public static final double k;
    public static final double l;
    public static final double[][] n;
    public static final double[][] a = {new double[]{0.41233895d, 0.35762064d, 0.18051042d}, new double[]{0.2126d, 0.7152d, 0.0722d}, new double[]{0.01932141d, 0.11916382d, 0.95034478d}};
    public static final double[] c = {0.2126d, 0.7152d, 0.0722d};
    public static final double[][] m = (double[][]) Array.newInstance((Class<?>) Double.TYPE, 3, 3);
    public static final double[] o = new double[255];

    static {
        double[][] dArr = {new double[]{0.401288d, 0.650173d, -0.051461d}, new double[]{-0.250268d, 1.204414d, 0.045854d}, new double[]{-0.002079d, 0.048952d, 0.953127d}};
        b = dArr;
        double[] dArr2 = {95.047d, 100.0d, 108.883d};
        double m2 = m(50.0d);
        double d2 = (63.66197723675813d * m2) / 100.0d;
        double d3 = dArr2[0];
        double[] dArr3 = dArr[0];
        double d4 = dArr3[0] * d3;
        double d5 = dArr2[1];
        double d6 = (dArr3[1] * d5) + d4;
        double d7 = dArr2[2];
        double d8 = (dArr3[2] * d7) + d6;
        double[] dArr4 = dArr[1];
        double d9 = (dArr4[2] * d7) + (dArr4[1] * d5) + (dArr4[0] * d3);
        double[] dArr5 = dArr[2];
        double d10 = (d7 * dArr5[2]) + (d5 * dArr5[1]) + (d3 * dArr5[0]);
        h = 0.69d;
        double max = Math.max(0.0d, Math.min(1.0d, (1.0d - (Math.exp(((-d2) - 42.0d) / 92.0d) * 0.2777777777777778d)) * 1.0d));
        i = 1.0d;
        double[] dArr6 = {(((100.0d / d8) * max) + 1.0d) - max, (((100.0d / d9) * max) + 1.0d) - max, (((100.0d / d10) * max) + 1.0d) - max};
        j = dArr6;
        double d11 = 5.0d * d2;
        double d12 = 1.0d / (d11 + 1.0d);
        double d13 = d12 * d12 * d12 * d12;
        double d14 = 1.0d - d13;
        double cbrt = (Math.cbrt(d11) * 0.1d * d14 * d14) + (d13 * d2);
        k = cbrt;
        double d15 = m2 / dArr2[1];
        d = d15;
        l = Math.sqrt(d15) + 1.48d;
        double pow = 0.725d / Math.pow(d15, 0.2d);
        f = pow;
        g = pow;
        double pow2 = Math.pow(((dArr6[0] * cbrt) * d8) / 100.0d, 0.42d);
        double pow3 = Math.pow(((dArr6[1] * cbrt) * d9) / 100.0d, 0.42d);
        double pow4 = Math.pow(((cbrt * dArr6[2]) * d10) / 100.0d, 0.42d);
        e = ((((400.0d * pow4) / (pow4 + 27.13d)) * 0.05d) + (((pow2 * 400.0d) / (pow2 + 27.13d)) * 2.0d) + ((pow3 * 400.0d) / (pow3 + 27.13d))) * pow;
        for (int i2 = 0; i2 < 3; i2++) {
            for (int i3 = 0; i3 < 3; i3++) {
                double d16 = 0.0d;
                for (int i4 = 0; i4 < 3; i4++) {
                    d16 += b[i2][i4] * a[i4][i3];
                }
                m[i2][i3] = (k / 100.0d) * j[i2] * d16;
            }
        }
        double[][] dArr7 = m;
        double[] dArr8 = dArr7[0];
        double d17 = dArr8[0];
        double[] dArr9 = dArr7[1];
        double d18 = dArr9[1];
        double[] dArr10 = dArr7[2];
        double d19 = dArr10[2];
        double d20 = dArr9[2];
        double d21 = dArr10[1];
        double d22 = (d18 * d19) - (d20 * d21);
        double d23 = dArr8[1];
        double d24 = dArr9[0];
        double d25 = d24 * d19;
        double d26 = dArr10[0];
        double d27 = d20 * d26;
        double d28 = dArr8[2];
        double d29 = (d24 * d21) - (d18 * d26);
        double d30 = (d29 * d28) + ((d22 * d17) - ((d25 - d27) * d23));
        n = new double[][]{new double[]{d22 / d30, ((d28 * d21) - (d23 * d19)) / d30, ((d23 * d20) - (d28 * d18)) / d30}, new double[]{(d27 - d25) / d30, ((d19 * d17) - (d28 * d26)) / d30, ((d28 * d24) - (d20 * d17)) / d30}, new double[]{d29 / d30, ((d26 * d23) - (d21 * d17)) / d30, ((d17 * d18) - (d23 * d24)) / d30}};
        int i5 = 0;
        while (true) {
            double[] dArr11 = o;
            if (i5 >= dArr11.length) {
                return;
            }
            dArr11[i5] = i((i5 + 0.5d) / 255.0d);
            i5++;
        }
    }

    public static boolean a(double d2) {
        return 0.0d <= d2 && d2 <= 100.0d;
    }

    public static double b(double d2) {
        double pow = Math.pow(Math.abs(d2), 0.42d);
        return ((Math.signum(d2) * 400.0d) * pow) / (pow + 27.13d);
    }

    public static int c(double d2) {
        return Math.max(0, Math.min(255, (int) Math.round(l(d2))));
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x01da, code lost:
    
        r2 = r4[0];
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x01e3, code lost:
    
        if (r2 > 100.01d) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x01e9, code lost:
    
        if (r4[r50] > 100.01d) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x01ef, code lost:
    
        if (r4[r40] > 100.01d) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x01f1, code lost:
    
        r0 = k(c(r2), c(r4[r50]), c(r4[r40]));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int d(int r50, int r51) {
        /*
            Method dump skipped, instructions count: 1004
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Opexgram.zd2.d(int, int):int");
    }

    public static double[] e(int i2) {
        double i3 = i(((i2 >> 16) & 255) / 255.0d);
        double i4 = i(((i2 >> 8) & 255) / 255.0d);
        double i5 = i((i2 & 255) / 255.0d);
        double[][] dArr = a;
        double[] dArr2 = dArr[0];
        double d2 = (dArr2[2] * i5) + (dArr2[1] * i4) + (dArr2[0] * i3);
        double[] dArr3 = dArr[1];
        double d3 = (dArr3[2] * i5) + (dArr3[1] * i4) + (dArr3[0] * i3);
        double[] dArr4 = dArr[2];
        double d4 = (dArr4[2] * i5) + (dArr4[1] * i4) + (dArr4[0] * i3);
        double[] dArr5 = j;
        double d5 = dArr5[0];
        double[][] dArr6 = b;
        double[] dArr7 = dArr6[0];
        double d6 = ((dArr7[2] * d4) + (dArr7[1] * d3) + (dArr7[0] * d2)) * d5;
        double d7 = dArr5[1];
        double[] dArr8 = dArr6[1];
        double d8 = ((dArr8[2] * d4) + (dArr8[1] * d3) + (dArr8[0] * d2)) * d7;
        double d9 = dArr5[2];
        double[] dArr9 = dArr6[2];
        double d10 = ((d4 * dArr9[2]) + (dArr9[1] * d3) + (d2 * dArr9[0])) * d9;
        double d11 = k;
        double b2 = b((d6 * d11) / 100.0d);
        double b3 = b((d8 * d11) / 100.0d);
        double b4 = b((d11 * d10) / 100.0d);
        double d12 = ((((-12.0d) * b3) + (b2 * 11.0d)) + b4) / 11.0d;
        double d13 = ((b2 + b3) - (b4 * 2.0d)) / 9.0d;
        double d14 = b3 * 20.0d;
        double d15 = ((21.0d * b4) + ((b2 * 20.0d) + d14)) / 20.0d;
        double d16 = (((b2 * 40.0d) + d14) + b4) / 20.0d;
        double degrees = Math.toDegrees(Math.atan2(d13, d12));
        if (degrees < 0.0d) {
            degrees += 360.0d;
        } else if (degrees >= 360.0d) {
            degrees -= 360.0d;
        }
        double d17 = d3 / 100.0d;
        return new double[]{degrees, Math.sqrt((Math.pow((d16 * f) / e, h * l) * 100.0d) / 100.0d) * Math.pow((Math.hypot(d12, d13) * (((((Math.cos(Math.toRadians(degrees < 20.14d ? degrees + 360.0d : degrees) + 2.0d) + 3.8d) * 0.25d) * 3846.153846153846d) * i) * g)) / (d15 + 0.305d), 0.9d) * Math.pow(1.64d - Math.pow(0.29d, d), 0.73d), ((d17 > 0.008856451679035631d ? Math.cbrt(d17) : ((d17 * 903.2962962962963d) + 16.0d) / 116.0d) * 116.0d) - 16.0d};
    }

    public static double f(double[] dArr) {
        double[] j2 = j(dArr, m);
        double b2 = b(j2[0]);
        double b3 = b(j2[1]);
        double b4 = b(j2[2]);
        return Math.atan2(((b2 + b3) - (b4 * 2.0d)) / 9.0d, ((((-12.0d) * b3) + (b2 * 11.0d)) + b4) / 11.0d);
    }

    public static boolean g(double d2, double d3, double d4) {
        return ((d3 - d2) + 25.132741228718345d) % 6.283185307179586d < ((d4 - d2) + 25.132741228718345d) % 6.283185307179586d;
    }

    public static double h(double d2) {
        double abs = Math.abs(d2);
        double max = Math.max(0.0d, (27.13d * abs) / (400.0d - abs));
        return Math.pow(max, 2.380952380952381d) * Math.signum(d2);
    }

    public static double i(double d2) {
        return (d2 <= 0.040449936d ? d2 / 12.92d : Math.pow((d2 + 0.055d) / 1.055d, 2.4d)) * 100.0d;
    }

    public static double[] j(double[] dArr, double[][] dArr2) {
        double d2 = dArr[0];
        double[] dArr3 = dArr2[0];
        double d3 = dArr3[0] * d2;
        double d4 = dArr[1];
        double d5 = (dArr3[1] * d4) + d3;
        double d6 = dArr[2];
        double d7 = (dArr3[2] * d6) + d5;
        double[] dArr4 = dArr2[1];
        double d8 = (dArr4[2] * d6) + (dArr4[1] * d4) + (dArr4[0] * d2);
        double[] dArr5 = dArr2[2];
        return new double[]{d7, d8, (d6 * dArr5[2]) + (d4 * dArr5[1]) + (d2 * dArr5[0])};
    }

    public static int k(int i2, int i3, int i4) {
        return ((i2 & 255) << 16) | (-16777216) | ((i3 & 255) << 8) | (i4 & 255);
    }

    public static double l(double d2) {
        double d3 = d2 / 100.0d;
        return (d3 <= 0.0031308d ? d3 * 12.92d : (Math.pow(d3, 0.4166666666666667d) * 1.055d) - 0.055d) * 255.0d;
    }

    public static double m(double d2) {
        double d3 = (d2 + 16.0d) / 116.0d;
        double d4 = d3 * d3 * d3;
        if (d4 <= 0.008856451679035631d) {
            d4 = ((d3 * 116.0d) - 16.0d) / 903.2962962962963d;
        }
        return d4 * 100.0d;
    }
}
