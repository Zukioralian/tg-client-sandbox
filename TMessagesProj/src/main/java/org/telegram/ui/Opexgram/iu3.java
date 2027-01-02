package org.telegram.ui.Opexgram;

import org.telegram.messenger.MessagesStorage;

/* loaded from: classes.dex */
public final /* synthetic */ class iu3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ MessagesStorage b;

    public /* synthetic */ iu3(MessagesStorage messagesStorage, byte b) {
        this.a = b;
        this.b = messagesStorage;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        MessagesStorage messagesStorage = this.b;
        switch (b) {
            case 0:
                messagesStorage.opex_lambda$deleteDialog$106();
                break;
            default:
                messagesStorage.opex_lambda$cleanup$11();
                break;
        }
    }
}
