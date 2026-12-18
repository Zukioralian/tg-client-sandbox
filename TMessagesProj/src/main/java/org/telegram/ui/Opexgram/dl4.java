package org.telegram.ui.Opexgram;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.animation.LinearInterpolator;

import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.CubicBezierInterpolator;

/** Thin progress/indeterminate bar used on the AI connection screen. */
public final class dl4 extends View {
    public final Paint a;
    public final Paint b;
    public final RectF c = new RectF();
    public ValueAnimator d;
    public ValueAnimator e;
    public ValueAnimator f;
    public float h;
    public float l;
    public boolean n;
    public boolean p = true;

    public dl4(Context context, Theme.ResourcesProvider resourcesProvider) {
        super(context);
        a = new Paint(1);
        b = new Paint(1);
        setColor(Theme.getColor(Theme.key_featuredStickers_addButton, resourcesProvider));
    }

    public void a(boolean indeterminate, boolean animated) {
        if (p == indeterminate) {
            return;
        }
        p = indeterminate;
        if (f != null) {
            f.cancel();
            f = null;
        }
        if (indeterminate) {
            setIndeterminate(true);
        }
        if (!animated) {
            setAlpha(indeterminate ? 1f : 0f);
            if (!indeterminate) {
                setIndeterminate(false);
            }
            return;
        }
        float from = getAlpha();
        float to = indeterminate ? 1f : 0f;
        f = ValueAnimator.ofFloat(from, to);
        f.addUpdateListener(animation -> setAlpha((Float) animation.getAnimatedValue()));
        f.addListener(new AnimatorListenerAdapter() {
            @Override
            public void onAnimationEnd(Animator animation) {
                f = null;
                if (!p) {
                    setIndeterminate(false);
                }
            }
        });
        f.setDuration(240);
        f.setInterpolator(CubicBezierInterpolator.EASE_OUT_QUINT);
        f.start();
    }

    public void b() {
        if (e == null && isAttachedToWindow()) {
            e = ValueAnimator.ofFloat(0f, 1f);
            e.addUpdateListener(animation -> {
                l = (Float) animation.getAnimatedValue();
                invalidate();
            });
            e.setDuration(1150);
            e.setInterpolator(new LinearInterpolator());
            e.setRepeatCount(-1);
            e.start();
        }
    }

    @Override
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (n) {
            b();
        }
    }

    @Override
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (e != null) {
            e.cancel();
            e = null;
        }
        l = 0f;
    }

    @Override
    public void onDraw(Canvas canvas) {
        float radius = getHeight() / 2f;
        float width = getWidth();
        float height = getHeight();
        c.set(0f, 0f, width, height);
        canvas.drawRoundRect(c, radius, radius, a);
        if (n) {
            float start = l * 1.3199999f - 0.32f;
            float left = Math.max(0f, start) * width;
            float right = Math.min(1f, start + 0.32f) * width;
            if (right - left > 0f) {
                right = Math.max(height + left, right);
                c.set(left, 0f, right, height);
                canvas.drawRoundRect(c, radius, radius, b);
            }
        } else if (h > 0f) {
            float right = Math.max(height, width * h);
            c.set(0f, 0f, right, height);
            canvas.drawRoundRect(c, radius, radius, b);
        }
    }

    public void setColor(int color) {
        a.setColor((color & 0xffffff) | (0x3c << 24));
        b.setColor(color);
        invalidate();
    }

    public void setIndeterminate(boolean indeterminate) {
        if (n == indeterminate) {
            return;
        }
        n = indeterminate;
        if (indeterminate) {
            if (d != null) {
                d.cancel();
                d = null;
            }
            h = 0f;
            invalidate();
            b();
        } else {
            if (e != null) {
                e.cancel();
                e = null;
            }
            l = 0f;
        }
        invalidate();
    }

    public void setProgress(float progress) {
        float value = Math.max(0f, Math.min(1f, progress));
        if (Math.abs(value - h) < 5.0E-4f) {
            return;
        }
        if (d != null) {
            d.cancel();
        }
        d = ValueAnimator.ofFloat(h, value);
        d.addUpdateListener(animation -> {
            h = (Float) animation.getAnimatedValue();
            invalidate();
        });
        d.setDuration(320);
        d.setInterpolator(CubicBezierInterpolator.EASE_OUT_QUINT);
        d.start();
    }
}
