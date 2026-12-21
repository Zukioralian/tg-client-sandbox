package org.telegram.ui.Opexgram;
import java.util.ArrayList;

public final class lz0 extends a57 {
    public final /* synthetic */ byte c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lz0(String str, q47 q47Var, uf6 uf6Var, byte b) {
        super(str, q47Var, uf6Var);
        this.c = b;
    }

    @Override // a57
    public final void a() {
        byte b = this.c;
        q47 q47Var = this.a;
        switch (b) {
            case 0:
                try {
                    q47Var.b();
                    break;
                } catch (t47 e) {
                    ax1 ax1Var = q47Var.d;
                    ax1Var.d(e);
                    ArrayList arrayList = (ArrayList) ax1Var.p();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        r47 r47Var = (r47) obj;
                        try {
                            r47Var.onConnectError((q47) ax1Var.b, e);
                        } catch (Throwable th) {
                            ax1Var.c(r47Var, th);
                        }
                    }
                    return;
                }
            default:
                q47Var.d();
                break;
        }
    }
}
