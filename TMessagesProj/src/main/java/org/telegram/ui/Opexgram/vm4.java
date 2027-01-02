package org.telegram.ui.Opexgram;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.PixelCopy;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.concurrent.atomic.AtomicLong;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.ui.ActionBar.Theme;

public final class vm4 implements pa4 {
    public float A;
    public float B;
    public float C;
    public float D;
    public float E;
    public int F;
    public int G;
    public final View a;
    public final lg1 b;
    public final Handler c = new Handler(Looper.getMainLooper());
    public final Paint d = new Paint(2);
    public final Paint e = new Paint();
    private final Path f = new Path();
    public final RectF g = new RectF();
    public final RectF h = new RectF();
    public final RectF i = new RectF();
    public final RectF j = new RectF();
    public final Rect k = new Rect();
    public final int[] l = new int[2];
    public final int[] m = new int[2];
    public Bitmap n;
    public Bitmap o;
    public ValueAnimator p;
    public boolean q;
    public boolean r;
    public boolean s;
    public boolean t;
    public int u;
    public long v;
    public long w;
    public float x;
    public float y;
    public float z;

    public vm4(View view, lg1 lg1Var) {
        this.a = view;
        this.b = lg1Var;
    }

    @Override // pa4
    public final boolean a(float f, boolean z) {
        boolean opex_lambda$opexgramBackTarget$92;
        ValueAnimator valueAnimator = this.p;
        if (valueAnimator != null) {
            this.p = null;
            valueAnimator.cancel();
        }
        opex_lambda$opexgramBackTarget$92 = this.b.b.opex_lambda$opexgramBackTarget$92();
        if (!opex_lambda$opexgramBackTarget$92 || this.a.getWidth() <= 0) {
            h();
            return false;
        }
        PathInterpolator pathInterpolator = bl4.t;
        AtomicLong atomicLong = uf4.a;
        boolean z2 = of4.h(1, 0, 1, -144355871561256L) == 1;
        this.t = z;
        this.y = f;
        this.x = f;
        this.z = 0.0f;
        this.A = 0.0f;
        this.s = false;
        this.B = z2 ? 0.86f : 0.9f;
        this.C = AndroidUtilities.dpf2(z2 ? 36.0f : 28.0f);
        this.D = AndroidUtilities.dpf2(z2 ? 36.0f : 24.0f);
        this.E = z2 ? 0.24f : 0.32f;
        this.F = cw0.f(0.12f, n73.b((Theme.ResourcesProvider) null), -16777216);
        this.G = Theme.getColor(Theme.key_windowBackgroundWhite);
        Bitmap bitmap = this.o;
        if (bitmap != null) {
            bitmap.recycle();
            this.o = null;
        }
        this.v = SystemClock.uptimeMillis();
        this.r = true;
        e(false);
        return true;
    }

    @Override // pa4
    public final void b() {
        if (!this.r || this.s) {
            return;
        }
        final float f = this.z;
        final float f2 = this.y;
        final byte b = 2;
        k(false, new al4() { // from class: si4
            @Override // al4
            public final void b(float f3) {
                byte b2 = b;
                float f4 = f2;
                float f5 = f;
                Object obj = this;
                switch (b2) {
                    case 0:
                        ti4 ti4Var = (ti4) obj;
                        ti4Var.a((1.0f - f3) * f5, nv1.y(ti4Var.h, f4, f3, f4));
                        break;
                    case 1:
                        ti4 ti4Var2 = (ti4) obj;
                        ti4Var2.a((1.0f - f3) * f5, nv1.y(ti4Var2.h, f4, f3, f4));
                        break;
                    default:
                        vm4 vm4Var = (vm4) obj;
                        vm4Var.z = (1.0f - f3) * f5;
                        vm4Var.y = nv1.y(vm4Var.x, f4, f3, f4);
                        break;
                }
            }
        });
    }

    @Override // pa4
    public final void c() {
        if (!this.r || this.s) {
            return;
        }
        this.s = true;
        if (this.n != null) {
            RectF rectF = this.j;
            if (rectF.width() > rectF.height() * 1.5f) {
                Bitmap bitmap = this.n;
                float height = rectF.right - (rectF.height() / 2.0f);
                float centerY = rectF.centerY();
                int i = this.G;
                int width = this.a.getWidth();
                if (bitmap != null && !bitmap.isRecycled() && width > 0) {
                    float width2 = bitmap.getWidth() / width;
                    try {
                        i = bitmap.getPixel(Math.max(0, Math.min(bitmap.getWidth() - 1, Math.round(height * width2))), Math.max(0, Math.min(bitmap.getHeight() - 1, Math.round(centerY * width2)))) | (-16777216);
                    } catch (Throwable unused) {
                    }
                }
                this.G = i;
            }
        }
        this.w = 0L;
        k(true, new xx3(this, (byte) 23));
    }

    @Override // pa4
    public final void d(float f, float f2) {
        if (!this.r || this.s) {
            return;
        }
        this.z = f;
        this.y = f2;
        this.a.invalidate();
    }

    public final void e(final boolean z) {
        final Bitmap createBitmap;
        if (Build.VERSION.SDK_INT >= 26) {
            View view = this.a;
            Activity findActivity = AndroidUtilities.findActivity(view.getContext());
            int width = view.getWidth();
            int height = view.getHeight();
            if (findActivity == null || findActivity.getWindow() == null || width <= 0 || height <= 0 || !view.isAttachedToWindow()) {
                return;
            }
            int[] iArr = this.l;
            view.getLocationInWindow(iArr);
            int i = 0;
            int i2 = iArr[0];
            int i3 = iArr[1];
            Rect rect = this.k;
            rect.set(i2, i3, i2 + width, i3 + height);
            try {
                if (z) {
                    createBitmap = Bitmap.createBitmap(width / 2, height / 2, Bitmap.Config.ARGB_8888);
                } else {
                    createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                    i = this.u + 1;
                    this.u = i;
                }
                final int iCopy = i;
                try {
                    PixelCopy.request(findActivity.getWindow(), rect, createBitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: tm4
                        @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                        public final void onPixelCopyFinished(int i4) {
                            vm4 vm4Var = vm4.this;
                            Bitmap bitmap = createBitmap;
                            boolean z2 = z;
                            int i5 = iCopy;
                            if (i4 != 0) {
                                bitmap.recycle();
                                return;
                            }
                            if (!z2) {
                                if (!vm4Var.r || vm4Var.s || i5 != vm4Var.u) {
                                    bitmap.recycle();
                                    return;
                                } else {
                                    vm4Var.o = bitmap;
                                    vm4Var.a.invalidate();
                                    return;
                                }
                            }
                            if (!vm4Var.q || vm4Var.r) {
                                bitmap.recycle();
                                return;
                            }
                            Bitmap bitmap2 = vm4Var.n;
                            if (bitmap2 != null) {
                                bitmap2.recycle();
                                vm4Var.n = null;
                            }
                            vm4Var.n = bitmap;
                        }
                    }, this.c);
                } catch (Throwable unused) {
                    createBitmap.recycle();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public final void f(Canvas canvas, RectF rectF, float f) {
        this.f.rewind();
        this.f.addRoundRect(rectF, f, f, Path.Direction.CW);
        canvas.clipPath(this.f);
    }

    public final void g(Canvas canvas, float f, float f2, int i, int i2) {
        Canvas canvas2;
        int save;
        if (f < 1.0f) {
            canvas2 = canvas;
            save = canvas2.saveLayerAlpha(0.0f, 0.0f, i, i2, Math.round(f * 255.0f));
        } else {
            canvas2 = canvas;
            save = canvas2.save();
        }
        int i3 = this.F;
        Paint paint = this.e;
        paint.setColor(i3);
        float f3 = i;
        float f4 = i2;
        canvas2.drawRect(0.0f, 0.0f, f3, f4, paint);
        if (this.n != null) {
            RectF rectF = this.g;
            rectF.set(0.0f, 0.0f, f3, (this.n.getHeight() * f3) / this.n.getWidth());
            canvas2.drawBitmap(this.n, (Rect) null, rectF, this.d);
        }
        float a = bl4.a(f2 * 3.0f) * this.E;
        if (a > 0.002f) {
            paint.setColor(Color.argb(Math.round(a * 255.0f), 0, 0, 0));
            canvas2.drawRect(0.0f, 0.0f, f3, f4, paint);
        }
        canvas2.restoreToCount(save);
    }

    public final void h() {
        Bitmap bitmap;
        this.r = false;
        this.s = false;
        this.z = 0.0f;
        this.A = 0.0f;
        this.u++;
        Bitmap bitmap2 = this.o;
        if (bitmap2 != null) {
            bitmap2.recycle();
            this.o = null;
        }
        if (!this.q && (bitmap = this.n) != null) {
            bitmap.recycle();
            this.n = null;
        }
        this.a.invalidate();
    }

    public final void i(int i, int i2) {
        float f = 1.0f - ((1.0f - this.B) * this.z);
        float f2 = i;
        float f3 = f2 * f;
        float f4 = i2;
        float f5 = f * f4;
        float dpf2 = AndroidUtilities.dpf2(8.0f);
        float f6 = (f2 - f3) / 2.0f;
        float f7 = 0.0f;
        float max = Math.max(0.0f, f6 - dpf2);
        float f8 = (f4 - f5) / 2.0f;
        float max2 = Math.max(0.0f, f8 - dpf2);
        if (i2 > 0) {
            float f9 = (this.y - this.x) / (f4 * 0.35f);
            PathInterpolator pathInterpolator = bl4.t;
            f7 = f9 < -1.0f ? -1.0f : Math.min(f9, 1.0f);
        }
        float a = (bl4.a(this.z) * max * (this.t ? 1.0f : -1.0f)) + f6;
        float min = (Math.min(this.D, max2) * f7) + f8;
        this.h.set(a, min, f3 + a, f5 + min);
    }

    public final /* synthetic */ void j(al4 al4Var, boolean z, ValueAnimator valueAnimator) {
        al4Var.b(((Float) valueAnimator.getAnimatedValue()).floatValue());
        if (z) {
            this.w = ValueAnimator.getDurationScale() > 0.0f ? Math.round(valueAnimator.getCurrentPlayTime() / ValueAnimator.getDurationScale()) : valueAnimator.getDuration();
        }
        this.a.invalidate();
    }

    public final void k(final boolean z, final al4 al4Var) {
        ValueAnimator valueAnimator = this.p;
        if (valueAnimator != null) {
            this.p = null;
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.p = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: um4
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                vm4.this.j(al4Var, z, valueAnimator2);
            }
        });
        this.p.addListener(new c5(this, (byte) 6));
        ValueAnimator valueAnimator2 = this.p;
        bl4.e(!z, valueAnimator2);
        valueAnimator2.start();
    }
}
