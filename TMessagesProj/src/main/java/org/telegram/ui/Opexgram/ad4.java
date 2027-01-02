package org.telegram.ui.Opexgram;
import android.text.TextUtils;
import java.util.Locale;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tlgen.*;
import org.telegram.ui.ActionBar.ActionBar;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.Components.BulletinFactory;

public final class ad4 extends ActionBar.ActionBarMenuOnItemClick {
    public final /* synthetic */ bd4 a;

    public ad4(bd4 bd4Var) {
        this.a = bd4Var;
    }

    public final void onItemClick(int i) {
        bd4 bd4Var = this.a;
        if (i == -1) {
            bd4Var.finishFragment();
            return;
        }
        byte b = 1;
        if (i != 1 || bd4Var.f) {
            return;
        }
        TLObject setbotmenubutton = new TLMethod_bots_setBotMenuButton();
        ((TLMethod_bots_setBotMenuButton) setbotmenubutton).user_id = new TLGen_InputUser_inputUserEmpty();
        if (bd4Var.b) {
            String f = bd4.f(bd4Var.h);
            String f2 = bd4.f(bd4Var.l);
            if (TextUtils.isEmpty(f)) {
                w80.w(BulletinFactory.of(bd4Var), R.string.OpexgramBotMenuTextEmpty);
                return;
            }
            if (!f2.toLowerCase(Locale.ROOT).startsWith("https://") || f2.length() <= "https://".length()) {
                w80.w(BulletinFactory.of(bd4Var), R.string.OpexgramBotMenuUrlInvalid);
                return;
            }
            TLGen_BotMenuButton_botMenuButton tL_botMenuButton = new TLGen_BotMenuButton_botMenuButton();
            tL_botMenuButton.text = f;
            tL_botMenuButton.url = f2;
            ((TLMethod_bots_setBotMenuButton) setbotmenubutton).button = tL_botMenuButton;
        } else {
            ((TLMethod_bots_setBotMenuButton) setbotmenubutton).button = new TLGen_BotMenuButton_botMenuButtonCommands();
        }
        bd4Var.f = true;
        bd4Var.g();
        AndroidUtilities.hideKeyboard(((BaseFragment) bd4Var).fragmentView);
        bd4Var.getConnectionsManager().sendRequest(setbotmenubutton, new xc4(bd4Var, b));
    }
}
