package org.telegram.ui.Opexgram;

import android.animation.ValueAnimator;
import android.content.Context;
import android.opengl.Matrix;
import android.view.MotionEvent;
import android.view.ViewConfiguration;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.Premium.GLIcon.GLIconRenderer;
import org.telegram.ui.Components.Premium.GLIcon.GLIconTextureView;

/** Interactive 3D Opexgram nut shown on the settings root screen. */
public final class gk4 extends GLIconTextureView {
    public final ek4 a;
    public final int b;
    public final float[] c = new float[16];
    public final float[] d = new float[16];
    public final float[] e = new float[16];
    public final float[] f = new float[16];
    public final float[] h = new float[4];
    public final float[] l = new float[4];
    public float n;
    public float p;
    public boolean r;
    public ValueAnimator s;
    public final Runnable t;
    public final Runnable v;

    public gk4(Context context) {
        super(context, 1, 5);
        this.t = new Runnable() {
            @Override
            public void run() {
                startBackAnimation();
            }
        };
        this.v = new Runnable() {
            @Override
            public void run() {
                updateBadgePants();
            }
        };
        ek4 ek4Var = new ek4(context);
        this.a = ek4Var;
        this.mRenderer.nutFx = ek4Var;
        this.b = ViewConfiguration.get(context).getScaledTouchSlop();
        updateBadgePants();
    }

    private void updateBadgePants() {
        this.a.m = OpexgramBadges.getCachedTierForSelectedAccount();
    }

    @Override
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        OpexgramBadges.addTierListener(this.v);
        updateBadgePants();
    }

    @Override
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        OpexgramBadges.removeTierListener(this.v);
        AndroidUtilities.cancelRunOnUIThread(this.t);
        ValueAnimator valueAnimator = this.s;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.s = null;
        }
        this.mRenderer.angleX3 = 0.0f;
    }

    @Override
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.n = motionEvent.getX();
            this.p = motionEvent.getY();
            this.r = true;
            AndroidUtilities.cancelRunOnUIThread(this.t);
        } else if (actionMasked == 5) {
            this.r = false;
        } else if (actionMasked == 2) {
            if (Math.abs(motionEvent.getX() - this.n) > this.b || Math.abs(motionEvent.getY() - this.p) > this.b) {
                this.r = false;
            }
        } else if (actionMasked == 1 && this.r && motionEvent.getEventTime() - motionEvent.getDownTime() < 300) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int width = getWidth();
            int height = getHeight();
            int hit = -1;
            if (width != 0 && height != 0) {
                float f2 = height;
                Matrix.perspectiveM(this.c, 0, 53.13f, width / f2, 1.0f, 200.0f);
                Matrix.setLookAtM(this.d, 0, 0.0f, 0.0f, 100.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f);
                Matrix.setIdentityM(this.e, 0);
                Matrix.translateM(this.e, 0, 0.0f, this.mRenderer.angleX2, 0.0f);
                Matrix.rotateM(this.e, 0, -this.mRenderer.angleY, 1.0f, 0.0f, 0.0f);
                GLIconRenderer gLIconRenderer = this.mRenderer;
                Matrix.rotateM(this.e, 0, (-gLIconRenderer.angleX) - gLIconRenderer.angleX3, 0.0f, 1.0f, 0.0f);
                float[] fArr2 = this.e;
                if ((-fArr2[10]) >= 0.2f) {
                    Matrix.multiplyMM(this.f, 0, this.d, 0, fArr2, 0);
                    float[] fArr3 = this.f;
                    Matrix.multiplyMM(fArr3, 0, this.c, 0, fArr3, 0);
                    float best = 1.15f;
                    for (int i = 0; i < 2; i++) {
                        float[] fArr4 = this.h;
                        fArr4[0] = i == 0 ? -6.8f : 6.8f;
                        fArr4[1] = -14.5f;
                        fArr4[2] = -12.0f;
                        fArr4[3] = 1.0f;
                        Matrix.multiplyMV(this.l, 0, this.f, 0, fArr4, 0);
                        float w = this.l[3];
                        if (w > 0.0f) {
                            float cx = (((this.l[0] / w) + 1.0f) * 0.5f) * width;
                            float cy = ((1.0f - (this.l[1] / w)) * 0.5f) * f2;
                            float dist = (float) (Math.hypot(x - cx, y - cy) / ((8.5f * f2) / w));
                            if (dist < best) {
                                best = dist;
                                hit = i;
                            }
                        }
                    }
                }
            }
            if (hit >= 0) {
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setAction(3);
                super.onTouchEvent(obtain);
                obtain.recycle();
                cancelAnimatons();
                cancelIdleAnimation();
                final float nextFloat = ((Utilities.random.nextFloat() * 2.0f) - 1.0f) * 0.45f;
                final ek4 ek4Var = this.a;
                synchronized (ek4Var) {
                    ek4Var.k = hit;
                    ek4Var.l = nextFloat;
                }
                OpexgramHaptics.perform(this, OpexgramHapticEffect.CLICK);
                ValueAnimator valueAnimator = this.s;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.s = null;
                }
                this.mRenderer.angleX3 = 0.0f;
                final float direction = hit != 0 ? -1.0f : 1.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.s = ofFloat;
                ofFloat.setDuration(700L);
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                    @Override
                    public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                        float value = (Float) valueAnimator2.getAnimatedValue();
                        float f2 = 1.0f - value;
                        gk4.this.mRenderer.angleX3 = direction * 9.0f * ((float) Math.sin(value * 3.141592653589793d * 3.0d)) * f2 * f2;
                    }
                });
                this.s.start();
                AndroidUtilities.runOnUIThread(this.t, 1100L);
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }
}
