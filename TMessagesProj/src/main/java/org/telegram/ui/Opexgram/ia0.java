package org.telegram.ui.Opexgram;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.Editable;
import android.text.Layout;
import org.telegram.ui.Components.EditTextBoldCursor;

public final class ia0 {
    public int h;
    public int i;
    public float l;
    public float m;
    public long n;
    public long q;
    public long r;
    public long s;
    public long t;
    public float u;
    public long v;
    public boolean w;
    public final Paint a = new Paint(1);
    public final RectF b = new RectF();
    public final RectF c = new RectF();
    public final float[] d = new float[3];
    public final float[] e = new float[70];
    public final long[] f = new long[14];
    public final int[] g = new int[14];
    public float j = Float.NaN;
    public float k = Float.NaN;
    public int o = -1;
    public int p = -1;

    public static int b(long j, float[] fArr, int i) {
        Color.colorToHSV(i, fArr);
        fArr[0] = ((j % 4000) * 360.0f) / 4000.0f;
        fArr[1] = Math.max(0.6f, fArr[1]);
        fArr[2] = Math.max(0.8f, fArr[2]);
        return Color.HSVToColor(Color.alpha(i), fArr);
    }

    public static float d(long j, long j2, long j3) {
        if (j != 0) {
            float progress = (float) (j3 - j) / (float) j2;
            if (progress < 1.0f) {
                return (float) Math.sin(Math.max(0.0f, progress) * Math.PI);
            }
        }
        return 0.0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x04a4  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x04b4  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0560  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0635  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0647 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:174:0x069b  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x06a6  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x06bc  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x06cc  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x06dc  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x06f2  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x069e  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x061d  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x04b8  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x04ae  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x046a  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x034c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long a(EditTextBoldCursor editTextBoldCursor, Canvas canvas, ep4 ep4Var, int i, boolean z, long j) {
        float y;
        float y2;
        float f;
        float f2;
        Editable editable;
        float f3;
        boolean z2;
        float f4;
        float f5 = 0.0f;
        float f6 = 0.0f;
        float f7 = 0.0f;
        long j2 = 0L;
        float f8 = 0.0f;
        float f9;
        float f10 = 0.0f;
        float f11 = 0.0f;
        float f12;
        float f13 = 0.0f;
        float f14 = 0.0f;
        boolean z3 = false;
        float f15 = 0.0f;
        float f16 = 0.0f;
        float f17 = 0.0f;
        float f18 = 0.0f;
        float signum = 0.0f;
        float f19 = 0.0f;
        float f20 = 0.0f;
        boolean z4 = false;
        long j3;
        long j4;
        float f21;
        float f22;
        boolean z5;
        boolean z6;
        float f23 = 0.0f;
        float[] fArr;
        Canvas canvas2;
        boolean z7 = false;
        boolean z8;
        long j5;
        long j6;
        long j7;
        long j8;
        long j9;
        long j10;
        boolean z9;
        float f24;
        int i2;
        float f25;
        float[] fArr2;
        float f26;
        float f27;
        float f28;
        float f29;
        float f30;
        float f31;
        float f32;
        float f33;
        float f34;
        float f35;
        int i3;
        int i4;
        float f36;
        float f37;
        boolean z10 = this.w;
        if (z) {
            if (!z10) {
                this.w = true;
                this.v = j;
            }
            Layout layout = editTextBoldCursor.getLayout();
            Editable text = editTextBoldCursor.getText();
            int selectionStart = editTextBoldCursor.getSelectionStart();
            if (layout != null && selectionStart >= 0 && selectionStart == editTextBoldCursor.getSelectionEnd()) {
                int min = Math.min(selectionStart, text.length());
                int i5 = this.o;
                if (min != i5) {
                    int abs = Math.abs(min - i5);
                    if (this.o >= 0 && abs > 2) {
                        this.u = Math.min(1.0f, abs / 18.0f);
                        this.t = j;
                    }
                    this.o = min;
                    this.v = j;
                }
                float compoundPaddingLeft = editTextBoldCursor.getCompoundPaddingLeft();
                float totalPaddingTop = editTextBoldCursor.getTotalPaddingTop();
                int lineForOffset = layout.getLineForOffset(min);
                float primaryHorizontal = layout.getPrimaryHorizontal(min) + compoundPaddingLeft;
                float lineTop = layout.getLineTop(lineForOffset) + totalPaddingTop;
                float lineBottom = layout.getLineBottom(lineForOffset) + totalPaddingTop;
                float f38 = (lineTop + lineBottom) / 2.0f;
                float max = Math.max(1.0f, lineBottom - lineTop);
                long previousFrame = this.n;
                float min2 = previousFrame == 0L ? 16.0f : Math.min(50.0f, j - previousFrame);
                this.n = j;
                int i6 = ep4Var.n;
                boolean z11 = ep4Var.t;
                int i7 = ep4Var.s;
                float f39 = min2;
                boolean z12 = ep4Var.p;
                int i8 = ep4Var.r;
                float min3 = Math.min(1.0f, ((i6 / 100.0f) * f39) / 16.0f);
                if (Float.isNaN(this.k)) {
                    this.k = primaryHorizontal;
                    this.l = f38;
                    y2 = f38;
                    y = primaryHorizontal;
                } else {
                    float f40 = this.k;
                    y = nv1.y(primaryHorizontal, f40, min3, f40);
                    this.k = y;
                    float f41 = this.l;
                    y2 = nv1.y(f38, f41, min3, f41);
                    this.l = y2;
                }
                float f42 = primaryHorizontal - y;
                float f43 = f38 - y2;
                float hypot = (float) Math.hypot(f42, f43);
                float f44 = this.m;
                this.m = (Math.min(1.0f, (0.32f * f39) / 16.0f) * (hypot - f44)) + f44;
                float f45 = editTextBoldCursor.getResources().getDisplayMetrics().density;
                boolean z13 = i8 == 3 || i8 == 4;
                float f46 = (i8 != 1 ? i8 != 2 ? 3.0f : 5.0f : 1.5f) * f45;
                float f47 = f45 * 15.0f;
                int i9 = (min >= text.length() || !layout.isRtlCharAt(min)) ? 1 : -1;
                if (z13) {
                    f2 = 0.0f;
                    f = f45;
                    float measureText = editTextBoldCursor.getPaint().measureText("o");
                    if (min < text.length()) {
                        f36 = measureText;
                        if (text.charAt(min) != '\n') {
                            int min4 = Math.min(text.length(), Character.charCount(Character.codePointAt(text, min)) + min);
                            float abs2 = layout.getLineForOffset(min4) == lineForOffset ? Math.abs(layout.getPrimaryHorizontal(min4) - layout.getPrimaryHorizontal(min)) : editTextBoldCursor.getPaint().measureText(text, min, min4);
                            if (abs2 > 0.0f) {
                                f37 = Math.max(f36 * 0.5f, abs2);
                                if (!Float.isNaN(this.j)) {
                                    float f48 = this.j;
                                    f37 = nv1.y(f37, f48, min3, f48);
                                }
                                this.j = f37;
                            }
                        }
                    } else {
                        f36 = measureText;
                    }
                    f37 = f36;
                    if (!Float.isNaN(this.j)) {
                    }
                    this.j = f37;
                } else {
                    f = f45;
                    f2 = 0.0f;
                }
                float f49 = this.k;
                float f50 = this.l;
                if (z12 && i8 == 4) {
                    editable = text;
                    f3 = f50;
                    if (this.q != 0 && (i4 = this.p) >= 0 && i4 <= editable.length() && layout.getLineForOffset(this.p) == lineForOffset) {
                        z2 = true;
                        if (z12) {
                            f4 = f43;
                            f5 = f38;
                            f6 = f2;
                            f7 = f42;
                            j2 = j;
                            f8 = f3;
                            f9 = f49;
                            f10 = f6;
                            f11 = f10;
                            f12 = f11;
                            f13 = f12;
                        } else {
                            if (z2 || (i3 = this.p) < 0 || i3 > editable.length()) {
                                f30 = f49;
                                f31 = 0.28f;
                                f5 = f38;
                                f6 = f2;
                                f7 = f42;
                                f32 = totalPaddingTop;
                                f33 = f3;
                                f34 = f6;
                            } else {
                                f30 = f49;
                                f5 = f38;
                                f31 = 0.28f;
                                f32 = totalPaddingTop;
                                f6 = f2;
                                f7 = f42;
                                f33 = f3;
                                f34 = d(this.q, 260L, j);
                            }
                            f4 = f43;
                            f12 = d(this.r, 340L, j);
                            j2 = j;
                            float d = d(this.s, 190L, j2);
                            f10 = d(this.t, 420L, j2) * this.u;
                            if (f34 > f6) {
                                int lineForOffset2 = layout.getLineForOffset(this.p);
                                float lineBottom2 = f32 + layout.getLineBottom(lineForOffset2);
                                float lineTop2 = (lineBottom2 - f32) - layout.getLineTop(lineForOffset2);
                                f9 = (((layout.getPrimaryHorizontal(this.p) + compoundPaddingLeft) - f30) * f34) + f30;
                                f35 = (((lineBottom2 - (lineTop2 * 0.08f)) - f33) * f34) + f33;
                            } else {
                                f35 = f33;
                                f9 = f30;
                            }
                            f8 = yz4.A(max, f31, f12, f35);
                            f11 = f34;
                            f13 = d;
                        }
                        if (z12) {
                            f14 = f12;
                            z3 = z11;
                            f15 = f6;
                            f16 = f15;
                        } else {
                            f14 = f12;
                            f16 = Math.min(1.0f, this.m / Math.max(f46, f47));
                            z3 = z11;
                            f15 = Math.min(rq5.C(f10, 0.7f, 1.0f, f47), w80.d(f10, 1.8f, 1.4f * f11, f46, rq5.C(f10, 0.28f, 0.46f, this.m)));
                        }
                        float f51 = f13;
                        float f52 = f15;
                        float max2 = Math.max(0.55f, ((f10 * 0.14f) + ((f14 * 0.1f) + ((f11 * 0.28f) + ((0.22f * f16) + 1.0f)))) - (f51 * 0.34f)) * (!z13 ? this.j : f46);
                        if (z13) {
                            f17 = 2.0f;
                            f18 = f9;
                        } else {
                            f17 = 2.0f;
                            f18 = x93.c(i9, max2, 2.0f, f9);
                        }
                        signum = Math.abs(f7) <= 0.1f ? Math.signum(f7) : primaryHorizontal >= f9 ? 1.0f : -1.0f;
                        float f53 = max2 / f17;
                        float f54 = (f18 - f53) - (signum >= f6 ? f52 : f6);
                        float f55 = f18 + f53;
                        if (signum < f6) {
                            f52 = f6;
                        }
                        float f56 = f55 + f52;
                        float f57 = (f14 * 0.08f) + (f11 * 0.1f) + (f16 * 0.18f) + 0.08f;
                        float f58 = f17;
                        float C = rq5.C(f51, 0.14f, f57, max);
                        float f59 = (f8 - f5) * 0.12f;
                        float f60 = f18;
                        if (i8 != 4) {
                            max2 = f * 2.5f;
                            f20 = (lineBottom - (max * 0.08f)) + f59;
                            f19 = f20 - max2;
                        } else {
                            float f61 = lineTop + C + f59;
                            float f62 = (lineBottom - C) + f59;
                            if (z13) {
                                max2 = Math.min(max2, f62 - f61) * 0.18f;
                            }
                            f19 = f61;
                            f20 = f62;
                        }
                        if (!z2) {
                            float b = qw3.b((j2 - this.q) / 480.0f);
                            float min5 = Math.min(Math.abs((primaryHorizontal - compoundPaddingLeft) - layout.getPrimaryHorizontal(this.p)), this.j * 3.0f);
                            float f63 = this.j * 0.7f;
                            if (b < 0.3f) {
                                float b2 = qw3.b(b / 0.3f);
                                f27 = ((3.0f - (b2 * f58)) * b2 * b2 * f63) + (-min5);
                                float f64 = this.j;
                                f29 = f64 - min5;
                                f28 = f64;
                                f26 = 1.0f;
                            } else {
                                float b3 = qw3.b((b - 0.3f) / 0.7f);
                                double d2 = b3;
                                f26 = 1.0f;
                                float cos = (0.007050801f * b3) + (1.0f - ((float) (Math.cos(d2 * 5.4d) * Math.exp((-4.5d) * d2))));
                                f27 = (f63 - min5) * (1.0f - cos);
                                float f65 = this.j;
                                f28 = f65;
                                f29 = (f65 - min5) + (min5 * cos);
                            }
                            float f66 = f * 2.5f;
                            float max3 = Math.max(0.7f, Math.min(1.9f, (float) Math.sqrt(f28 / Math.max(f26, f29 - f27)))) * f66;
                            float f67 = i9;
                            float f68 = (f27 * f67) + primaryHorizontal;
                            float f69 = (f67 * f29) + primaryHorizontal;
                            f54 = Math.min(f68, f69);
                            f56 = Math.max(f68, f69);
                            f20 = xu0.l(max3, f66, f58, lineBottom - (max * 0.08f));
                            float f70 = f20 - max3;
                            float f71 = max3 / f58;
                            f19 = f70;
                            max2 = f71;
                        } else if (f11 > f6) {
                            float max4 = Math.max(f46 * 2.7f, max * 0.36f);
                            float f72 = max4 / f58;
                            f54 = (((f60 - f72) - f54) * f11) + f54;
                            f56 = (((f60 + f72) - f56) * f11) + f56;
                            f19 += ((f8 - max4) - f19) * f11;
                            f20 = nv1.y(f8, f20, f11, f20);
                            max2 = nv1.y(f72, max2, f11, max2);
                        }
                        float f73 = f56;
                        float f74 = f54;
                        RectF rectF = this.b;
                        rectF.set(f74, f19, f73, f20);
                        int b4 = i7 != 2 ? b(j2, this.d, i) : i;
                        float f75 = i8 != 3 ? 0.38f : 1.0f;
                        boolean z14 = !z2 || hypot > 0.5f || this.m > 0.35f || f11 > 0.001f || f14 > 0.001f || f51 > 0.001f || f10 > 0.001f;
                        z4 = !ep4Var.o && editTextBoldCursor.hasWindowFocus();
                        if (z4 || z14) {
                            j3 = 500;
                            j4 = 300;
                            this.v = j2;
                        } else {
                            j4 = 300;
                            long j11 = this.v;
                            if (j2 < j11) {
                                this.v = j2;
                            } else {
                                long j12 = (j2 - j11) % 1000;
                                if (j12 >= 300) {
                                    if (j12 < 500) {
                                        float b5 = qw3.b((j12 - 300) / 200.0f);
                                        f21 = 1.0f - ((3.0f - (b5 * 2.0f)) * (b5 * b5));
                                        j3 = 500;
                                    } else if (j12 < 800) {
                                        j3 = 500;
                                        f21 = f6;
                                    } else {
                                        float b6 = qw3.b((j12 - 800) / 200.0f);
                                        j3 = 500;
                                        f21 = rq5.D(b6, 2.0f, 3.0f, b6 * b6);
                                    }
                                    float[] fArr3 = this.e;
                                    int[] iArr = this.g;
                                    long[] jArr = this.f;
                                    Paint paint = this.a;
                                    if (z3) {
                                        z5 = z14;
                                        int i10 = 0;
                                        z7 = false;
                                        while (true) {
                                            if (i10 >= this.i) {
                                                z6 = z4;
                                                break;
                                            }
                                            int i11 = ((this.h + 13) - i10) % 14;
                                            z6 = z4;
                                            long j13 = j2 - jArr[i11];
                                            if (j13 >= 220) {
                                                this.i = i10;
                                                break;
                                            }
                                            float f76 = 1.0f - (j13 / 220.0f);
                                            int i12 = iArr[i11];
                                            int round = Math.round(rq5.E(f76, f76, 0.45f, f75) * Color.alpha(i12));
                                            if (round <= 0) {
                                                f24 = f75;
                                                i2 = i10;
                                                f25 = f21;
                                                fArr2 = fArr3;
                                            } else {
                                                int i13 = i11 * 5;
                                                f24 = f75;
                                                float D = of4.D(1.0f, f76, 0.35f, 1.0f);
                                                float f77 = fArr3[i13];
                                                float f78 = fArr3[i13 + 2];
                                                float f79 = (f77 + f78) / 2.0f;
                                                float f80 = fArr3[i13 + 1];
                                                float f81 = fArr3[i13 + 3];
                                                float f82 = (f80 + f81) / 2.0f;
                                                float f83 = ((f78 - f77) / 2.0f) * D;
                                                float f84 = ((f81 - f80) / 2.0f) * D;
                                                float f85 = D * fArr3[i13 + 4];
                                                i2 = i10;
                                                float f86 = f79 + f83;
                                                f25 = f21;
                                                fArr2 = fArr3;
                                                RectF rectF2 = this.c;
                                                rectF2.set(f79 - f83, f82 - f84, f86, f82 + f84);
                                                paint.setColor(i12);
                                                paint.setAlpha(round);
                                                canvas.drawRoundRect(rectF2, f85, f85, paint);
                                            }
                                            i10 = i2 + 1;
                                            j2 = j;
                                            f75 = f24;
                                            f21 = f25;
                                            z4 = z6;
                                            fArr3 = fArr2;
                                            z7 = true;
                                        }
                                        f22 = f75;
                                        f23 = f21;
                                        fArr = fArr3;
                                        canvas2 = canvas;
                                    } else {
                                        f22 = f75;
                                        z5 = z14;
                                        z6 = z4;
                                        f23 = f21;
                                        fArr = fArr3;
                                        canvas2 = canvas;
                                        this.i = 0;
                                        z7 = false;
                                    }
                                    if (f23 > 0.004f) {
                                        paint.setColor(b4);
                                        rq5.t(f23 * f22, Color.alpha(b4), paint);
                                        canvas2.drawRoundRect(rectF, max2, max2, paint);
                                    }
                                    if (z3 || !z5) {
                                        z8 = z7;
                                    } else {
                                        int i14 = this.h;
                                        int i15 = (i14 + 13) % 14;
                                        int i16 = this.i;
                                        if (i16 <= 0 || j - jArr[i15] >= 12) {
                                            int i17 = i14 * 5;
                                            fArr[i17] = rectF.left;
                                            fArr[i17 + 1] = rectF.top;
                                            fArr[i17 + 2] = rectF.right;
                                            fArr[i17 + 3] = rectF.bottom;
                                            fArr[i17 + 4] = max2;
                                            jArr[i14] = j;
                                            iArr[i14] = b4;
                                            z9 = true;
                                            this.h = (i14 + 1) % 14;
                                            this.i = Math.min(14, i16 + 1);
                                        } else {
                                            z9 = true;
                                        }
                                        z8 = z9;
                                    }
                                    long j14 = z2 ? 480L : 260L;
                                    j5 = this.q;
                                    if (j5 != 0 || j - j5 < j14) {
                                        j6 = 0;
                                    } else {
                                        j6 = 0;
                                        this.q = 0L;
                                        this.p = -1;
                                    }
                                    j7 = this.r;
                                    if (j7 != j6 && j - j7 >= 340) {
                                        this.r = j6;
                                    }
                                    j8 = this.s;
                                    if (j8 != j6 && j - j8 >= 190) {
                                        this.s = j6;
                                    }
                                    j9 = this.t;
                                    if (j9 != j6 && j - j9 >= 420) {
                                        this.t = j6;
                                        this.u = f6;
                                    }
                                    if (Math.abs(f7) <= 0.5f || Math.abs(f4) > 0.5f || this.m > 0.2f || z8) {
                                        return 0L;
                                    }
                                    if (this.q != 0 || this.r != 0 || this.s != 0 || this.t != 0) {
                                        return 0L;
                                    }
                                    if (z6) {
                                        long max5 = Math.max(0L, j - this.v) % j3;
                                        j10 = max5 < j4 ? j4 - max5 : 0L;
                                    } else {
                                        j10 = -1;
                                    }
                                    if (i7 != 2) {
                                        return j10;
                                    }
                                    if (j10 == -1) {
                                        return 50L;
                                    }
                                    return Math.min(j10, 50L);
                                }
                            }
                            j3 = 500;
                        }
                        f21 = 1.0f;
                        float[] fArr32 = this.e;
                        int[] iArr2 = this.g;
                        long[] jArr2 = this.f;
                        Paint paint2 = this.a;
                        if (z3) {
                        }
                        if (f23 > 0.004f) {
                        }
                        if (z3) {
                        }
                        z8 = z7;
                        if (z2) {
                        }
                        j5 = this.q;
                        if (j5 != 0) {
                        }
                        j6 = 0;
                        j7 = this.r;
                        if (j7 != j6) {
                            this.r = j6;
                        }
                        j8 = this.s;
                        if (j8 != j6) {
                            this.s = j6;
                        }
                        j9 = this.t;
                        if (j9 != j6) {
                            this.t = j6;
                            this.u = f6;
                        }
                        if (Math.abs(f7) <= 0.5f) {
                        }
                        return 0L;
                    }
                } else {
                    editable = text;
                    f3 = f50;
                }
                z2 = false;
                if (z12) {
                }
                if (z12) {
                }
                float f512 = f13;
                float f522 = f15;
                float max22 = Math.max(0.55f, ((f10 * 0.14f) + ((f14 * 0.1f) + ((f11 * 0.28f) + ((0.22f * f16) + 1.0f)))) - (f512 * 0.34f)) * (!z13 ? this.j : f46);
                if (z13) {
                }
                if (Math.abs(f7) <= 0.1f) {
                }
                float f532 = max22 / f17;
                float f542 = (f18 - f532) - (signum >= f6 ? f522 : f6);
                float f552 = f18 + f532;
                if (signum < f6) {
                }
                float f562 = f552 + f522;
                float f572 = (f14 * 0.08f) + (f11 * 0.1f) + (f16 * 0.18f) + 0.08f;
                float f582 = f17;
                float C2 = rq5.C(f512, 0.14f, f572, max);
                float f592 = (f8 - f5) * 0.12f;
                float f602 = f18;
                if (i8 != 4) {
                }
                if (!z2) {
                }
                float f732 = f562;
                float f742 = f542;
                RectF rectF3 = this.b;
                rectF3.set(f742, f19, f732, f20);
                if (i7 != 2) {
                }
                if (i8 != 3) {
                }
                if (z2) {
                }
                if (ep4Var.o) {
                }
                if (z4) {
                }
                j3 = 500;
                j4 = 300;
                this.v = j2;
                f21 = 1.0f;
                float[] fArr322 = this.e;
                int[] iArr22 = this.g;
                long[] jArr22 = this.f;
                Paint paint22 = this.a;
                if (z3) {
                }
                if (f23 > 0.004f) {
                }
                if (z3) {
                }
                z8 = z7;
                if (z2) {
                }
                j5 = this.q;
                if (j5 != 0) {
                }
                j6 = 0;
                j7 = this.r;
                if (j7 != j6) {
                }
                j8 = this.s;
                if (j8 != j6) {
                }
                j9 = this.t;
                if (j9 != j6) {
                }
                if (Math.abs(f7) <= 0.5f) {
                }
                return 0L;
            }
        } else if (z10) {
            c();
            return -1L;
        }
        return -1L;
    }

    public final void c() {
        this.k = Float.NaN;
        this.m = 0.0f;
        this.n = 0L;
        this.o = -1;
        this.p = -1;
        this.q = 0L;
        this.r = 0L;
        this.s = 0L;
        this.t = 0L;
        this.u = 0.0f;
        this.w = false;
        this.i = 0;
        this.j = Float.NaN;
    }
}
