package org.telegram.ui.Opexgram;
import java.util.Objects;

public final class zy2 {
    public final long a;
    public final float b;
    public final long c;

    public zy2(yy2 yy2Var) {
        this.a = yy2Var.a;
        this.b = yy2Var.b;
        this.c = yy2Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zy2)) {
            return false;
        }
        zy2 zy2Var = (zy2) obj;
        return this.a == zy2Var.a && this.b == zy2Var.b && this.c == zy2Var.c;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{Long.valueOf(this.a), Float.valueOf(this.b), Long.valueOf(this.c)});
    }
}
