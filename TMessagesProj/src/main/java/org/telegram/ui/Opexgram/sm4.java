package org.telegram.ui.Opexgram;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.R;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.LayoutHelper;

public final class sm4 extends pp4 {
    public static final int[] l = {0, 1, 2, 3};
    public static final int[] n = {R.string.OpexgramScrubberStyleDefault, R.string.OpexgramScrubberStyleWavy, R.string.OpexgramScrubberStyleThin, R.string.OpexgramScrubberStyleThinWavy};
    public final rm4[] e;
    public int f;
    public Utilities.Callback h;

    public sm4(Context context, Theme.ResourcesProvider resourcesProvider) {
        super(context, 10, 0);
        this.e = new rm4[4];
        this.f = -1;
        setOrientation(1);
        int i = 0;
        while (true) {
            int i2 = i << 1;
            if (i2 >= this.e.length) {
                return;
            }
            LinearLayout m = of4.m(context, 0);
            addView(m, LayoutHelper.createLinear(-1, 78, 0.0f, i == 0 ? 0.0f : 6.0f, 0.0f, 0.0f));
            int i3 = 0;
            while (i3 < 2) {
                int i4 = i2 + i3;
                rm4[] rm4VarArr = this.e;
                if (i4 < rm4VarArr.length) {
                    rm4VarArr[i4] = new rm4(context, resourcesProvider, l[i4], n[i4]);
                    m.addView(this.e[i4], LayoutHelper.createLinear(-1, -1, 1.0f, i3 == 0 ? 0 : 8, 0, 0, 0));
                    this.e[i4].setOnClickListener(new e7(this, i4, (byte) 20));
                    i3++;
                }
            }
            i++;
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        for (View view : this.e) {
            view.invalidate();
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(AndroidUtilities.dp(172.0f), 1073741824));
    }

    public final void updateColors() {
        for (rm4 rm4Var : this.e) {
            rm4Var.a();
        }
    }
}
