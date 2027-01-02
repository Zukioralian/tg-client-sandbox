package org.telegram.ui.Opexgram;

import org.telegram.messenger.MessagesStorage;
import org.telegram.tgnet.TLRPC;

/* loaded from: classes.dex */
public final /* synthetic */ class vs3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ MessagesStorage b;
    public final /* synthetic */ TLRPC.TL_chatFull c;

    public /* synthetic */ vs3(MessagesStorage messagesStorage, TLRPC.TL_chatFull tL_chatFull, byte b) {
        this.a = b;
        this.b = messagesStorage;
        this.c = tL_chatFull;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_chatFull tL_chatFull = this.c;
        MessagesStorage messagesStorage = this.b;
        switch (b) {
            case 0:
                messagesStorage.opex_lambda$updateChatInfo$160(tL_chatFull);
                break;
            default:
                messagesStorage.opex_lambda$updateChatParticipants$141(tL_chatFull);
                break;
        }
    }
}
