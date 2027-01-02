package org.telegram.ui.Opexgram;

import org.telegram.messenger.MessagesController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.*;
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
                AiAlways.opex_lambda$request$0(this.b, (TLGen_messages_ComposedMessageWithAI) obj, (TLRPC.TL_error) obj2);
                break;
            case 1:
                GramEarningsWithdraw.opex_lambda$loadAvailable$1(this.b, (TLGen_StarsRevenueStatus) obj, (TLRPC.TL_error) obj2);
                break;
            case 2:
                GramEarningsWithdraw.opex_lambda$loadBalance$2(this.b, (TLGen_StarsRevenueStatus) obj, (TLRPC.TL_error) obj2);
                break;
            case 3:
                this.b.run((GramWallet.SecretPhrase) obj, (String) obj2);
                break;
            case 4:
                MessagesController.opex_lambda$createCommunity$269(this.b, (TLGen_Updates) obj, (TLRPC.TL_error) obj2);
                break;
            case 5:
                StarsController.M1(this.b, (Long) obj, (Boolean) obj2);
                break;
            default:
                this.b.run((TLGen_messages_BotWidgetQueryAnswer) obj, (TLRPC.TL_error) obj2);
                break;
        }
    }
}
