package org.telegram.ui.Opexgram;
import android.util.Pair;
import java.io.Serializable;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.Utilities;

public final /* synthetic */ class uf1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ uf1(vf1 vf1Var, int i, Serializable serializable) {
        this.a = (byte) 0;
        this.c = vf1Var;
        this.b = (byte) (i);
        this.d = serializable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((j35) ((vf1) obj2).c).h(b2, (Serializable) obj);
                break;
            case 1:
                gl1 gl1Var = (gl1) obj2;
                ((hl1) obj).k(gl1Var.a, gl1Var.b, b2);
                break;
            case 2:
                Pair pair = (Pair) obj;
                ((fl3) obj2).b.i.k(((Integer) pair.first).intValue(), (uk3) pair.second, b2);
                break;
            default:
                ((MessagesController) obj2).opex_lambda$toggleChatNoForwards$290((Utilities.Callback2) obj, b2);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ uf1(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = (byte) (i);
    }
}
