package org.telegram.ui.Opexgram;

import org.telegram.ui.Wallet.ProfileWalletCardDialog;

/* loaded from: /home/loth/projects/opexgram-foss/work/scratch/dex/classes4.dex */
public final /* synthetic */ class x35 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ProfileWalletCardDialog b;

    public /* synthetic */ x35(ProfileWalletCardDialog profileWalletCardDialog, byte b) {
        this.a = b;
        this.b = profileWalletCardDialog;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ProfileWalletCardDialog profileWalletCardDialog = this.b;
        switch (b) {
            case 0:
                profileWalletCardDialog.lambda$show$11();
                break;
            default:
                profileWalletCardDialog.lambda$show$10();
                break;
        }
    }
}
