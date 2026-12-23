package org.telegram.ui.Opexgram;
import java.util.ArrayList;
import org.telegram.messenger.BillingController;

public final class j02 implements n01 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ j02(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // n01
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                k02 k02Var = (k02) obj;
                if (k02Var == null) {
                    k02Var = new k02(-3);
                }
                ((ni3) this.b).A(k02Var);
                return;
            case 1:
                k02 k02Var2 = (k02) obj;
                synchronized (l02.c) {
                    nv5 nv5Var = l02.d;
                    ArrayList arrayList = (ArrayList) nv5Var.get((String) this.b);
                    if (arrayList == null) {
                        return;
                    }
                    nv5Var.remove((String) this.b);
                    for (int i = 0; i < arrayList.size(); i++) {
                        ((n01) arrayList.get(i)).accept(k02Var2);
                    }
                    return;
                }
            default:
                BillingController.deliverLegacyProductDetails((BillingController.ProductDetailsResponseListenerLegacy) ((g0) this.b).b, (kw) obj, new ArrayList<>());
                return;
        }
    }
}
