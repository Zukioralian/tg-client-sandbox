package org.telegram.ui.Opexgram;
import java.util.Objects;

public final class so {
    public final t02 a;
    public final oj2 b;
    public final kg6 c;
    public final uk3 d;

    public so(ir5 ir5Var) {
        this.a = (t02) ir5Var.b;
        this.b = (oj2) ir5Var.c;
        this.c = (kg6) ir5Var.d;
        this.d = (uk3) ir5Var.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof so)) {
            return false;
        }
        so soVar = (so) obj;
        return this.a.equals(soVar.a) && Objects.equals(this.b, soVar.b) && this.c.equals(soVar.c) && Objects.equals(this.d, soVar.d);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 961;
        oj2 oj2Var = this.b;
        int hashCode2 = (this.c.hashCode() + ((hashCode + (oj2Var == null ? 0 : oj2Var.hashCode())) * 31)) * 31;
        uk3 uk3Var = this.d;
        return hashCode2 + (uk3Var != null ? uk3Var.hashCode() : 0);
    }
}
