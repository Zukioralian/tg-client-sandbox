package org.telegram.ui.Opexgram;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import android.graphics.Region;
import android.text.TextPaint;
import java.util.ArrayList;
import java.util.Random;
import org.telegram.messenger.SharedConfig;
import org.telegram.ui.Components.EditTextBoldCursor;

public final class cs4 {
    public final short a;
    public final zr4[] b;
    public final Random c = new Random();
    public final Paint d = new Paint(1);
    public final Paint e;
    public final Paint f;
    private final Path g;
    private final Path h;
    public final PathMeasure i;
    public final float[] j;
    public final Region k;
    public final Region l;
    public final RectF m;
    public final float[] n;
    public final int[] o;
    public int p;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v15 */
    public cs4() {
        Paint paint = new Paint(1);
        this.e = paint;
        Paint paint2 = new Paint(1);
        this.f = paint2;
        Path path = new Path();
        path.moveTo(0.0f, -0.5f);
        path.cubicTo(0.95f, -0.58f, 1.03f, 0.02f, 0.22f, 0.42f);
        path.cubicTo(0.1f, 0.49f, 0.04f, 0.52f, 0.0f, 0.56f);
        path.cubicTo(-0.04f, 0.52f, -0.1f, 0.49f, -0.22f, 0.42f);
        path.cubicTo(-1.03f, 0.02f, -0.95f, -0.58f, 0.0f, -0.5f);
        path.close();
        this.g = path;
        this.h = new Path();
        this.i = new PathMeasure();
        this.j = new float[72];
        this.k = new Region();
        this.l = new Region();
        this.m = new RectF();
        this.n = new float[2];
        this.o = new int[2];
        int i = SharedConfig.getDevicePerformanceClass() == 0 ? 400 : 1200;
        this.a = (short) (i);
        this.b = new zr4[i];
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint2.setTextAlign(Paint.Align.CENTER);
    }

    public static int e(float f, int i, int i2) {
        int r0 = (i >> 16) & 255;
        int r1 = (i >> 8) & 255;
        int r4 = i & 255;
        return ((Math.round((((i2 >> 16) & 255) - r0) * f) + ((i >> 16) & 255)) << 16) | (-16777216) | ((Math.round((((i2 >> 8) & 255) - r1) * f) + ((i >> 8) & 255)) << 8) | (Math.round(((i2 & 255) - r4) * f) + (i & 255));
    }

    public static void g(Paint paint, int i, float f) {
        paint.setColor(i);
        paint.setAlpha(Math.max(0, Math.min(255, Math.round(f))));
    }

    /* JADX WARN: Code restructure failed: missing block: B:124:0x026f, code lost:

        if (r13 >= r3) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x0271, code lost:

        r12 = false;
        r10.setPath(r63.h, false);
        r2 = r10.getLength();
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x027b, code lost:

        if (r13 >= r3) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x027d, code lost:

        r14 = r13 + 1;
        r10.getPosTan(r9.nextFloat() * r2, r11, null);
        r13 = r13 << 1;
        r9[r13] = r11[r12 ? 1 : 0];
        r9[r13 + 1] = r11[1];
        r13 = r14;
        r2 = r2;
        r12 = false;
     */
    /* JADX WARN: Removed duplicated region for block: B:39:0x02b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(EditTextBoldCursor editTextBoldCursor, ep4 ep4Var, ArrayList arrayList) {
        float f;
        TextPaint textPaint;
        float f2;
        float f3;
        float f4;
        int i;
        int i2;
        String str;
        int i3;
        int i4 = 0;
        int i5;
        float nextFloat;
        float e;
        String str2;
        float f5;
        float f6;
        float f7;
        float f8;
        int i6;
        ep4 ep4Var2 = ep4Var;
        ArrayList arrayList2 = arrayList;
        if (!arrayList2.isEmpty()) {
            int i7 = this.p;
            short s = this.a;
            if (i7 < s) {
                TextPaint paint = editTextBoldCursor.getPaint();
                int[] iArr = this.o;
                editTextBoldCursor.getLocationInWindow(iArr);
                float f9 = editTextBoldCursor.getResources().getDisplayMetrics().density;
                float scrollX = iArr[0] - editTextBoldCursor.getScrollX();
                float scrollY = iArr[1] - editTextBoldCursor.getScrollY();
                int i8 = iArr[0];
                float f10 = i8;
                float width = editTextBoldCursor.getWidth() + i8;
                float height = (editTextBoldCursor.getHeight() + iArr[1]) - f9;
                boolean z = ((o62) arrayList2.get(0)).q > 0;
                int i9 = s - this.p;
                int i10 = ep4Var2.l;
                if (z) {
                    i10 *= 3;
                }
                int max = Math.max(1, Math.min(i10, i9 / arrayList2.size()));
                int i11 = this.p;
                int i12 = 0;
                boolean z2 = z;
                while (i12 < arrayList2.size() && this.p < s) {
                    o62 o62Var = (o62) arrayList2.get(i12);
                    TextPaint textPaint2 = o62Var.l;
                    float f11 = o62Var.d;
                    boolean z3 = o62Var.m;
                    String str3 = o62Var.b;
                    float f12 = o62Var.c;
                    if (textPaint2 == null) {
                        textPaint2 = paint;
                    }
                    int i13 = z3 ? 0 : ep4Var2.k;
                    boolean z4 = i13 == 4;
                    float textSize = textPaint2.getTextSize();
                    TextPaint textPaint3 = paint;
                    short s2 = s;
                    int min = Math.min(z4 ? 1 : max, s2 - this.p);
                    boolean z5 = z2;
                    float max2 = Math.max(1.0f, o62Var.e);
                    float f13 = f11 - (0.78f * textSize);
                    int i14 = max;
                    float max3 = Math.max(1.0f, textSize * 0.82f);
                    float f14 = max2 * 0.5f;
                    float f15 = f12 + f14;
                    float f16 = (max3 * 0.55f) + f13;
                    float f17 = scrollX;
                    float[] fArr = this.j;
                    Random random = this.c;
                    if (z4 || z3) {
                        f = textSize;
                        textPaint = textPaint2;
                        f2 = scrollY;
                        f3 = width;
                        f4 = f10;
                        i = i12;
                        i2 = i11;
                        str = str3;
                        i3 = i13;
                    } else {
                        if (z5) {
                            textPaint = textPaint2;
                            this.h.reset();
                            textPaint.getTextPath(str3, 0, str3.length(), o62Var.c, o62Var.d, this.h);
                            if (this.h.isEmpty()) {
                                f = textSize;
                                f2 = scrollY;
                                f3 = width;
                                f4 = f10;
                                i = i12;
                                i2 = i11;
                                i6 = 0;
                                i3 = i13;
                            } else {
                                Path path = this.h;
                                f2 = scrollY;
                                RectF rectF = this.m;
                                i = i12;
                                path.computeBounds(rectF, true);
                                i2 = i11;
                                int floor = (int) Math.floor(rectF.left);
                                int floor2 = (int) Math.floor(rectF.top);
                                f3 = width;
                                f4 = f10;
                                int ceil = (int) Math.ceil(rectF.right);
                                f = textSize;
                                i3 = i13;
                                int ceil2 = (int) Math.ceil(rectF.bottom);
                                Region region = this.l;
                                region.set(floor, floor2, ceil, ceil2);
                                if (!region.isEmpty()) {
                                    Path path2 = this.h;
                                    Region region2 = this.k;
                                    if (region2.setPath(path2, region)) {
                                        int i15 = 0;
                                        for (int i16 = 0; i15 < min && i16 < min * 12; i16++) {
                                            float width2 = (rectF.width() * random.nextFloat()) + rectF.left;
                                            float d = of4.d(rectF, random.nextFloat(), rectF.top);
                                            int i17 = i15;
                                            if (region2.contains((int) width2, (int) d)) {
                                                int i18 = i17 << 1;
                                                fArr[i18] = width2;
                                                fArr[i18 + 1] = d;
                                                i15 = i17 + 1;
                                            } else {
                                                i15 = i17;
                                            }
                                        }
                                        i6 = i15;
                                    }
                                }
                                i6 = 0;
                            }
                            str = str3;
                            i4 = i6;
                        } else {
                            f = textSize;
                            textPaint = textPaint2;
                            f2 = scrollY;
                            f3 = width;
                            f4 = f10;
                            i = i12;
                            i2 = i11;
                            i3 = i13;
                            this.h.reset();
                            textPaint.getTextPath(str3, 0, str3.length(), o62Var.c, o62Var.d, this.h);
                            str = str3;
                            if (!this.h.isEmpty()) {
                                Path path3 = this.h;
                                PathMeasure pathMeasure = this.i;
                                pathMeasure.setPath(path3, false);
                                int i19 = 0;
                                float f18 = 0.0f;
                                do {
                                    f18 += pathMeasure.getLength();
                                    i19++;
                                    if (i19 >= 16) {
                                        break;
                                    }
                                } while (pathMeasure.nextContour());
                                if (f18 >= 1.0f) {
                                    pathMeasure.setPath(this.h, false);
                                    int i20 = 0;
                                    i4 = 0;
                                    while (true) {
                                        float length = pathMeasure.getLength();
                                        int round = Math.round((min * length) / f18);
                                        int i21 = i20;
                                        float f19 = f18;
                                        int i22 = 0;
                                        while (true) {
                                            float[] fArr2 = this.n;
                                            if (i22 >= round || i4 >= min) {
                                                break;
                                            }
                                            int i23 = i4 + 1;
                                            pathMeasure.getPosTan(random.nextFloat() * length, fArr2, null);
                                            int i24 = i4 << 1;
                                            fArr[i24] = fArr2[0];
                                            fArr[i24 + 1] = fArr2[1];
                                            i22++;
                                            i4 = i23;
                                            round = round;
                                        }
                                        i20 = i21 + 1;
                                        if (i4 >= min || i20 >= 16 || !pathMeasure.nextContour()) {
                                            break;
                                        }
                                        f18 = f19;
                                    }
                                }
                            }
                        }
                        i5 = 0;
                        while (i5 < min) {
                            if (z4) {
                                e = f11 - (f * 0.35f);
                                nextFloat = f15;
                            } else if (i5 < i4) {
                                int i25 = i5 << 1;
                                nextFloat = fArr[i25];
                                e = fArr[i25 + 1];
                            } else {
                                nextFloat = ((random.nextFloat() - 0.5f) * max2 * 0.6f) + (((i5 + 0.5f) * max2) / min) + f12;
                                e = of4.e(random, max3, f13);
                            }
                            int i26 = this.p;
                            zr4[] zr4VarArr = this.b;
                            zr4 zr4Var = zr4VarArr[i26];
                            if (zr4Var == null) {
                                zr4Var = new zr4();
                                zr4VarArr[i26] = zr4Var;
                            }
                            zr4 zr4Var2 = zr4Var;
                            this.p = i26 + 1;
                            int i27 = min;
                            float f20 = max3;
                            int color = textPaint.getColor();
                            zr4Var2.m = i3;
                            zr4Var2.a = nextFloat + f17;
                            zr4Var2.b = e + f2;
                            zr4Var2.l = color;
                            zr4Var2.n = str;
                            zr4Var2.e = 1.0f;
                            zr4Var2.k = 0.0f;
                            zr4Var2.g = random.nextFloat() * 360.0f;
                            zr4Var2.h = 1.0f;
                            zr4Var2.i = 0.0f;
                            zr4Var2.j = random.nextFloat() * 6.2831855f;
                            zr4Var2.t = 0.0f;
                            zr4Var2.v = 1.0f;
                            zr4Var2.w = 0.0f;
                            zr4Var2.x = random.nextFloat() * 6.2831855f;
                            zr4Var2.y = 0.08f;
                            zr4Var2.z = 0.0f;
                            zr4Var2.C = random.nextFloat() * 6.2831855f;
                            zr4Var2.D = random.nextFloat() * 6.2831855f;
                            zr4Var2.p = 0.0f;
                            zr4Var2.E = false;
                            float f21 = f;
                            float max4 = Math.max(1.0f, f21);
                            if (i3 != 1) {
                                str2 = str;
                                if (i3 == 2) {
                                    f5 = f21;
                                    f6 = height;
                                    zr4Var2.l = zr4.J[random.nextInt(4)];
                                    zr4Var2.c = (random.nextFloat() * 0.25f) + 0.05f + (((random.nextFloat() * 2.1f) - 0.9f) * 1.3f * 0.8f);
                                    zr4Var2.d = ((random.nextFloat() * 1.15f) - 1.0f) * 1.25f * 0.55f;
                                    float f22 = max4 / 6.8f;
                                    zr4Var2.f = Math.max(2.6f, (((max4 / 4.4f) - f22) * random.nextFloat()) + f22);
                                    zr4Var2.q = of4.e(random, 0.007f, 0.006f);
                                    zr4Var2.r = 0.03f;
                                    zr4Var2.s = 0.03f;
                                    zr4Var2.t = of4.e(random, 0.01f, 0.004f);
                                    zr4Var2.w = of4.e(random, 0.99999994f, 0.8f);
                                    zr4Var2.y = of4.e(random, 0.030000001f, 0.045f);
                                    zr4Var2.u = of4.e(random, 4.4f, -2.2f);
                                    zr4Var2.v = 0.985f;
                                    zr4Var2.h = of4.e(random, 0.54999995f, 1.45f);
                                    zr4Var2.z = 0.008f;
                                    zr4Var2.A = of4.e(random, 0.06999999f, 0.05f);
                                    zr4Var2.B = of4.e(random, 0.060000002f, 0.04f);
                                } else if (i3 == 3) {
                                    f5 = f21;
                                    f6 = height;
                                    float e2 = of4.e(random, 2.1999998f, 1.6f);
                                    double nextFloat2 = ((random.nextFloat() * 2.2f) - 1.1f) - 1.5707964f;
                                    zr4Var2.c = ((float) Math.cos(nextFloat2)) * e2 * 1.3f;
                                    zr4Var2.d = ((float) Math.sin(nextFloat2)) * e2 * 1.25f;
                                    zr4Var2.f = Math.max(4.0f, ((random.nextFloat() * 0.22000003f) + 0.5f) * max4);
                                    zr4Var2.q = of4.e(random, 0.014f, 0.014f);
                                    zr4Var2.r = 0.09f;
                                    zr4Var2.s = 0.015f;
                                    zr4Var2.t = of4.e(random, 0.02f, -0.01f);
                                    zr4Var2.u = of4.e(random, 28.0f, -14.0f);
                                    zr4Var2.v = 0.992f;
                                    zr4Var2.z = 0.008f;
                                    zr4Var2.A = of4.e(random, 0.08f, 0.08f);
                                    zr4Var2.B = of4.e(random, 0.07f, 0.07f);
                                } else if (i3 != 4) {
                                    float nextFloat3 = random.nextFloat() * 6.2831855f;
                                    f5 = f21;
                                    float e3 = of4.e(random, 1.9999999f, 0.6f);
                                    f6 = height;
                                    double d2 = nextFloat3;
                                    zr4Var2.c = ((float) Math.cos(d2)) * e3 * 1.3f;
                                    zr4Var2.d = rq5.E((float) Math.sin(d2), e3, 1.25f, 0.6f) - ((random.nextFloat() * 0.79999995f) + 0.5f);
                                    float f23 = max4 / 11.0f;
                                    zr4Var2.f = Math.max(1.5f, (((max4 / 5.5f) - f23) * random.nextFloat()) + f23);
                                    zr4Var2.q = of4.e(random, 0.018000001f, 0.014f);
                                    zr4Var2.r = 0.012f;
                                    zr4Var2.s = 0.05f;
                                    zr4Var2.t = of4.e(random, 0.02f, -0.01f);
                                    zr4Var2.z = 0.055f;
                                    zr4Var2.A = of4.e(random, 0.120000005f, 0.11f);
                                    zr4Var2.B = of4.e(random, 0.099999994f, 0.09f);
                                    zr4Var2.i = of4.e(random, 0.25f, 0.25f);
                                    zr4Var2.u = of4.e(random, 8.0f, -4.0f);
                                } else {
                                    f5 = f21;
                                    f6 = height;
                                    zr4Var2.c = ((random.nextFloat() * 0.1f) - 0.05f) * max4 * 1.4f;
                                    zr4Var2.d = (-of4.e(random, 0.09f, 0.09f)) * max4;
                                    zr4Var2.f = Math.max(6.0f, max4);
                                    zr4Var2.q = of4.e(random, 0.0020000003f, 0.0045f);
                                    zr4Var2.r = max4 * 0.011f;
                                    zr4Var2.s = 0.012f;
                                    zr4Var2.g = 0.0f;
                                    zr4Var2.u = of4.e(random, 10.0f, -5.0f);
                                    zr4Var2.v = 0.995f;
                                    zr4Var2.I = of4.e(random, 0.15f, 0.35f);
                                    zr4Var2.E = true;
                                }
                            } else {
                                str2 = str;
                                f5 = f21;
                                f6 = height;
                                zr4Var2.c = ((random.nextFloat() * 1.6f) - 0.8f) * 1.3f;
                                zr4Var2.d = ((random.nextFloat() * 0.85f) - 0.6f) * 1.25f;
                                float f24 = max4 / 9.0f;
                                zr4Var2.f = Math.max(2.0f, (((max4 / 5.5f) - f24) * random.nextFloat()) + f24);
                                zr4Var2.q = of4.e(random, 0.007999999f, 0.007f);
                                zr4Var2.r = 0.014f;
                                zr4Var2.s = 0.025f;
                                zr4Var2.t = of4.e(random, 0.01f, 0.004f);
                                zr4Var2.w = of4.e(random, 0.84999996f, 0.45f);
                                zr4Var2.y = of4.e(random, 0.040000003f, 0.05f);
                                zr4Var2.u = of4.e(random, 5.0f, -2.5f);
                                zr4Var2.v = 0.998f;
                                zr4Var2.z = 0.012f;
                                zr4Var2.A = of4.e(random, 0.08f, 0.06f);
                                zr4Var2.B = of4.e(random, 0.06999999f, 0.05f);
                            }
                            zr4Var2.o = textPaint.getTypeface();
                            float f25 = f4;
                            if (z4) {
                                zr4Var2.F = f25;
                                zr4Var2.G = f3;
                                f7 = f6;
                                zr4Var2.H = f7;
                            } else {
                                float f26 = f3;
                                f7 = f6;
                                float f27 = zr4Var2.c;
                                if (z5) {
                                    zr4Var2.c = (random.nextFloat() * 1.3f) + 0.5f + (Math.abs(f27) * 0.35f);
                                    zr4Var2.d = (Math.min(zr4Var2.d, 0.0f) * 0.4f) - ((random.nextFloat() * 0.8f) + 0.3f);
                                    zr4Var2.t = (random.nextFloat() * 0.007999999f) + 0.004f + Math.abs(zr4Var2.t);
                                    if (zr4Var2.m == 0) {
                                        zr4Var2.r = -of4.e(random, 0.006f, 0.002f);
                                        zr4Var2.q *= 0.7f;
                                        zr4Var2.f = ((random.nextFloat() * 0.39999998f) + 0.6f) * zr4Var2.f;
                                    }
                                    f4 = f25;
                                    f3 = f26;
                                } else {
                                    f4 = f25;
                                    float max5 = (nextFloat - f15) / Math.max(1.0f, f14);
                                    f3 = f26;
                                    float max6 = (e - f16) / Math.max(1.0f, f20 * 0.5f);
                                    zr4Var2.c = (max5 * 1.5f) + f27;
                                    zr4Var2.d = (max6 * 0.5f) + zr4Var2.d;
                                }
                            }
                            if (z5) {
                                f8 = f7;
                                zr4Var2.p = of4.e(random, 1.5f, yz4.C(o62Var.q, qw3.b((nextFloat - f12) / max2), o62Var.p, 16.0f));
                            } else {
                                f8 = f7;
                            }
                            i5++;
                            min = i27;
                            max3 = f20;
                            str = str2;
                            f = f5;
                            height = f8;
                        }
                        i12 = i + 1;
                        ep4Var2 = ep4Var;
                        arrayList2 = arrayList;
                        paint = textPaint3;
                        s = s2;
                        z2 = z5;
                        max = i14;
                        scrollX = f17;
                        scrollY = f2;
                        i11 = i2;
                        f10 = f4;
                        width = f3;
                    }
                    i4 = 0;
                    i5 = 0;
                    while (i5 < min) {
                    }
                    i12 = i + 1;
                    ep4Var2 = ep4Var;
                    arrayList2 = arrayList;
                    paint = textPaint3;
                    s = s2;
                    z2 = z5;
                    max = i14;
                    scrollX = f17;
                    scrollY = f2;
                    i11 = i2;
                    f10 = f4;
                    width = f3;
                }
                return this.p > i11;
            }
        }
        return false;
    }

    public final void b() {
        for (int i = 0; i < this.p; i++) {
            zr4 zr4Var = this.b[i];
            zr4Var.n = null;
            zr4Var.o = null;
        }
        this.p = 0;
    }

    public final void c(Canvas canvas) {
        float min;
        float f;
        float sin;
        Canvas canvas2 = canvas;
        for (int i = 0; i < this.p; i++) {
            zr4 zr4Var = this.b[i];
            if (zr4Var.p > 0.0f) {
                min = zr4Var.m == 4 ? 1.0f : 0.0f;
            } else {
                float b = qw3.b(zr4Var.e);
                min = zr4Var.m == 4 ? Math.min(1.0f, b / 0.2f) : rq5.D(b, 2.0f, 3.0f, b * b);
            }
            int round = Math.round(min * 255.0f);
            if (round > 0) {
                int i2 = zr4Var.m;
                Paint paint = this.e;
                Paint paint2 = this.d;
                if (i2 == 1) {
                    float max = Math.max(2.0f, ((zr4Var.e * 0.45f) + 0.55f) * zr4Var.f);
                    int e = e(0.6f, zr4Var.l, -1);
                    float f2 = round;
                    g(paint2, e, 0.16f * f2);
                    canvas2.drawCircle(zr4Var.a, zr4Var.b, max * 0.85f, paint2);
                    g(paint, e, Math.max(32, round));
                    paint.setStrokeWidth(Math.max(1.0f, 0.13f * max));
                    float max2 = Math.max(2.0f, max * 0.5f);
                    float f3 = max2 * 0.35f;
                    float f4 = max2 * 0.38f;
                    int save = canvas2.save();
                    canvas2.translate(zr4Var.a, zr4Var.b);
                    canvas2.rotate(zr4Var.g);
                    int i3 = 0;
                    for (int i4 = 3; i3 < i4; i4 = 3) {
                        canvas2.rotate(60.0f);
                        canvas2.drawLine(-max2, 0.0f, max2, 0.0f, paint);
                        float f5 = max2;
                        float f6 = f4 - f3;
                        canvas2 = canvas;
                        canvas2.drawLine(f4, 0.0f, f6, -f3, paint);
                        canvas2.drawLine(f4, 0.0f, f6, f3, paint);
                        i3++;
                        save = save;
                        max2 = f5;
                    }
                    canvas2.restoreToCount(save);
                    g(paint2, e(0.85f, zr4Var.l, -1), f2 * 0.9f);
                    canvas2.drawCircle(zr4Var.a, zr4Var.b, Math.max(1.0f, max * 0.1f), paint2);
                } else if (i2 == 2) {
                    float max3 = Math.max(2.0f, ((zr4Var.e * 0.45f) + 0.55f) * zr4Var.f);
                    float max4 = Math.max(2.0f, 0.62f * max3);
                    float max5 = Math.max(3.0f, zr4Var.h * max3);
                    int save2 = canvas2.save();
                    canvas2.translate(zr4Var.a, zr4Var.b);
                    canvas2.rotate(zr4Var.g);
                    float f7 = round;
                    g(paint2, e(0.45f, zr4Var.l, -1), f7 * 0.22f);
                    d(canvas2, 1.3f * max4, 1.24f * max5, 0.0f);
                    g(paint2, zr4Var.l, Math.max(24, round));
                    d(canvas2, max4, max5, 0.0f);
                    g(paint2, e(0.35f, zr4Var.l, -1), f7 * 0.45f);
                    float f8 = -max5;
                    d(canvas2, max4 * 0.55f, max5 * 0.55f, 0.055f * f8);
                    g(paint, e(0.55f, zr4Var.l, -2070630), Math.min(160.0f, Math.max(28.0f, f7 * 0.55f)));
                    paint.setStrokeWidth(Math.max(1.0f, max3 * 0.08f));
                    canvas2.drawLine(0.0f, 0.28f * f8, 0.0f, max5 * 0.38f, paint);
                    canvas2.restoreToCount(save2);
                } else if (i2 == 3 || i2 == 4) {
                    float max6 = Math.max(6.0f, zr4Var.f);
                    float f9 = zr4Var.m == 4 ? 1.0f : (zr4Var.e * 0.45f) + 0.55f;
                    Paint paint3 = this.f;
                    g(paint3, zr4Var.l, round);
                    paint3.setTypeface(zr4Var.o);
                    paint3.setTextSize(max6);
                    int save3 = canvas2.save();
                    canvas2.translate(zr4Var.a, zr4Var.b);
                    canvas2.rotate(zr4Var.g);
                    canvas2.scale(f9, f9);
                    canvas2.drawText(zr4Var.n, 0.0f, max6 * 0.35f, paint3);
                    canvas2.restoreToCount(save3);
                } else {
                    float f10 = round;
                    if (zr4Var.i <= 0.0f) {
                        sin = 1.0f;
                        f = 0.45f;
                    } else {
                        f = 0.45f;
                        sin = (((float) Math.sin((zr4Var.k * zr4Var.i) + zr4Var.j)) * 0.2f) + 0.8f;
                    }
                    int round2 = Math.round(f10 * sin);
                    float max7 = Math.max(0.8f, (((1.0f - zr4Var.e) * 0.4f) + 0.5f) * zr4Var.f * 0.5f);
                    float f11 = round2;
                    g(paint2, e(0.3f, zr4Var.l, -1), 0.32f * f11);
                    canvas2.drawCircle(zr4Var.a, zr4Var.b, 2.0f * max7, paint2);
                    g(paint2, zr4Var.l, 0.88f * f11);
                    canvas2.drawCircle(zr4Var.a, zr4Var.b, max7, paint2);
                    if (zr4Var.e > 0.5f) {
                        g(paint2, e(0.7f, zr4Var.l, -1), of4.B(zr4Var.e, 0.5f, f11, 1.7f));
                        canvas2.drawCircle(zr4Var.a, zr4Var.b, max7 * f, paint2);
                    }
                }
            }
        }
    }

    public final void d(Canvas canvas, float f, float f2, float f3) {
        int save = canvas.save();
        canvas.translate(0.0f, f3);
        canvas.scale(f, f2);
        canvas.drawPath(this.g, this.d);
        canvas.restoreToCount(save);
    }

    public final void f(long j) {
        float f;
        float f2;
        if (j > 0) {
            float z = of4.z(j, 16.0f, 3.0f, 0.25f);
            for (int i = this.p - 1; i >= 0; i--) {
                zr4[] zr4VarArr = this.b;
                zr4 zr4Var = zr4VarArr[i];
                float f3 = zr4Var.p;
                if (f3 > 0.0f) {
                    zr4Var.p = f3 - z;
                } else {
                    zr4Var.k = zr4Var.k + z;
                    zr4Var.x = (zr4Var.y * z) + zr4Var.x;
                    float f4 = (zr4Var.t * z) + zr4Var.c;
                    zr4Var.c = f4;
                    if (zr4Var.z != 0.0f) {
                        zr4Var.c = yz4.A((float) Math.sin((zr4Var.k * zr4Var.A) + zr4Var.C), zr4Var.z, z, f4);
                        zr4Var.d = (((float) Math.cos((zr4Var.k * zr4Var.B) + zr4Var.D)) * zr4Var.z * 0.6f * z) + zr4Var.d;
                    }
                    float f5 = zr4Var.w;
                    if (f5 == 0.0f) {
                        f = f5;
                        f2 = 0.0f;
                    } else {
                        float sin = (float) Math.sin(zr4Var.x);
                        f = zr4Var.w;
                        f2 = sin * f;
                    }
                    zr4Var.a = rq5.z(zr4Var.c, f2, z, zr4Var.a);
                    float f6 = (zr4Var.d * z) + zr4Var.b;
                    zr4Var.b = f6;
                    if (zr4Var.m == 2 && f != 0.0f) {
                        zr4Var.b = (((float) Math.cos(zr4Var.x * 2.0f)) * zr4Var.w * 0.18f * z) + f6;
                        zr4Var.g = yz4.A((float) Math.cos(zr4Var.x), 1.9f, z, zr4Var.g);
                    }
                    zr4Var.d = (zr4Var.r * z) + zr4Var.d;
                    double d = z;
                    float pow = (float) Math.pow(1.0f - Math.min(0.5f, zr4Var.s), d);
                    zr4Var.c *= pow;
                    zr4Var.d = (1.0f - ((1.0f - pow) * 0.55f)) * zr4Var.d;
                    float f7 = zr4Var.g;
                    float f8 = zr4Var.u;
                    zr4Var.g = (f8 * z) + f7;
                    float f9 = zr4Var.v;
                    if (f9 < 1.0f) {
                        zr4Var.u = f8 * ((float) Math.pow(f9, d));
                    }
                    if (zr4Var.E) {
                        float f10 = zr4Var.G;
                        float f11 = zr4Var.F;
                        if (f10 > f11) {
                            float f12 = zr4Var.f * 0.32f;
                            float f13 = zr4Var.a;
                            if (f13 - f12 < f11) {
                                zr4Var.a = f11 + f12;
                                float f14 = zr4Var.c;
                                if (f14 < 0.0f) {
                                    zr4Var.c = (-f14) * zr4Var.I;
                                }
                            } else if (f13 + f12 > f10) {
                                zr4Var.a = f10 - f12;
                                float f15 = zr4Var.c;
                                if (f15 > 0.0f) {
                                    zr4Var.c = (-f15) * zr4Var.I;
                                }
                            }
                            float f16 = zr4Var.b + f12;
                            float f17 = zr4Var.H;
                            if (f16 > f17) {
                                zr4Var.b = f17 - f12;
                                float f18 = zr4Var.d;
                                if (f18 > 0.0f) {
                                    zr4Var.d = f18 < zr4Var.r * 2.5f ? 0.0f : (-f18) * zr4Var.I;
                                }
                                zr4Var.c = zr4Var.c * ((float) Math.pow(0.9649999737739563d, d));
                                float degrees = (float) Math.toDegrees(zr4Var.c / Math.max(1.0f, f12));
                                float f19 = zr4Var.u;
                                zr4Var.u = (Math.min(1.0f, z * 0.25f) * (degrees - f19)) + f19;
                            }
                        }
                    }
                    float f20 = zr4Var.e - (zr4Var.q * z);
                    zr4Var.e = f20;
                    if (f20 <= 0.0f) {
                        zr4 zr4Var2 = zr4VarArr[i];
                        zr4Var2.n = null;
                        zr4Var2.o = null;
                        int i2 = this.p - 1;
                        this.p = i2;
                        zr4VarArr[i] = zr4VarArr[i2];
                        zr4VarArr[i2] = zr4Var2;
                    }
                }
            }
        }
    }
}
