package org.telegram.ui.Opexgram;

public abstract class qb6 extends k21 implements t42 {
    private final int arity;

    public qb6(int i, j21 j21Var) {
        super(j21Var);
        this.arity = i;
    }

    @Override // t42
    public int getArity() {
        return this.arity;
    }

    @Override // ju
    public String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        ga5.a.getClass();
        return ha5.a(this);
    }
}
