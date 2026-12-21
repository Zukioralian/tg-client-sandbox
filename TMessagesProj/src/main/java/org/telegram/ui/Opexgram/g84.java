package org.telegram.ui.Opexgram;
import android.content.Context;
import android.widget.TextView;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.SharedConfig;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.LinkPath;
import org.telegram.ui.Components.LoadingDrawable;

public final class g84 extends TextView {
    public final LinkPath a;
    public final LoadingDrawable b;

    public g84(Context context, Theme.ResourcesProvider resourcesProvider) {
        super(context);
        LinkPath linkPath = new LinkPath(true);
        this.a = linkPath;
        LoadingDrawable loadingDrawable = new LoadingDrawable();
        this.b = loadingDrawable;
        loadingDrawable.usePath(linkPath);
        loadingDrawable.setSpeed(0.65f);
        loadingDrawable.setRadiiDp(4.0f);
        setBackground(loadingDrawable);
        setPadding(AndroidUtilities.dp(22.0f), AndroidUtilities.dp(12.0f), AndroidUtilities.dp(22.0f), AndroidUtilities.dp(6.0f));
        setTextSize(1, SharedConfig.fontSize);
        setTextColor(Theme.getColor(Theme.key_dialogTextBlack, resourcesProvider));
    }

    public final void a() {
        LoadingDrawable loadingDrawable;
        LinkPath linkPath = this.a;
        if (linkPath == null || (loadingDrawable = this.b) == null) {
            return;
        }
        linkPath.rewind();
        if (getLayout() != null && getLayout().getText() != null) {
            linkPath.setCurrentLayout(getLayout(), 0, getPaddingLeft(), getPaddingTop());
            getLayout().getSelectionPath(0, getLayout().getText().length(), linkPath);
        }
        loadingDrawable.updateBounds();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b.reset();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        a();
    }

    @Override // android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
        a();
    }

    @Override // android.widget.TextView
    public final void setTextColor(int i) {
        super.setTextColor(Theme.multAlpha(i, 0.2f));
        LoadingDrawable loadingDrawable = this.b;
        if (loadingDrawable != null) {
            loadingDrawable.setColors(Theme.multAlpha(i, 0.03f), Theme.multAlpha(i, 0.175f), Theme.multAlpha(i, 0.2f), Theme.multAlpha(i, 0.45f));
        }
    }
}
