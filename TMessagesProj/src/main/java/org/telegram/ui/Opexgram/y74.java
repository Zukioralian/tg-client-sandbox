package org.telegram.ui.Opexgram;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Components.ScaleStateListAnimator;

public final class y74 extends FrameLayout {
    public final Theme.ResourcesProvider a;
    public final LinearLayout b;
    public final TextView c;
    public final TextView d;
    public final ImageView e;

    public y74(Context context, Theme.ResourcesProvider resourcesProvider) {
        super(context);
        this.a = resourcesProvider;
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        this.c = textView;
        int i = Theme.key_dialogTextBlack;
        textView.setTextColor(Theme.getColor(i, resourcesProvider));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(AndroidUtilities.bold());
        linearLayout.addView(textView, LayoutHelper.createLinear(-1, -2));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextColor(Theme.getColor(Theme.key_player_actionBarSubtitle, resourcesProvider));
        textView2.setTextSize(1, 14.0f);
        textView2.setVisibility(8);
        linearLayout.addView(textView2, LayoutHelper.createLinear(-1, -2, 0.0f, 3.0f, 0.0f, 0.0f));
        addView(linearLayout, LayoutHelper.createFrame(-1, -2.0f, 55, 22.0f, 6.0f, 22.0f, 6.0f));
        int color = Theme.getColor(i, resourcesProvider);
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
        imageView.setBackground(Theme.createSelectorDrawable(Theme.multAlpha(color, 0.1f)));
        imageView.setVisibility(8);
        ScaleStateListAnimator.apply(imageView, 0.1f, 1.5f);
        addView(imageView, LayoutHelper.createFrame(40, 40.0f, 53, 0.0f, 0.0f, 12.0f, 0.0f));
    }

    public final void a(CharSequence charSequence, String str) {
        this.c.setText(str);
        TextView textView = this.d;
        textView.setText(charSequence);
        textView.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
    }

    public final void b(int i, View.OnClickListener onClickListener) {
        ImageView imageView = this.e;
        imageView.setImageResource(i);
        imageView.setOnClickListener(onClickListener);
        imageView.setVisibility(0);
        LinearLayout linearLayout = this.b;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
        layoutParams.rightMargin = AndroidUtilities.dp(62.0f);
        linearLayout.setLayoutParams(layoutParams);
    }

    public final void c(boolean z) {
        ImageView imageView = this.e;
        imageView.setEnabled(z);
        imageView.animate().cancel();
        x93.x(imageView.animate(), z ? 1.0f : 0.5f, 180L);
    }
}
