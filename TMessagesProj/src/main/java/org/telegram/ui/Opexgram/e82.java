package org.telegram.ui.Opexgram;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Region;
import android.os.Build;
import android.text.Layout;
import android.text.TextPaint;
import java.util.ArrayList;
import org.telegram.ui.Components.AnimatedEmojiSpan;
import org.telegram.ui.Components.EditTextBoldCursor;

public final class e82 {
    public final ArrayList a = new ArrayList();
    public final Paint b = new Paint();
    public final v30 c = new v30();

    public final void a() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                arrayList.clear();
                return;
            }
            AnimatedEmojiSpan animatedEmojiSpan = ((d82) arrayList.get(i)).f;
            if (animatedEmojiSpan != null) {
                animatedEmojiSpan.extraScale = 1.0f;
            }
            i++;
        }
    }

    public final void b(Canvas canvas) {
        Canvas canvas2;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                return;
            }
            d82 d82Var = (d82) arrayList.get(i);
            if (d82Var.f == null) {
                int i2 = Build.VERSION.SDK_INT;
                float f = d82Var.h;
                float f2 = d82Var.i;
                if (i2 >= 26) {
                    canvas.clipOutRect(f, f2, d82Var.j, d82Var.k);
                } else {
                    canvas2 = canvas;
                    canvas2.clipRect(f, f2, d82Var.j, d82Var.k, Region.Op.DIFFERENCE);
                    i++;
                    canvas = canvas2;
                }
            }
            canvas2 = canvas;
            i++;
            canvas = canvas2;
        }
    }

    public final boolean c(EditTextBoldCursor editTextBoldCursor, Canvas canvas, ep4 ep4Var, long j) {
        Throwable th = null;
        int i;
        int i2;
        float f;
        int i3;
        float f2;
        Paint paint = this.b;
        Layout layout = editTextBoldCursor.getLayout();
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty() || layout == null) {
            return false;
        }
        TextPaint paint2 = editTextBoldCursor.getPaint();
        int color = paint2.getColor();
        int alpha = paint2.getAlpha();
        float f3 = editTextBoldCursor.getResources().getDisplayMetrics().density;
        boolean z = ep4Var.f;
        int i4 = ep4Var.d;
        float f4 = z ? 20.0f * f3 : 0.0f;
        float f5 = ep4Var.e ? f3 * 3.5f : 0.0f;
        float textSize = paint2.getTextSize() / 3.0f;
        float compoundPaddingLeft = editTextBoldCursor.getCompoundPaddingLeft();
        float totalPaddingTop = editTextBoldCursor.getTotalPaddingTop();
        int i5 = 0;
        while (i5 < arrayList.size()) {
            try {
                try {
                    d82 d82Var = (d82) arrayList.get(i5);
                    ArrayList arrayList2 = arrayList;
                    AnimatedEmojiSpan animatedEmojiSpan = d82Var.f;
                    TextPaint textPaint = d82Var.e;
                    if (animatedEmojiSpan != null) {
                        i2 = color;
                        f2 = f5;
                        f = textSize;
                        i3 = i5;
                    } else {
                        f = textSize;
                        i3 = i5;
                        float b = qw3.b((j - d82Var.g) / ep4Var.c);
                        int save = canvas.save();
                        if (d82Var.d) {
                            float f6 = (d82Var.h + d82Var.j) / 2.0f;
                            f2 = f5;
                            float f7 = (d82Var.i + d82Var.k) / 2.0f;
                            i2 = color;
                            try {
                                float b2 = al8.b(b, i4);
                                canvas.translate(f6, f7);
                                canvas.scale(b2, b2);
                                if (ep4Var.h) {
                                    canvas.rotate((-15.0f) * (1.0f - b));
                                }
                                canvas.translate(-f6, -f7);
                                paint2.setAlpha((int) (qw3.b(b * 3.0f) * alpha));
                                canvas.clipRect(d82Var.h, d82Var.i, d82Var.j, d82Var.k);
                                canvas.translate(compoundPaddingLeft, totalPaddingTop);
                                layout.draw(canvas);
                                canvas.restoreToCount(save);
                            } catch (Throwable th$1) {{
                                th = th$1;
                                i = i2;
                                paint2.setColor(i);
                                paint.setMaskFilter(null);
                                throw th;
                            }
                        } else {
                            i2 = color;
                            f2 = f5;
                            float a = al8.a(b, i4);
                            float b3 = qw3.b(a);
                            canvas.translate(0.0f, (1.0f - a) * (-f4));
                            qw3.c(canvas, ep4Var, (d82Var.h + d82Var.j) / 2.0f, d82Var.l - f, a);
                            if (f2 > 0.0f && b3 < 1.0f) {
                                float f8 = 1.0f - b3;
                                int alpha2 = (int) ((textPaint != null ? textPaint.getAlpha() : alpha) * f8);
                                if (alpha2 > 4) {
                                    paint.set(textPaint != null ? textPaint : paint2);
                                    paint.setAlpha(alpha2);
                                    paint.setMaskFilter(qw3.a(f2 * f8));
                                    canvas.drawText(d82Var.c, d82Var.h, d82Var.l, paint);
                                }
                            }
                            int i6 = (int) ((b3 <= 0.2f ? 0.0f : (b3 - 0.2f) / 0.8f) * alpha);
                            if (i6 > 0) {
                                canvas.clipRect(d82Var.h, d82Var.i, d82Var.j, d82Var.k);
                                canvas.translate(compoundPaddingLeft, totalPaddingTop);
                                paint2.setAlpha(i6);
                                layout.draw(canvas);
                            }
                            canvas.restoreToCount(save);
                        }
                    }
                    i5 = i3 + 1;
                    arrayList = arrayList2;
                    textSize = f;
                    f5 = f2;
                    color = i2;
                } catch (Throwable th2) {
                    th = th2;
                    i2 = color;
                }
            } catch (Throwable th3) {
                th = th3;
                i = color;
            }
        }
        paint2.setColor(color);
        paint.setMaskFilter(null);
        return true;
    }
}
