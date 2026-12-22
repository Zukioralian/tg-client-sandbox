package org.telegram.ui.Opexgram;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.AndroidUtilities;

public final class c56 extends View {
    public final e53 a;
    public final v43 b;
    public Drawable c;
    public int d;
    public int e;

    public c56(Context context) {
        super(context);
        e53 e53Var = new e53(20, 0);
        this.a = e53Var;
        v43 v43Var = new v43();
        this.b = v43Var;
        this.d = -1;
        e53Var.setCallback(this);
        v43Var.setCallback(this);
        v43Var.b(AndroidUtilities.dp(64.0f));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        if (this.d == 0) {
            this.b.a(canvas, width, height, 1.0f);
            invalidate();
            return;
        }
        this.a.b(canvas, width, height, Math.min(width, height));
        if (this.c != null) {
            int dp = AndroidUtilities.dp(36.0f) / 2;
            int i = (int) width;
            int i2 = (int) height;
            this.c.setBounds(i - dp, i2 - dp, i + dp, i2 + dp);
            this.c.draw(canvas);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.a || drawable == this.b || super.verifyDrawable(drawable);
    }
}
