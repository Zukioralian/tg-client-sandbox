package org.telegram.ui.Opexgram;
import org.telegram.messenger.MessagesStorage;
import org.telegram.ui.ChatActivity;

public final /* synthetic */ class tg0 implements MessagesStorage.IntCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ tg0(byte b, Object obj, boolean z) {
        this.a = b;
        this.b = obj;
        this.c = z;
    }

    public final void run(int i) {
        byte b = this.a;
        boolean z = this.c;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ChatActivity) obj).opex_lambda$processSelectedOption$365(z, i);
                break;
            case 1:
                ((ChatActivity) obj).opex_lambda$processSelectedOption$366(z, i);
                break;
            default:
                mo0 mo0Var = (mo0) obj;
                if (z) {
                    mo0Var.v = i;
                } else {
                    mo0Var.w = i;
                }
                mo0Var.e.update(true);
                break;
        }
    }
}
