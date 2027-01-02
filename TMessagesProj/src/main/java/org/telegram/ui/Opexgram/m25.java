package org.telegram.ui.Opexgram;

import org.telegram.tlgen.*;
import org.telegram.ui.Gifts.SendGiftSheet;
import org.telegram.ui.ProfileActivity;

/* loaded from: classes4.dex */
public final /* synthetic */ class m25 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLGen_User b;

    public /* synthetic */ m25(TLGen_User user, byte b) {
        this.a = b;
        this.b = user;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLGen_User user = this.b;
        switch (b) {
            case 0:
                ProfileActivity.opex_lambda$createView$17(user);
                break;
            case 1:
                SendGiftSheet.opex_lambda$buyPremiumTier$15(user);
                break;
            case 2:
                SendGiftSheet.opex_lambda$buyPremiumTier$10(user);
                break;
            default:
                SendGiftSheet.opex_lambda$buyPremiumTier$12(user);
                break;
        }
    }
}
