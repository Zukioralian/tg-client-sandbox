package org.telegram.ui.Opexgram;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.AnimatedTextView;
import org.telegram.ui.Components.CubicBezierInterpolator;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Components.StickerImageView;

public final class h84 extends LinearLayout {
    public static final int[] d;
    public final AnimatedTextView a;
    public final e74 b;
    public int c;

    static {
        d = new int[]{R.string.OpexgramAiLoadingRead, R.string.OpexgramAiLoadingThink, R.string.OpexgramAiLoadingWrite};
    }

    public h84(Context context, int i, Theme.ResourcesProvider resourcesProvider) {
        super(context);
        this.b = new e74(this, (byte) 1);
        setOrientation(1);
        setPadding(AndroidUtilities.dp(16.0f), AndroidUtilities.dp(12.0f), AndroidUtilities.dp(16.0f), AndroidUtilities.dp(16.0f));
        StickerImageView stickerImageView = new StickerImageView(context, i);
        stickerImageView.setStickerPackName("UtyaDuckFull");
        stickerImageView.setStickerNum(33);
        addView((View) stickerImageView, (ViewGroup.LayoutParams) LayoutHelper.createLinear(104, 104, 1, 0, 0, 0, 12));
        AnimatedTextView animatedTextView = new AnimatedTextView(context, true, true, true);
        this.a = animatedTextView;
        animatedTextView.setTextSize(AndroidUtilities.dp(14.0f));
        animatedTextView.setGravity(17);
        animatedTextView.setTextColor(Theme.getColor(Theme.key_dialogTextGray3, resourcesProvider));
        animatedTextView.setAnimationProperties(0.4f, 0L, 400L, CubicBezierInterpolator.EASE_OUT_QUINT);
        animatedTextView.setText(LocaleController.getString(d[0]), false);
        addView((View) animatedTextView, (ViewGroup.LayoutParams) LayoutHelper.createLinear(-1, 20, 1));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        e74 e74Var = this.b;
        AndroidUtilities.cancelRunOnUIThread(e74Var);
        AndroidUtilities.runOnUIThread(e74Var, 2400L);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        AndroidUtilities.cancelRunOnUIThread(this.b);
    }
}
