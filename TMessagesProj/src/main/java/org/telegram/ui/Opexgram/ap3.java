package org.telegram.ui.Opexgram;

import java.util.ArrayList;
import org.telegram.messenger.MessagesController;

/* loaded from: classes.dex */
public final /* synthetic */ class ap3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ MessagesController b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ long d;

    public /* synthetic */ ap3(MessagesController messagesController, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = messagesController;
        this.d = j;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        long j = this.d;
        MessagesController messagesController = this.b;
        switch (b) {
            case 0:
                messagesController.opex_lambda$processUpdateArray$442(j, arrayList);
                break;
            case 1:
                messagesController.opex_lambda$deleteMessagesByPush$387(arrayList, j);
                break;
            case 2:
                messagesController.opex_lambda$markAllTopicsAsRead$7(arrayList, j);
                break;
            case 3:
                messagesController.opex_lambda$generateJoinMessage$386(j, arrayList);
                break;
            case 4:
                messagesController.opex_lambda$getDifference$373(j, arrayList);
                break;
            default:
                messagesController.opex_lambda$getDifference$372(j, arrayList);
                break;
        }
    }

    public /* synthetic */ ap3(MessagesController messagesController, ArrayList arrayList, long j, byte b) {
        this.a = b;
        this.b = messagesController;
        this.c = arrayList;
        this.d = j;
    }
}
