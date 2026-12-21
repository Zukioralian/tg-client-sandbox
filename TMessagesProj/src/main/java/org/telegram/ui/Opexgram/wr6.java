package org.telegram.ui.Opexgram;

public final class wr6 extends wr4 {
    public final sj2 c;

    public wr6(String str, gb5 gb5Var) {
        super(str, null, false, 1);
        this.c = sj2.q(gb5Var);
    }

    @Override // wr4, java.lang.Throwable
    public final String getMessage() {
        String message = super.getMessage();
        sj2 sj2Var = this.c;
        if (sj2Var.isEmpty()) {
            return message;
        }
        return message + "\nsniff failures: " + sj2Var;
    }
}
