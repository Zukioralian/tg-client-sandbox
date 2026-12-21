package org.telegram.ui.Opexgram;

public final class qw2 {
    public static yl2 a(long j, Object obj) {
        yl2 yl2Var = (yl2) fs6.h(j, obj);
        if (((o2) yl2Var).a) {
            return yl2Var;
        }
        int size = yl2Var.size();
        v45 j2 = ((v45) yl2Var).j(size == 0 ? 10 : size << 1);
        fs6.o(j, obj, j2);
        return j2;
    }
}
