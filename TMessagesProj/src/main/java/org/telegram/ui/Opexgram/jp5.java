package org.telegram.ui.Opexgram;

import org.telegram.messenger.SendMessagesHelper;
import org.telegram.tgnet.TLRPC;

/* loaded from: classes.dex */
public final /* synthetic */ class jp5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ SendMessagesHelper b;
    public final /* synthetic */ TLRPC.Message c;
    public final /* synthetic */ int d;

    public /* synthetic */ jp5(SendMessagesHelper sendMessagesHelper, TLRPC.Message message, int i, byte b) {
        this.a = b;
        this.b = sendMessagesHelper;
        this.c = message;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        TLRPC.Message message = this.c;
        SendMessagesHelper sendMessagesHelper = this.b;
        switch (b) {
            case 0:
                sendMessagesHelper.opex_lambda$sendMessage$18(message, i);
                break;
            default:
                sendMessagesHelper.opex_lambda$performSendMessageRequest$107(message, i);
                break;
        }
    }
}
