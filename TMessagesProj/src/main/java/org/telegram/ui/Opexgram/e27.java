package org.telegram.ui.Opexgram;

import org.telegram.messenger.Utilities;
import org.telegram.messenger.browser.Browser;
import org.telegram.ui.Wallet.WalletKeysBackupFragment;

/* loaded from: classes4.dex */
public final /* synthetic */ class e27 implements Utilities.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ WalletKeysBackupFragment b;
    public final /* synthetic */ Browser.Progress c;

    public /* synthetic */ e27(WalletKeysBackupFragment walletKeysBackupFragment, Browser.Progress progress, byte b) {
        this.a = b;
        this.b = walletKeysBackupFragment;
        this.c = progress;
    }

    @Override // org.telegram.messenger.Utilities.Callback
    public final void run(Object obj) {
        byte b = this.a;
        Browser.Progress progress = this.c;
        WalletKeysBackupFragment walletKeysBackupFragment = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                walletKeysBackupFragment.opex_lambda$onClick$16(progress, str);
                break;
            default:
                walletKeysBackupFragment.opex_lambda$onClick$10(progress, str);
                break;
        }
    }
}
