package org.telegram.ui.Opexgram;
import android.content.Context;
import android.view.View;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.R;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.LayoutHelper;

public final class mg4 extends pp4 {
    public static final int[] l = {60, 76};
    public static final float[] n = {0.62f, 0.44f};
    public static final int[] p = {16, 11, 13};
    public static final int[] r = {0, 1, 2};
    public static final int[] s = {R.string.OpexgramFoldersStyleTelegram, R.string.OpexgramFoldersStyleTabs, R.string.OpexgramFoldersStyleButtons};
    public final lg4[] e;
    public int f;
    public Utilities.Callback h;

    public mg4(Context context, Theme.ResourcesProvider resourcesProvider) {
        super(context, 10, 0);
        this.e = new lg4[3];
        this.f = -1;
        setOrientation(0);
        int i = 0;
        while (true) {
            lg4[] lg4VarArr = this.e;
            if (i >= lg4VarArr.length) {
                return;
            }
            lg4VarArr[i] = new lg4(context, resourcesProvider, r[i], s[i]);
            addView(this.e[i], LayoutHelper.createLinear(0, -1, 1.0f, i == 0 ? 0 : 10, 0, 0, 0));
            this.e[i].setOnClickListener(new e7(this, i, (byte) 18));
            i++;
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        for (lg4 lg4Var : this.e) {
            lg4Var.invalidate();
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(AndroidUtilities.dp(128.0f), 1073741824));
    }

    public final void updateColors() {
        for (lg4 lg4Var : this.e) {
            lg4Var.d();
        }
    }
}
