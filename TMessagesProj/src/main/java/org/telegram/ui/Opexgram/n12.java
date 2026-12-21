package org.telegram.ui.Opexgram;
import android.os.Bundle;

public final /* synthetic */ class n12 implements vj5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ n12(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // vj5
    public final Bundle saveState() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                r12 r12Var = (r12) obj;
                r12Var.markFragmentsCreated();
                r12Var.mFragmentLifecycleRegistry.e(gu2.ON_STOP);
                return new Bundle();
            case 1:
                return ((fy0) obj).b();
            case 2:
                return ((l22) obj).T();
            default:
                return pj5.a((pj5) obj);
        }
    }
}
