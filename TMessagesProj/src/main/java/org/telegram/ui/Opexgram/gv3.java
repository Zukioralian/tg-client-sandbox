package org.telegram.ui.Opexgram;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.os.SystemClock;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.AnimatedFloat;
import org.telegram.ui.Components.CubicBezierInterpolator;

public final class gv3 extends View {
    public long E;
    public boolean F;
    public Utilities.Callback G;
    public Runnable H;
    public final LinearGradient[] I;
    public final int[] J;
    public final int[] K;
    public final Matrix L;
    public int M;
    public int N;
    public final TextPaint a;
    public final AnimatedFloat b;
    public final fv3 c;
    public final fv3 d;
    public final fv3 e;
    public int f;
    public int h;
    public int l;
    public MessageObject n;
    public b43 p;
    public long[] r;
    public fi4 s;
    public int t;
    public long v;
    public long w;
    public long x;
    public boolean y;
    public float z;

    public gv3(Context context) {
        super(context);
        TextPaint textPaint = new TextPaint(1);
        this.a = textPaint;
        this.b = new AnimatedFloat(this, 0L, 380L, (TimeInterpolator) null);
        this.c = new fv3();
        this.d = new fv3();
        this.e = new fv3();
        this.f = -1;
        this.h = 0;
        this.l = -1;
        this.t = -1;
        this.z = 1.0f;
        this.I = new LinearGradient[3];
        this.J = new int[3];
        this.K = new int[3];
        this.L = new Matrix();
        textPaint.setColor(-1);
        textPaint.setTextSize(AndroidUtilities.dp(15.0f));
    }

    public static float g(fv3 fv3Var, long j) {
        return AndroidUtilities.lerp(1.0f, 0.5f, Utilities.clamp01((j - (fv3Var.r - 700)) / 700.0f));
    }

    public static float i(fv3 fv3Var, long j) {
        return (1.0f - Utilities.clamp01((j - fv3Var.s) / 300.0f)) * Utilities.clamp01((j - fv3Var.r) / 200.0f);
    }

    private void setActive(boolean z) {
        if (this.F != z) {
            this.F = z;
            Utilities.Callback callback = this.G;
            if (callback != null) {
                callback.run(Boolean.valueOf(z));
            }
        }
    }

    public final void a(fv3 fv3Var, int i) {
        a43 a43Var = (a43) this.p.a.get(i);
        String trim = a43Var.c.trim();
        fv3Var.a = i;
        fv3Var.r = a43Var.a;
        fv3Var.s = this.r[i];
        TextPaint textPaint = this.a;
        fv3Var.d = textPaint.measureText(trim);
        fv3Var.e = trim;
        StaticLayout staticLayout = new StaticLayout(trim, textPaint, AndroidUtilities.dp(4.0f) + ((int) Math.ceil(fv3Var.d)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        fv3Var.b = staticLayout;
        int lineCount = staticLayout.getLineCount();
        fv3Var.c = lineCount > 0 && fv3Var.b.getParagraphDirection(0) == -1;
        float f = 0.0f;
        fv3Var.k = fv3Var.b.getLineCount() > 0 ? fv3Var.b.getLineLeft(0) : 0.0f;
        fv3Var.p = Float.NaN;
        fv3Var.q = 0.0f;
        fv3Var.o = 0;
        int[] iArr = null;
        fv3Var.f = null;
        fv3Var.g = null;
        fv3Var.h = null;
        fv3Var.i = 0;
        int length = fv3Var.e.length();
        if (!fv3Var.c && length != 0 && fv3Var.b.getLineCount() != 0) {
            int[] iArr2 = new int[length << 1];
            float[] fArr = new float[length];
            float[] fArr2 = new float[length];
            int i2 = 0;
            int i3 = 0;
            while (i2 < length) {
                float primaryHorizontal = fv3Var.b.getPrimaryHorizontal(i2);
                if (i3 == 0 || primaryHorizontal > f + 0.05f) {
                    if (i3 > 0) {
                        fArr2[i3 - 1] = primaryHorizontal;
                    }
                    iArr2[i3 << 1] = i2;
                    fArr[i3] = primaryHorizontal;
                    i3++;
                    f = primaryHorizontal;
                }
                i2++;
                iArr2[(i3 << 1) - 1] = i2;
            }
            if (i3 > 0) {
                fArr2[i3 - 1] = fv3Var.b.getLineRight(0);
            }
            fv3Var.f = iArr2;
            fv3Var.g = fArr;
            fv3Var.h = fArr2;
            fv3Var.i = i3;
        }
        int[] c = b43.c(trim);
        int length2 = c.length / 2;
        fv3Var.n = length2;
        if (length2 == 0) {
            fv3Var.l = null;
            fv3Var.m = null;
            fv3Var.j = null;
            return;
        }
        int i4 = length2 + 1;
        fv3Var.l = new float[i4];
        fv3Var.m = new long[i4];
        float f2 = fv3Var.k;
        float lineRight = fv3Var.b.getLineRight(0);
        for (int i5 = 0; i5 < length2; i5++) {
            float primaryHorizontal2 = fv3Var.b.getPrimaryHorizontal(c[i5 << 1]);
            fv3Var.l[i5] = fv3Var.c ? lineRight - primaryHorizontal2 : primaryHorizontal2 - f2;
        }
        fv3Var.l[length2] = fv3Var.d;
        for (int i6 = 1; i6 <= length2; i6++) {
            float[] fArr3 = fv3Var.l;
            float f3 = fArr3[i6];
            float f4 = fArr3[i6 - 1];
            if (f3 < f4) {
                fArr3[i6] = f4;
            }
        }
        su8.b(a43Var, this.r[i], c, length2, fv3Var.m);
        int i7 = fv3Var.i;
        if (i7 > 0) {
            iArr = new int[i7];
            int i8 = 0;
            for (int i9 = 0; i9 < fv3Var.i; i9++) {
                int i10 = fv3Var.f[i9 << 1];
                while (true) {
                    int i11 = i8 + 1;
                    if (i11 < length2 && c[i11 << 1] <= i10) {
                        i8 = i11;
                    } else {
                        break;
                    }
                }
                iArr[i9] = i8;
            }
        }
        fv3Var.j = iArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x015b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Canvas canvas, fv3 fv3Var, float f, int i, float f2, boolean z, float f3, float f4, float f5, float f6) {
        LinearGradient linearGradient;
        float f7;
        float f8;
        TextPaint textPaint = null;
        float f9;
        float interpolation;
        float f10;
        float f11;
        float f12;
        TextPaint textPaint2;
        float f13;
        float f14;
        int i2;
        float f15;
        float f16;
        int i3;
        int i4;
        float cascade;
        float f17;
        float D;
        float f18 = f4;
        if (fv3Var.b == null) {
            return;
        }
        float f19 = 1.0f - ((z ? f2 : 1.0f - f2) * 0.04f);
        float f20 = i;
        float f21 = ((fv3Var.c ? 0.64f : 0.36f) * f20) - f;
        float height = fv3Var.b.getHeight() / 2.0f;
        float f22 = 1.0f;
        char c = fv3Var == this.d ? (char) 1 : fv3Var == this.e ? (char) 2 : (char) 0;
        int i5 = this.l | (-16777216);
        int i6 = this.M;
        LinearGradient[] linearGradientArr = this.I;
        if (i6 != i || this.N != i5) {
            this.M = i;
            this.N = i5;
            linearGradientArr[2] = null;
            linearGradientArr[1] = null;
            linearGradientArr[0] = null;
        }
        float f23 = 0.45f * f20;
        float f24 = -f;
        int round = Math.round(Math.min(Math.min(AndroidUtilities.dp(12.0f), f23), Math.max(0.0f, f24)));
        int round2 = Math.round(Math.min(Math.min(AndroidUtilities.dp(10.0f), f23), Math.max(0.0f, (f + fv3Var.d) - f20)));
        if (round > 0 || round2 > 0) {
            linearGradient = linearGradientArr[c];
            f7 = 0.0f;
            int[] iArr = this.K;
            int[] iArr2 = this.J;
            if (linearGradient == null || iArr2[c] != round || iArr[c] != round2) {
                iArr2[c] = round;
                iArr[c] = round2;
                int i7 = 16777215 & i5;
                f8 = 2.0f;
                linearGradient = new LinearGradient(0.0f, 0.0f, f20, 0.0f, new int[]{i7, i5, i5, i7}, new float[]{0.0f, round / f20, 1.0f - (round2 / f20), 1.0f}, Shader.TileMode.CLAMP);
                linearGradientArr[c] = linearGradient;
                if (linearGradient != null) {
                    Matrix matrix = this.L;
                    matrix.setTranslate(f24, f7);
                    if (f19 < 1.0f) {
                        float f25 = 1.0f / f19;
                        matrix.postScale(f25, f25, f21, height);
                    }
                    linearGradient.setLocalMatrix(matrix);
                }
                TextPaint textPaint3 = this.a;
                textPaint3.setShader(linearGradient);
                canvas.save();
                canvas.clipRect(getPaddingLeft(), 0, getWidth() - getPaddingRight(), getHeight());
                canvas.translate(getPaddingLeft() + f, (getHeight() - fv3Var.b.getHeight()) / f8);
                if (f19 < 1.0f) {
                    canvas.scale(f19, f19, f21, height);
                }
                if (fv3Var.i <= 0) {
                    float lineBaseline = fv3Var.b.getLineBaseline(0);
                    float f26 = f(fv3Var, z);
                    float f27 = fv3Var.i * (z ? 0.55f : 0.6f);
                    boolean z2 = (z || !fv3Var.t || fv3Var.m == null || fv3Var.j == null || this.h != 1) ? false : true;
                    float dp = AndroidUtilities.dp(14.0f);
                    float f28 = f2 * 0.1f;
                    int i8 = 0;
                    while (i8 < fv3Var.i) {
                        int[] iArr3 = fv3Var.f;
                        int i9 = i8 << 1;
                        int i10 = iArr3[i9];
                        int i11 = iArr3[i9 + 1];
                        if (i11 > i10) {
                            String str = fv3Var.e;
                            f15 = f8;
                            int i12 = i10;
                            while (true) {
                                if (i12 >= i11) {
                                    textPaint2 = textPaint3;
                                    f13 = f27;
                                    f14 = dp;
                                    i2 = i8;
                                    break;
                                }
                                if (Character.isWhitespace(str.charAt(i12))) {
                                    i12++;
                                    i10 = i10;
                                    i11 = i11;
                                    f22 = 1.0f;
                                } else {
                                    if (z2) {
                                        int min = Math.min(fv3Var.j[i8], fv3Var.n - 1);
                                        i4 = i10;
                                        if (min == 0) {
                                            cascade = Utilities.clamp01((this.w - (fv3Var.m[0] - 180)) / 260.0f);
                                            f16 = lineBaseline;
                                            i3 = i11;
                                        } else {
                                            long j = fv3Var.m[min - 1];
                                            f16 = lineBaseline;
                                            i3 = i11;
                                            cascade = Utilities.clamp01((this.w - j) / Math.max(140L, Math.min(260L, fv3Var.m[min] - j)));
                                        }
                                    } else {
                                        f16 = lineBaseline;
                                        i3 = i11;
                                        i4 = i10;
                                        cascade = AndroidUtilities.cascade(f2, i8, fv3Var.i, f27);
                                    }
                                    float clamp01 = z ? f22 - (cascade * cascade) : Utilities.clamp01(cascade * 1.6f);
                                    if (clamp01 <= 0.01f) {
                                        textPaint2 = textPaint3;
                                        f13 = f27;
                                        f14 = dp;
                                        i2 = i8;
                                        lineBaseline = f16;
                                    } else {
                                        float f29 = f3 - (((fv3Var.g[i8] + fv3Var.h[i8]) / f15) - fv3Var.k);
                                        float textSize = textPaint3.getTextSize();
                                        if (f29 < 0.0f) {
                                            float clamp012 = Utilities.clamp01((f29 / (textSize * 1.3f)) + f22);
                                            f13 = f27;
                                            f14 = dp;
                                            D = rq5.D(clamp012, f15, 3.0f, clamp012 * clamp012);
                                            f17 = f15;
                                        } else {
                                            f13 = f27;
                                            f14 = dp;
                                            float f30 = 0.9f * textSize;
                                            if (f29 <= f30) {
                                                D = f22;
                                                f17 = 2.0f;
                                            } else {
                                                float clamp013 = Utilities.clamp01(f22 - ((f29 - f30) / (textSize * 2.2f)));
                                                f17 = 2.0f;
                                                D = rq5.D(clamp013, 2.0f, 3.0f, clamp013 * clamp013);
                                            }
                                        }
                                        float clamp014 = Utilities.clamp01((f29 / f14) + 0.5f);
                                        textPaint3.setAlpha((int) (((0.120000005f * D * f5) + 0.88f) * AndroidUtilities.lerp(f18, f22, rq5.D(clamp014, f17, 3.0f, clamp014 * clamp014)) * clamp01 * f6 * 255.0f));
                                        canvas.save();
                                        canvas.translate(0.0f, (z ? -CubicBezierInterpolator.EASE_IN.getInterpolation(cascade) : 1.0f - CubicBezierInterpolator.EASE_OUT_BACK.getInterpolation(cascade)) * f26);
                                        float round3 = Math.round((D * f5) * 16.0f) / 16.0f;
                                        if (round3 <= 0.0f || f28 <= 0.0f) {
                                            lineBaseline = f16;
                                            f15 = 2.0f;
                                        } else {
                                            float f31 = (round3 * f28) + 1.0f;
                                            f15 = 2.0f;
                                            lineBaseline = f16;
                                            canvas.scale(f31, f31, (fv3Var.g[i8] + fv3Var.h[i8]) / 2.0f, lineBaseline);
                                        }
                                        textPaint2 = textPaint3;
                                        i2 = i8;
                                        canvas.drawText(fv3Var.e, i4, i3, fv3Var.g[i8], lineBaseline, (Paint) textPaint2);
                                        canvas.restore();
                                    }
                                }
                            }
                        } else {
                            textPaint2 = textPaint3;
                            f13 = f27;
                            f14 = dp;
                            i2 = i8;
                            f15 = f8;
                        }
                        i8 = i2 + 1;
                        textPaint3 = textPaint2;
                        f8 = f15;
                        f27 = f13;
                        dp = f14;
                        f22 = 1.0f;
                    }
                    textPaint = textPaint3;
                } else {
                    textPaint = textPaint3;
                    float clamp015 = z ? 1.0f - (f2 * f2) : Utilities.clamp01(f2 * 1.6f);
                    if (clamp015 > 0.01f) {
                        canvas.save();
                        if (z) {
                            interpolation = -CubicBezierInterpolator.EASE_IN.getInterpolation(f2);
                            f9 = 1.0f;
                        } else {
                            f9 = 1.0f;
                            interpolation = 1.0f - CubicBezierInterpolator.EASE_OUT_BACK.getInterpolation(f2);
                        }
                        canvas.translate(0.0f, f(fv3Var, z) * interpolation);
                        if (f3 <= 0.0f || f3 >= fv3Var.d || fv3Var.b.getLineCount() == 0) {
                            if (f3 > 0.0f) {
                                f18 = f9;
                            }
                            textPaint.setAlpha((int) rq5.E(clamp015, f18, f6, 255.0f));
                            fv3Var.b.draw(canvas);
                        } else {
                            float lineRight = fv3Var.c ? fv3Var.b.getLineRight(0) - f3 : fv3Var.k + f3;
                            int width = fv3Var.b.getWidth();
                            textPaint.setAlpha((int) (clamp015 * f6 * 255.0f));
                            if (fv3Var.c) {
                                f10 = width;
                                f11 = lineRight;
                            } else {
                                f10 = lineRight;
                                f11 = 0.0f;
                            }
                            if (f10 > f11) {
                                canvas.save();
                                canvas.clipRect(f11, 0.0f, f10, fv3Var.b.getHeight());
                                fv3Var.b.draw(canvas);
                                canvas.restore();
                            }
                            textPaint.setAlpha((int) rq5.E(clamp015, f18, f6, 255.0f));
                            if (fv3Var.c) {
                                f12 = 0.0f;
                            } else {
                                lineRight = width;
                                f12 = lineRight;
                            }
                            if (lineRight > f12) {
                                canvas.save();
                                canvas.clipRect(f12, 0.0f, lineRight, fv3Var.b.getHeight());
                                fv3Var.b.draw(canvas);
                                canvas.restore();
                            }
                        }
                        canvas.restore();
                    }
                }
                canvas.restore();
                textPaint.setShader(null);
                textPaint.setColor(this.l);
            }
        } else {
            f7 = 0.0f;
            linearGradient = null;
        }
        f8 = 2.0f;
        if (linearGradient != null) {
        }
        TextPaint textPaint32 = this.a;
        textPaint32.setShader(linearGradient);
        canvas.save();
        canvas.clipRect(getPaddingLeft(), 0, getWidth() - getPaddingRight(), getHeight());
        canvas.translate(getPaddingLeft() + f, (getHeight() - fv3Var.b.getHeight()) / f8);
        if (f19 < 1.0f) {
        }
        if (fv3Var.i <= 0) {
        }
        canvas.restore();
        textPaint.setShader(null);
        textPaint.setColor(this.l);
    }

    public final boolean c(int i) {
        return !TextUtils.isEmpty(((a43) this.p.a.get(i)).c.trim());
    }

    public final long d() {
        if (!this.y || this.x == 0) {
            return this.v;
        }
        return this.v + ((long) (Math.min(1500L, SystemClock.elapsedRealtime() - this.x) * this.z));
    }

    public final void e() {
        fi4 fi4Var = this.s;
        if (fi4Var != null) {
            fi4Var.a = true;
            this.s = null;
        }
        this.n = null;
        this.p = null;
        this.r = null;
        this.c.a();
        this.d.a();
        this.e.a();
        this.f = -1;
        setActive(false);
    }

    public final float f(fv3 fv3Var, boolean z) {
        return Math.min(this.a.getTextSize() * (z ? 0.62f : 0.5f), Math.max(AndroidUtilities.dp(2.0f), ((getHeight() - fv3Var.b.getHeight()) / 2.0f) + AndroidUtilities.dp(2.0f)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x004b, code lost:

        if ((((a43) r9.p.a.get(r2)).a - r10) > 5000) goto L20;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0077 A[Catch: all -> 0x0097, TryCatch #0 {all -> 0x0097, blocks: (B:21:0x0072, B:23:0x0077, B:25:0x007d, B:27:0x0081, B:28:0x0088, B:31:0x0094, B:34:0x0085), top: B:20:0x0072 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(long j) {
        int i;
        boolean z;
        fv3 fv3Var;
        int i2;
        boolean z2;
        AnimatedFloat animatedFloat;
        fv3 fv3Var2;
        b43 b43Var = this.p;
        int i3 = -1;
        if (b43Var != null && this.r != null) {
            int size = b43Var.a.size();
            i = this.p.b(this.t, j);
            this.t = i;
            if (i < 0 || i >= size || !c(i) || j >= this.r[i] + 800) {
                while (true) {
                    i++;
                    if (i >= size) {
                        break;
                    } else if (!c(i)) {
                    }
                }
            }
            z = false;
            fv3Var = this.c;
            if (i >= 0 && i != (i2 = fv3Var.a)) {
                z2 = this.F;
                animatedFloat = this.b;
                fv3Var2 = this.d;
                if (z2 || i2 < 0) {
                    fv3Var2.a();
                    animatedFloat.force(1.0f);
                } else {
                    fv3Var2.b(fv3Var);
                    animatedFloat.force(0.0f);
                }
                try {
                    if (this.h == 2) {
                        fv3 fv3Var3 = this.e;
                        if (fv3Var3.a == i && fv3Var3.b != null) {
                            fv3Var.b(fv3Var3);
                            fv3Var.t = j >= fv3Var.r - 180;
                        }
                    }
                    a(fv3Var, i);
                    fv3Var.t = j >= fv3Var.r - 180;
                } catch (Throwable unused) {
                    fv3Var.a();
                }
            }
            i3 = i;
            if (i3 >= 0 && fv3Var.a >= 0) {
                z = true;
            }
            setActive(z);
        }
        i = -1;
        z = false;
        fv3Var = this.c;
        if (i >= 0) {
            z2 = this.F;
            animatedFloat = this.b;
            fv3Var2 = this.d;
            if (z2) {
            }
            fv3Var2.a();
            animatedFloat.force(1.0f);
            if (this.h == 2) {
            }
            a(fv3Var, i);
            fv3Var.t = j >= fv3Var.r - 180;
        }
        i3 = i;
        if (i3 >= 0) {
            z = true;
        }
        setActive(z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x016d, code lost:

        if (java.lang.Math.abs(r6 - r15) > r4) goto L78;
     */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0281  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        int i;
        float f3;
        float clamp01;
        float f4 = 0.0f;
        float max = 0.0f;
        float f5;
        boolean isNaN;
        float f6;
        float f7;
        float f8 = 0.0f;
        gv3 gv3Var = null;
        fv3 fv3Var;
        float f9;
        float f10;
        float f11;
        float f12;
        fv3 fv3Var2;
        float f13;
        float f14;
        long[] jArr;
        int i2;
        long d = d();
        h(d);
        int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
        if (width > 0) {
            fv3 fv3Var3 = this.c;
            if (fv3Var3.a >= 0) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long j = this.E;
                if (j != 0) {
                    long j2 = elapsedRealtime - j;
                    if (j2 <= 200) {
                        f = Math.min(0.05f, j2 / 1000.0f);
                        this.E = elapsedRealtime;
                        this.w = d;
                        f2 = this.b.set(1.0f);
                        i = fv3Var3.n;
                        if (i <= 0 && (jArr = fv3Var3.m) != null) {
                            int i3 = 0;
                            if (d <= jArr[0]) {
                                fv3Var3.o = 0;
                                f4 = 0.0f;
                            } else if (d >= jArr[i]) {
                                fv3Var3.o = i - 1;
                                f4 = fv3Var3.d;
                            } else {
                                int i4 = fv3Var3.o;
                                if (i4 >= 0 && i4 < i) {
                                    i3 = i4;
                                }
                                while (i3 > 0 && fv3Var3.m[i3] > d) {
                                    i3--;
                                }
                                while (true) {
                                    i2 = i3 + 1;
                                    if (i2 >= fv3Var3.n || fv3Var3.m[i2] > d) {
                                        break;
                                    } else {
                                        i3 = i2;
                                    }
                                }
                                fv3Var3.o = i3;
                                long j3 = fv3Var3.m[i3];
                                f3 = f2;
                                float clamp012 = Utilities.clamp01((d - j3) / (Math.max(j3 + 1, fv3Var3.m[i2]) - j3));
                                float[] fArr = fv3Var3.l;
                                clamp01 = AndroidUtilities.lerp(fArr[i3], fArr[i2], rq5.D(clamp012, 2.0f, 3.0f, clamp012 * clamp012));
                            }
                            f3 = f2;
                            fv3Var3.q = f4;
                            if (this.h == 2) {
                                float f15 = width;
                                boolean z = fv3Var3.c;
                                float f16 = f15 * (z ? 0.64f : 0.36f);
                                max = z ? (f16 - fv3Var3.d) + f4 : f16 - f4;
                            } else {
                                float f17 = fv3Var3.d;
                                float f18 = width;
                                if (f17 <= f18 * 0.45f) {
                                    max = (f18 - f17) / 2.0f;
                                } else {
                                    boolean z2 = fv3Var3.c;
                                    if (f17 > f18) {
                                        float f19 = (z2 ? 0.64f : 0.36f) * f18;
                                        max = Math.max(f18 - f17, Math.min(0.0f, z2 ? (f19 - f17) + f4 : f19 - f4));
                                    } else {
                                        if (!z2) {
                                            f5 = 0.0f;
                                            isNaN = Float.isNaN(fv3Var3.p);
                                            fv3 fv3Var4 = this.d;
                                            if (!isNaN) {
                                                if (this.h == 2 && fv3Var4.a >= 0 && !Float.isNaN(fv3Var4.p)) {
                                                    float dp = AndroidUtilities.dp(26.0f);
                                                    boolean z3 = fv3Var3.c;
                                                    float f20 = fv3Var4.p;
                                                    f14 = z3 ? (f20 - fv3Var3.d) - dp : f20 + fv3Var4.d + dp;
                                                }
                                                f14 = f5;
                                                fv3Var3.p = f14;
                                            } else {
                                                if (f > 0.0f) {
                                                    float f21 = fv3Var3.p;
                                                    f6 = 0.45f;
                                                    fv3Var3.p = nv1.y(1.0f, (float) Math.exp(f * (-18.0f)), f5 - f21, f21);
                                                    if (this.h == 2) {
                                                        int i5 = this.f;
                                                        int i6 = fv3Var3.a;
                                                        fv3 fv3Var5 = this.e;
                                                        if (i5 != i6) {
                                                            this.f = i6;
                                                            fv3Var5.a();
                                                            if (this.p != null && this.r != null && i6 >= 0) {
                                                                do {
                                                                    i6++;
                                                                    if (i6 >= this.p.a.size()) {
                                                                        break;
                                                                    }
                                                                } while (!c(i6));
                                                                if (i6 < this.p.a.size()) {
                                                                    try {
                                                                        a(fv3Var5, i6);
                                                                    } catch (Throwable unused) {
                                                                        fv3Var5.a();
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        float dp2 = AndroidUtilities.dp(26.0f);
                                                        float f22 = f3;
                                                        float interpolation = CubicBezierInterpolator.DEFAULT.getInterpolation(f22);
                                                        if (fv3Var4.a >= 0) {
                                                            boolean z4 = fv3Var3.c;
                                                            float f23 = fv3Var3.p;
                                                            f9 = dp2;
                                                            f11 = f4;
                                                            f10 = f22;
                                                            fv3Var2 = fv3Var5;
                                                            f7 = f5;
                                                            f12 = interpolation;
                                                            b(canvas, fv3Var4, z4 ? f23 + fv3Var3.d + dp2 : (f23 - dp2) - fv3Var4.d, width, 1.0f, false, fv3Var4.q, g(fv3Var4, d), i(fv3Var4, d), AndroidUtilities.lerp(1.0f, 0.3f, interpolation));
                                                        } else {
                                                            f9 = dp2;
                                                            f10 = f22;
                                                            f11 = f4;
                                                            f7 = f5;
                                                            f12 = interpolation;
                                                            fv3Var2 = fv3Var5;
                                                        }
                                                        if (fv3Var2.a >= 0) {
                                                            boolean z5 = fv3Var3.c;
                                                            float f24 = fv3Var3.p;
                                                            float f25 = z5 ? (f24 - f9) - fv3Var2.d : f24 + fv3Var3.d + f9;
                                                            fv3 fv3Var6 = fv3Var2;
                                                            f13 = 0.55f;
                                                            b(canvas, fv3Var6, f25, width, 1.0f, false, -AndroidUtilities.dp(14.0f), 0.5f, 0.0f, f12 * 0.55f);
                                                        } else {
                                                            f13 = 0.55f;
                                                        }
                                                        gv3Var = this;
                                                        fv3Var = fv3Var3;
                                                        gv3Var.b(canvas, fv3Var, fv3Var3.p, width, 1.0f, false, f11, g(fv3Var3, d), i(fv3Var3, d), AndroidUtilities.lerp(f13, 1.0f, f12));
                                                        f8 = f10;
                                                    } else {
                                                        float f26 = f4;
                                                        float f27 = f3;
                                                        f7 = f5;
                                                        if (fv3Var4.a >= 0 && !Float.isNaN(fv3Var4.p) && f27 < f6) {
                                                            b(canvas, fv3Var4, fv3Var4.p, width, Utilities.clamp01(f27 / f6), true, fv3Var4.q, g(fv3Var4, d), 0.0f, 1.0f);
                                                        }
                                                        f8 = f27;
                                                        gv3Var = this;
                                                        fv3Var = fv3Var3;
                                                        gv3Var.b(canvas, fv3Var, fv3Var3.p, width, x93.b(f8, 0.18f, 0.82f), false, f26, g(fv3Var3, d), i(fv3Var3, d), 1.0f);
                                                    }
                                                    if (f8 >= 1.0f || ((gv3Var.y && gv3Var.F) || Math.abs(f7 - fv3Var.p) > 0.5f)) {
                                                        gv3Var.invalidate();
                                                    }
                                                    return;
                                                }
                                                fv3Var3.p = f5;
                                            }
                                            f6 = 0.45f;
                                            if (this.h == 2) {
                                            }
                                            if (f8 >= 1.0f) {
                                            }
                                            gv3Var.invalidate();
                                        }
                                        max = f18 - f17;
                                    }
                                }
                            }
                            f5 = max;
                            isNaN = Float.isNaN(fv3Var3.p);
                            fv3 fv3Var42 = this.d;
                            if (!isNaN) {
                            }
                            f6 = 0.45f;
                            if (this.h == 2) {
                            }
                            if (f8 >= 1.0f) {
                            }
                            gv3Var.invalidate();
                        }
                        f3 = f2;
                        long max2 = Math.max(fv3Var3.r + 1, fv3Var3.s);
                        long j4 = fv3Var3.r;
                        clamp01 = Utilities.clamp01((d - j4) / (max2 - j4)) * fv3Var3.d;
                        f4 = clamp01;
                        fv3Var3.q = f4;
                        if (this.h == 2) {
                        }
                        f5 = max;
                        isNaN = Float.isNaN(fv3Var3.p);
                        fv3 fv3Var422 = this.d;
                        if (!isNaN) {
                        }
                        f6 = 0.45f;
                        if (this.h == 2) {
                        }
                        if (f8 >= 1.0f) {
                        }
                        gv3Var.invalidate();
                    }
                }
                f = 0.0f;
                this.E = elapsedRealtime;
                this.w = d;
                f2 = this.b.set(1.0f);
                i = fv3Var3.n;
                if (i <= 0) {
                }
                f3 = f2;
                long max22 = Math.max(fv3Var3.r + 1, fv3Var3.s);
                long j42 = fv3Var3.r;
                clamp01 = Utilities.clamp01((d - j42) / (max22 - j42)) * fv3Var3.d;
                f4 = clamp01;
                fv3Var3.q = f4;
                if (this.h == 2) {
                }
                f5 = max;
                isNaN = Float.isNaN(fv3Var3.p);
                fv3 fv3Var4222 = this.d;
                if (!isNaN) {
                }
                f6 = 0.45f;
                if (this.h == 2) {
                }
                if (f8 >= 1.0f) {
                }
                gv3Var.invalidate();
            }
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            this.c.p = Float.NaN;
            this.d.p = Float.NaN;
        }
    }

    public void setOnActiveChanged(Utilities.Callback<Boolean> callback) {
        this.G = callback;
    }

    public void setOnLyricsChanged(Runnable runnable) {
        this.H = runnable;
    }

    public void setTextColor(int i) {
        if (this.l == i) {
            return;
        }
        this.l = i;
        this.a.setColor(i);
        LinearGradient[] linearGradientArr = this.I;
        linearGradientArr[2] = null;
        linearGradientArr[1] = null;
        linearGradientArr[0] = null;
        invalidate();
    }

    public void setTrack(MessageObject messageObject) {
        MessageObject messageObject2 = this.n;
        if (messageObject2 != messageObject) {
            if (messageObject2 == null || messageObject == null || messageObject2.getId() != messageObject.getId() || messageObject2.getDialogId() != messageObject.getDialogId()) {
                fi4 fi4Var = this.s;
                if (fi4Var != null) {
                    fi4Var.a = true;
                    this.s = null;
                }
                this.h = hi4.c();
                this.n = messageObject;
                this.p = null;
                this.r = null;
                this.t = -1;
                this.c.a();
                this.d.a();
                this.e.a();
                this.f = -1;
                this.b.force(1.0f);
                setActive(false);
                invalidate();
                Runnable runnable = this.H;
                if (runnable != null) {
                    runnable.run();
                }
                if (messageObject == null || !messageObject.isMusic()) {
                    return;
                }
                this.s = gi4.c(messageObject, new hr2(this, (byte) 25));
            }
        }
    }
}
