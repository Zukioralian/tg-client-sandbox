package org.telegram.ui.Opexgram;

import org.telegram.messenger.MessagesController;
import org.telegram.messenger.MessagesStorage;
import org.telegram.ui.Components.AlertsCreator;

/* loaded from: classes2.dex */
public final /* synthetic */ class ga implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ MessagesStorage.BooleanCallback b;

    public /* synthetic */ ga(MessagesStorage.BooleanCallback booleanCallback, byte b) {
        this.a = b;
        this.b = booleanCallback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        MessagesStorage.BooleanCallback booleanCallback = this.b;
        switch (b) {
            case 0:
                AlertsCreator.lambda$createClearOrDeleteDialogAlertImpl$78(booleanCallback);
                break;
            case 1:
                AlertsCreator.lambda$createClearOrDeleteDialogAlertImpl$75(booleanCallback);
                break;
            default:
                MessagesController.lambda$convertToGigaGroup$282(booleanCallback);
                break;
        }
    }
}
