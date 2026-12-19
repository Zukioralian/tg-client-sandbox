package org.telegram.ui.Opexgram;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.Emoji;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.SharedConfig;
import org.telegram.ui.ActionBar.Theme;

public final class yg4 {
    public final TextPaint a;
    public final TextPaint b;
    public final TextPaint c;
    public final TextPaint d;
    public final TextPaint e;
    public final float f;
    public final float g;
    public final float h;
    public int i;
    public StaticLayout j;
    public StaticLayout k;
    public StaticLayout l;
    public float m;
    public float n;
    public float o;
    public float p;
    public float q;
    public float r;
    public final /* synthetic */ zg4 s;

    public yg4(zg4 zg4Var, Typeface typeface, Typeface typeface2) {
        this.s = zg4Var;
        TextPaint textPaint = new TextPaint(1);
        this.a = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.b = textPaint2;
        TextPaint textPaint3 = new TextPaint(1);
        this.c = textPaint3;
        TextPaint textPaint4 = new TextPaint(1);
        this.d = textPaint4;
        TextPaint textPaint5 = new TextPaint(1);
        this.e = textPaint5;
        int dp = AndroidUtilities.dp(SharedConfig.fontSize);
        textPaint.setTypeface(typeface2);
        textPaint.setTextSize(AndroidUtilities.dp(Math.max(12, SharedConfig.fontSize - 2)));
        textPaint2.setTypeface(typeface);
        float f = dp;
        textPaint2.setTextSize(f);
        textPaint3.setTypeface(typeface);
        textPaint3.setTextSize(f);
        textPaint4.setTypeface(typeface);
        textPaint4.setTextSize(AndroidUtilities.dp(12.0f));
        textPaint5.setTypeface(typeface);
        textPaint5.setTextSize(AndroidUtilities.dp(12.0f));
        this.f = textPaint4.measureText(zg4Var.s);
        Paint.FontMetrics fontMetrics = textPaint4.getFontMetrics();
        float f2 = fontMetrics.descent;
        this.g = f2 - fontMetrics.ascent;
        this.h = f2;
        f();
    }

    public static StaticLayout e(CharSequence charSequence, TextPaint textPaint, int i) {
        return StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, i).setAlignment(Layout.Alignment.ALIGN_NORMAL).setIncludePad(false).build();
    }

    public final void a(Canvas canvas, RectF rectF, float f) {
        if (f <= 0.0f || this.j == null) {
            return;
        }
        int i = (int) (255.0f * f);
        canvas.save();
        canvas.translate(rectF.left + AndroidUtilities.dp(11.0f), rectF.top + AndroidUtilities.dp(7.0f));
        this.a.setAlpha(i);
        this.j.draw(canvas);
        canvas.translate(0.0f, AndroidUtilities.dp(2.0f) + this.j.getHeight());
        this.b.setAlpha(i);
        this.k.draw(canvas);
        canvas.restore();
        c(canvas, rectF, this.d, Theme.getColor(Theme.key_chat_inTimeText, this.s.a), this.m, f);
    }

    public final void b(Canvas canvas, RectF rectF, float f) {
        if (f <= 0.0f || this.l == null) {
            return;
        }
        canvas.save();
        canvas.translate(rectF.left + AndroidUtilities.dp(11.0f), rectF.top + AndroidUtilities.dp(7.0f));
        this.c.setAlpha((int) (255.0f * f));
        this.l.draw(canvas);
        canvas.restore();
        c(canvas, rectF, this.e, Theme.getColor(Theme.key_chat_outTimeText, this.s.a), this.n, f);
    }

    public final void c(Canvas canvas, RectF rectF, TextPaint textPaint, int i, float f, float f2) {
        textPaint.setColor(i);
        textPaint.setAlpha((int) (textPaint.getAlpha() * f2));
        canvas.drawText(this.s.s, LocaleController.isRTL ? rectF.left + AndroidUtilities.dp(11.0f) : (rectF.right - AndroidUtilities.dp(11.0f)) - this.f, (rectF.bottom - AndroidUtilities.dp(7.0f)) - f, textPaint);
    }

    public final void d(int i) {
        float height;
        if (this.i == i) {
            return;
        }
        this.i = i;
        int A = of4.A(22.0f, i, AndroidUtilities.dp(40.0f));
        zg4 zg4Var = this.s;
        String str = zg4Var.n;
        float f = A;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        TextPaint textPaint = this.a;
        this.j = e(TextUtils.ellipsize(str, textPaint, f, truncateAt), textPaint, A);
        String str2 = zg4Var.p;
        TextPaint textPaint2 = this.b;
        this.k = e(Emoji.replaceEmoji(str2, textPaint2.getFontMetricsInt(), false), textPaint2, A);
        String str3 = zg4Var.r;
        TextPaint textPaint3 = this.c;
        this.l = e(Emoji.replaceEmoji(str3, textPaint3.getFontMetricsInt(), false), textPaint3, A);
        float dp = AndroidUtilities.dp(10.0f);
        StaticLayout staticLayout = this.k;
        float lineWidth = staticLayout.getLineWidth(staticLayout.getLineCount() - 1) + dp;
        float f2 = this.f;
        float f3 = lineWidth + f2;
        boolean z = f3 > f;
        float lineWidth2 = this.j.getLineWidth(0);
        StaticLayout staticLayout2 = this.k;
        float f4 = 0.0f;
        for (int i2 = 0; i2 < staticLayout2.getLineCount(); i2++) {
            f4 = Math.max(f4, staticLayout2.getLineWidth(i2));
        }
        float max = Math.max(lineWidth2, f4);
        if (z) {
            f3 = f2;
        }
        this.o = Math.max(max, f3) + AndroidUtilities.dp(22.0f);
        float height2 = this.k.getHeight() + AndroidUtilities.dp(2.0f) + this.j.getHeight() + AndroidUtilities.dp(14.0f);
        float f5 = this.g;
        this.p = height2 + (z ? f5 : 0.0f);
        float f6 = this.h;
        if (z) {
            height = f6;
        } else {
            StaticLayout staticLayout3 = this.k;
            height = (staticLayout3.getHeight() - staticLayout3.getLineBaseline(staticLayout3.getLineCount() - 1)) - AndroidUtilities.dp(1.0f);
        }
        this.m = height;
        StaticLayout staticLayout4 = this.l;
        float lineWidth3 = staticLayout4.getLineWidth(staticLayout4.getLineCount() - 1) + dp + f2;
        boolean z2 = lineWidth3 > f;
        StaticLayout staticLayout5 = this.l;
        float f7 = 0.0f;
        for (int i3 = 0; i3 < staticLayout5.getLineCount(); i3++) {
            f7 = Math.max(f7, staticLayout5.getLineWidth(i3));
        }
        if (!z2) {
            f2 = lineWidth3;
        }
        this.q = Math.max(f7, f2) + AndroidUtilities.dp(22.0f);
        this.r = this.l.getHeight() + AndroidUtilities.dp(14.0f) + (z2 ? f5 : 0.0f);
        if (!z2) {
            StaticLayout staticLayout6 = this.l;
            f6 = (staticLayout6.getHeight() - staticLayout6.getLineBaseline(staticLayout6.getLineCount() - 1)) - AndroidUtilities.dp(1.0f);
        }
        this.n = f6;
    }

    public final void f() {
        int i = Theme.key_avatar_nameInMessageBlue;
        Theme.ResourcesProvider resourcesProvider = this.s.a;
        this.a.setColor(Theme.getColor(i, resourcesProvider));
        this.b.setColor(Theme.getColor(Theme.key_chat_messageTextIn, resourcesProvider));
        this.c.setColor(Theme.getColor(Theme.key_chat_messageTextOut, resourcesProvider));
        this.d.setColor(Theme.getColor(Theme.key_chat_inTimeText, resourcesProvider));
        this.e.setColor(Theme.getColor(Theme.key_chat_outTimeText, resourcesProvider));
    }
}
