package org.telegram.ui.Opexgram;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.util.LongSparseArray;
import android.widget.ImageView;
import android.widget.LinearLayout;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.AnimatedFloat;
import org.telegram.ui.Components.CubicBezierInterpolator;
import org.telegram.ui.Components.LayoutHelper;

public final class fh5 extends LinearLayout {
    public final Theme.ResourcesProvider a;
    public final ImageView[] b;
    public final Paint c;
    public final Paint d;
    public final AnimatedFloat e;
    public PorterDuffColorFilter f;
    public PorterDuffColorFilter h;
    public int l;

    public fh5(Context context, int[] iArr, String[] strArr, Theme.ResourcesProvider resourcesProvider, kc4 kc4Var) {
        super(context);
        this.c = new Paint(1);
        this.d = new Paint(1);
        this.a = resourcesProvider;
        int i = 0;
        this.l = 0;
        setOrientation(1);
        setGravity(17);
        setWillNotDraw(false);
        this.e = new AnimatedFloat(0.0f, this, 0L, 320L, CubicBezierInterpolator.EASE_OUT_QUINT);
        this.b = new ImageView[iArr.length];
        while (i < iArr.length) {
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(iArr[i]);
            imageView.setContentDescription(strArr[i]);
            imageView.setOnClickListener(new w8(this, i, kc4Var, (byte) 14));
            addView(imageView, LayoutHelper.createLinear(40, 36, 0.0f, i == 0 ? 0.0f : 2.0f, 0.0f, 0.0f));
            this.b[i] = imageView;
            i++;
        }
        a();
    }

    public final void a() {
        int i = Theme.key_windowBackgroundWhiteBlueIcon;
        Theme.ResourcesProvider resourcesProvider = this.a;
        int color = Theme.getColor(i, resourcesProvider);
        LongSparseArray longSparseArray = uh4.a;
        int o = cw0.o(color, 255);
        int color2 = Theme.getColor(Theme.key_windowBackgroundWhiteBlackText, resourcesProvider);
        int i2 = Theme.key_windowBackgroundWhite;
        this.c.setColor(Theme.getColor(i2, resourcesProvider));
        this.d.setColor(cw0.f(0.28f, Theme.getColor(i2, resourcesProvider), o));
        int multAlpha = Theme.multAlpha(color2, 0.6f);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.f = new PorterDuffColorFilter(multAlpha, mode);
        this.h = new PorterDuffColorFilter(cw0.f(0.65f, color2, o), mode);
        b();
        invalidate();
    }

    public final void b() {
        int i = 0;
        while (true) {
            ImageView[] imageViewArr = this.b;
            if (i >= imageViewArr.length) {
                return;
            }
            imageViewArr[i].setColorFilter(i == this.l ? this.h : this.f);
            imageViewArr[i].setSelected(i == this.l);
            i++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ImageView[] imageViewArr = this.b;
        if (imageViewArr.length > 0) {
            ImageView imageView = imageViewArr[0];
            ImageView imageView2 = imageViewArr[imageViewArr.length - 1];
            int dp = AndroidUtilities.dp(4.0f);
            RectF rectF = AndroidUtilities.rectTmp;
            rectF.set(imageView.getLeft() - dp, imageView.getTop() - dp, imageView2.getRight() + dp, imageView2.getBottom() + dp);
            float width = rectF.width() / 2.0f;
            canvas.drawRoundRect(rectF, width, width, this.c);
            float dp2 = (this.e.set(this.l) * (AndroidUtilities.dp(2.0f) + imageView.getHeight())) + imageView.getTop();
            rectF.set(imageView.getLeft(), dp2, imageView.getRight(), imageView.getHeight() + dp2);
            float height = imageView.getHeight() / 2.0f;
            canvas.drawRoundRect(rectF, height, height, this.d);
        }
        super.dispatchDraw(canvas);
    }
}
