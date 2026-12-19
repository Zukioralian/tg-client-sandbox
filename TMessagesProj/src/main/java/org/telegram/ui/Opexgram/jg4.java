package org.telegram.ui.Opexgram;

import org.telegram.messenger.R;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.MessagesController$DialogFilter;

import org.telegram.messenger.SharedConfig;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.FilterTabsView;
import org.telegram.ui.Components.LayoutHelper;

public final class jg4 extends FrameLayout implements Theme.Colorable {
    public static final int[] h = {R.FilterAllChats, R.FilterContacts, R.FilterGroups, R.FilterChannels};
    public static final String[] l = {"\ud83d\udcac", "\ud83d\udc64", "\ud83d\udc65", "\ud83d\udce2"};
    public final int a;
    public final Theme.ResourcesProvider b;
    public final gg4 c;
    public hg4 d;
    public int e;
    public int f;

    public jg4(Context context, int i, Theme.ResourcesProvider resourcesProvider) {
        super(context);
        this.c = new gg4(this);
        this.e = -1;
        this.f = 1;
        this.a = i;
        this.b = resourcesProvider;
        setClipChildren(false);
        a();
    }

    public final void a() {
        int h2 = (uf4.h() << 3) + SharedConfig.foldersStyle;
        FilterTabsView filterTabsView = this.d;
        if (filterTabsView == null || h2 != this.e) {
            this.e = h2;
            if (filterTabsView != null) {
                removeView(filterTabsView);
            }
            hg4 hg4Var = new hg4(getContext(), this.b);
            this.d = hg4Var;
            hg4Var.setDelegate(this.c);
            hg4 hg4Var2 = this.d;
            if (hg4Var2 != null) {
                hg4Var2.setColors(Theme.key_actionBarTabLine, Theme.key_actionBarTabActiveText, Theme.key_actionBarTabUnactiveText, Theme.key_actionBarTabSelector, Theme.key_windowBackgroundWhite);
            }
            int dp = AndroidUtilities.dp(g73.b() ? 0 : 7);
            this.d.setPadding(0, dp, 0, dp);
            ArrayList dialogFilters = MessagesController.getInstance(this.a).getDialogFilters();
            if (dialogFilters == null || dialogFilters.size() <= 1) {
                int i = 0;
                while (i < 4) {
                    int i2 = i + 1;
                    this.d.addTab(i, i2, LocaleController.getString(h[i]), (ArrayList) null, dg4.b(l[i]), false, i == 0, false);
                    i = i2;
                }
            } else {
                int min = Math.min(5, dialogFilters.size());
                for (int i3 = 0; i3 < min; i3++) {
                    MessagesController$DialogFilter messagesController$DialogFilter = (MessagesController$DialogFilter) dialogFilters.get(i3);
                    boolean isDefault = messagesController$DialogFilter.isDefault();
                    hg4 hg4Var3 = this.d;
                    if (isDefault) {
                        hg4Var3.addTab(i3, i3 + 1, LocaleController.getString(R.FilterAllChats), (ArrayList) null, dg4.c(messagesController$DialogFilter), false, true, false);
                    } else {
                        hg4Var3.addTab(i3, i3 + 1, messagesController$DialogFilter.name, messagesController$DialogFilter.entities, dg4.c(messagesController$DialogFilter), messagesController$DialogFilter.title_noanimate, false, false);
                    }
                }
            }
            this.d.finishAddingTabs(false);
            if (!this.d.selectTabWithStableId(this.f)) {
                this.f = 1;
                this.d.selectTabWithStableId(1);
            }
            float f = SharedConfig.foldersStyle == 0 ? 4 : 0;
            addView((View) this.d, LayoutHelper.createFrame(-1, g73.b() ? 48 : 50, 48, f, 8.0f, f, 0.0f));
        }
    }

    @Override // org.telegram.ui.ActionBar.Theme.Colorable
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(AndroidUtilities.dp((g73.b() ? 48 : 50) + 16), 1073741824));
    }

    @Override // org.telegram.ui.ActionBar.Theme.Colorable
    public final void updateColors() {
        hg4 hg4Var = this.d;
        if (hg4Var == null) {
            return;
        }
        hg4Var.setColors(Theme.key_actionBarTabLine, Theme.key_actionBarTabActiveText, Theme.key_actionBarTabUnactiveText, Theme.key_actionBarTabSelector, Theme.key_windowBackgroundWhite);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
    }
}
