package org.telegram.ui.Opexgram;

import android.content.Context;

import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.Theme;

public final class gd4 {
    public final fd4 a;
    public final ps6 b;
    public String c = "";
    public boolean d;
    public boolean e;

    public gd4(Context context, int i, Theme.ResourcesProvider resourcesProvider, ps6 ps6Var) {
        this.b = ps6Var;
        fd4 fd4Var = new fd4(this, context, LocaleController.getString(R.string.BotInfoTitle), resourcesProvider, ps6Var);
        this.a = fd4Var;
        fd4Var.setShowLimitWhenNear(128);
        ConnectionsManager.getInstance(i).sendRequest(new ub4(), new gn3(this, (byte) 10));
    }
}
