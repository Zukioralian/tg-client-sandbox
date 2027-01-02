package org.telegram.ui.Opexgram;

import org.telegram.messenger.ChatThemeController;
import org.telegram.messenger.MessagesStorage;
import org.telegram.messenger.Utilities$Callback;
import org.telegram.ui.CacheControlActivity;
import org.telegram.ui.Components.AlertsCreator;
import org.telegram.ui.StakedDiceSheet;

/* loaded from: /home/loth/projects/opexgram-foss/work/scratch/dex/classes2.dex */
public final /* synthetic */ class q9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Utilities$Callback b;
    public final /* synthetic */ long c;

    public /* synthetic */ q9(long j, Utilities$Callback utilities$Callback) {
        this.a = (byte) 2;
        this.c = j;
        this.b = utilities$Callback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                AlertsCreator.lambda$ensurePaidMessageConfirmation$63(this.b, this.c);
                break;
            case 1:
                CacheControlActivity.k(this.c, this.b);
                break;
            case 2:
                ChatThemeController.b(this.c, this.b);
                break;
            case 3:
                MessagesStorage.M(this.c, this.b);
                break;
            default:
                StakedDiceSheet.q0(this.c, this.b);
                break;
        }
    }

    public /* synthetic */ q9(Utilities$Callback utilities$Callback, long j, byte b) {
        this.a = b;
        this.b = utilities$Callback;
        this.c = j;
    }
}
