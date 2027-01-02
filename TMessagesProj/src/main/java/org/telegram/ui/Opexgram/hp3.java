package org.telegram.ui.Opexgram;

import org.telegram.messenger.MessagesController;
import org.telegram.messenger.PasskeysController;
import org.telegram.messenger.voip.OpusDred;

/* loaded from: classes.dex */
public final /* synthetic */ class hp3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ Runnable[] c;

    public /* synthetic */ hp3(boolean[] zArr, Runnable[] runnableArr, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = runnableArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Runnable[] runnableArr = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                MessagesController.opex_lambda$ensureMessagesLoaded$485(zArr, runnableArr);
                break;
            case 1:
                OpusDred.opex_lambda$whenReadyForGroupCall$1(zArr, runnableArr);
                break;
            default:
                PasskeysController.opex_lambda$login$12(zArr, runnableArr);
                break;
        }
    }
}
