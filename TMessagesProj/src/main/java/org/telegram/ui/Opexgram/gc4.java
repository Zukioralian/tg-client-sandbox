package org.telegram.ui.Opexgram;
import java.util.ArrayList;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.Components.UniversalRecyclerView;

public final /* synthetic */ class gc4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hc4 b;
    public final /* synthetic */ int c;

    public /* synthetic */ gc4(hc4 hc4Var, int i, byte b) {
        this.a = b;
        this.b = hc4Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        hc4 hc4Var = this.b;
        switch (b) {
            case 0:
                hc4Var.f(i);
                break;
            case 1:
                ArrayList arrayList = hc4Var.a;
                if (hc4Var.getContext() != null && i < arrayList.size()) {
                    new AlertDialog.Builder(hc4Var.getContext(), hc4Var.getResourceProvider()).setTitle(LocaleController.getString(R.string.OpexgramBotCommandDeleteTitle)).setMessage(LocaleController.formatString(R.string.OpexgramBotCommandDeleteMessage, ((TLRPC.BotCommand) arrayList.get(i)).command)).setNegativeButton(LocaleController.getString(R.string.Cancel), (AlertDialog.OnButtonClickListener) null).setPositiveButton(LocaleController.getString(R.string.Delete), new yb(hc4Var, i, (byte) 17)).makeRed(-1).show();
                    break;
                }
                break;
            default:
                if (hc4Var.b != i) {
                    hc4Var.b = i;
                    hc4Var.e = false;
                    hc4Var.a.clear();
                    UniversalRecyclerView universalRecyclerView = hc4Var.listView;
                    if (universalRecyclerView != null) {
                        universalRecyclerView.adapter.update(true);
                    }
                    hc4Var.h();
                    break;
                }
                break;
        }
    }
}
