package org.telegram.ui.Opexgram;
import org.telegram.ui.Cells.FeedPromptCell;
import org.telegram.ui.Components.AlertsCreator;
import org.telegram.ui.Components.BulletinFactory;

public final /* synthetic */ class kb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ kb(boolean[] zArr, Runnable runnable, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                AlertsCreator.opex_lambda$showDisableSharingInfo$267(zArr, runnable);
                break;
            case 1:
                BulletinFactory.opex_lambda$createForwardedBulletin$6(zArr, runnable);
                break;
            default:
                FeedPromptCell.a(zArr, runnable);
                break;
        }
    }
}
