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
                NotificationsController.i(notificationsController, i);
                break;
            case 1:
                NotificationsController.a(notificationsController, i);
                break;
            case 2:
                NotificationsController.c0(notificationsController, i);
                break;
            case 3:
                NotificationsController.G(notificationsController, i);
                break;
            case 4:
                NotificationsController.j(notificationsController, i);
                break;
            case 5:
                NotificationsController.q(notificationsController, i);
                break;
            case 6:
                NotificationsController.h(notificationsController, i);
                break;
            default:
                NotificationsController.o(notificationsController, i);
                break;
        }
    }
}
