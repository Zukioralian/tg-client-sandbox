package org.telegram.ui.Opexgram;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.AvatarDrawable;
import org.telegram.ui.Components.Text;

public final class qf4 extends View {
    public final Theme.ResourcesProvider a;
    public final ImageReceiver[] b;
    public final AvatarDrawable[] c;
    public final int[] d;
    public final Paint e;
    public final Paint f;
    public final RectF h;
    public final RectF l;
    public int n;
    public Text p;

    public qf4(Context context, Theme.ResourcesProvider resourcesProvider) {
        super(context);
        this.b = new ImageReceiver[4];
        this.c = new AvatarDrawable[4];
        this.d = new int[4];
        this.e = new Paint(1);
        this.f = new Paint(1);
        this.h = new RectF();
        this.l = new RectF();
        this.a = resourcesProvider;
        for (int i = 0; i < 4; i++) {
            this.b[i] = new ImageReceiver(this);
            this.b[i].setInvalidateAll(true);
            this.b[i].setRoundRadius(AndroidUtilities.dp(62.0f) / 2);
            this.c[i] = new AvatarDrawable();
            this.c[i].setTextSize(AndroidUtilities.dp(20.0f));
        }
        this.f.setColor(-3696085);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        for (int i = 0; i < 4; i++) {
            this.b[i].onAttachedToWindow();
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        for (int i = 0; i < 4; i++) {
            this.b[i].onDetachedFromWindow();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i = this.n + (this.p != null ? 1 : 0);
        if (i != 0) {
            int color = Theme.getColor(Theme.key_dialogBackground, this.a);
            Paint paint = this.e;
            paint.setColor(color);
            float dp = AndroidUtilities.dp(62.0f);
            float dp2 = AndroidUtilities.dp(44.0f);
            float dp3 = AndroidUtilities.dp(3.0f);
            boolean n = ca4.n(1.0f);
            int i2 = i - 1;
            while (i2 >= 0) {
                float f = i2 * dp2;
                RectF rectF = this.h;
                rectF.set(f, 0.0f, f + dp, dp);
                RectF rectF2 = this.l;
                rectF2.set(rectF);
                float f2 = -dp3;
                rectF2.inset(f2, f2);
                int i3 = i2 < this.n ? this.d[i2] : 3;
                if (i2 > 0 && (!n || !ca4.e(canvas, rectF2, i3, paint))) {
                    canvas.drawCircle(rectF2.centerX(), rectF2.centerY(), rectF2.width() / 2.0f, paint);
                }
                if (i2 >= this.n) {
                    Paint paint2 = this.f;
                    if (!n || !ca4.e(canvas, rectF, i3, paint2)) {
                        canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, paint2);
                    }
                    this.p.draw(canvas, rectF.centerX() - (this.p.getCurrentWidth() / 2.0f), rectF.centerY(), -1, 1.0f);
                } else {
                    ImageReceiver imageReceiver = this.b[i2];
                    imageReceiver.setShapeCutByParent(n);
                    imageReceiver.setImageCoords(rectF);
                    if (n) {
                        int b = ca4.b(canvas, rectF2.left, rectF2.top, rectF2.right, rectF2.bottom);
                        imageReceiver.draw(canvas);
                        Path k = ca4.k(rectF, i3);
                        if (k != null) {
                            k.setFillType(Path.FillType.INVERSE_WINDING);
                            canvas.drawPath(k, ca4.p);
                            k.setFillType(Path.FillType.WINDING);
                        }
                        canvas.restoreToCount(b);
                    } else {
                        imageReceiver.draw(canvas);
                    }
                }
                i2--;
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(of4.f(44.0f, Math.max(1, this.n + (this.p != null ? 1 : 0)) - 1, AndroidUtilities.dp(62.0f)), AndroidUtilities.dp(62.0f));
    }
}
