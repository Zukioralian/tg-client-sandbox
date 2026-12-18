package org.telegram.ui.Opexgram;

import org.telegram.messenger.LocaleController;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.BaseFragment;

import java.util.ArrayList;

public class on4 {
    public final ArrayList<nn4> a;
    public final String[] b;
    public final int c;
    public final Utilities.Callback<BaseFragment> d;

    public on4(ArrayList<nn4> list, String[] path, int iconRes, Utilities.Callback<BaseFragment> callback) {
        this.a = list;
        this.b = path;
        this.c = iconRes;
        this.d = callback;
    }

    public final void a(int id, int titleRes, int subtitleRes) {
        String title = LocaleController.getString(titleRes);
        String subtitle = subtitleRes == 0 ? null : LocaleController.getString(subtitleRes);
        b(id, title, subtitle, this.c, this.d);
    }

    public final void b(int id, String title, String subtitle, int iconRes, Utilities.Callback<BaseFragment> callback) {
        this.a.add(new nn4(id, title, subtitle, this.b, iconRes, false, callback));
    }
}
