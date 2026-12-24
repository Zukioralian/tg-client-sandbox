package org.telegram.ui.Opexgram;

import org.telegram.messenger.MessagesController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.AiAlways;
import org.telegram.ui.Stars.StarsController;
import org.telegram.ui.TON.GramEarningsWithdraw;
import org.telegram.ui.Wallet.GramWallet;

/* loaded from: classes4.dex */
public final /* synthetic */ class n7 implements Utilities.Callback2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Utilities.Callback2 b;

    public /* synthetic */ n7(Utilities.Callback2 callback2, byte b) {
        this.a = b;
        this.b = callback2;
    }

    @Override // org.telegram.messenger.Utilities.Callback2
    public final void run(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                AiAlways.lambda$request$0(this.b, (TLRPC.TL_composedMessageWithAI) obj, (TLRPC.TL_error) obj2);
                break;
            case 1:
                GramEarningsWithdraw.lambda$loadAvailable$1(this.b, (TLRPC.TL_starsRevenueStatus) obj, (TLRPC.TL_error) obj2);
                break;
            case 2:
                GramEarningsWithdraw.lambda$loadBalance$2(this.b, (TLRPC.TL_starsRevenueStatus) obj, (TLRPC.TL_error) obj2);
                break;
            case 3:
                this.b.run((GramWallet.SecretPhrase) obj, (String) obj2);
                break;
            case 4:
                MessagesController.lambda$createCommunity$269(this.b, (TLRPC.Updates) obj, (TLRPC.TL_error) obj2);
                break;
            case 5:
                StarsController.lambda$payAfterConfirmed$88(this.b, (Long) obj, (Boolean) obj2);
                break;
            default:
                this.b.run((TLRPC.TL_messages_botWidgetQueryAnswer) obj, (TLRPC.TL_error) obj2);
                break;
        }
    }
}
