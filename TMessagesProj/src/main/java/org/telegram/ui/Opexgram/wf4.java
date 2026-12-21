package org.telegram.ui.Opexgram;
import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Components.LinkSpanDrawable;

public final class wf4 extends LinearLayout implements Theme.Colorable {
    public final Theme.ResourcesProvider a;
    public final TextView b;
    public final LinkSpanDrawable.LinksTextView c;
    public boolean d;

    public wf4(Context context, Theme.ResourcesProvider resourcesProvider) {
        super(context);
        this.a = resourcesProvider;
        setOrientation(1);
        setWillNotDraw(false);
        setPadding(AndroidUtilities.dp(21.0f), AndroidUtilities.dp(13.0f), AndroidUtilities.dp(21.0f), AndroidUtilities.dp(13.0f));
        int i = (LocaleController.isRTL ? 5 : 3) | 48;
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(AndroidUtilities.bold());
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(i);
        addView(textView, LayoutHelper.createLinear(-1, -2));
        LinkSpanDrawable.LinksTextView linksTextView = new LinkSpanDrawable.LinksTextView(context, resourcesProvider);
        this.c = linksTextView;
        linksTextView.setTextSize(1, 14.0f);
        linksTextView.setLineSpacing(AndroidUtilities.dp(2.0f), 1.0f);
        linksTextView.setGravity(i);
        addView((View) linksTextView, LayoutHelper.createLinear(-1, -2, 0.0f, 3.0f, 0.0f, 0.0f));
        updateColors();
    }

    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.d) {
            canvas.drawLine(LocaleController.isRTL ? 0.0f : AndroidUtilities.dp(21.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (LocaleController.isRTL ? AndroidUtilities.dp(21.0f) : 0), getMeasuredHeight() - 1, Theme.dividerPaint);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setContentDescription(TextUtils.concat(this.b.getText(), ", ", this.c.getText()));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    public final void updateColors() {
        int i = Theme.key_windowBackgroundWhiteBlackText;
        Theme.ResourcesProvider resourcesProvider = this.a;
        this.b.setTextColor(Theme.getColor(i, resourcesProvider));
        int color = Theme.getColor(Theme.key_windowBackgroundWhiteGrayText2, resourcesProvider);
        LinkSpanDrawable.LinksTextView linksTextView = this.c;
        linksTextView.setTextColor(color);
        linksTextView.setLinkTextColor(Theme.getColor(Theme.key_windowBackgroundWhiteLinkText, resourcesProvider));
    }
}
