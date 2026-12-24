package org.telegram.ui.Opexgram;

import android.content.DialogInterface;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.VoIPFragment;
import org.telegram.ui.Wallet.WalletActivity;
import org.telegram.ui.Wallet.WalletSendEnterAmount;

/* loaded from: classes4.dex */
public final /* synthetic */ class ay6 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ay6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((VoIPFragment) obj).lambda$showErrorDialog$42(dialogInterface);
                break;
            case 1:
                WalletActivity.lambda$createTransactionSheetContent$70((TLRPC.User) obj, dialogInterface);
                break;
            default:
                ((WalletSendEnterAmount) obj).lambda$openAddCommentAlert$20(dialogInterface);
                break;
        }
    }
}
