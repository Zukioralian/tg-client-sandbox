package org.telegram.ui.Opexgram;
import android.graphics.Path;
import org.telegram.messenger.AndroidUtilities;

public abstract class f53 {
    public static final int[] a = {25, 19, 12, 8, 15, 16, 7};
    public static final int[] b = {7, 8, 16, 15};
    public static final int[] c = {16};
    public static final float[] d = new float[720];
    public static final float[] e = new float[720];
    public static volatile float[][] f;
    public static volatile float[][] g;
    public static volatile float[][] h;
    public static volatile float[] i;
    public static volatile int[] j;
    public static final int[] k;

    static {
        for (int i2 = 0; i2 < 720; i2++) {
            double d2 = i2 * 0.008726646259971648d;
            d[i2] = (float) Math.cos(d2);
            e[i2] = (float) Math.sin(d2);
        }
        k = new int[]{6, 4, 3, 2, 1};
    }

    public static float[] a(int i2) {
        float[][] fArr = g;
        if (fArr == null) {
            fArr = b();
        }
        if (!k(i2)) {
            i2 = 0;
        }
        return fArr[i2];
    }

    public static float[][] b() {
        synchronized (f53.class) {
            float[][] fArr = g;
            if (fArr != null) {
                return fArr;
            }
            float[][] fArr2 = new float[35][];
            float[][] fArr3 = new float[35][];
            float[][] fArr4 = new float[35][];
            float[] fArr5 = new float[35];
            int[] iArr = new int[35];
            for (int i2 = 0; i2 < 35; i2++) {
                float[] s = vu8.s(i2);
                fArr3[i2] = s;
                float[] j2 = j(s);
                float f2 = 0.0f;
                for (int i3 = 0; i3 < 720; i3++) {
                    f2 = Math.max(f2, j2[i3]);
                }
                fArr2[i2] = j2;
                fArr5[i2] = f2;
                iArr[i2] = i(j2);
                float[] fArr6 = new float[720];
                for (int i4 = 0; i4 < 720; i4++) {
                    fArr6[i4] = f2 > 0.0f ? j2[i4] / f2 : j2[i4];
                }
                fArr4[i2] = fArr6;
            }
            h = fArr3;
            i = fArr5;
            j = iArr;
            f = fArr4;
            g = fArr2;
            return fArr2;
        }
    }

    public static void c(Path path, float[] fArr, float f2, float f3, double d2, int i2) {
        if (i2 < 1 || 720 % i2 != 0) {
            i2 = 1;
        }
        int i3 = 720 / i2;
        path.rewind();
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = i4 * i2;
            double d3 = (i5 * 0.008726646259971648d) + d2;
            float cos = (((float) Math.cos(d3)) * fArr[i5]) + f2;
            float sin = (((float) Math.sin(d3)) * fArr[i5]) + f3;
            if (i4 == 0) {
                path.moveTo(cos, sin);
            } else {
                path.lineTo(cos, sin);
            }
        }
        path.close();
    }

    public static void d(Path path, int i2, float f2, float f3, float f4) {
        float[][] fArr = h;
        if (fArr == null) {
            b();
            fArr = h;
        }
        if (!k(i2)) {
            i2 = 0;
        }
        float[] fArr2 = fArr[i2];
        path.rewind();
        path.moveTo((fArr2[0] * f4) + f2, (fArr2[1] * f4) + f3);
        int i3 = 2;
        while (true) {
            int i4 = i3 + 5;
            if (i4 >= fArr2.length) {
                path.close();
                return;
            } else {
                path.cubicTo((fArr2[i3] * f4) + f2, (fArr2[i3 + 1] * f4) + f3, (fArr2[i3 + 2] * f4) + f2, (fArr2[i3 + 3] * f4) + f3, (fArr2[i3 + 4] * f4) + f2, (fArr2[i4] * f4) + f3);
                i3 += 6;
            }
        }
    }

    public static float[] e(int i2) {
        float[][] fArr = f;
        if (fArr == null) {
            b();
            fArr = f;
        }
        if (!k(i2)) {
            i2 = 0;
        }
        return fArr[i2];
    }

    public static void f(float f2, float f3, float f4, float f5, float[] fArr) {
        double atan2 = Math.atan2(f3, f2);
        double d2 = 6.283185307179586d;
        if (atan2 < 0.0d) {
            atan2 += 6.283185307179586d;
        }
        double atan22 = Math.atan2(f5, f4);
        if (atan22 < 0.0d) {
            atan22 += 6.283185307179586d;
        }
        double d3 = atan22 - atan2;
        if (d3 > 3.141592653589793d) {
            d3 -= 6.283185307179586d;
        } else if (d3 < -3.141592653589793d) {
            d3 += 6.283185307179586d;
        }
        double abs = Math.abs(d3);
        int i2 = d3 >= 0.0d ? 1 : -1;
        double d4 = atan2 / 0.008726646259971648d;
        int ceil = (int) (i2 > 0 ? Math.ceil(d4) : Math.floor(d4));
        int i3 = ((int) (abs / 0.008726646259971648d)) + 2;
        float f6 = f4 - f2;
        float f7 = f5 - f3;
        int i4 = 0;
        while (i4 < i3) {
            int i5 = ((i2 * i4) + ceil) % 720;
            if (i5 < 0) {
                i5 += 720;
            }
            double d5 = d2;
            double d6 = i5 * 0.008726646259971648d;
            if ((((i2 > 0 ? d6 - atan2 : atan2 - d6) % d5) + d5) % d5 <= abs + 1.0E-9d) {
                float f8 = (d[i5] * f7) - (e[i5] * f6);
                if (Math.abs(f8) >= 1.0E-9f) {
                    float e2 = yz4.e(f3, f6, f2 * f7, f8);
                    if (e2 > fArr[i5]) {
                        fArr[i5] = e2;
                    }
                }
            }
            i4++;
            d2 = d5;
        }
    }

    public static int g(float f2, int i2) {
        return Math.min(f2 <= ((float) AndroidUtilities.dp(16.0f)) ? 6 : f2 <= ((float) AndroidUtilities.dp(40.0f)) ? 3 : f2 <= ((float) AndroidUtilities.dp(96.0f)) ? 2 : 1, h(i2));
    }

    public static int h(int i2) {
        int[] iArr = j;
        if (iArr == null) {
            b();
            iArr = j;
        }
        if (!k(i2)) {
            i2 = 0;
        }
        return iArr[i2];
    }

    public static int i(float[] fArr) {
        float f2;
        int i2 = 0;
        while (i2 < 5) {
            int i3 = k[i2];
            if (i3 <= 1) {
                f2 = 0.0f;
            } else {
                int i4 = 0;
                float f3 = 0.0f;
                while (i4 < 720) {
                    int i5 = i4 + i3;
                    int i6 = i5 % 720;
                    float[] fArr2 = d;
                    float f4 = fArr2[i4];
                    float f5 = fArr[i4];
                    float f6 = f4 * f5;
                    float[] fArr3 = e;
                    float f7 = fArr3[i4] * f5;
                    float f8 = fArr2[i6];
                    float f9 = fArr[i6];
                    float f10 = (f8 * f9) - f6;
                    float f11 = (fArr3[i6] * f9) - f7;
                    int i7 = i2;
                    int i8 = i4;
                    float hypot = (float) Math.hypot(f10, f11);
                    if (hypot > 0.0f) {
                        for (int i9 = 1; i9 < i3; i9++) {
                            int i10 = (i8 + i9) % 720;
                            float f12 = fArr2[i10];
                            float f13 = fArr[i10];
                            float abs = Math.abs((((fArr3[i10] * f13) - f7) * f10) - (((f12 * f13) - f6) * f11)) / hypot;
                            if (abs > f3) {
                                f3 = abs;
                            }
                        }
                    }
                    i4 = i5;
                    i2 = i7;
                }
                f2 = f3;
            }
            int i11 = i2;
            if (f2 < 0.01f) {
                return i3;
            }
            i2 = i11 + 1;
        }
        return 1;
    }

    public static float[] j(float[] fArr) {
        float f2;
        float f3;
        float[] fArr2 = fArr;
        float[] fArr3 = new float[720];
        int length = (fArr2.length - 2) / 6;
        float f4 = fArr2[0];
        float f5 = fArr2[1];
        int i2 = 0;
        float f6 = f4;
        float f7 = f5;
        while (i2 < length) {
            int i3 = i2 * 6;
            float f8 = fArr2[i3 + 2];
            float f9 = fArr2[i3 + 3];
            float f10 = fArr2[i3 + 4];
            float f11 = fArr2[i3 + 5];
            float f12 = fArr2[i3 + 6];
            float f13 = fArr2[i3 + 7];
            float f14 = f5;
            float[] fArr4 = fArr3;
            float f15 = f6;
            float f16 = f7;
            int i4 = 1;
            for (int max = (int) Math.max(2.0d, Math.min(96.0d, (Math.hypot(f12 - f10, f13 - f11) + Math.hypot(f10 - f8, f11 - f9) + Math.hypot(f8 - f6, f9 - f7) + Math.hypot(f12 - f6, f13 - f7)) * 60.0d)); i4 <= max; max = max) {
                float f17 = i4 / max;
                float f18 = 1.0f - f17;
                float f19 = f18 * f18 * f18;
                float f20 = 3.0f * f18;
                float f21 = f18 * f20 * f17;
                float f22 = f20 * f17 * f17;
                float f23 = f17 * f17 * f17;
                float f24 = (f23 * f12) + (f22 * f10) + (f21 * f8) + (f19 * f6);
                float f25 = (f23 * f13) + (f22 * f11) + (f21 * f9) + (f19 * f7);
                f(f15, f16, f24, f25, fArr4);
                i4++;
                f15 = f24;
                f16 = f25;
            }
            i2++;
            fArr3 = fArr4;
            f7 = f13;
            f6 = f12;
            f5 = f14;
            fArr2 = fArr;
        }
        float[] fArr5 = fArr3;
        f(f6, f7, f4, f5, fArr5);
        for (int i5 = 0; i5 < 720; i5++) {
            if (fArr5[i5] <= 0.0f) {
                int i6 = 1;
                while (true) {
                    if (i6 >= 720) {
                        f2 = 0.0f;
                        break;
                    }
                    f2 = fArr5[((i5 - i6) + 720) % 720];
                    if (f2 > 0.0f) {
                        break;
                    }
                    i6++;
                }
                int i7 = 1;
                while (true) {
                    if (i7 >= 720) {
                        f3 = 0.0f;
                        break;
                    }
                    f3 = fArr5[(i5 + i7) % 720];
                    if (f3 > 0.0f) {
                        break;
                    }
                    i7++;
                }
                fArr5[i5] = (f2 <= 0.0f || f3 <= 0.0f) ? Math.max(f2, f3) : (f2 + f3) / 2.0f;
            }
        }
        return fArr5;
    }

    public static boolean k(int i2) {
        return i2 >= 0 && i2 < 35;
    }
}
