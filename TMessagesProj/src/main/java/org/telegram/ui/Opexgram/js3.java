package org.telegram.ui.Opexgram;

import org.telegram.messenger.MessagesStorage;
import org.telegram.ui.Business.QuickRepliesController;

/* loaded from: classes.dex */
public final /* synthetic */ class js3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ MessagesStorage b;
    public final /* synthetic */ int c;

    public /* synthetic */ js3(MessagesStorage messagesStorage, int i, byte b) {
        this.a = b;
        this.b = messagesStorage;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        MessagesStorage messagesStorage = this.b;
        switch (b) {
            case 0:
                messagesStorage.lambda$putMessagesInternal$217(i);
                break;
            case 1:
                messagesStorage.lambda$checkIfFolderEmpty$269(i);
                break;
            case 2:
                messagesStorage.lambda$clearWidgetDialogs$188(i);
                break;
            case 3:
                messagesStorage.lambda$readAllDialogs$82(i);
                break;
            case 4:
                messagesStorage.lambda$checkIfFolderEmptyInternal$268(i);
                break;
            case 5:
                messagesStorage.lambda$getUnsentMessages$173(i);
                break;
            case 6:
                messagesStorage.lambda$clearDownloadQueue$205(i);
                break;
            case 7:
                messagesStorage.lambda$getDownloadQueue$207(i);
                break;
            default:
                QuickRepliesController.lambda$processUpdate$20(messagesStorage, i);
                break;
        }
    }
}
