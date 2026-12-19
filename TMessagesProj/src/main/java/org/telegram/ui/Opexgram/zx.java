package org.telegram.ui.Opexgram;

public abstract class zx extends n14 {
    @Override // n14
    public final void c(n14 n14Var) {
        if (n14Var instanceof zx) {
            this.a = n14Var;
        } else {
            bq2.j("Parent of block must also be block (can not be inline)");
        }
    }
}
