package org.telegram.ui.Opexgram;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.ui.ActionBar.Theme;

public final class vz1 extends ViewGroup {
    public final Paint a;
    public int b;
    public final /* synthetic */ wz1 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vz1(wz1 wz1Var, Context context) {
        super(context);
        this.c = wz1Var;
        Paint paint = new Paint();
        this.a = paint;
        setWillNotDraw(wz1Var.a != 1);
        paint.setColor(Theme.multAlpha(Theme.getColor(Theme.key_actionBarDefaultSubmenuItem, wz1Var.l), 0.12f));
    }

    public final int a(int i, int i2, int i3) {
        int i4 = i / i2;
        int i5 = i - (i2 * i4);
        int childCount = getChildCount();
        int i6 = 0;
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() != 8) {
                int i8 = (i5 > 0 ? 1 : 0) + i4;
                if (i5 > 0) {
                    i5--;
                }
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, 1073741824), i3);
                i6 = Math.max(i6, childAt.getMeasuredHeight());
            }
        }
        return i6;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        super.dispatchDraw(canvas);
        boolean z = true;
        if (this.c.a == 1) {
            float shadowHeight = AndroidUtilities.getShadowHeight();
            float dp = AndroidUtilities.dp(10.0f);
            float height = getHeight() - AndroidUtilities.dp(10.0f);
            int childCount = getChildCount();
            int i = 0;
            while (i < childCount) {
                View childAt = getChildAt(i);
                if (childAt.getVisibility() == 8) {
                    canvas2 = canvas;
                } else if (z) {
                    canvas2 = canvas;
                    z = false;
                } else {
                    float right = LocaleController.isRTL ? childAt.getRight() : childAt.getLeft();
                    float f = shadowHeight / 2.0f;
                    canvas2 = canvas;
                    canvas2.drawRect(right - f, dp, f + right, height, this.a);
                }
                i++;
                canvas = canvas2;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        boolean z2 = LocaleController.isRTL;
        int dp = this.c.a == 1 ? 0 : AndroidUtilities.dp(2.0f);
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() != 8) {
                int measuredWidth = childAt.getMeasuredWidth();
                int i7 = z2 ? (i5 - dp) - measuredWidth : dp;
                childAt.layout(i7, 0, i7 + measuredWidth, childAt.getMeasuredHeight());
                dp += measuredWidth;
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        wz1 wz1Var = this.c;
        View[] viewArr = wz1Var.d;
        boolean z = wz1Var.a == 1;
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int childCount = getChildCount();
        int i3 = 0;
        for (int i4 = 0; i4 < childCount; i4++) {
            if (getChildAt(i4).getVisibility() != 8) {
                i3++;
            }
        }
        int dp = AndroidUtilities.dp(z ? 56.0f : 44.0f);
        int dp2 = wz1Var.a == 1 ? 0 : AndroidUtilities.dp(2.0f);
        int dp3 = z ? AndroidUtilities.dp(72.0f) << 2 : (AndroidUtilities.dp(40.0f) * i3) + (dp2 << 1);
        this.b = dp3;
        if (!z && mode != 1073741824) {
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, mode == 0 ? 0 : Integer.MIN_VALUE);
            int i5 = 0;
            for (int i6 = 0; i6 < viewArr.length; i6++) {
                if (wz1Var.j[i6] == 4) {
                    viewArr[i6].measure(makeMeasureSpec, 0);
                    i5 = Math.max(i5, viewArr[i6].getMeasuredWidth());
                }
            }
            dp3 = Math.max(dp3, i5);
        }
        if (mode != 1073741824) {
            size = mode == Integer.MIN_VALUE ? Math.min(dp3, size) : dp3;
        }
        if (z && i3 > 0) {
            dp = Math.max(dp, a(size, i3, 0));
        }
        setMeasuredDimension(size, dp);
        if (i3 > 0) {
            a(Math.max(0, size - (dp2 << 1)), i3, View.MeasureSpec.makeMeasureSpec(dp, 1073741824));
        }
    }
}
