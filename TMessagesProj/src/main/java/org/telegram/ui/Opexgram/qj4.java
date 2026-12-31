package org.telegram.ui.Opexgram;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.CheckBox2;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.SettingsActivity;

public final class qj4 extends FrameLayout implements Theme.Colorable {
    public final Theme.ResourcesProvider a;
    public final CheckBox2 b;
    public final ImageView c;
    public final TextView d;
    public final ImageView e;
    public boolean f;
    public boolean h;
    public int l;
    public int n;

    public qj4(Context context, Theme.ResourcesProvider resourcesProvider) {
        super(context);
        this.a = resourcesProvider;
        setWillNotDraw(false);
        CheckBox2 checkBox2 = new CheckBox2(context, 21, resourcesProvider);
        this.b = checkBox2;
        checkBox2.setDrawUnchecked(true);
        checkBox2.setDrawBackgroundAsArc(10);
        addView(checkBox2, LayoutHelper.createFrame(24, 24.0f, (LocaleController.isRTL ? 5 : 3) | 16, 20.0f, 0.0f, 20.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        addView(imageView, LayoutHelper.createFrame(24, 24.0f, (LocaleController.isRTL ? 5 : 3) | 16, 60.0f, 0.0f, 60.0f, 0.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 16.0f);
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((LocaleController.isRTL ? 5 : 3) | 16);
        boolean z = LocaleController.isRTL;
        addView(textView, LayoutHelper.createFrame(-1, -1.0f, 55, z ? 56.0f : 100.0f, 0.0f, z ? 100.0f : 56.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.e = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.list_reorder);
        imageView2.setContentDescription(LocaleController.getString(R.string.FilterReorder));
        addView(imageView2, LayoutHelper.createFrame(50, -1.0f, (LocaleController.isRTL ? 3 : 5) | 16, 3.0f, 0.0f, 3.0f, 0.0f));
        updateColors();
    }

    public final void a(boolean z, boolean z2) {
        float f = z ? 1.0f : 0.5f;
        ImageView imageView = this.c;
        TextView textView = this.d;
        if (z2) {
            imageView.animate().alpha(f).setDuration(180L).start();
            x93.x(textView.animate(), f, 180L);
        } else {
            imageView.animate().cancel();
            textView.animate().cancel();
            imageView.setAlpha(f);
            textView.setAlpha(f);
        }
    }

    public final void addColorKeys(HashSet hashSet) {
    }

    public final void b() {
        this.c.setColorFilter(this.h ? new PorterDuffColorFilter(uh4.c(this.l, this.n), PorterDuff.Mode.SRC_IN) : new PorterDuffColorFilter(Theme.getColor(Theme.key_windowBackgroundWhiteGrayIcon, this.a), PorterDuff.Mode.MULTIPLY));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.f) {
            canvas.drawLine(LocaleController.isRTL ? 0.0f : AndroidUtilities.dp(100.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (LocaleController.isRTL ? AndroidUtilities.dp(100.0f) : 0), getMeasuredHeight() - 1, Theme.dividerPaint);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.CheckBox");
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setChecked(this.b.isChecked());
        accessibilityNodeInfo.setContentDescription(this.d.getText());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(AndroidUtilities.dp(50.0f), 1073741824));
    }

    public void setChecked(boolean z) {
        this.b.setChecked(z, true);
        a(z, true);
    }

    public void setOnReorderTouchListener(View.OnTouchListener onTouchListener) {
        this.e.setOnTouchListener(onTouchListener);
    }

    public final void updateColors() {
        this.b.setColor(Theme.key_checkbox, Theme.key_windowBackgroundWhiteGrayIcon, Theme.key_checkboxCheck);
        b();
        ImageView imageView = this.c;
        if (imageView.getBackground() instanceof SettingsActivity.SettingCell.Background) {
            ((SettingsActivity.SettingCell.Background) imageView.getBackground()).updateColors();
        }
        int i = Theme.key_windowBackgroundWhiteBlackText;
        Theme.ResourcesProvider resourcesProvider = this.a;
        this.d.setTextColor(Theme.getColor(i, resourcesProvider));
        this.e.setColorFilter(new PorterDuffColorFilter(Theme.getColor(Theme.key_stickers_menu, resourcesProvider), PorterDuff.Mode.MULTIPLY));
    }
}
