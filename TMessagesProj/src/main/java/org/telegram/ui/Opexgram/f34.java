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
                NotificationsController.b0(notificationsController, arrayList);
                break;
            case 1:
                NotificationsController.c(notificationsController, arrayList);
                break;
            case 2:
                NotificationsController.F(notificationsController, arrayList);
                break;
            case 3:
                NotificationsController.d(notificationsController, arrayList);
                break;
            default:
                NotificationsController.S(notificationsController, arrayList);
                break;
        }
    }
}
