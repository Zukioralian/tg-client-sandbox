package org.telegram.ui.Opexgram;

import java.util.ArrayList;
import org.telegram.messenger.NotificationsController;

/* loaded from: classes.dex */
public final /* synthetic */ class f34 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ NotificationsController b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ f34(NotificationsController notificationsController, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = notificationsController;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        NotificationsController notificationsController = this.b;
        switch (b) {
            case 0:
                notificationsController.lambda$forceShowPopupForReply$7(arrayList);
                break;
            case 1:
                notificationsController.lambda$removeDeletedMessagesFromNotifications$9(arrayList);
                break;
            case 2:
                notificationsController.lambda$processReadMessages$21(arrayList);
                break;
            case 3:
                notificationsController.lambda$processDialogsUpdateRead$29(arrayList);
                break;
            default:
                notificationsController.lambda$removeDeletedHisoryFromNotifications$12(arrayList);
                break;
        }
    }
}
