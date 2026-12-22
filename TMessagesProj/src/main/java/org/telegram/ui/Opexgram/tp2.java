package org.telegram.ui.Opexgram;

public final class tp2 extends qp2 {
    public final fw2 a;

    public tp2() {
        hf3 hf3Var = fw2.n;
        this.a = new fw2(false);
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof tp2) && ((tp2) obj).a.equals(this.a);
        }
        return true;
    }

    public final void g(String str, qp2 qp2Var) {
        if (qp2Var == null) {
            qp2Var = sp2.a;
        }
        this.a.put(str, qp2Var);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
