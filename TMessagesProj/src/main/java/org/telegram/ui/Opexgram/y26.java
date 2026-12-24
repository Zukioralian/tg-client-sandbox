package org.telegram.ui.Opexgram;

import org.telegram.ui.Stars.StarsController;

/* loaded from: classes4.dex */
public final /* synthetic */ class y26 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ StarsController.PendingPaidReactions b;

    public /* synthetic */ y26(StarsController.PendingPaidReactions pendingPaidReactions, byte b) {
        this.a = b;
        this.b = pendingPaidReactions;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        StarsController.PendingPaidReactions pendingPaidReactions = this.b;
        switch (b) {
            case 0:
                pendingPaidReactions.close();
                break;
            case 1:
                pendingPaidReactions.cancel();
                break;
            default:
                pendingPaidReactions.apply();
                break;
        }
    }
}
