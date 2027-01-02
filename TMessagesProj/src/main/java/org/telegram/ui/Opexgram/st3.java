package org.telegram.ui.Opexgram;

import org.telegram.messenger.MessagesStorage;

/* loaded from: classes.dex */
public final /* synthetic */ class st3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ MessagesStorage b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ st3(MessagesStorage messagesStorage, boolean z, byte b) {
        this.a = b;
        this.b = messagesStorage;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        MessagesStorage messagesStorage = this.b;
        switch (b) {
            case 0:
                messagesStorage.opex_lambda$cleanup$12(z);
                break;
            case 1:
                messagesStorage.opex_lambda$getCachedPhoneBook$171(z);
                break;
            default:
                messagesStorage.opex_lambda$prewarmForDeferredIndex$4(z);
                break;
        }
    }
}
