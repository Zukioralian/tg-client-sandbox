package org.telegram.ui.Opexgram;

import org.telegram.messenger.LocaleController;
import org.telegram.ui.ActionBar.BaseFragment;

import java.util.ArrayList;

public final class mn4 extends on4 {
    public final byte e;

    public mn4(ArrayList<nn4> list, int category, String[] path, int iconRes) {
        super(list, path, iconRes, fragment -> fragment.presentFragment(new we4(category)));
        this.e = (byte) category;
    }

    public final void c(int id, int rowId, int titleRes, int subtitleRes, int... args) {
        String title = LocaleController.getString(titleRes);
        String subtitle = subtitleRes == 0 ? null : LocaleController.getString(subtitleRes);
        b(id, title, subtitle, this.c, fragment -> {
            we4 f = new we4(this.e);
            f.d = args != null && args.length > 0 ? args : new int[]{rowId};
            fragment.presentFragment(f);
        });
    }
}
