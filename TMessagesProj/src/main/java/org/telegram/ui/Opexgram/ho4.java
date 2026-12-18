package org.telegram.ui.Opexgram;

import android.content.Context;
import android.widget.LinearLayout;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.R;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.LayoutHelper;

public final class ho4 extends pp4 {
    public static final int[] l = new int[]{0, 1};
    public static final int[] n = new int[]{
            R.string.OpexgramSliderStyleClassic,
            R.string.OpexgramSliderStyleExpressive
    };

    public final go4[] e = new go4[2];
    public int f = -1;
    public Utilities.Callback<Integer> h;

    public ho4(Context context, Theme.ResourcesProvider resourcesProvider) {
        super(context, 10, 0);
        setOrientation(LinearLayout.HORIZONTAL);
        for (int i = 0; i < e.length; i++) {
            final int idx = i;
            e[i] = new go4(context, resourcesProvider, l[i], n[i]);
            addView(e[i], LayoutHelper.createLinear(-1, 90, 1.0f, i == 0 ? 0 : 8, 0, 0, 0));
            e[i].setOnClickListener(v -> {
                int val = l[idx];
                if (f != val) {
                    f = val;
                    for (int j = 0; j < e.length; j++) {
                        go4 cell = e[j];
                        boolean selected = j == idx;
                        cell.t = selected;
                        cell.c.set(selected, false);
                        cell.invalidate();
                    }
                    if (h != null) {
                        h.run(f);
                    }
                }
            });
        }
    }

    @Override
    public void invalidate() {
        super.invalidate();
        for (go4 cell : e) {
            cell.invalidate();
        }
    }

    @Override
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(
                MeasureSpec.makeMeasureSpec(MeasureSpec.getSize(widthMeasureSpec), MeasureSpec.EXACTLY),
                MeasureSpec.makeMeasureSpec(AndroidUtilities.dp(100.0f), MeasureSpec.EXACTLY)
        );
    }

    @Override
    public void updateColors() {
        for (go4 cell : e) {
            cell.a();
        }
    }
}
