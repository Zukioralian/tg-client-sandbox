package org.telegram.ui.Opexgram;
import android.content.Context;
import android.view.View;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.LayoutHelper;

public final class la4 extends pp4 {
    public final ka4[] e;
    public int f;
    public Utilities.Callback h;

    public la4(Context context, Theme.ResourcesProvider resourcesProvider) {
        super(context, 8, 4);
        this.e = new ka4[5];
        this.f = -1;
        setOrientation(0);
        int i = 0;
        while (true) {
            ka4[] ka4VarArr = this.e;
            if (i >= ka4VarArr.length) {
                return;
            }
            ka4VarArr[i] = new ka4(context, resourcesProvider, i);
            addView(this.e[i], LayoutHelper.createLinear(0, -1, 1.0f, i == 0 ? 0 : 6, 0, 0, 0));
            this.e[i].setOnClickListener(new e7(this, i, (byte) 16));
            i++;
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(AndroidUtilities.dp(68.0f), 1073741824));
    }

    public final void updateColors() {
        for (ka4 ka4Var : this.e) {
            ka4Var.a();
        }
    }
}
