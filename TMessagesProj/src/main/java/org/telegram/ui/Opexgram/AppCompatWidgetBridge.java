package org.telegram.ui.Opexgram;

import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.widget.ActionBarOverlayLayout;

final class AppCompatWidgetBridge {
    private AppCompatWidgetBridge() {
    }

    static void setMenu(ActionBarOverlayLayout layout, zl3 menu, final sm3 callback) {
        layout.setMenu(menu != null ? AppCompatMenuBridge.obtain(menu) : null, presenterCallback(callback));
    }

    static MenuPresenter.Callback presenterCallback(final sm3 callback) {
        return callback == null ? null : new MenuPresenter.Callback() {
            @Override public void onCloseMenu(MenuBuilder menu, boolean all) {
                callback.c(AppCompatMenuBridge.original(menu), all);
            }
            @Override public boolean onOpenSubMenu(MenuBuilder menu) {
                return callback.K(AppCompatMenuBridge.original(menu));
            }
        };
    }

}
