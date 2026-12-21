package org.telegram.ui.Opexgram;
import org.telegram.messenger.BaseController;
import org.telegram.messenger.MediaDataController;
import org.telegram.messenger.NotificationsController;
import org.telegram.messenger.TopicsController;

public final /* synthetic */ class mo implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;

    public /* synthetic */ mo(Object obj, int i, long j, long j2, byte b) {
        this.a = b;
        this.e = obj;
        this.b = i;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.e;
        switch (b) {
            case 0:
                qo qoVar = ((po) obj).b;
                String str = et6.a;
                xa1 xa1Var = ((sr1) qoVar).a.s;
                wc K = xa1Var.K();
                xa1Var.L(K, 1011, new ta1(K, this.b, this.c, this.d));
                break;
            case 1:
                xa1 xa1Var2 = ((ot) obj).b;
                ag agVar = xa1Var2.d;
                wc H = xa1Var2.H(((sj2) agVar.b).isEmpty() ? null : (uk3) is8.b((sj2) agVar.b));
                xa1Var2.L(H, 1006, new ja(H, this.b, this.c, this.d));
                break;
            case 2:
                ((MediaDataController) obj).lambda$getMediaCounts$131(this.c, this.d, this.b);
                break;
            case 3:
                ((NotificationsController) obj).lambda$deleteNotificationChannel$43(this.c, this.d, this.b);
                break;
            default:
                ((TopicsController) obj).lambda$updateMentionsUnread$25(this.c, this.d, this.b);
                break;
        }
    }

    public /* synthetic */ mo(BaseController baseController, long j, long j2, int i, byte b) {
        this.a = b;
        this.e = baseController;
        this.c = j;
        this.d = j2;
        this.b = i;
    }
}
