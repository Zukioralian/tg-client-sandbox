package org.telegram.ui.Opexgram;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.text.Editable;
import android.text.Layout;
import org.telegram.ui.Components.EditTextBoldCursor;

public final class wn5 {
    public CornerPathEffect e;
    public float f;
    public float h;
    public int j;
    public boolean k;
    public long l;
    public int m;
    public final Paint a = new Paint(1);
    private final Path b = new Path();
    private final Path c = new Path();
    public final float[] d = new float[3];
    public float g = Float.NaN;
    public int i = -1;

    public static float a(float f, float f2, float f3, float f4) {
        float f5 = f2 - f;
        float max = Math.max(Math.abs(f5) * f3, f4);
        return Math.abs(f5) <= Math.max(max, 0.01f) ? f2 : (Math.signum(f5) * max) + f;
    }

    public final long b(EditTextBoldCursor editTextBoldCursor, Canvas canvas, ep4 ep4Var, int i, boolean z, long j) {
        long j2;
        long j3;
        float f;
        float f2;
        Layout layout = editTextBoldCursor.getLayout();
        Editable text = editTextBoldCursor.getText();
        int length = text.length();
        int selectionStart = editTextBoldCursor.getSelectionStart();
        int selectionEnd = editTextBoldCursor.getSelectionEnd();
        if (layout == null || !z || selectionStart < 0) {
            j2 = 0;
            j3 = -1;
            f = Float.NaN;
        } else {
            if (selectionEnd >= 0) {
                int min = Math.min(Math.min(selectionStart, selectionEnd), length);
                int min2 = Math.min(Math.max(selectionStart, selectionEnd), length);
                if (!Float.isNaN(this.g)) {
                    f2 = 2.0f;
                } else {
                    if (min == min2) {
                        this.i = min;
                        return -1L;
                    }
                    int i2 = this.i;
                    f2 = 2.0f;
                    float max = Math.max(0.0f, Math.min(length, (i2 < min + (-1) || i2 > min2 + 1) ? (min + min2) / 2.0f : i2));
                    this.g = max;
                    this.h = max;
                    this.l = 0L;
                }
                long previousFrame = this.l;
                float min3 = previousFrame == 0L ? 16.0f : Math.min(50.0f, j - previousFrame);
                this.l = j;
                float pow = 1.0f - ((float) Math.pow(0.7599999904632568d, min3 / 16.0f));
                float f3 = (min3 * 0.35f) / 16.0f;
                float f4 = length;
                float f5 = min;
                this.g = a(Math.min(this.g, f4), f5, pow, f3);
                float f6 = min2;
                float a = a(Math.min(this.h, f4), f6, pow, f3);
                this.h = a;
                if (min == min2 && this.g == f5 && a == f6) {
                    this.g = Float.NaN;
                    this.l = 0L;
                    this.i = min;
                    return -1L;
                }
                this.b.reset();
                float compoundPaddingLeft = editTextBoldCursor.getCompoundPaddingLeft();
                int totalPaddingTop = editTextBoldCursor.getTotalPaddingTop();
                float c = c(editTextBoldCursor, layout, text, this.g);
                int i3 = this.m;
                float c2 = c(editTextBoldCursor, layout, text, this.h);
                int i4 = this.m;
                int scrollY = editTextBoldCursor.getScrollY();
                int max2 = Math.max(i3, layout.getLineForVertical(scrollY - totalPaddingTop));
                int min4 = Math.min(i4, layout.getLineForVertical((editTextBoldCursor.getHeight() + scrollY) - totalPaddingTop));
                float f7 = editTextBoldCursor.getResources().getDisplayMetrics().density * 3.0f;
                float measureText = editTextBoldCursor.getPaint().measureText(" ");
                float b = qw3.b((this.h - this.g) / 1.5f);
                while (max2 <= min4) {
                    float lineTop = layout.getLineTop(max2) + totalPaddingTop;
                    float lineBottom = layout.getLineBottom(max2) + totalPaddingTop;
                    float f8 = (1.0f - b) * (lineBottom - lineTop) * 0.1f;
                    float f9 = b;
                    boolean z2 = layout.getParagraphDirection(max2) == -1;
                    float lineLeft = layout.getLineLeft(max2);
                    float lineRight = layout.getLineRight(max2);
                    if (i3 == i4) {
                        lineLeft = Math.min(c, c2);
                        lineRight = Math.max(c, c2);
                    } else if (max2 == i3) {
                        if (z2) {
                            lineRight = c;
                        } else {
                            lineLeft = c;
                        }
                    } else if (max2 == i4) {
                        if (z2) {
                            lineLeft = c2;
                        } else {
                            lineRight = c2;
                        }
                    }
                    if (max2 != i4 && lineRight - lineLeft < measureText) {
                        if (z2) {
                            lineLeft = lineRight - measureText;
                        } else {
                            lineRight = lineLeft + measureText;
                        }
                    }
                    if (lineRight - lineLeft < f7) {
                        float f10 = (lineLeft + lineRight) / f2;
                        float f11 = f7 / f2;
                        float f12 = f10 - f11;
                        float f13 = f11 + f10;
                        lineLeft = f12;
                        lineRight = f13;
                    }
                    this.c.reset();
                    Path path = this.c;
                    float f14 = compoundPaddingLeft + lineLeft;
                    float f15 = 0.5f;
                    float f16 = (lineTop + f8) - (max2 > i3 ? 0.5f : 0.0f);
                    float f17 = compoundPaddingLeft + lineRight;
                    float f18 = lineBottom - f8;
                    if (max2 >= i4) {
                        f15 = 0.0f;
                    }
                    path.addRect(f14, f16, f17, f18 + f15, Path.Direction.CW);
                    this.b.op(this.c, Path.Op.UNION);
                    max2++;
                    layout = layout;
                    b = f9;
                }
                if (!this.b.isEmpty()) {
                    float f19 = editTextBoldCursor.getResources().getDisplayMetrics().density;
                    float b2 = qw3.b((this.h - this.g) / 1.5f);
                    int b3 = ep4Var.s == 2 ? ia0.b(j, this.d, i) : i;
                    int i5 = this.j;
                    if (i5 == 0) {
                        i5 = 1297392091;
                    }
                    float alpha = Color.alpha(i5);
                    float y = nv1.y(1.0f, b2, 216.75f - alpha, alpha);
                    float f20 = f19 * 6.0f;
                    if (this.e == null || f20 != this.f) {
                        this.e = new CornerPathEffect(f20);
                        this.f = f20;
                    }
                    Paint paint = this.a;
                    paint.setColor(b3);
                    paint.setAlpha(Math.max(0, Math.min(255, Math.round((y * Color.alpha(b3)) / 255.0f))));
                    paint.setPathEffect(this.e);
                    canvas.drawPath(this.b, paint);
                }
                if (this.g == f5 && this.h == f6) {
                    return ep4Var.s == 2 ? 50L : -1L;
                }
                return 0L;
            }
            j2 = 0;
            f = Float.NaN;
            j3 = -1;
        }
        this.g = f;
        this.l = j2;
        return j3;
    }

    public final float c(EditTextBoldCursor editTextBoldCursor, Layout layout, Editable editable, float f) {
        float f2;
        int length = editable.length();
        int max = Math.max(0, Math.min(length, (int) f));
        if (max > 0 && max < length && Character.isLowSurrogate(editable.charAt(max))) {
            max--;
        }
        this.m = layout.getLineForOffset(max);
        float primaryHorizontal = layout.getPrimaryHorizontal(max);
        float f3 = f - max;
        if (f3 <= 0.0f || max >= length) {
            return primaryHorizontal;
        }
        int min = Math.min(length, Character.charCount(Character.codePointAt(editable, max)) + max);
        if (layout.getLineForOffset(min) == this.m) {
            f2 = layout.getPrimaryHorizontal(min);
        } else {
            float measureText = editTextBoldCursor.getPaint().measureText(editable, max, min);
            f2 = layout.isRtlCharAt(max) ? primaryHorizontal - measureText : measureText + primaryHorizontal;
        }
        return (Math.min(1.0f, f3 / (min - max)) * (f2 - primaryHorizontal)) + primaryHorizontal;
    }
}
