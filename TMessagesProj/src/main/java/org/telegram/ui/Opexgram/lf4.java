package org.telegram.ui.Opexgram;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.LayoutHelper;

public final class lf4 extends FrameLayout {
    public final TextView a;
    public final Paint b;
    public final Paint c;
    public final Paint d;
    public int e;
    public boolean f;

    public lf4(Context context, Theme.ResourcesProvider resourcesProvider) {
        super(context);
        this.b = new Paint(1);
        this.c = new Paint(1);
        Paint paint = new Paint(1);
        this.d = paint;
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextSize(1, 16.0f);
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((LocaleController.isRTL ? 5 : 3) | 16);
        addView(textView, LayoutHelper.createFrame(-1, -1.0f, 55, 21.0f, 0.0f, 60.0f, 0.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(Math.max(1, AndroidUtilities.dp(1.0f)));
        textView.setTextColor(Theme.getColor(Theme.key_windowBackgroundWhiteBlackText, resourcesProvider));
        paint.setColor(Theme.getColor(Theme.key_divider, resourcesProvider));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float dp = AndroidUtilities.dp(11.0f);
        float dp2 = LocaleController.isRTL ? AndroidUtilities.dp(32.0f) : getMeasuredWidth() - AndroidUtilities.dp(32.0f);
        float measuredHeight = (getMeasuredHeight() - (this.f ? 1 : 0)) / 2.0f;
        canvas.save();
        float f = measuredHeight - dp;
        float f2 = measuredHeight + dp;
        canvas.clipRect(dp2 - dp, f, dp2, f2);
        Paint paint = this.c;
        paint.setColor(-1);
        canvas.drawCircle(dp2, measuredHeight, dp, paint);
        canvas.restore();
        canvas.save();
        canvas.clipRect(dp2, f, dp2 + dp, f2);
        paint.setColor(-10724260);
        canvas.drawCircle(dp2, measuredHeight, dp, paint);
        canvas.restore();
        int i = this.e;
        Paint paint2 = this.b;
        paint2.setColor(i);
        canvas.drawCircle(dp2, measuredHeight, dp, paint2);
        canvas.drawCircle(dp2, measuredHeight, dp, this.d);
        if (this.f) {
            canvas.drawLine(LocaleController.isRTL ? 0.0f : AndroidUtilities.dp(21.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (LocaleController.isRTL ? AndroidUtilities.dp(21.0f) : 0), getMeasuredHeight() - 1, Theme.dividerPaint);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(AndroidUtilities.dp(50.0f) + (this.f ? 1 : 0), 1073741824));
    }
}
