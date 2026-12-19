package org.telegram.ui.Opexgram;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog;

public final /* synthetic */ class nd4 implements AlertDialog.OnButtonClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ od4 b;
    public final /* synthetic */ TL_stars.StarsTransaction c;
    public final /* synthetic */ long d;

    public /* synthetic */ nd4(od4 od4Var, TL_stars.StarsTransaction starsTransaction, long j, byte b) {
        this.a = b;
        this.b = od4Var;
        this.c = starsTransaction;
        this.d = j;
    }

    public final void onClick(AlertDialog alertDialog, int i) {
        byte b = this.a;
        long j = this.d;
        TL_stars.StarsTransaction starsTransaction = this.c;
        od4 od4Var = this.b;
        switch (b) {
            case 0:
                TLRPC.InputUser inputUser = od4Var.getMessagesController().getInputUser(j);
                if (inputUser != null) {
                    ac4 ac4Var = new ac4();
                    ac4Var.a = inputUser;
                    ac4Var.b = starsTransaction.id;
                    od4Var.getConnectionsManager().sendRequest(ac4Var, new gn3(od4Var, (byte) 11));
                    break;
                }
                break;
            default:
                TLRPC.InputUser inputUser2 = od4Var.getMessagesController().getInputUser(j);
                if (inputUser2 != null) {
                    bc4 bc4Var = new bc4();
                    bc4Var.a = inputUser2;
                    bc4Var.b = starsTransaction.id;
                    od4Var.getConnectionsManager().sendRequest(bc4Var, new k11(od4Var, j, (byte) 3));
                    break;
                }
                break;
        }
    }
}
