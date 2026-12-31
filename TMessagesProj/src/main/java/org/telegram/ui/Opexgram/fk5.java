package org.telegram.ui.Opexgram;
import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.BackupImageView;
import org.telegram.ui.Components.LayoutHelper;

public final class fk5 extends FrameLayout {
    public final Theme.ResourcesProvider a;
    public final BackupImageView b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public boolean h;
    public long l;

    public fk5(Context context, Theme.ResourcesProvider resourcesProvider) {
        super(context);
        this.a = resourcesProvider;
        BackupImageView backupImageView = new BackupImageView(context);
        this.b = backupImageView;
        addView(backupImageView, LayoutHelper.createFrame(44, 44.0f, 19, 15.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, LayoutHelper.createFrame(-1, -2.0f, 19, 72.0f, 0.0f, 96.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        x93.z(textView, 1, 16.0f);
        int i = Theme.key_windowBackgroundWhiteBlackText;
        textView.setTextColor(Theme.getColor(i, resourcesProvider));
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        linearLayout.addView(textView, LayoutHelper.createLinear(-1, -2));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        textView2.setTextColor(Theme.getColor(Theme.key_windowBackgroundWhiteGrayText2, resourcesProvider));
        textView2.setSingleLine();
        textView2.setEllipsize(truncateAt);
        TextView n = rq5.n(linearLayout, textView2, LayoutHelper.createLinear(-1, -2, 0.0f, 1.0f, 0.0f, 0.0f), context);
        this.e = n;
        n.setTextSize(1, 13.0f);
        n.setSingleLine();
        n.setEllipsize(truncateAt);
        TextView n2 = rq5.n(linearLayout, n, LayoutHelper.createLinear(-1, -2, 0.0f, 1.0f, 0.0f, 0.0f), context);
        this.f = n2;
        n2.setTextSize(1, 15.0f);
        n2.setTypeface(AndroidUtilities.bold());
        n2.setTextColor(Theme.getColor(i, resourcesProvider));
        n2.setGravity(21);
        n2.setSingleLine();
        addView(n2, LayoutHelper.createFrame(-2, -1.0f, 21, 0.0f, 0.0f, 15.0f, 0.0f));
    }

    public static String a(mm4 mm4Var) {
        int i = mm4Var.l;
        return i == 1 ? LocaleController.getString(R.string.OpexgramScheduledGiftSending) : i == 2 ? LocaleController.formatString(R.string.OpexgramScheduledGiftError, om4.a(mm4Var)) : (i != 0 || mm4Var.j <= mm4Var.i) ? LocaleController.getString(R.string.OpexgramScheduledGiftWaiting) : LocaleController.getString(R.string.OpexgramScheduledGiftRetrying);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.h) {
            canvas.drawLine(AndroidUtilities.dp(72.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, Theme.dividerPaint);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(AndroidUtilities.dp(76.0f), 1073741824));
    }
}
