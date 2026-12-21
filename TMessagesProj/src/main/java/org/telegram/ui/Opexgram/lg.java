package org.telegram.ui.Opexgram;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RatingBar;

public final class lg extends RatingBar {
    public final ni3 a;

    public lg(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130968908);
        qf6.a(getContext(), this);
        ni3 ni3Var = new ni3((Object) this, (byte) 1);
        this.a = ni3Var;
        ni3Var.v(attributeSet, 2130968908);
    }

    @Override // android.widget.RatingBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final synchronized void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        Bitmap bitmap = (Bitmap) this.a.c;
        if (bitmap != null) {
            setMeasuredDimension(View.resolveSizeAndState(bitmap.getWidth() * getNumStars(), i, 0), getMeasuredHeight());
        }
    }
}
