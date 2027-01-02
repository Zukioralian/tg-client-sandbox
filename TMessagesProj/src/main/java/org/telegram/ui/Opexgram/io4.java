package org.telegram.ui.Opexgram;
import java.util.Iterator;
import org.telegram.messenger.SendMessagesHelper;

public final /* synthetic */ class io4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lo4 b;
    public final /* synthetic */ ko4 c;

    public /* synthetic */ io4(lo4 lo4Var, ko4 ko4Var, byte b) {
        this.a = b;
        this.b = lo4Var;
        this.c = ko4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.a(this.c);
                return;
            default:
                lo4 lo4Var = this.b;
                ko4 ko4Var = this.c;
                synchronized (lo4Var) {
                    jo4 jo4Var = null;
                    ko4Var.e = null;
                    if (ko4Var.c != null) {
                        return;
                    }
                    if (lo4Var.g(ko4Var) <= 0) {
                        Iterator it = ko4Var.b.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                jo4 jo4Var2 = (jo4) it.next();
                                it.remove();
                                SendMessagesHelper sendMessagesHelper = SendMessagesHelper.getInstance(lo4Var.a);
                                int[] iArr = jo4Var2.a;
                                int length = iArr.length;
                                boolean z = false;
                                int i = 0;
                                while (true) {
                                    if (i < length) {
                                        if (sendMessagesHelper.isSendingMessage(iArr[i])) {
                                            z = true;
                                            break;
                                        } else {
                                            i++;
                                        }
                                    } else {
                                        break;
                                    }
                                }
                                if (z) {
                                    jo4Var = jo4Var2;
                                    break;
                                }
                            } else {
                                break;
                            }
                        }
                        ko4Var.c = jo4Var;
                    }
                    if (jo4Var != null) {
                        jo4Var.b.run();
                        return;
                    } else {
                        lo4Var.a(ko4Var);
                        return;
                    }
                }
        }
    }
}
