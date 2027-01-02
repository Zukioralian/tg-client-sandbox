package org.telegram.ui.Opexgram;

import org.telegram.messenger.MediaDataController;
import org.telegram.messenger.MessagesStorage;
import org.telegram.tgnet.TLRPC;

/* loaded from: classes.dex */
public final /* synthetic */ class fb3 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ MediaDataController b;
    public final /* synthetic */ MessagesStorage.TopicKey c;
    public final /* synthetic */ TLRPC.Message d;

    public /* synthetic */ fb3(MediaDataController mediaDataController, MessagesStorage.TopicKey topicKey, TLRPC.Message message) {
        this.b = mediaDataController;
        this.c = topicKey;
        this.d = message;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Message message = this.d;
        MessagesStorage.TopicKey topicKey = this.c;
        MediaDataController mediaDataController = this.b;
        switch (b) {
            case 0:
                mediaDataController.opex_lambda$loadBotKeyboard$197(message, topicKey);
                break;
            default:
                mediaDataController.opex_lambda$putBotKeyboard$202(topicKey, message);
                break;
        }
    }

    public /* synthetic */ fb3(MediaDataController mediaDataController, TLRPC.Message message, MessagesStorage.TopicKey topicKey) {
        this.b = mediaDataController;
        this.d = message;
        this.c = topicKey;
    }
}
