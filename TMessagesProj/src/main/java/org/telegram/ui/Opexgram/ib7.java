package org.telegram.ui.Opexgram;
import java.util.Arrays;

public final class ib7 {
    public final cf a;
    public final nt1 b;

    public /* synthetic */ ib7(cf cfVar, nt1 nt1Var) {
        this.a = cfVar;
        this.b = nt1Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ib7)) {
            return false;
        }
        ib7 ib7Var = (ib7) obj;
        return rx8.a(this.a, ib7Var.a) && rx8.a(this.b, ib7Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        pr1 pr1Var = new pr1(this);
        pr1Var.o(this.a, "key");
        pr1Var.o(this.b, "feature");
        return pr1Var.toString();
    }
}
