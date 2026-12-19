package org.telegram.ui.Opexgram;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.ui.ActionBar.ActionBarMenuSubItem;
import org.telegram.ui.ActionBar.Theme;

public final class uz1 extends LinearLayout {
    public final ImageView a;
    public final TextView b;
    public final boolean c;
    public ActionBarMenuSubItem d;
    public int e;
    public int f;
    public ColorFilter h;
    public int l;
    public int n;
    public float p;
    public final Paint r;
    public final /* synthetic */ wz1 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uz1(wz1 wz1Var, Context context, boolean z) {
        super(context);
        this.s = wz1Var;
        this.r = new Paint(1);
        this.c = z;
        setOrientation(1);
        setGravity(z ? 49 : 17);
        if (z) {
            setPadding(0, AndroidUtilities.dp(8.0f), 0, AndroidUtilities.dp(8.0f));
        }
        setWillNotDraw(false);
        setSoundEffectsEnabled(false);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        addView(imageView, new LinearLayout.LayoutParams(AndroidUtilities.dp(22.0f), AndroidUtilities.dp(22.0f)));
        if (z) {
            TextView textView = new TextView(context);
            this.b = textView;
            textView.setTextSize(1, 11.0f);
            textView.setMaxLines(2);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setIncludeFontPadding(false);
            textView.setHyphenationFrequency(0);
            textView.setGravity(1);
            textView.setPadding(AndroidUtilities.dp(4.0f), 0, AndroidUtilities.dp(4.0f), 0);
            textView.setImportantForAccessibility(2);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.topMargin = AndroidUtilities.dp(4.0f);
            addView(textView, layoutParams);
        } else {
            this.b = null;
        }
        boolean z2 = wz1Var.b;
        setClickable(z2);
        setFocusable(z2);
        this.l = Theme.getColor(Theme.key_dialogButtonSelector, wz1Var.l);
        if (z2) {
            setBackground(a());
        }
    }

    public final Drawable a() {
        if (!this.c) {
            return Theme.createSelectorDrawable(this.l, 1);
        }
        int round = Math.round(eh5.h(12.0f));
        int i = this.l;
        int i2 = this.n;
        int i3 = (i2 & 1) != 0 ? round : 0;
        int i4 = (i2 & 2) != 0 ? round : 0;
        int i5 = (i2 & 4) != 0 ? round : 0;
        if ((i2 & 8) == 0) {
            round = 0;
        }
        return Theme.createRadSelectorDrawable(i, i3, i4, i5, round);
    }

    public final void b() {
        ActionBarMenuSubItem actionBarMenuSubItem = this.d;
        if (actionBarMenuSubItem != null) {
            int currentTextColor = actionBarMenuSubItem.textView.getCurrentTextColor();
            if (currentTextColor != this.f) {
                this.f = currentTextColor;
                TextView textView = this.b;
                if (textView != null) {
                    textView.setTextColor(currentTextColor);
                }
            }
            ColorFilter colorFilter = this.d.imageView.getColorFilter();
            if (colorFilter != this.h) {
                this.h = colorFilter;
                this.a.setColorFilter(colorFilter);
            }
            int selectorColor = this.d.getSelectorColor();
            int i = this.n;
            if (selectorColor != this.l) {
                this.l = selectorColor;
                this.n = i;
                if (this.s.b) {
                    setBackground(a());
                }
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        float f = this.p;
        if (f > 0.0f) {
            int multAlpha = Theme.multAlpha(this.f, f * 0.1f);
            Paint paint = this.r;
            paint.setColor(multAlpha);
            canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, AndroidUtilities.dp(18.0f), paint);
        }
    }
}
