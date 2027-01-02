package org.telegram.ui.Opexgram;

import org.telegram.ui.ActionBar.SimpleActionBarMenuOverlay;
import org.telegram.ui.Wallet.WalletActivity;

/* loaded from: /home/loth/projects/opexgram-foss/work/scratch/dex/classes3.dex */
public final /* synthetic */ class k30 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ SimpleActionBarMenuOverlay b;

    public /* synthetic */ k30(SimpleActionBarMenuOverlay simpleActionBarMenuOverlay, byte b) {
        this.a = b;
        this.b = simpleActionBarMenuOverlay;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        SimpleActionBarMenuOverlay simpleActionBarMenuOverlay = this.b;
        switch (b) {
            case 0:
                simpleActionBarMenuOverlay.close(true);
                break;
            case 1:
                simpleActionBarMenuOverlay.close(true);
                break;
            case 2:
                simpleActionBarMenuOverlay.lambda$stepAnimation$1();
                break;
            default:
                WalletActivity.L(simpleActionBarMenuOverlay);
                break;
        }
    }
}
