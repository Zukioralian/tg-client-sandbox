package org.telegram.ui.Opexgram;
import java.util.ArrayList;

public final class k22 implements j22 {
    public final int a;
    public final /* synthetic */ l22 b;

    public k22(l22 l22Var, int i) {
        this.b = l22Var;
        this.a = i;
    }

    @Override // j22
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        l22 l22Var = this.b;
        m12 m12Var = l22Var.w;
        int i = this.a;
        if (m12Var == null || i >= 0 || !m12Var.getChildFragmentManager().O(-1, 0)) {
            return l22Var.P(i, 1, arrayList, arrayList2);
        }
        return false;
    }
}
