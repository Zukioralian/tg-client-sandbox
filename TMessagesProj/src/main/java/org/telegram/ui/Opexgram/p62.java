package org.telegram.ui.Opexgram;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import android.text.TextPaint;
import android.text.style.DynamicDrawableSpan;
import java.util.ArrayList;
import org.telegram.ui.Components.AnimatedEmojiDrawable;
import org.telegram.ui.Components.EditTextBoldCursor;

public final class p62 {
    public final ArrayList a = new ArrayList();
    public final Paint b = new Paint();
    public final Matrix c = new Matrix();
    public final Rect d = new Rect();
    public LinearGradient e;
    public int f;
    public EditTextBoldCursor g;

    public final boolean a(EditTextBoldCursor editTextBoldCursor, Canvas canvas, ep4 ep4Var, long j) {
        ArrayList arrayList;
        int i;
        p62 p62Var = this;
        ArrayList arrayList2 = p62Var.a;
        if (arrayList2.isEmpty()) {
            return false;
        }
        TextPaint paint = editTextBoldCursor.getPaint();
        float f = editTextBoldCursor.getResources().getDisplayMetrics().density;
        boolean z = ep4Var.f;
        int i2 = ep4Var.d;
        float f2 = z ? 20.0f * f : 0.0f;
        float f3 = ep4Var.e ? f * 3.5f : 0.0f;
        float textSize = paint.getTextSize() / 3.0f;
        float textSize2 = paint.getTextSize() * 0.22f;
        int size = arrayList2.size() - 1;
        while (size >= 0) {
            o62 o62Var = (o62) arrayList2.get(size);
            TextPaint textPaint = o62Var.l;
            float f4 = o62Var.d;
            String str = o62Var.b;
            boolean z2 = o62Var.h;
            TextPaint textPaint2 = paint;
            float f5 = o62Var.f;
            float f6 = f3;
            float f7 = o62Var.g;
            float f8 = f2;
            float f9 = o62Var.e;
            float f10 = o62Var.c;
            if (textPaint == null) {
                textPaint = textPaint2;
            }
            float f11 = textSize;
            Paint paint2 = p62Var.b;
            paint2.set(textPaint);
            float f12 = textSize2;
            int alpha = textPaint.getAlpha();
            int i3 = i2;
            long j2 = o62Var.q;
            TextPaint textPaint3 = textPaint;
            long j3 = o62Var.r;
            if (j2 > 0) {
                float f13 = (j - j3) / j2;
                if (f13 >= 1.0f) {
                    o62 o62Var2 = (o62) arrayList2.remove(size);
                    AnimatedEmojiDrawable animatedEmojiDrawable = o62Var2.n;
                    if (animatedEmojiDrawable != null) {
                        animatedEmojiDrawable.removeView(p62Var.g);
                        o62Var2.n = null;
                    }
                } else {
                    int save = canvas.save();
                    int color = textPaint3.getColor();
                    float f14 = f12 * 2.0f;
                    float z3 = rq5.z(f9, f14, Math.max(0.0f, f13), f10 - f12);
                    float f15 = f10 + f9 + f12;
                    if (z2) {
                        canvas.clipRect(z3, f5, f15, f7);
                        p62Var.b(canvas, o62Var, alpha);
                    } else {
                        paint2.setAlpha(alpha);
                        int i4 = color | (-16777216);
                        if (p62Var.e == null || p62Var.f != i4) {
                            p62Var.e = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, i4 & 16777215, i4, Shader.TileMode.CLAMP);
                            p62Var.f = i4;
                        }
                        Matrix matrix = p62Var.c;
                        matrix.setScale(f14, 1.0f);
                        float f16 = z3 - f12;
                        matrix.postTranslate(f16, 0.0f);
                        p62Var.e.setLocalMatrix(matrix);
                        canvas.clipRect(f16, f5, f15, f7);
                        paint2.setShader(p62Var.e);
                        canvas.drawText(str, f10, f4, paint2);
                        paint2.setShader(null);
                    }
                    canvas.restoreToCount(save);
                }
            } else {
                float f17 = (j - j3) / ep4Var.c;
                if (f17 >= 1.0f) {
                    o62 o62Var3 = (o62) arrayList2.remove(size);
                    AnimatedEmojiDrawable animatedEmojiDrawable2 = o62Var3.n;
                    if (animatedEmojiDrawable2 != null) {
                        animatedEmojiDrawable2.removeView(p62Var.g);
                        o62Var3.n = null;
                    }
                } else {
                    float max = Math.max(0.0f, f17);
                    int save2 = canvas.save();
                    if (z2) {
                        float f18 = 1.0f - max;
                        int b = (int) (qw3.b(f18 * 2.0f) * alpha);
                        if (b <= 0) {
                            i = i3;
                        } else {
                            if (o62Var.o) {
                                i = i3;
                            } else {
                                i = i3;
                                float b2 = al8.b(f18, i);
                                float f19 = (f9 / 2.0f) + f10;
                                float f20 = (f5 + f7) / 2.0f;
                                canvas.translate(f19, f20);
                                canvas.scale(b2, b2);
                                if (ep4Var.h) {
                                    canvas.rotate((1.0f - f18) * (-15.0f));
                                }
                                canvas.translate(-f19, -f20);
                            }
                            p62Var.b(canvas, o62Var, b);
                        }
                        arrayList = arrayList2;
                        i2 = i;
                    } else {
                        i2 = i3;
                        float f21 = o62Var.o ? 0.0f : f8;
                        float f22 = 1.0f - max;
                        float a = al8.a(f22, i2);
                        float b3 = qw3.b(a);
                        arrayList = arrayList2;
                        canvas.translate(0.0f, (-f21) * (1.0f - a));
                        if (!o62Var.o) {
                            qw3.c(canvas, ep4Var, (f9 / 2.0f) + f10, f4 - f11, a);
                        }
                        float f23 = 1.0f - b3;
                        float f24 = f6 * f23;
                        if (f24 >= 0.5f) {
                            int min = (int) (Math.min(1.0f, f23 * 2.0f) * f22 * alpha);
                            if (min > 4) {
                                paint2.setAlpha(min);
                                paint2.setMaskFilter(qw3.a(f24));
                                canvas.drawText(str, f10, f4, paint2);
                                paint2.setMaskFilter(null);
                            }
                            f22 *= b3;
                        }
                        int i5 = (int) (f22 * alpha);
                        if (i5 > 0) {
                            paint2.setAlpha(i5);
                            canvas.drawText(str, f10, f4, paint2);
                        }
                    }
                    canvas.restoreToCount(save2);
                    size--;
                    p62Var = this;
                    paint = textPaint2;
                    f3 = f6;
                    f2 = f8;
                    textSize = f11;
                    textSize2 = f12;
                    arrayList2 = arrayList;
                }
            }
            i2 = i3;
            arrayList = arrayList2;
            size--;
            p62Var = this;
            paint = textPaint2;
            f3 = f6;
            f2 = f8;
            textSize = f11;
            textSize2 = f12;
            arrayList2 = arrayList;
        }
        return !arrayList2.isEmpty();
    }

    public final void b(Canvas canvas, o62 o62Var, int i) {
        AnimatedEmojiDrawable animatedEmojiDrawable = o62Var.n;
        float f = o62Var.d;
        float f2 = o62Var.g;
        float f3 = o62Var.f;
        float f4 = o62Var.c;
        if (animatedEmojiDrawable == null) {
            Paint paint = this.b;
            paint.setAlpha(i);
            DynamicDrawableSpan dynamicDrawableSpan = o62Var.j;
            String str = o62Var.b;
            if (dynamicDrawableSpan != null) {
                dynamicDrawableSpan.draw(canvas, str, 0, str.length(), o62Var.c, (int) f3, (int) f, (int) f2, paint);
                return;
            } else {
                canvas.drawText(str, f4, f, paint);
                return;
            }
        }
        float f5 = o62Var.e / 2.0f;
        float f6 = f4 + f5;
        float f7 = (f3 + f2) / 2.0f;
        int round = Math.round(f6 - f5);
        int round2 = Math.round(f7 - f5);
        int round3 = Math.round(f6 + f5);
        int round4 = Math.round(f7 + f5);
        Rect rect = this.d;
        rect.set(round, round2, round3, round4);
        o62Var.n.draw(canvas, rect, i / 255.0f);
    }
}
