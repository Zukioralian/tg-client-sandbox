package org.telegram.ui.Opexgram;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ContactsController;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.UserConfig;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.AvatarDrawable;

public final class ma4 extends View {
    public final Theme.ResourcesProvider a;
    public final ca4 b;
    public final ImageReceiver c;
    public final Paint d;
    public final Paint e;
    public final TextPaint f;
    public final TextPaint h;
    public final RectF l;
    private final Path n;
    public final String p;

    public ma4(Context context, int i, Theme.ResourcesProvider resourcesProvider) {
        super(context);
        this.b = new ca4(0);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.c = imageReceiver;
        AvatarDrawable avatarDrawable = new AvatarDrawable();
        this.d = new Paint(1);
        Paint paint = new Paint(1);
        this.e = paint;
        TextPaint textPaint = new TextPaint(1);
        this.f = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.h = textPaint2;
        this.l = new RectF();
        this.n = new Path();
        this.p = "";
        this.a = resourcesProvider;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(AndroidUtilities.dpf2(1.5f));
        textPaint.setTextSize(AndroidUtilities.dp(17.0f));
        textPaint.setTypeface(AndroidUtilities.bold());
        textPaint2.setTextSize(AndroidUtilities.dp(14.0f));
        TLRPC.User currentUser = UserConfig.getInstance(i).getCurrentUser();
        if (currentUser != null) {
            this.p = ContactsController.formatName(currentUser.first_name, currentUser.last_name);
            avatarDrawable.setInfo(i, currentUser);
            imageReceiver.setCurrentAccount(i);
            imageReceiver.setForUserOrChat(currentUser, avatarDrawable);
        }
        imageReceiver.setRoundRadius(0);
        int i2 = Theme.key_windowBackgroundWhiteBlackText;
        paint.setColor(Theme.multAlpha(Theme.getColor(i2, resourcesProvider), 0.22f));
        textPaint.setColor(Theme.getColor(i2, resourcesProvider));
        textPaint2.setColor(Theme.getColor(Theme.key_windowBackgroundWhiteGrayText, resourcesProvider));
        invalidate();
    }

    public final void a(Canvas canvas, String str, TextPaint textPaint, float f, float f2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        CharSequence ellipsize = TextUtils.ellipsize(str, textPaint, f, TextUtils.TruncateAt.END);
        canvas.drawText(ellipsize, 0, ellipsize.length(), this.l.centerX() - (textPaint.measureText(ellipsize, 0, ellipsize.length()) / 2.0f), f2, textPaint);
    }

    public int getShape() {
        return this.b.e;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.c.onAttachedToWindow();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float measuredWidth = getMeasuredWidth();
        float measuredHeight = getMeasuredHeight();
        this.d.setColor(Theme.getColor(Theme.key_windowBackgroundGray, this.a));
        Canvas canvas2 = canvas;
        canvas2.drawRect(0.0f, 0.0f, measuredWidth, measuredHeight, this.d);
        this.l.set(AndroidUtilities.dp(16.0f), AndroidUtilities.dp(8.0f), measuredWidth - AndroidUtilities.dp(16.0f), measuredHeight - AndroidUtilities.dp(8.0f));
        this.d.setColor(Theme.getColor(Theme.key_windowBackgroundWhite, this.a));
        canvas2.drawRoundRect(this.l, AndroidUtilities.dpf2(16.0f), AndroidUtilities.dpf2(16.0f), this.d);
        float dp = AndroidUtilities.dp(108.0f);
        float f = dp / 2.0f;
        float centerX = this.l.centerX() - f;
        float dp2 = this.l.top + AndroidUtilities.dp(22.0f);
        this.c.setImageCoords(centerX, dp2, dp, dp);
        int[] iArr = ca4.k;
        ga4.a();
        boolean z = ga4.f;
        ImageReceiver imageReceiver = this.c;
        if (z) {
            imageReceiver.setShapeCutByParent(true);
            float f2 = centerX + dp;
            float f3 = dp2 + dp;
            this.b.getClass();
            int b = ca4.b(canvas2, centerX, dp2, f2, f3);
            this.c.draw(canvas2);
            this.b.d(canvas, b, centerX, dp2, f2, f3, f, 1.0f);
            canvas2 = canvas;
            canvas2.drawPath(this.b.j(centerX, dp2, f2, f3, f, 1.0f), this.e);
        } else {
            imageReceiver.setShapeCutByParent(false);
            int b2 = (int) eh5.b(f);
            if (this.c.getRoundRadius()[0] != b2) {
                this.c.setRoundRadius(b2);
            }
            this.c.draw(canvas2);
            this.n.rewind();
            eh5.a(this.n, centerX + f, dp2 + f, f, eh5.b(f));
            canvas2.drawPath(this.n, this.e);
        }
        float width = this.l.width() - AndroidUtilities.dp(24.0f);
        float f4 = dp2 + dp;
        a(canvas2, this.p, this.f, width, AndroidUtilities.dp(30.0f) + f4);
        ga4.a();
        if (ga4.f) {
            a(canvas, LocaleController.getString(ca4.i(this.b.e)), this.h, width, f4 + AndroidUtilities.dp(54.0f));
        }
        if (this.b.j) {
            invalidate();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), AndroidUtilities.dp(216.0f));
    }

    public void setKind(int i) {
        ca4 ca4Var = this.b;
        if (ca4Var.f != i) {
            ca4Var.f = i;
            ca4Var.i = 0L;
        }
        ca4Var.g(true);
        invalidate();
    }
}
