package org.telegram.ui.Opexgram;
import org.json.JSONObject;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.UserConfig;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.ActionBar;
import org.telegram.ui.Cells.EditTextCell;

public final class ab4 extends ActionBar.ActionBarMenuOnItemClick {
    public final /* synthetic */ db4 a;

    public ab4(db4 db4Var) {
        this.a = db4Var;
    }

    public final void onItemClick(int i) {
        if (i == -1) {
            this.a.finishFragment();
            return;
        }
        if (i == 1) {
            db4 db4Var = this.a;
            if (db4Var.f || !db4Var.g()) {
                return;
            }
            db4Var.f = true;
            db4Var.updateDoneButton();
            AndroidUtilities.hideKeyboard(((EditTextCell) db4Var.l).editText);
            String trim = db4Var.l.getText().toString().trim();
            xa4 xa4Var = new xa4(db4Var, (byte) 2);
            if (!lb4.j() || !lb4.i()) {
                xa4Var.run(null);
                return;
            }
            long clientUserId = UserConfig.getInstance(UserConfig.selectedAccount).getClientUserId();
            ib4 ib4Var = (ib4) lb4.b.a.f(clientUserId);
            try {
                JSONObject jSONObject = new JSONObject();
                String a = "caption";
                if (trim == null) {
                    trim = "";
                }
                Utilities.externalNetworkQueue.postRunnable(new fb4(jSONObject.put(a, trim).toString(), xa4Var, ib4Var, clientUserId, (byte) 0));
            } catch (Throwable th) {
                FileLog.e(th, false);
                xa4Var.run(null);
            }
        }
    }
}
