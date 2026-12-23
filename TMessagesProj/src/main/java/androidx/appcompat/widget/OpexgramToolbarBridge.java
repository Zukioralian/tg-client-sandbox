package androidx.appcompat.widget;

import android.view.Menu;

public final class OpexgramToolbarBridge {
    private OpexgramToolbarBridge() {
    }

    public static void prepareMenu(Toolbar toolbar, Menu menu) {
        if (!toolbar.isOverflowMenuShowing()) {
            toolbar.mMenuHostHelper.onPrepareMenu(menu);
        }
    }
}
