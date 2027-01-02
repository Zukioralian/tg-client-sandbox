package org.telegram.ui.Opexgram;

import android.util.SparseArray;
import org.telegram.messenger.MessagesController;

/* loaded from: classes.dex */
public final /* synthetic */ class oq3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ MessagesController b;
    public final /* synthetic */ SparseArray c;

    public /* synthetic */ oq3(MessagesController messagesController, SparseArray sparseArray, byte b) {
        this.a = b;
        this.b = messagesController;
        this.c = sparseArray;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        SparseArray sparseArray = this.c;
        MessagesController messagesController = this.b;
        switch (b) {
            case 0:
                messagesController.opex_lambda$getDifference$370(sparseArray);
                break;
            default:
                messagesController.opex_lambda$getChannelDifference$357(sparseArray);
                break;
        }
    }
}
