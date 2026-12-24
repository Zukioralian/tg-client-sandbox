package org.telegram.ui.Opexgram;

import org.telegram.messenger.NotificationsController;

/* loaded from: classes.dex */
public final /* synthetic */ class h34 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ NotificationsController b;
    public final /* synthetic */ int c;

    public /* synthetic */ h34(NotificationsController notificationsController, int i, byte b) {
        this.a = b;
        this.b = notificationsController;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        NotificationsController notificationsController = this.b;
        switch (b) {
            case 0:
                notificationsController.lambda$processSeenStoryReactions$15(i);
                break;
            case 1:
                notificationsController.lambda$processNewMessages$25(i);
                break;
            case 2:
                notificationsController.lambda$processNewMessages$27(i);
                break;
            case 3:
                notificationsController.lambda$removeDeletedMessagesFromNotifications$10(i);
                break;
            case 4:
                notificationsController.lambda$setLastOnlineFromOtherDevice$6(i);
                break;
            case 5:
                notificationsController.lambda$processDialogsUpdateRead$30(i);
                break;
            case 6:
                notificationsController.lambda$removeDeletedHisoryFromNotifications$13(i);
                break;
            default:
                notificationsController.lambda$processLoadedUnreadMessages$33(i);
                break;
        }
    }
}
