package org.telegram.ui.Opexgram;

import org.telegram.messenger.R;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;

import org.telegram.ui.ActionBar.ActionBar;
import org.telegram.ui.ActionBar.ActionBarMenu;
import org.telegram.ui.ActionBar.ActionBarMenuItem;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.FragmentFloatingButton;

public abstract class rh4 {
    public static ActionBarMenuItem a(ActionBar actionBar, Theme.ResourcesProvider resourcesProvider, Runnable runnable) {
        ActionBarMenuItem actionBarMenuItem = new ActionBarMenuItem(actionBar.getContext(), (ActionBarMenu) null, Theme.getColor(Theme.key_actionBarDefaultSelector, resourcesProvider), Theme.getColor(Theme.key_actionBarDefaultIcon, resourcesProvider), resourcesProvider);
        actionBarMenuItem.setIcon(R.drawable.outline_header_search);
        actionBarMenuItem.setContentDescription(LocaleController.getString(R.string.Search));
        actionBarMenuItem.setOnClickListener(new ii(runnable, (byte) 16));
        FragmentFloatingButton.setAnimatedVisibility(actionBarMenuItem, 0.0f);
        actionBar.setLeadingItem(actionBarMenuItem, AndroidUtilities.dp(5.0f));
        return actionBarMenuItem;
    }

    public static ActionBarMenuItem b(ActionBar actionBar, Theme.ResourcesProvider resourcesProvider, ActionBarMenuItem actionBarMenuItem) {
        ff4.b();
        if (ff4.d && actionBarMenuItem != null) {
            return a(actionBar, resourcesProvider, new e74(actionBarMenuItem, (byte) 10));
        }
        actionBar.setLeadingItem(null, 0);
        return null;
    }
}
