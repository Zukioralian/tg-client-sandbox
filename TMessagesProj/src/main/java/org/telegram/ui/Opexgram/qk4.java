package org.telegram.ui.Opexgram;

import android.view.View;
import org.telegram.messenger.SharedConfig;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalRecyclerView;
import org.telegram.ui.Components.UItem;

public final class qk4 implements Utilities.Callback {
    public final byte a;
    public final tk4 b;

    public qk4(tk4 tk4Var, byte b) {
        this.a = b;
        this.b = tk4Var;
    }

    @Override
    public final void run(Object obj) {
        int intValue = ((Integer) obj).intValue();
        if (this.a == 0) {
            SharedConfig.setMd3PlayerScrubber(intValue);
            UniversalRecyclerView universalRecyclerView = this.b.listView;
            if (universalRecyclerView != null) {
                UniversalAdapter universalAdapter = universalRecyclerView.adapter;
                universalAdapter.update(true);
            }
            return;
        }
        SharedConfig.setMd3PlayerWaveSpeed(intValue);
        float f = g73.t();
        boolean z = f > 0.0f;
        if (z) {
            UniversalRecyclerView universalRecyclerView2 = this.b.listView;
            View child = null;
            if (universalRecyclerView2 != null) {
                int childCount = universalRecyclerView2.getChildCount();
                int i = 0;
                while (true) {
                    if (i >= childCount) {
                        break;
                    }
                    View childAt = universalRecyclerView2.getChildAt(i);
                    int childAdapterPosition = universalRecyclerView2.getChildAdapterPosition(childAt);
                    UItem item = childAdapterPosition >= 0 ? this.b.listView.adapter.getItem(childAdapterPosition) : null;
                    if (item != null && item.id == 2) {
                        child = childAt;
                        break;
                    }
                    i++;
                }
            }
            if (child != null) {
                child.invalidate();
            }
        }
    }
}
