package org.telegram.ui.Opexgram;
import org.telegram.ui.Components.FilterTabsView;

public final class gg4 implements FilterTabsView.FilterTabsViewDelegate {
    public final /* synthetic */ jg4 a;

    public gg4(jg4 jg4Var) {
        this.a = jg4Var;
    }

    public final boolean canPerformActions() {
        return true;
    }

    public final boolean didSelectTab(FilterTabsView.TabView tabView, boolean z) {
        return false;
    }

    public final int getTabCounter(int i) {
        return 0;
    }

    public final boolean isTabMenuVisible() {
        return false;
    }

    public final void onPageSelected(FilterTabsView.Tab tab, boolean z) {
        if (tab != null) {
            this.a.f = tab.id + 1;
        }
    }

    public final void onDeletePressed(int i) {
    }

    public final void onPageScrolled(float f) {
    }

    public final void onSamePageSelected() {
    }

    public final void onPageReorder(int i, int i2) {
    }
}
