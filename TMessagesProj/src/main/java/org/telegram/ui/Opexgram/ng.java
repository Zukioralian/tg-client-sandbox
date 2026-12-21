package org.telegram.ui.Opexgram;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;

public class ng extends SeekBar {
    public final og a;

    public ng(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130968924);
        qf6.a(getContext(), this);
        og ogVar = new og(this);
        this.a = ogVar;
        ogVar.v(attributeSet, 2130968924);
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        og ogVar = this.a;
        ng ngVar = ogVar.p;
        Drawable drawable = ogVar.r;
        if (drawable != null && drawable.isStateful() && drawable.setState(ngVar.getDrawableState())) {
            ngVar.invalidateDrawable(drawable);
        }
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.a.r;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final synchronized void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.a.P(canvas);
    }
}
