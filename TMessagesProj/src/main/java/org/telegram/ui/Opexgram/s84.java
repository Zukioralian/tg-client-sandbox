package org.telegram.ui.Opexgram;

import org.telegram.messenger.R;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.LinearLayout;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Cells.GraySectionCell;
import org.telegram.ui.Components.AnimatedTextView;
import org.telegram.ui.Components.CubicBezierInterpolator;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Components.LinkSpanDrawable;

/* loaded from: classes3.dex */
public final class s84 extends LinearLayout {
    public final Theme.ResourcesProvider a;
    public final GraySectionCell b;
    public final AnimatedTextView c;
    public final LinkSpanDrawable.LinksTextView d;

    public s84(Context context, Theme.ResourcesProvider resourcesProvider) {
        super(context);
        this.a = resourcesProvider;
        setOrientation(1);
        setWillNotDraw(false);
        GraySectionCell graySectionCell = new GraySectionCell(context, resourcesProvider);
        this.b = graySectionCell;
        graySectionCell.setText(LocaleController.getString(R.string.OpexgramAiSearchTitle));
        addView(graySectionCell, LayoutHelper.createLinear(-1, -2));
        AnimatedTextView animatedTextView = new AnimatedTextView(context, true, true, false);
        this.c = animatedTextView;
        animatedTextView.setTextSize(AndroidUtilities.dp(14.0f));
        animatedTextView.setTextColor(Theme.getColor(Theme.key_windowBackgroundWhiteGrayText3, resourcesProvider));
        animatedTextView.setAnimationProperties(0.35f, 0L, 320L, CubicBezierInterpolator.EASE_OUT_QUINT);
        animatedTextView.getDrawable().setAllowCancel(true);
        animatedTextView.setVisibility(8);
        addView(animatedTextView, LayoutHelper.createLinear(-1, 20, 16.0f, 12.0f, 16.0f, 12.0f));
        LinkSpanDrawable.LinksTextView linksTextView = new LinkSpanDrawable.LinksTextView(context, resourcesProvider);
        this.d = linksTextView;
        linksTextView.setTextSize(1, 15.0f);
        linksTextView.setTextColor(Theme.getColor(Theme.key_windowBackgroundWhiteBlackText, resourcesProvider));
        linksTextView.setLinkTextColor(Theme.getColor(Theme.key_chat_messageLinkIn, resourcesProvider));
        linksTextView.setLineSpacing(AndroidUtilities.dp(2.0f), 1.0f);
        linksTextView.setVisibility(8);
        addView(linksTextView, LayoutHelper.createLinear(-1, -2, 16.0f, 12.0f, 16.0f, 12.0f));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawLine(AndroidUtilities.dp(16.0f), getMeasuredHeight() - 1, getMeasuredWidth() - AndroidUtilities.dp(16.0f), getMeasuredHeight() - 1, Theme.dividerPaint);
    }

    public void setError(CharSequence charSequence) {
        this.b.setText(LocaleController.getString(R.string.OpexgramAiSearchTitle));
        this.c.setVisibility(8);
        LinkSpanDrawable.LinksTextView linksTextView = this.d;
        linksTextView.setVisibility(0);
        linksTextView.setTextColor(Theme.getColor(Theme.key_text_RedRegular, this.a));
        linksTextView.setText(charSequence);
    }

    public void setLoading(CharSequence charSequence) {
        this.b.setText(LocaleController.getString(R.string.OpexgramAiSearchTitle));
        AnimatedTextView animatedTextView = this.c;
        boolean z = animatedTextView.getVisibility() == 0;
        animatedTextView.setVisibility(0);
        animatedTextView.setText(charSequence, z);
        this.d.setVisibility(8);
    }
}
