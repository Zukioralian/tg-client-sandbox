package org.telegram.ui.Opexgram;

import android.content.Context;
import android.os.SystemClock;
import android.view.View;

import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalRecyclerView;

public final class pi4 extends UItem.UItemFactory {
    public static final /* synthetic */ int a = 0;

    static {
        UItem.UItemFactory.setup(new pi4());
    }

    @Override
    public View createView(Context context, RecyclerListView listView, int currentAccount, int classGuid, Theme.ResourcesProvider resourcesProvider) {
        return new ri4(context, resourcesProvider);
    }

    @Override
    public void bindView(View view, UItem item, boolean divider, UniversalAdapter adapter, UniversalRecyclerView listView) {
        ri4 v = (ri4) view;
        boolean sameId = v.h == item.id;
        v.h = item.id;
        v.setFloating(listView != null && listView.splitSections());
        int val = item.intValue;
        qi4 inner = v.f;
        int oldVal = v.l;
        if (oldVal != val || !sameId) {
            int diff = oldVal ^ val;
            v.l = val;
            int w = (v.l & 0xff00) >> 8;
            if (w != 0) {
                inner.w = w;
            }
            if (!sameId) {
                for (int i = 0; i < 7; i++) {
                    inner.n[i].set((v.l & (1 << i)) != 0 ? 1.0f : 0.0f, true);
                }
            }
            inner.invalidate();
            if (sameId) {
                int animIdx;
                if ((diff & 0x7f) != 0) {
                    animIdx = Integer.numberOfTrailingZeros(diff & 0x7f);
                } else if ((diff & 0x10000) != 0) {
                    animIdx = 4;
                } else if ((diff & 0xff00) != 0) {
                    animIdx = 5;
                } else {
                    animIdx = -1;
                }
                if (animIdx >= 0) {
                    inner.x = animIdx;
                    inner.y = SystemClock.elapsedRealtime();
                    inner.invalidate();
                }
            }
        }
    }

    @Override
    public boolean isClickable() {
        return false;
    }

    @Override
    public boolean equals(UItem a2, UItem b) {
        return a2.id == b.id;
    }

    @Override
    public boolean contentsEquals(UItem a2, UItem b) {
        return a2.id == b.id && a2.intValue == b.intValue;
    }
}
