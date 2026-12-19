package org.telegram.ui.Opexgram;
import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.SystemClock;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Stories.recorder.ButtonWithCounterView;

public final class h31 extends ButtonWithCounterView {
    public final Paint a;
    public long b;
    public long c;

    public h31(Activity activity, int i, Theme.ResourcesProvider resourcesProvider) {
        super(activity, resourcesProvider);
        Paint paint = new Paint(1);
        this.a = paint;
        setColor(Theme.multAlpha(i, 0.45f));
        setTextColor(-1);
        paint.setColor(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onDraw(Canvas canvas) {
        float min = this.c <= 0 ? 1.0f : Math.min(1.0f, (SystemClock.elapsedRealtime() - this.b) / this.c);
        if (min > 0.0f) {
            canvas.save();
            canvas.clipRect(0.0f, 0.0f, getWidth() * min, getHeight());
            RectF rectF = AndroidUtilities.rectTmp;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas.drawRoundRect(rectF, AndroidUtilities.dp(8.0f), AndroidUtilities.dp(8.0f), this.a);
            canvas.restore();
        }
        super.onDraw(canvas);
        if (min < 1.0f) {
            postInvalidateOnAnimation();
        }
    }
}
