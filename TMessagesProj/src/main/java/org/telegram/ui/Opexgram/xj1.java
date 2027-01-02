package org.telegram.ui.Opexgram;
import android.os.Handler;
import android.os.Message;
import java.util.Iterator;
import org.telegram.messenger.DispatchQueue;
import org.telegram.messenger.DispatchQueue2;

public final /* synthetic */ class xj1 implements Handler.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xj1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        boolean opex_lambda$run$0;
        boolean opex_lambda$run$02;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                opex_lambda$run$0 = ((DispatchQueue) obj).opex_lambda$run$0(message);
                return opex_lambda$run$0;
            case 1:
                opex_lambda$run$02 = ((DispatchQueue2) obj).opex_lambda$run$0(message);
                return opex_lambda$run$02;
            case 2:
                ox2 ox2Var = (ox2) obj;
                mx2 mx2Var = ox2Var.c;
                mx2Var.getClass();
                Iterator it = ox2Var.d.iterator();
                while (it.hasNext()) {
                    nx2 nx2Var = (nx2) it.next();
                    if (!nx2Var.d && nx2Var.c) {
                        ny1 g = nx2Var.b.g();
                        nx2Var.b = new k50();
                        nx2Var.c = false;
                        mx2Var.a(nx2Var.a, g);
                    }
                    cc6 cc6Var = ox2Var.b;
                    cc6Var.getClass();
                    if (cc6Var.a.hasMessages(1)) {
                        return true;
                    }
                }
                return true;
            default:
                da6 da6Var = (da6) obj;
                int i = message.what;
                if (i == 1) {
                    da6Var.g.a();
                } else if (i == 2) {
                    da6Var.h.a();
                } else if (i == 3) {
                    da6Var.i.a();
                } else {
                    if (i != 4) {
                        return false;
                    }
                    da6Var.j.a();
                }
                return true;
        }
    }
}
