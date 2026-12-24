package org.telegram.ui.Opexgram;

import org.telegram.messenger.MessagesController;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PassportActivity;

/* loaded from: classes.dex */
public final /* synthetic */ class tp3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLObject b;

    public /* synthetic */ tp3(TLObject tLObject, byte b) {
        this.a = b;
        this.b = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.b;
        switch (b) {
            case 0:
                MessagesController.lambda$performLogout$338(tLObject);
                break;
            default:
                PassportActivity.lambda$new$0(tLObject);
                break;
        }
    }
}
