package org.telegram.ui.Opexgram;

public abstract class hw3 {
    public static final double[] a;
    public static final double[] b = {2.0d, 1.0d, 0.05d};
    public static final double[][] c = {new double[]{0.41233895d, 0.35762064d, 0.18051042d}, new double[]{0.2126d, 0.7152d, 0.0722d}, new double[]{0.01932141d, 0.11916382d, 0.95034478d}};
    public static final double[][] d = {new double[]{3.2413774792388685d, -1.5376652402851851d, -0.49885366846268053d}, new double[]{-0.9691452513005321d, 1.8758853451067872d, 0.04156585616912061d}, new double[]{0.05562093689691305d, -0.20395524564742123d, 1.0571799111220335d}};
    public static final double[][] e = {new double[]{0.401288d, 0.650173d, -0.051461d}, new double[]{-0.250268d, 1.204414d, 0.045854d}, new double[]{-0.002079d, 0.048952d, 0.953127d}};
    public static final double[][] f = {new double[]{1.8620678d, -1.0112547d, 0.14918678d}, new double[]{0.38752654d, 0.62144744d, -0.00897398d}, new double[]{-0.0158415d, -0.03412294d, 1.0499644d}};
    public static final double[] g = new double[3];
    public static final double h;
    public static final double i;
    public static final double j;
    public static final double k;
    public static final double l;
    public static final double m;

    static {
        int i2 = 3;
        double[] dArr = {95.047d, 100.0d, 108.883d};
        a = dArr;
        double j2 = j(50.0d);
        double d2 = (63.66197723675813d * j2) / 100.0d;
        double d3 = j2 / dArr[1];
        char c2 = 1;
        double d4 = 0.0d;
        double max = Math.max(0.0d, Math.min(1.0d, (1.0d - (Math.exp(((-d2) - 42.0d) / 92.0d) / 3.6d)) * 1.0d));
        double d5 = 5.0d * d2;
        double d6 = 1.0d / (d5 + 1.0d);
        double d7 = d6 * d6 * d6 * d6;
        double d8 = 1.0d - d7;
        h = (Math.cbrt(d5) * 0.1d * d8 * d8) + (d2 * d7);
        double pow = 0.725d / Math.pow(d3, 0.2d);
        i = pow;
        k = (Math.sqrt(d3) + 1.48d) * 0.69d;
        l = pow * 3846.153846153846d;
        m = Math.pow(1.64d - Math.pow(0.29d, d3), 0.73d);
        int i3 = 0;
        while (i3 < i2) {
            double[] dArr2 = e[i3];
            double d9 = dArr2[0];
            double[] dArr3 = a;
            double d10 = (dArr2[2] * dArr3[2]) + (dArr2[c2] * dArr3[c2]) + (d9 * dArr3[0]);
            double d11 = (((100.0d / d10) * max) + 1.0d) - max;
            g[i3] = d11;
            double pow2 = Math.pow(((h * d11) * d10) / 100.0d, 0.42d);
            d4 = (((b[i3] * 400.0d) * pow2) / (pow2 + 27.13d)) + d4;
            i3++;
            i2 = 3;
            c2 = 1;
        }
        j = d4 * i;
    }

    public static double a(double d2) {
        double pow = Math.pow((Math.abs(d2) * h) / 100.0d, 0.42d);
        return ((Math.signum(d2) * 400.0d) * pow) / (pow + 27.13d);
    }

    public static int b(double[] dArr) {
        return (d(dArr[0]) << 16) | (-16777216) | (d(dArr[1]) << 8) | d(dArr[2]);
    }

    public static void c(double d2, double d3, double d4, double[] dArr) {
        double[][] dArr2 = c;
        double[] dArr3 = dArr2[0];
        double d5 = (dArr3[2] * d4) + (dArr3[1] * d3) + (dArr3[0] * d2);
        double[] dArr4 = dArr2[1];
        double d6 = (dArr4[2] * d4) + (dArr4[1] * d3) + (dArr4[0] * d2);
        double[] dArr5 = dArr2[2];
        double d7 = (dArr5[2] * d4) + (dArr5[1] * d3) + (dArr5[0] * d2);
        double[] dArr6 = g;
        double d8 = dArr6[0];
        double[][] dArr7 = e;
        double[] dArr8 = dArr7[0];
        double a2 = a(((dArr8[2] * d7) + (dArr8[1] * d6) + (dArr8[0] * d5)) * d8);
        double d9 = dArr6[1];
        double[] dArr9 = dArr7[1];
        double a3 = a(((dArr9[2] * d7) + (dArr9[1] * d6) + (dArr9[0] * d5)) * d9);
        double d10 = dArr6[2];
        double[] dArr10 = dArr7[2];
        double a4 = a(((dArr10[2] * d7) + (dArr10[1] * d6) + (dArr10[0] * d5)) * d10);
        double d11 = (((a2 * 11.0d) - (12.0d * a3)) + a4) / 11.0d;
        double d12 = ((a2 + a3) - (a4 * 2.0d)) / 9.0d;
        double d13 = a3 * 20.0d;
        double d14 = ((21.0d * a4) + ((a2 * 20.0d) + d13)) / 20.0d;
        double d15 = (((a2 * 40.0d) + d13) + a4) / 20.0d;
        double atan2 = Math.atan2(d12, d11);
        double pow = Math.pow(Math.max(0.0d, (d15 * i) / j), k) * 100.0d;
        double hypot = (Math.hypot(d11, d12) * (((Math.cos(2.0d + atan2) + 3.8d) * 0.25d) * l)) / (d14 + 0.305d);
        dArr[0] = atan2;
        dArr[1] = Math.sqrt(pow / 100.0d) * Math.pow(hypot, 0.9d) * m;
    }

    public static int d(double d2) {
        double d3 = d2 / 100.0d;
        return Math.max(0, Math.min(255, (int) Math.round((d3 <= 0.0031308d ? d3 * 12.92d : (Math.pow(d3, 0.4166666666666667d) * 1.055d) - 0.055d) * 255.0d)));
    }

    public static double[] e(int i2) {
        double f2 = f((i2 >> 16) & 255);
        double f3 = f((i2 >> 8) & 255);
        double f4 = f(i2 & 255);
        double[] dArr = new double[2];
        c(f2, f3, f4, dArr);
        double[] dArr2 = c[1];
        double d2 = ((dArr2[2] * f4) + ((dArr2[1] * f3) + (dArr2[0] * f2))) / 100.0d;
        double cbrt = d2 > 0.008856451679035631d ? (Math.cbrt(d2) * 116.0d) - 16.0d : d2 * 903.2962962962963d;
        double d3 = dArr[1];
        double degrees = Math.toDegrees(dArr[0]) % 360.0d;
        if (degrees < 0.0d) {
            degrees += 360.0d;
        }
        return new double[]{cbrt, d3, degrees};
    }

    public static double f(int i2) {
        double d2 = i2 / 255.0d;
        return (d2 <= 0.040449936d ? d2 / 12.92d : Math.pow((d2 + 0.055d) / 1.055d, 2.4d)) * 100.0d;
    }

    public static int g(double d2, double d3, double d4) {
        int i2;
        int d5;
        double[] dArr;
        int i3;
        int i4;
        double[][] dArr2;
        double[] dArr3;
        double d6;
        int i5;
        if (d3 < 1.0E-4d || d4 < 1.0E-4d || d4 > 99.9999d) {
            i2 = -16777216;
            d5 = d(j(d4));
        } else {
            double d7 = d2 % 360.0d;
            if (d7 < 0.0d) {
                d7 += 360.0d;
            }
            double radians = Math.toRadians(d7);
            double j2 = j(d4);
            double[] dArr4 = new double[3];
            double sin = Math.sin(radians);
            double cos = Math.cos(radians);
            double d8 = 2.0d;
            double cos2 = (Math.cos(radians + 2.0d) + 3.8d) * 0.25d * l;
            i2 = -16777216;
            double min = Math.min(Math.sqrt(j2) * 11.0d, 100.0d);
            double d9 = 200.0d;
            double d10 = 0.0d;
            int i6 = 0;
            while (true) {
                double d11 = d8;
                if (i6 >= 48) {
                    dArr = dArr4;
                    i3 = 0;
                    i4 = 1;
                    break;
                }
                double d12 = Double.NaN;
                if (min <= 0.0d) {
                    i5 = i6;
                    dArr = dArr4;
                    d6 = cos2;
                    i3 = 0;
                    i4 = 1;
                } else {
                    d6 = cos2;
                    double d13 = min / 100.0d;
                    i5 = i6;
                    i3 = 0;
                    i4 = 1;
                    dArr = dArr4;
                    double pow = Math.pow((d3 / Math.sqrt(d13)) / m, 1.1111111111111112d);
                    double pow2 = (Math.pow(d13, 1.0d / k) * j) / i;
                    double d14 = (108.0d * pow * sin) + (pow * 11.0d * cos) + (d6 * 23.0d);
                    if (d14 > 0.0d) {
                        double d15 = (((pow2 + 0.305d) * 23.0d) * pow) / d14;
                        double d16 = d15 * cos;
                        double d17 = d15 * sin;
                        double d18 = pow2 * 460.0d;
                        double d19 = ((288.0d * d17) + ((451.0d * d16) + d18)) / 1403.0d;
                        double d20 = ((d18 - (891.0d * d16)) - (261.0d * d17)) / 1403.0d;
                        double d21 = ((d18 - (d16 * 220.0d)) - (d17 * 6300.0d)) / 1403.0d;
                        if (Math.abs(d19) < 400.0d && Math.abs(d20) < 400.0d && Math.abs(d21) < 400.0d) {
                            double h2 = h(d19);
                            double[] dArr5 = g;
                            double d22 = h2 / dArr5[0];
                            double h3 = h(d20) / dArr5[1];
                            double h4 = h(d21) / dArr5[2];
                            double[][] dArr6 = f;
                            double[] dArr7 = dArr6[0];
                            double d23 = (dArr7[2] * h4) + (dArr7[1] * h3) + (dArr7[0] * d22);
                            double[] dArr8 = dArr6[1];
                            double d24 = (dArr8[2] * h4) + (dArr8[1] * h3) + (dArr8[0] * d22);
                            double[] dArr9 = dArr6[2];
                            double d25 = (dArr9[2] * h4) + (dArr9[1] * h3) + (dArr9[0] * d22);
                            double[][] dArr10 = d;
                            double[] dArr11 = dArr10[0];
                            dArr[0] = (dArr11[2] * d25) + (dArr11[1] * d24) + (dArr11[0] * d23);
                            double[] dArr12 = dArr10[1];
                            dArr[1] = (dArr12[2] * d25) + (dArr12[1] * d24) + (dArr12[0] * d23);
                            double[] dArr13 = dArr10[2];
                            dArr[2] = (dArr13[2] * d25) + (dArr13[1] * d24) + (dArr13[0] * d23);
                            d12 = d24;
                        }
                    }
                }
                boolean isNaN = Double.isNaN(d12);
                if (!isNaN) {
                    if (Math.abs(d12 - j2) < 1.0E-6d) {
                        for (int i7 = i3; i7 < 3; i7++) {
                            double d26 = dArr[i7];
                            if (d26 >= -1.0E-7d && d26 <= 100.0000001d) {
                            }
                        }
                        return b(dArr);
                    }
                    if (d12 >= j2) {
                        d9 = min;
                        min = (!isNaN || d12 <= 0.0d) ? -1.0d : min - (((d12 - j2) * min) / (d12 * d11));
                        if (min > d10 || min >= d9) {
                            min = (d10 + d9) * 0.5d;
                        }
                        i6 = i5 + 1;
                        d8 = d11;
                        cos2 = d6;
                        dArr4 = dArr;
                    }
                }
                d10 = min;
                if (isNaN) {
                }
                if (min > d10) {
                }
                min = (d10 + d9) * 0.5d;
                i6 = i5 + 1;
                d8 = d11;
                cos2 = d6;
                dArr4 = dArr;
            }
            double[][] dArr14 = new double[12][];
            int i8 = i3;
            int i9 = i8;
            while (true) {
                dArr2 = c;
                if (i8 >= 3) {
                    break;
                }
                int i10 = i8 + 1;
                int i11 = i10 % 3;
                int i12 = (i8 + 2) % 3;
                for (int i13 = i3; i13 < 4; i13++) {
                    double[] dArr15 = new double[3];
                    dArr15[i11] = (i13 & 1) == 0 ? 0.0d : 100.0d;
                    double d27 = (i13 & 2) == 0 ? 0.0d : 100.0d;
                    dArr15[i12] = d27;
                    double[] dArr16 = dArr2[i4];
                    double d28 = ((j2 - (dArr16[i11] * dArr15[i11])) - (dArr16[i12] * d27)) / dArr16[i8];
                    dArr15[i8] = d28;
                    if (d28 >= 0.0d && d28 <= 100.0d) {
                        dArr14[i9] = dArr15;
                        i9++;
                    }
                }
                i8 = i10;
            }
            if (i9 != 0) {
                double d29 = 0.0d;
                double d30 = 0.0d;
                double d31 = 0.0d;
                for (int i14 = i3; i14 < i9; i14++) {
                    double[] dArr17 = dArr14[i14];
                    d29 += dArr17[i3];
                    d30 += dArr17[i4];
                    d31 += dArr17[2];
                }
                double d32 = i9;
                double d33 = d29 / d32;
                double d34 = d30 / d32;
                double d35 = d31 / d32;
                double[] dArr18 = dArr2[i4];
                double d36 = dArr18[i4];
                double d37 = dArr18[i3];
                double d38 = -d37;
                double d39 = dArr18[2];
                double d40 = d39 * d37;
                double d41 = d39 * d36;
                double d42 = -((d36 * d36) + (d37 * d37));
                double[] dArr19 = new double[i9];
                int i15 = i3;
                while (i15 < i9) {
                    double[] dArr20 = dArr14[i15];
                    double d43 = dArr20[i3] - d33;
                    double d44 = dArr20[i4] - d34;
                    dArr19[i15] = Math.atan2(((dArr20[2] - d35) * d42) + (d44 * d41) + (d43 * d40), (d44 * d38) + (d43 * d36));
                    i15++;
                    d42 = d42;
                    radians = radians;
                }
                double d45 = radians;
                for (int i16 = i4; i16 < i9; i16++) {
                    double d46 = dArr19[i16];
                    double[] dArr21 = dArr14[i16];
                    int i17 = i16 - 1;
                    while (i17 >= 0) {
                        double d47 = dArr19[i17];
                        if (d47 > d46) {
                            int i18 = i17 + 1;
                            dArr19[i18] = d47;
                            dArr14[i18] = dArr14[i17];
                            i17--;
                        }
                    }
                    int i19 = i17 + 1;
                    dArr19[i19] = d46;
                    dArr14[i19] = dArr21;
                }
                char c2 = 2;
                double[] dArr22 = new double[2];
                double[] dArr23 = new double[i9];
                int i20 = i3;
                while (i20 < i9) {
                    double[] dArr24 = dArr14[i20];
                    c(dArr24[i3], dArr24[i4], dArr24[c2], dArr22);
                    dArr23[i20] = dArr22[i3];
                    i20++;
                    c2 = 2;
                }
                double[] dArr25 = new double[3];
                double d48 = Double.MAX_VALUE;
                int i21 = i3;
                int i22 = i21;
                while (i21 < i9) {
                    double[] dArr26 = dArr14[i21];
                    int i23 = i21 + 1;
                    int i24 = i23 % i9;
                    double[] dArr27 = dArr14[i24];
                    double i25 = i(dArr23[i24] - dArr23[i21]);
                    double i26 = i(d45 - dArr23[i21]);
                    if (i25 != 0.0d && i26 * i25 >= 0.0d && Math.abs(i26) <= Math.abs(i25)) {
                        double signum = Math.signum(i25);
                        int i27 = i3;
                        double d49 = 0.0d;
                        double d50 = 1.0d;
                        while (i27 < 32) {
                            double d51 = (d49 + d50) * 0.5d;
                            for (int i28 = i3; i28 < 3; i28++) {
                                double d52 = dArr26[i28];
                                dArr25[i28] = ((dArr27[i28] - d52) * d51) + d52;
                            }
                            int i29 = i27;
                            c(dArr25[i3], dArr25[i4], dArr25[2], dArr22);
                            if (i(dArr22[i3] - dArr23[i21]) * signum < i26 * signum) {
                                d49 = d51;
                            } else {
                                d50 = d51;
                            }
                            i27 = i29 + 1;
                        }
                        double d53 = (d49 + d50) * 0.5d;
                        for (int i30 = i3; i30 < 3; i30++) {
                            double d54 = dArr26[i30];
                            dArr25[i30] = ((dArr27[i30] - d54) * d53) + d54;
                        }
                        c(dArr25[i3], dArr25[i4], dArr25[2], dArr22);
                        double abs = Math.abs(dArr22[i4] - d3);
                        if (abs < d48) {
                            int i31 = i3;
                            dArr3 = dArr;
                            System.arraycopy(dArr25, i31, dArr3, i31, 3);
                            d48 = abs;
                            i22 = i4;
                            dArr = dArr3;
                            i21 = i23;
                            i3 = 0;
                        }
                    }
                    dArr3 = dArr;
                    dArr = dArr3;
                    i21 = i23;
                    i3 = 0;
                }
                double[] dArr28 = dArr;
                if (i22 == 0) {
                    int i32 = 0;
                    for (int i33 = i4; i33 < i9; i33++) {
                        if (Math.abs(i(dArr23[i33] - d45)) < Math.abs(i(dArr23[i32] - d45))) {
                            i32 = i33;
                        }
                    }
                    System.arraycopy(dArr14[i32], 0, dArr28, 0, 3);
                }
                return b(dArr28);
            }
            d5 = d(j(d4));
        }
        return (d5 << 16) | i2 | (d5 << 8) | d5;
    }

    public static double h(double d2) {
        double max = Math.max(0.0d, (Math.abs(d2) * 27.13d) / (400.0d - Math.abs(d2)));
        return Math.pow(max, 2.380952380952381d) * (100.0d / h) * Math.signum(d2);
    }

    public static double i(double d2) {
        double d3 = d2 % 6.283185307179586d;
        return d3 > 3.141592653589793d ? d3 - 6.283185307179586d : d3 <= -3.141592653589793d ? d3 + 6.283185307179586d : d3;
    }

    public static double j(double d2) {
        double d3 = (d2 + 16.0d) / 116.0d;
        double d4 = d3 * d3 * d3;
        if (d4 <= 0.008856451679035631d) {
            d4 = ((d3 * 116.0d) - 16.0d) / 903.2962962962963d;
        }
        return d4 * 100.0d;
    }
}
