package org.telegram.ui.Opexgram;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.AnimatedFloat;
import org.telegram.ui.Components.CubicBezierInterpolator;

public final class qi4 extends View {
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public final /* synthetic */ ri4 P;
    public final Paint a;
    public final Paint b;
    public final Paint c;
    private final Path d;
    public final float[] e;
    public final RectF f;
    public final RectF h;
    public final RectF[] l;
    public final AnimatedFloat[] n;
    public final float[] p;
    public final int[] r;
    public int s;
    public int t;
    public float v;
    public int w;
    public int x;
    public long y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qi4(ri4 ri4Var, Context context) {
        super(context);
        this.P = ri4Var;
        this.a = new Paint(1);
        this.b = new Paint(1);
        this.c = new Paint(1);
        this.d = new Path();
        this.e = new float[8];
        this.f = new RectF();
        this.h = new RectF();
        this.l = new RectF[7];
        this.n = new AnimatedFloat[7];
        this.p = new float[7];
        int[] iArr = ri4.n;
        this.r = new int[3];
        this.v = 1.0f;
        this.w = 2;
        this.x = -1;
        for (int i = 0; i < 7; i++) {
            this.l[i] = new RectF();
            this.n[i] = new AnimatedFloat(this, 0L, 420L, CubicBezierInterpolator.EASE_OUT_QUINT);
        }
        Paint paint = this.b;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        this.c.setStyle(style);
        this.c.setStrokeCap(Paint.Cap.ROUND);
        this.c.setStrokeJoin(Paint.Join.ROUND);
    }

    public static float c(float f) {
        return (AndroidUtilities.dp(14.0f) * f) + of4.f(16.0f, 3, AndroidUtilities.dp(5.0f) << 1);
    }

    public final void a(Canvas canvas, Paint paint, float f, float f2, float f3, float f4, float f5) {
        if (f3 <= f || f4 <= f2) {
            return;
        }
        RectF rectF = this.f;
        rectF.set(f, f2, f3, f4);
        float max = Math.max(0.0f, Math.min(f5, Math.min(f3 - f, f4 - f2) / 2.0f));
        canvas.drawRoundRect(rectF, max, max, paint);
    }

    public final void b(Canvas canvas, RectF rectF, float f) {
        float dp = AndroidUtilities.dp(10.0f);
        float dp2 = AndroidUtilities.dp(8.0f) + rectF.left;
        int multAlpha = Theme.multAlpha(this.G, 0.7f);
        Paint paint = this.a;
        paint.setColor(multAlpha);
        float f2 = dp / 2.0f;
        float f3 = dp2 + dp;
        a(canvas, paint, dp2, f - f2, f3, f2 + f, AndroidUtilities.dp(3.0f));
        float dp3 = f3 + AndroidUtilities.dp(7.0f);
        paint.setColor(this.J);
        d(canvas, dp3, f - AndroidUtilities.dpf2(2.5f), (((rectF.right - AndroidUtilities.dp(8.0f)) - dp3) * 0.7f) + dp3, AndroidUtilities.dpf2(2.5f) + f, paint);
    }

    public final void d(Canvas canvas, float f, float f2, float f3, float f4, Paint paint) {
        a(canvas, paint, f, f2, f3, f4, (f4 - f2) / 2.0f);
    }

    public final void e(Canvas canvas, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, Paint paint) {
        if (f3 <= f || f4 <= f2) {
            return;
        }
        float min = Math.min(f3 - f, f4 - f2) / 2.0f;
        float min2 = Math.min(f5, min);
        float[] fArr = this.e;
        fArr[1] = min2;
        fArr[0] = min2;
        float min3 = Math.min(f6, min);
        fArr[3] = min3;
        fArr[2] = min3;
        float min4 = Math.min(f7, min);
        fArr[5] = min4;
        fArr[4] = min4;
        float min5 = Math.min(f8, min);
        fArr[7] = min5;
        fArr[6] = min5;
        RectF rectF = this.f;
        rectF.set(f, f2, f3, f4);
        this.d.rewind();
        this.d.addRoundRect(rectF, fArr, Path.Direction.CW);
        canvas.drawPath(this.d, paint);
    }

    public final void f(Canvas canvas, RectF rectF, float f, float f2, float f3, float f4, float f5) {
        if (f2 <= f) {
            return;
        }
        float[] fArr = this.e;
        fArr[3] = f3;
        fArr[2] = f3;
        fArr[1] = f3;
        fArr[0] = f3;
        fArr[7] = f4;
        fArr[6] = f4;
        fArr[5] = f4;
        fArr[4] = f4;
        float f6 = rectF.left;
        float f7 = rectF.right;
        RectF rectF2 = this.f;
        rectF2.set(f6, f, f7, f2);
        this.d.rewind();
        this.d.addRoundRect(rectF2, fArr, Path.Direction.CW);
        int multAlpha = Theme.multAlpha(this.N, f5);
        Paint paint = this.a;
        paint.setColor(multAlpha);
        canvas.drawPath(this.d, paint);
        int i = this.M;
        Paint paint2 = this.b;
        nv1.q(f5, 0.7f, i, paint2);
        canvas.drawPath(this.d, paint2);
    }

    /* JADX WARN: Removed duplicated region for block: B:143:0x0b27  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0b2c  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0b3f  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0bc3  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0c59  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0cbc  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0ba2  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0b31  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0b29  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0348  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        char c;
        int i;
        float f;
        int i2;
        int i3;
        ri4 ri4Var;
        float[] fArr;
        RectF rectF;
        float f2;
        RectF[] rectFArr;
        Paint paint;
        float f3;
        ri4 ri4Var2;
        float f4;
        float[] fArr2;
        RectF rectF2;
        float f5;
        float f6;
        Canvas canvas2;
        int i4;
        float f7;
        qi4 qi4Var;
        Paint paint2;
        ri4 ri4Var3;
        RectF rectF3;
        float f8;
        float f9;
        float f10;
        qi4 qi4Var2;
        boolean z;
        float f11;
        float f12;
        float f13;
        Canvas canvas3;
        Paint paint3;
        float f14;
        RectF rectF4;
        int i5;
        float f15;
        Canvas canvas4;
        int i6;
        float f16;
        float f17;
        float f18;
        float f19;
        Paint paint4;
        float f20;
        int i7;
        float f21;
        float f22;
        float f23;
        int width = getWidth();
        int height = getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        int i8 = this.s;
        RectF rectF5 = this.h;
        RectF[] rectFArr2 = this.l;
        if (i8 == width && this.t == height) {
            f = 1.0f;
            c = 6;
            i = 1;
            i2 = 2;
            i3 = 3;
        } else {
            this.s = width;
            this.t = height;
            float max = Math.max(2.0f, AndroidUtilities.dpf2(1.0f)) / 2.0f;
            float f24 = width;
            c = 6;
            float f25 = height;
            i = 1;
            rectF5.set(max, max, f24 - max, f25 - max);
            float dp = AndroidUtilities.dp(240.0f);
            float f26 = f25 / dp;
            this.v = f26;
            float f27 = f24 / f26;
            float dp2 = AndroidUtilities.dp(10.0f);
            float f28 = f27 - dp2;
            rectFArr2[6].set(dp2, dp2, f28, AndroidUtilities.dp(18.0f) + dp2);
            float dp3 = rectFArr2[6].bottom + AndroidUtilities.dp(8.0f);
            f = 1.0f;
            rectFArr2[0].set(dp2, dp3, f28, AndroidUtilities.dp(26.0f) + dp3);
            float f29 = dp - dp2;
            rectFArr2[5].set(dp2, f29 - AndroidUtilities.dp(40.0f), f28, f29);
            float dp4 = rectFArr2[0].bottom + AndroidUtilities.dp(8.0f);
            float dp5 = rectFArr2[5].top - AndroidUtilities.dp(8.0f);
            float y = nv1.y(f27 - (dp2 * 2.0f), AndroidUtilities.dp(8.0f), 0.54f, dp2);
            rectFArr2[1].set(dp2, dp4, y, dp5);
            float dp6 = AndroidUtilities.dp(8.0f) + y;
            float y2 = nv1.y(dp5, dp4, 0.56f, dp4);
            i2 = 2;
            i3 = 3;
            rectFArr2[2].set(dp6, dp4, f28, y2 - (AndroidUtilities.dp(8.0f) / 2.0f));
            rectFArr2[3].set(dp6, (AndroidUtilities.dp(8.0f) / 2.0f) + y2, f28, dp5);
            float dp7 = y - AndroidUtilities.dp(6.0f);
            float dp8 = dp4 + AndroidUtilities.dp(24.0f);
            rectFArr2[4].set(of4.D(y, dp2, 0.62f, dp7), dp8, dp7, c(1.0f) + dp8);
        }
        float dp9 = AndroidUtilities.dp(18.0f);
        int i9 = this.z;
        Paint paint5 = this.a;
        paint5.setColor(i9);
        canvas.drawRoundRect(rectF5, dp9, dp9, paint5);
        int i10 = 0;
        while (true) {
            ri4Var = this.P;
            fArr = this.p;
            if (i10 >= 7) {
                break;
            }
            fArr[i10] = this.n[i10].set((ri4Var.l & (i << i10)) != 0 ? f : 0.0f);
            i10++;
        }
        canvas.save();
        float f30 = this.v;
        canvas.scale(f30, f30);
        RectF rectF6 = rectFArr2[c];
        float f31 = fArr[c];
        if (f31 < f) {
            paint5.setColor(Theme.multAlpha(this.E, f - f31));
            rectF = rectF6;
            rectFArr = rectFArr2;
            f2 = f31;
            a(canvas, paint5, rectF6.left, rectF6.top, rectF6.right, rectF6.bottom, AndroidUtilities.dp(6.0f));
            paint = paint5;
        } else {
            rectF = rectF6;
            f2 = f31;
            rectFArr = rectFArr2;
            paint = paint5;
        }
        float centerY = rectF.centerY();
        int i11 = this.F;
        Paint paint6 = this.c;
        paint6.setColor(i11);
        paint6.setStrokeWidth(AndroidUtilities.dpf2(1.5f));
        RectF rectF7 = rectF;
        float lerp = rectF7.left + AndroidUtilities.lerp(AndroidUtilities.dp(7.0f), AndroidUtilities.dp(9.0f), f2);
        canvas.drawLine(lerp, centerY, AndroidUtilities.dp(8.0f) + lerp, centerY, paint6);
        canvas.drawLine(lerp, centerY, AndroidUtilities.dpf2(3.5f) + lerp, centerY - AndroidUtilities.dpf2(3.5f), paint6);
        canvas.drawLine(lerp, centerY, AndroidUtilities.dpf2(3.5f) + lerp, AndroidUtilities.dpf2(3.5f) + centerY, paint6);
        float lerp2 = rectF7.right - AndroidUtilities.lerp(AndroidUtilities.dp(11.0f), AndroidUtilities.dp(13.0f), f2);
        int i12 = this.F;
        Paint paint7 = this.b;
        paint7.setColor(i12);
        paint7.setStrokeWidth(AndroidUtilities.dpf2(1.5f));
        canvas.drawCircle(lerp2 - AndroidUtilities.dp(f), centerY - AndroidUtilities.dp(f), AndroidUtilities.dpf2(3.5f), paint7);
        canvas.drawLine(AndroidUtilities.dpf2(1.5f) + lerp2, AndroidUtilities.dpf2(1.5f) + centerY, AndroidUtilities.dpf2(3.5f) + lerp2, AndroidUtilities.dpf2(3.5f) + centerY, paint6);
        float width2 = rectF7.width() * 0.36f;
        float lerp3 = AndroidUtilities.lerp(rectF7.left + AndroidUtilities.dp(26.0f), rectF7.centerX() - (width2 / 2.0f), f2);
        float lerp4 = AndroidUtilities.lerp(AndroidUtilities.dpf2(3.0f), AndroidUtilities.dpf2(2.5f), f2);
        paint.setColor(this.J);
        qi4 qi4Var3 = this;
        Paint paint8 = paint;
        qi4Var3.d(canvas, lerp3, centerY - lerp4, lerp3 + width2, centerY + lerp4, paint8);
        Paint paint9 = paint8;
        RectF rectF8 = rectFArr[0];
        float f32 = fArr[0];
        float lerp5 = AndroidUtilities.lerp(0, AndroidUtilities.dp(6.0f), f32);
        float e = yz4.e(lerp5, 2.0f, rectF8.width(), 3.0f);
        float height2 = rectF8.height() / 2.0f;
        if (f32 < f) {
            f4 = 3.0f;
            paint9.setColor(Theme.multAlpha(qi4Var3.E, f - f32));
            f3 = lerp5;
            fArr2 = fArr;
            f6 = e;
            rectF2 = rectF8;
            ri4Var2 = ri4Var;
            f5 = f32;
            qi4Var3.a(canvas, paint9, rectF8.left, rectF8.top, rectF8.right, rectF8.bottom, height2);
        } else {
            f3 = lerp5;
            ri4Var2 = ri4Var;
            f4 = 3.0f;
            fArr2 = fArr;
            rectF2 = rectF8;
            f5 = f32;
            f6 = e;
        }
        float f33 = height2;
        int i13 = 0;
        for (int i14 = i3; i13 < i14; i14 = 3) {
            float z2 = rq5.z(f6, f3, i13, rectF2.left);
            float f34 = z2 + f6;
            if (i13 == 0) {
                float lerp6 = AndroidUtilities.lerp(AndroidUtilities.dp(f4), 0, f5);
                paint9.setColor(qi4Var3.H);
                i7 = i13;
                qi4Var3.a(canvas, paint9, z2 + lerp6, rectF2.top + lerp6, f34 - lerp6, rectF2.bottom - lerp6, f33 - lerp6);
            } else {
                i7 = i13;
                if (f5 > 0.0f) {
                    paint9.setColor(Theme.multAlpha(qi4Var3.E, f5));
                    f21 = f33;
                    f22 = z2;
                    f23 = f34;
                    qi4Var3.a(canvas, paint9, f22, rectF2.top, f23, rectF2.bottom, f21);
                    float f35 = 0.21f * f6;
                    float f36 = (f22 + f23) / 2.0f;
                    float centerY2 = rectF2.centerY();
                    paint9.setColor(i7 != 0 ? qi4Var3.G : qi4Var3.J);
                    Paint paint10 = paint9;
                    qi4Var3.d(canvas, f36 - f35, centerY2 - AndroidUtilities.dpf2(2.5f), f36 + f35, AndroidUtilities.dpf2(2.5f) + centerY2, paint10);
                    paint9 = paint10;
                    i13 = i7 + 1;
                    f33 = f21;
                }
            }
            f21 = f33;
            f22 = z2;
            f23 = f34;
            float f352 = 0.21f * f6;
            float f362 = (f22 + f23) / 2.0f;
            float centerY22 = rectF2.centerY();
            paint9.setColor(i7 != 0 ? qi4Var3.G : qi4Var3.J);
            Paint paint102 = paint9;
            qi4Var3.d(canvas, f362 - f352, centerY22 - AndroidUtilities.dpf2(2.5f), f362 + f352, AndroidUtilities.dpf2(2.5f) + centerY22, paint102);
            paint9 = paint102;
            i13 = i7 + 1;
            f33 = f21;
        }
        RectF rectF9 = rectFArr[i];
        float f37 = fArr2[i];
        float lerp7 = AndroidUtilities.lerp(0.0f, AndroidUtilities.dpf2(1.5f), f37);
        float lerp8 = AndroidUtilities.lerp(0, AndroidUtilities.dp(5.0f), f37);
        float height3 = ((rectF9.height() - lerp7) - lerp8) / f4;
        float lerp9 = AndroidUtilities.lerp(AndroidUtilities.dp(6.0f), AndroidUtilities.dp(12.0f), f37);
        float lerp10 = AndroidUtilities.lerp(0, AndroidUtilities.dp(4.0f), f37);
        float lerp11 = AndroidUtilities.lerp(0, AndroidUtilities.dp(12.0f), f37);
        float dp10 = AndroidUtilities.dp(11.0f);
        paint9.setColor(qi4Var3.E);
        int i15 = 0;
        int i16 = 3;
        while (i15 < i16) {
            int i17 = i;
            float f38 = (i15 * height3) + rectF9.top + (i15 > 0 ? lerp8 : 0.0f) + (i15 > i17 ? lerp7 : 0.0f);
            if (i15 == 0) {
                f16 = lerp10;
                lerp10 = lerp9;
            } else if (i15 == i17) {
                f16 = lerp10;
                lerp10 = lerp11;
            } else {
                f16 = lerp10;
            }
            if (i15 == 0) {
                f17 = lerp8;
                f19 = f38;
                paint4 = paint9;
                f18 = dp10;
                f20 = lerp11;
            } else {
                int i18 = i2;
                f17 = lerp8;
                f18 = dp10;
                f19 = f38;
                paint4 = paint9;
                f20 = i15 == i18 ? lerp9 : f16;
            }
            qi4Var3 = this;
            qi4Var3.e(canvas, rectF9.left, f19, rectF9.right, f19 + height3, lerp10, lerp10, f20, f20, paint4);
            paint9 = paint4;
            i15++;
            dp10 = f18;
            i16 = 3;
            f37 = f37;
            rectF5 = rectF5;
            lerp8 = f17;
            lerp10 = f16;
            lerp9 = lerp9;
            lerp11 = lerp11;
            dp9 = dp9;
            i = 1;
            i2 = 2;
        }
        float f39 = f37;
        float f40 = lerp8;
        float f41 = dp9;
        RectF rectF10 = rectF5;
        float[] fArr3 = fArr2;
        float f42 = dp10;
        int i19 = i16;
        int i20 = 0;
        while (i20 < i19) {
            float f43 = (i20 * height3) + rectF9.top + (i20 > 0 ? f40 : 0.0f) + (i20 > 1 ? lerp7 : 0.0f);
            float f44 = (height3 / 2.0f) + f43;
            float dp11 = rectF9.left + AndroidUtilities.dp(8.0f) + f42;
            paint9.setColor(qi4Var3.r[i20]);
            canvas.drawCircle(dp11, f44, f42, paint9);
            float dp12 = dp11 + f42 + AndroidUtilities.dp(8.0f);
            float dp13 = (rectF9.right - AndroidUtilities.dp(8.0f)) - dp12;
            paint9.setColor(qi4Var3.J);
            Paint paint11 = paint9;
            qi4Var3.d(canvas, dp12, f44 - AndroidUtilities.dp(7.0f), (0.46f * dp13) + dp12, f44 - AndroidUtilities.dp(f), paint11);
            paint11.setColor(qi4Var3.K);
            qi4Var3.d(canvas, dp12, f44 + AndroidUtilities.dp(f4), (dp13 * 0.8f) + dp12, f44 + AndroidUtilities.dp(8.0f), paint11);
            qi4 qi4Var4 = qi4Var3;
            if (i20 < 2 && f39 < f) {
                paint6.setColor(Theme.multAlpha(qi4Var4.L, f - f39));
                paint6.setStrokeWidth(f);
                float f45 = f43 + height3;
                canvas.drawLine(dp12, f45, rectF9.right, f45, paint6);
            }
            i20++;
            qi4Var3 = qi4Var4;
            paint9 = paint11;
            f = 1.0f;
        }
        qi4 qi4Var5 = qi4Var3;
        Paint paint12 = paint9;
        RectF rectF11 = rectFArr[2];
        float f46 = fArr3[2];
        float lerp12 = AndroidUtilities.lerp(0, AndroidUtilities.dp(f4), f46);
        float dp14 = rectF11.top + AndroidUtilities.dp(14.0f);
        float f47 = ((rectF11.bottom - dp14) - lerp12) / 2.0f;
        float lerp13 = AndroidUtilities.lerp(AndroidUtilities.dp(4.0f), AndroidUtilities.dp(12.0f), f46);
        float lerp14 = AndroidUtilities.lerp(0, AndroidUtilities.dp(4.0f), f46);
        float f48 = dp14 + f47;
        float f49 = f48 + lerp12;
        paint12.setColor(qi4Var5.E);
        e(canvas, rectF11.left, AndroidUtilities.lerp(rectF11.top, dp14, f46), rectF11.right, f48, lerp13, lerp13, lerp14, lerp14, paint12);
        e(canvas, rectF11.left, f49, rectF11.right, rectF11.bottom, lerp14, lerp14, lerp13, lerp13, paint12);
        paint12.setColor(Theme.multAlpha(this.G, 0.85f));
        d(canvas, rectF11.left + AndroidUtilities.dp(8.0f), rectF11.top + AndroidUtilities.dpf2(4.5f), rectF11.left + AndroidUtilities.dp(8.0f) + (rectF11.width() * 0.36f), rectF11.top + AndroidUtilities.dp(9.0f), paint12);
        float f50 = f47 / 2.0f;
        b(canvas, rectF11, dp14 + f50);
        b(canvas, rectF11, f49 + f50);
        if (f46 < 1.0f) {
            paint6.setColor(Theme.multAlpha(this.L, 1.0f - f46));
            paint6.setStrokeWidth(1.0f);
            canvas.drawLine(rectF11.left + AndroidUtilities.dp(25.0f), f48, rectF11.right, f48, paint6);
        }
        RectF rectF12 = rectFArr[i19];
        float f51 = fArr3[i19];
        paint12.setColor(this.E);
        qi4 qi4Var6 = this;
        qi4Var6.a(canvas, paint12, rectF12.left, rectF12.top, rectF12.right, rectF12.bottom, AndroidUtilities.dp(8.0f));
        float d = of4.d(rectF12, 0.32f, rectF12.top);
        paint12.setColor(qi4Var6.J);
        qi4Var6.d(canvas, rectF12.left + AndroidUtilities.dp(8.0f), d - AndroidUtilities.dpf2(2.5f), rectF12.left + AndroidUtilities.dp(8.0f) + (rectF12.width() * 0.34f), AndroidUtilities.dpf2(2.5f) + d, paint12);
        float lerp15 = AndroidUtilities.lerp(AndroidUtilities.dp(26.0f), AndroidUtilities.dp(32.0f), f51);
        float lerp16 = AndroidUtilities.lerp(AndroidUtilities.dp(11.0f), AndroidUtilities.dp(18.0f), f51);
        float dp15 = rectF12.right - AndroidUtilities.dp(10.0f);
        paint12.setColor(cw0.f(f51, Theme.multAlpha(qi4Var6.G, 0.45f), qi4Var6.G));
        float f52 = lerp16 / 2.0f;
        qi4Var6.a(canvas, paint12, dp15 - lerp15, d - f52, dp15, d + f52, f52);
        float lerp17 = AndroidUtilities.lerp(AndroidUtilities.dp(8.0f), AndroidUtilities.dp(6.0f), f51);
        float lerp18 = AndroidUtilities.lerp(dp15 - AndroidUtilities.dp(7.0f), dp15 - f52, f51);
        paint12.setColor(qi4Var6.E);
        canvas.drawCircle(lerp18, d, lerp17, paint12);
        if (f51 < 1.0f) {
            paint7.setColor(Theme.multAlpha(qi4Var6.M, 1.0f - f51));
            paint7.setStrokeWidth(AndroidUtilities.dpf2(1.0f));
            canvas.drawCircle(lerp18, d, lerp17, paint7);
        }
        float d2 = of4.d(rectF12, 0.72f, rectF12.top);
        float dp16 = rectF12.left + AndroidUtilities.dp(10.0f);
        float dp17 = rectF12.right - AndroidUtilities.dp(10.0f);
        float y3 = nv1.y(dp17, dp16, 0.62f, dp16);
        float lerp19 = AndroidUtilities.lerp(AndroidUtilities.dpf2(2.5f), AndroidUtilities.dp(7.0f), f51);
        float lerp20 = AndroidUtilities.lerp(0.0f, AndroidUtilities.dpf2(2.5f), f51);
        float lerp21 = AndroidUtilities.lerp(0, AndroidUtilities.dp(f4), f51);
        float f53 = lerp19 / 2.0f;
        float lerp22 = AndroidUtilities.lerp(0, AndroidUtilities.dp(2.0f), f51);
        paint12.setColor(cw0.f(f51, qi4Var6.K, qi4Var6.H));
        float f54 = lerp21 / 2.0f;
        float f55 = d2 - f53;
        float f56 = d2 + f53;
        qi4Var6.e(canvas, y3 + lerp20 + f54, f55, dp17, f56, lerp22, f53, f53, lerp22, paint12);
        paint12.setColor(qi4Var6.G);
        qi4Var6.e(canvas, dp16, f55, (y3 - lerp20) - f54, f56, f53, lerp22, lerp22, f53, paint12);
        Paint paint13 = paint12;
        if (f51 > 0.0f) {
            paint13.setColor(Theme.multAlpha(qi4Var6.G, f51));
            float lerp23 = AndroidUtilities.lerp(AndroidUtilities.dp(6.0f), AndroidUtilities.dp(9.0f), f51);
            float f57 = d2 + lerp23;
            canvas2 = canvas;
            qi4Var6.a(canvas2, paint13, y3 - f54, d2 - lerp23, y3 + f54, f57, f54);
            canvas2.drawCircle(dp17 - AndroidUtilities.dpf2(3.5f), d2, AndroidUtilities.dpf2(1.5f), paint13);
        } else {
            canvas2 = canvas;
        }
        if (f51 < 1.0f) {
            paint13.setColor(Theme.multAlpha(qi4Var6.G, 1.0f - f51));
            canvas2.drawCircle(y3, d2, AndroidUtilities.lerp(AndroidUtilities.dp(6.0f), AndroidUtilities.dp(f4), f51), paint13);
        }
        RectF rectF13 = rectFArr[5];
        float f58 = fArr3[5];
        RectF rectF14 = qi4Var6.f;
        if (f58 < 1.0f) {
            float f59 = 1.0f - f58;
            float min = Math.min(rectF13.width() * 0.74f, AndroidUtilities.dp(210.0f));
            float dp18 = AndroidUtilities.dp(34.0f);
            float centerX = rectF13.centerX() - (min / 2.0f);
            float f60 = dp18 / 2.0f;
            float centerY3 = rectF13.centerY() - f60;
            f7 = 0.66f;
            paint13.setColor(Theme.multAlpha(qi4Var6.E, f59 * 0.94f));
            float f61 = centerX + min;
            float f62 = dp18 + centerY3;
            qi4Var6.a(canvas2, paint13, centerX, centerY3, f61, f62, f60);
            float f63 = centerX;
            paint7.setColor(Theme.multAlpha(qi4Var6.M, f59));
            paint7.setStrokeWidth(Math.max(1.0f, AndroidUtilities.dpf2(0.66f)));
            rectF14.set(f63, centerY3, f61, f62);
            canvas2.drawRoundRect(rectF14, f60, f60, paint7);
            float f64 = min / 4.0f;
            paint13.setColor(Theme.multAlpha(qi4Var6.H, f59));
            qi4Var6 = this;
            qi4Var6.a(canvas2, paint13, AndroidUtilities.dp(f4) + f63, centerY3 + AndroidUtilities.dp(f4), f63 + f64, f62 - AndroidUtilities.dp(f4), f60 - AndroidUtilities.dp(f4));
            float centerY4 = rectF13.centerY();
            int i21 = 0;
            int i22 = 4;
            while (i21 < i22) {
                float z3 = rq5.z(i21, 0.5f, f64, f63);
                paint13.setColor(Theme.multAlpha(i21 == 0 ? qi4Var6.G : qi4Var6.F, f59));
                canvas2.drawCircle(z3, centerY4 - AndroidUtilities.dpf2(3.5f), AndroidUtilities.dpf2(4.5f), paint13);
                Paint paint14 = paint13;
                qi4Var6 = this;
                qi4Var6.d(canvas2, z3 - AndroidUtilities.dp(7.0f), AndroidUtilities.dp(5.0f) + centerY4, z3 + AndroidUtilities.dp(7.0f), AndroidUtilities.dp(8.0f) + centerY4, paint14);
                paint13 = paint14;
                i21++;
                canvas2 = canvas;
                i22 = 4;
                f63 = f63;
            }
            i4 = i22;
        } else {
            i4 = 4;
            f7 = 0.66f;
        }
        if (f58 > 0.0f) {
            float lerp24 = AndroidUtilities.lerp(AndroidUtilities.dp(6.0f), 0, f58);
            ri4 ri4Var4 = ri4Var2;
            int i23 = ri4Var4.l;
            if ((((i23 & 65280) >> 8) == 0 ? qi4Var6.w : (i23 & 65280) >> 8) != 1) {
                ri4Var3 = ri4Var4;
                float dp19 = AndroidUtilities.dp(36.0f);
                float dp20 = AndroidUtilities.dp(36.0f);
                float dp21 = AndroidUtilities.dp(8.0f);
                float min2 = Math.min(rectF13.width() * 0.6f, AndroidUtilities.dp(190.0f));
                float centerX2 = rectF13.centerX() - (((min2 + dp21) + dp20) / 2.0f);
                float f65 = dp19 / 2.0f;
                float centerY5 = (rectF13.centerY() - f65) + lerp24;
                float f66 = centerY5 + f65;
                paint13.setColor(Theme.multAlpha(qi4Var6.I, f58));
                float f67 = centerX2 + min2;
                float f68 = dp19 + centerY5;
                qi4Var6.a(canvas, paint13, centerX2, centerY5, f67, f68, f65);
                float f69 = min2 * 0.42f;
                paint13.setColor(Theme.multAlpha(qi4Var6.H, f58));
                qi4Var6.a(canvas, paint13, centerX2 + AndroidUtilities.dp(4.0f), centerY5 + AndroidUtilities.dp(4.0f), centerX2 + AndroidUtilities.dp(4.0f) + f69, f68 - AndroidUtilities.dp(4.0f), f65 - AndroidUtilities.dp(4.0f));
                paint13.setColor(Theme.multAlpha(qi4Var6.G, f58));
                float dp22 = centerX2 + AndroidUtilities.dp(17.0f);
                canvas.drawCircle(dp22, f66, AndroidUtilities.dpf2(4.5f), paint13);
                Paint paint15 = paint13;
                qi4Var6.d(canvas, dp22 + AndroidUtilities.dp(9.0f), f66 - AndroidUtilities.dp(2.0f), ((centerX2 + AndroidUtilities.dp(4.0f)) + f69) - AndroidUtilities.dp(10.0f), AndroidUtilities.dp(2.0f) + f66, paint15);
                float dp23 = centerX2 + AndroidUtilities.dp(8.0f) + f69;
                float dp24 = ((f67 - AndroidUtilities.dp(4.0f)) - dp23) / f4;
                paint15.setColor(Theme.multAlpha(qi4Var6.F, f58));
                for (int i24 = 0; i24 < 3; i24++) {
                    canvas.drawCircle(rq5.z(i24, 0.5f, dp24, dp23), f66, AndroidUtilities.dpf2(4.5f), paint15);
                }
                float f70 = f67 + dp21;
                paint15.setColor(Theme.multAlpha(qi4Var6.H, f58));
                qi4Var6.a(canvas, paint15, f70, centerY5, f70 + dp20, centerY5 + dp20, AndroidUtilities.dp(12.0f));
                qi4Var = qi4Var6;
                paint2 = paint15;
                paint6.setColor(Theme.multAlpha(qi4Var.G, f58));
                paint6.setStrokeWidth(AndroidUtilities.dpf2(2.0f));
                float f71 = (dp20 / 2.0f) + f70;
                canvas.drawLine(f71 - AndroidUtilities.dp(6.0f), f66, f71 + AndroidUtilities.dp(6.0f), f66, paint6);
                canvas.drawLine(f71, f66 - AndroidUtilities.dp(6.0f), f71, f66 + AndroidUtilities.dp(6.0f), paint6);
                rectF3 = rectFArr[i4];
                f8 = fArr3[i4];
                float dp25 = AndroidUtilities.dp(5.0f);
                float dp26 = AndroidUtilities.dp(16.0f);
                float c2 = c(f8) + rectF3.top;
                float f72 = rectF3.top + dp25;
                float f73 = f72 + dp26;
                float dp27 = (AndroidUtilities.dp(14.0f) * f8) + f73;
                float lerp25 = AndroidUtilities.lerp(AndroidUtilities.dp(5.0f), AndroidUtilities.dp(12.0f), f8);
                boolean z4 = (ri4Var3.l & ConnectionsManager.RequestFlagFailOnServerErrorsExceptFloodWait) == 0;
                f9 = !z4 ? 1.0f - f8 : 1.0f;
                float f74 = (dp25 * f8) + f73;
                float f75 = dp27 - dp25;
                if (f9 <= 0.0f) {
                    paint2.setColor(Theme.multAlpha(qi4Var.O, f9));
                    z = z4;
                    Paint paint16 = paint2;
                    f14 = lerp25;
                    f10 = dp27;
                    qi4Var.a(canvas, paint16, rectF3.left, rectF3.top + AndroidUtilities.dpf2(1.5f), rectF3.right, AndroidUtilities.dpf2(1.5f) + f74, f14);
                    qi4Var2 = this;
                    qi4Var2.a(canvas, paint16, rectF3.left, AndroidUtilities.dpf2(1.5f) + f75, rectF3.right, AndroidUtilities.dpf2(1.5f) + c2, f14);
                    paint16.setColor(Theme.multAlpha(qi4Var2.N, f9));
                    canvas3 = canvas;
                    qi4Var2.a(canvas3, paint16, rectF3.left, rectF3.top, rectF3.right, f74, f14);
                    f12 = f74;
                    f11 = c2;
                    f13 = f75;
                    qi4Var2.a(canvas3, paint16, rectF3.left, f13, rectF3.right, f11, f14);
                    paint3 = paint16;
                } else {
                    f10 = dp27;
                    qi4Var2 = qi4Var;
                    z = z4;
                    f11 = c2;
                    f12 = f74;
                    f13 = f75;
                    canvas3 = canvas;
                    paint3 = paint2;
                    f14 = lerp25;
                }
                paint7.setStrokeWidth(Math.max(1.0f, AndroidUtilities.dpf2(f7)));
                if (f8 < 1.0f) {
                    paint7.setColor(Theme.multAlpha(qi4Var2.M, (1.0f - f8) * 0.7f));
                    rectF14.set(rectF3.left, rectF3.top, rectF3.right, f11);
                    canvas3.drawRoundRect(rectF14, f14, f14, paint7);
                }
                if (!z && f8 > 0.0f) {
                    nv1.q(f8, 0.7f, qi4Var2.M, paint7);
                    rectF14.set(rectF3.left, rectF3.top, rectF3.right, f12);
                    canvas3.drawRoundRect(rectF14, f14, f14, paint7);
                    rectF14.set(rectF3.left, f13, rectF3.right, f11);
                    canvas3.drawRoundRect(rectF14, f14, f14, paint7);
                }
                if (z || f8 <= 0.0f) {
                    rectF4 = rectF3;
                } else {
                    float lerp26 = AndroidUtilities.lerp(AndroidUtilities.dp(5.0f), AndroidUtilities.dp(10.0f), f8);
                    float dp28 = AndroidUtilities.dp(f4);
                    float dpf2 = AndroidUtilities.dpf2(2.0f);
                    float dpf22 = AndroidUtilities.dpf2(1.0f);
                    qi4Var2.f(canvas3, rectF3, f72 - dpf2, f73 + dpf2, lerp26, lerp26, f8);
                    float f76 = f10 + dp26;
                    canvas3 = canvas;
                    f(canvas3, rectF3, f10 - dpf2, f76 - dpf22, lerp26, dp28, f8);
                    qi4Var2 = this;
                    qi4Var2.f(canvas3, rectF3, f76 + dpf22, xu0.B(dp26, 2.0f, f10, dpf2), dp28, lerp26, f8);
                    rectF4 = rectF3;
                }
                i5 = 0;
                while (i5 < 3) {
                    float f77 = (dp26 / 2.0f) + (i5 == 0 ? f72 : ((i5 - 1) * dp26) + f10);
                    float dp29 = rectF4.left + AndroidUtilities.dp(10.0f);
                    paint3.setColor(qi4Var2.F);
                    canvas3.drawCircle(dp29, f77, AndroidUtilities.dp(f4), paint3);
                    float dp30 = dp29 + AndroidUtilities.dp(8.0f);
                    paint3.setColor(qi4Var2.J);
                    Paint paint17 = paint3;
                    qi4Var2.d(canvas3, dp30, f77 - AndroidUtilities.dpf2(2.25f), (((rectF4.right - AndroidUtilities.dp(10.0f)) - dp30) * (i5 == 1 ? 0.55f : 0.72f)) + dp30, AndroidUtilities.dpf2(2.25f) + f77, paint17);
                    i5++;
                    paint3 = paint17;
                }
                Paint paint18 = paint3;
                if (qi4Var2.x >= 0) {
                    float elapsedRealtime = (SystemClock.elapsedRealtime() - qi4Var2.y) / 560.0f;
                    if (elapsedRealtime >= 1.0f) {
                        qi4Var2.x = -1;
                    } else {
                        int i25 = qi4Var2.x;
                        RectF rectF15 = rectFArr[i25];
                        float c3 = i25 == 4 ? c(fArr3[4]) + rectF15.top : rectF15.bottom;
                        float interpolation = CubicBezierInterpolator.EASE_OUT.getInterpolation(elapsedRealtime) * AndroidUtilities.dp(4.0f);
                        rectF14.set(rectF15.left - interpolation, rectF15.top - interpolation, rectF15.right + interpolation, c3 + interpolation);
                        float dp31 = AndroidUtilities.dp(12.0f) + interpolation;
                        float f78 = 1.0f - elapsedRealtime;
                        nv1.q(f78, 0.22f, qi4Var2.G, paint18);
                        canvas3.drawRoundRect(rectF14, dp31, dp31, paint18);
                        paint7.setColor(Theme.multAlpha(qi4Var2.G, f78 * 0.8f));
                        paint7.setStrokeWidth(AndroidUtilities.dpf2(1.5f));
                        canvas3.drawRoundRect(rectF14, dp31, dp31, paint7);
                        qi4Var2.invalidate();
                    }
                }
                canvas3.restore();
                paint7.setColor(qi4Var2.M);
                paint7.setStrokeWidth(Math.max(2.0f, AndroidUtilities.dpf2(1.0f)));
                canvas3.drawRoundRect(rectF10, f41, f41, paint7);
            }
            paint13.setColor(Theme.multAlpha(qi4Var6.I, f58));
            ri4Var2 = ri4Var4;
            qi4Var6.a(canvas, paint13, rectF13.left, rectF13.top + lerp24, rectF13.right, rectF13.bottom + lerp24, AndroidUtilities.dp(12.0f));
            float width3 = rectF13.width() / 4.0f;
            float centerY6 = (rectF13.centerY() - AndroidUtilities.dp(4.0f)) + lerp24;
            for (int i26 = 0; i26 < i4; i26++) {
                float z5 = rq5.z(i26, 0.5f, width3, rectF13.left);
                if (i26 == 0) {
                    paint13.setColor(Theme.multAlpha(qi4Var6.H, f58));
                    Paint paint19 = paint13;
                    f15 = z5;
                    canvas4 = canvas;
                    qi4Var6.d(canvas4, z5 - AndroidUtilities.dp(14.0f), centerY6 - AndroidUtilities.dp(7.0f), AndroidUtilities.dp(14.0f) + z5, AndroidUtilities.dp(7.0f) + centerY6, paint19);
                    paint13 = paint19;
                    i6 = qi4Var6.G;
                } else {
                    f15 = z5;
                    canvas4 = canvas;
                    i6 = qi4Var6.F;
                }
                paint13.setColor(Theme.multAlpha(i6, f58));
                canvas4.drawCircle(f15, centerY6, AndroidUtilities.dp(4.0f), paint13);
                Paint paint20 = paint13;
                qi4Var6.d(canvas4, f15 - AndroidUtilities.dp(8.0f), AndroidUtilities.dp(12.0f) + centerY6, AndroidUtilities.dp(8.0f) + f15, AndroidUtilities.dp(15.0f) + centerY6, paint20);
                paint13 = paint20;
            }
        }
        qi4Var = qi4Var6;
        paint2 = paint13;
        ri4Var3 = ri4Var2;
        rectF3 = rectFArr[i4];
        f8 = fArr3[i4];
        float dp252 = AndroidUtilities.dp(5.0f);
        float dp262 = AndroidUtilities.dp(16.0f);
        float c22 = c(f8) + rectF3.top;
        float f722 = rectF3.top + dp252;
        float f732 = f722 + dp262;
        float dp272 = (AndroidUtilities.dp(14.0f) * f8) + f732;
        float lerp252 = AndroidUtilities.lerp(AndroidUtilities.dp(5.0f), AndroidUtilities.dp(12.0f), f8);
        if ((ri4Var3.l & ConnectionsManager.RequestFlagFailOnServerErrorsExceptFloodWait) == 0) {
        }
        if (!z4) {
        }
        float f742 = (dp252 * f8) + f732;
        float f752 = dp272 - dp252;
        if (f9 <= 0.0f) {
        }
        paint7.setStrokeWidth(Math.max(1.0f, AndroidUtilities.dpf2(f7)));
        if (f8 < 1.0f) {
        }
        if (!z) {
            nv1.q(f8, 0.7f, qi4Var2.M, paint7);
            rectF14.set(rectF3.left, rectF3.top, rectF3.right, f12);
            canvas3.drawRoundRect(rectF14, f14, f14, paint7);
            rectF14.set(rectF3.left, f13, rectF3.right, f11);
            canvas3.drawRoundRect(rectF14, f14, f14, paint7);
        }
        if (z) {
        }
        rectF4 = rectF3;
        i5 = 0;
        while (i5 < 3) {
        }
        Paint paint182 = paint3;
        if (qi4Var2.x >= 0) {
        }
        canvas3.restore();
        paint7.setColor(qi4Var2.M);
        paint7.setStrokeWidth(Math.max(2.0f, AndroidUtilities.dpf2(1.0f)));
        canvas3.drawRoundRect(rectF10, f41, f41, paint7);
    }
}
