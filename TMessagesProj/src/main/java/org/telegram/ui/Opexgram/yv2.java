package org.telegram.ui.Opexgram;
import org.telegram.ui.LinkManager;
import org.telegram.ui.NotificationsSettingsActivity;

public final /* synthetic */ class yv2 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ yv2(fi4 fi4Var, hr2 hr2Var, b43 b43Var, int i) {
        this.c = fi4Var;
        this.d = hr2Var;
        this.e = b43Var;
        this.b = (byte) (i);
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                LinkManager.D((LinkManager) this.c, (NotificationsSettingsActivity) this.d, this.b, (String) this.e);
                break;
            default:
                fi4 fi4Var = (fi4) this.c;
                hr2 hr2Var = (hr2) this.d;
                b43 b43Var = (b43) this.e;
                byte b = this.b;
                if (fi4Var == null || !fi4Var.a) {
                    hr2Var.h(b43Var, b);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ yv2(LinkManager linkManager, NotificationsSettingsActivity notificationsSettingsActivity, int i, String str) {
        this.c = linkManager;
        this.d = notificationsSettingsActivity;
        this.b = (byte) (i);
        this.e = str;
    }
}
