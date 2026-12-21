package org.telegram.ui.Opexgram;
import java.util.Collection;
import java.util.HashMap;
import java.util.Set;

public abstract class jj2 extends wj2 {
    public static jj2 f(HashMap hashMap) {
        Set entrySet = hashMap.entrySet();
        ij2 ij2Var = new ij2(entrySet != null ? entrySet.size() : 4);
        ij2Var.A(entrySet);
        return ij2Var.y();
    }

    @Override // wj2
    /* renamed from: e */
    public final mj2 values() {
        fb5 fb5Var = ((fb5) this).l;
        ek2 ek2Var = fb5Var.b;
        if (ek2Var != null) {
            return ek2Var;
        }
        jb5 c = fb5Var.c();
        fb5Var.b = c;
        return c;
    }

    @Override // wj2, java.util.Map
    public final Collection values() {
        fb5 fb5Var = ((fb5) this).l;
        ek2 ek2Var = fb5Var.b;
        if (ek2Var != null) {
            return ek2Var;
        }
        jb5 c = fb5Var.c();
        fb5Var.b = c;
        return c;
    }
}
