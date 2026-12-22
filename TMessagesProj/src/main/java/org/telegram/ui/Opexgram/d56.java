package org.telegram.ui.Opexgram;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.LayoutHelper;

public final class d56 extends LinearLayout implements Theme.Colorable {
    public final Theme.ResourcesProvider a;
    public final c56 b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public int f;
    public Runnable h;

    public d56(Context context, Theme.ResourcesProvider resourcesProvider) {
        super(context);
        this.f = -1;
        this.a = resourcesProvider;
        setOrientation(1);
        setGravity(1);
        setPadding(AndroidUtilities.dp(32.0f), AndroidUtilities.dp(32.0f), AndroidUtilities.dp(32.0f), AndroidUtilities.dp(24.0f));
        c56 c56Var = new c56(context);
        this.b = c56Var;
        addView(c56Var, LayoutHelper.createLinear(88, 88, 1));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 15.0f);
        textView.setGravity(17);
        addView(textView, LayoutHelper.createLinear(-1, -2, 0.0f, 16.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        textView2.setGravity(17);
        addView(textView2, LayoutHelper.createLinear(-1, -2, 0.0f, 4.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.e = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(AndroidUtilities.bold());
        textView3.setGravity(17);
        textView3.setSingleLine(true);
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        textView3.setPadding(AndroidUtilities.dp(20.0f), 0, AndroidUtilities.dp(20.0f), 0);
        textView3.setOnClickListener(new w35(this, (byte) 26));
        addView(textView3, LayoutHelper.createLinear(-2, 40, 1, 0, 16, 0, 0));
    }

    public final void a(int i, String str, String str2, String str3, Runnable runnable) {
        int i2;
        int i3;
        this.c.setText(str);
        TextView textView = this.d;
        textView.setText(str2);
        textView.setVisibility(TextUtils.isEmpty(str2) ? 8 : 0);
        TextView textView2 = this.e;
        textView2.setText(str3);
        textView2.setVisibility(TextUtils.isEmpty(str3) ? 8 : 0);
        this.h = runnable;
        if (this.f != i) {
            this.f = i;
            c56 c56Var = this.b;
            c56Var.d = i;
            if (i == 2) {
                i2 = R.drawable.msg_cancel;
                i3 = 25;
            } else if (i == 3) {
                i2 = R.drawable.msg_calendar2;
                i3 = 19;
            } else {
                i2 = R.drawable.msg_premium_liststar;
                i3 = 20;
            }
            c56Var.a.f(i3, c56Var.isAttachedToWindow());
            Drawable mutate = c56Var.getContext().getDrawable(i2).mutate();
            c56Var.c = mutate;
            mutate.setColorFilter(new PorterDuffColorFilter(c56Var.e, PorterDuff.Mode.SRC_IN));
            if (i == 0) {
                c56Var.b.k = -1L;
            }
            c56Var.invalidate();
            updateColors();
        }
    }

    public final void addColorKeys(HashSet hashSet) {
    }

    public final void updateColors() {
        int b;
        int d;
        int i = Theme.key_windowBackgroundWhiteBlackText;
        Theme.ResourcesProvider resourcesProvider = this.a;
        int color = Theme.getColor(i, resourcesProvider);
        int a = i16.a(resourcesProvider);
        this.c.setTextColor(color);
        this.d.setTextColor(i16.c(resourcesProvider));
        if (this.f == 2) {
            d = AndroidUtilities.computePerceivedBrightness(a) > 0.55f ? cw0.f(0.78f, a, -16777216) : -1;
            b = a;
        } else {
            b = i16.b(a, resourcesProvider);
            d = i16.d(a, resourcesProvider);
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(AndroidUtilities.dp(40.0f) / 2.0f);
        gradientDrawable.setColor(b);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setCornerRadius(AndroidUtilities.dp(40.0f) / 2.0f);
        gradientDrawable2.setColor(-1);
        RippleDrawable rippleDrawable = new RippleDrawable(ColorStateList.valueOf(cw0.o(d, 40)), gradientDrawable, gradientDrawable2);
        TextView textView = this.e;
        textView.setBackground(rippleDrawable);
        textView.setTextColor(d);
        int color2 = this.f == 2 ? Theme.getColor(Theme.key_text_RedRegular, resourcesProvider) : a;
        int b2 = i16.b(color2, resourcesProvider);
        if (this.f != 0) {
            a = i16.d(color2, resourcesProvider);
        }
        c56 c56Var = this.b;
        c56Var.a.e(b2);
        v43 v43Var = c56Var.b;
        v43Var.f = a;
        v43Var.g = b2;
        c56Var.e = a;
        Drawable drawable = c56Var.c;
        if (drawable != null) {
            drawable.setColorFilter(new PorterDuffColorFilter(a, PorterDuff.Mode.SRC_IN));
        }
        c56Var.invalidate();
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
    }
}
