package org.telegram.ui.Opexgram;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.LayoutHelper;

public final class fa4 extends pp4 {
    public final ea4[] e;
    public int f;
    public Utilities.Callback h;

    public fa4(Context context, Theme.ResourcesProvider resourcesProvider) {
        super(context, 8, 8);
        this.e = new ea4[ga4.d.length];
        this.f = -1;
        setOrientation(1);
        int i = 0;
        while (true) {
            int i2 = i << 2;
            if (i2 >= this.e.length) {
                return;
            }
            LinearLayout m = of4.m(context, 0);
            addView(m, LayoutHelper.createLinear(-1, 72, 0.0f, i == 0 ? 0.0f : 8.0f, 0.0f, 0.0f));
            int i3 = 0;
            while (i3 < 4) {
                int i4 = i2 + i3;
                ea4[] ea4VarArr = this.e;
                if (i4 >= ea4VarArr.length) {
                    m.addView(new View(context), LayoutHelper.createLinear(0, -1, 1.0f, i3 == 0 ? 0 : 8, 0, 0, 0));
                } else {
                    ea4VarArr[i4] = new ea4(context, resourcesProvider, i4);
                    m.addView(this.e[i4], LayoutHelper.createLinear(0, -1, 1.0f, i3 == 0 ? 0 : 8, 0, 0, 0));
                    this.e[i4].setOnClickListener(new e7(this, i4, (byte) 15));
                }
                i3++;
            }
            i++;
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), 0);
    }

    public final void updateColors() {
        for (ea4 ea4Var : this.e) {
            ea4Var.a();
        }
    }
}
