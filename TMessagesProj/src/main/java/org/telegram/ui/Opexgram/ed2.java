package org.telegram.ui.Opexgram;
import java.io.IOException;

public class ed2 extends gr5 {
    public zo6 a = null;

    @Override // gr5
    public final zo6 a() {
        zo6 zo6Var = this.a;
        if (zo6Var != null) {
            return zo6Var;
        }
        le6.f("Adapter for type with cyclic dependency has been used before dependency has been resolved");
        return null;
    }

    @Override // zo6
    public final void write(cq2 cq2Var, Object obj) throws IOException {
        zo6 zo6Var = this.a;
        if (zo6Var != null) {
            zo6Var.write(cq2Var, obj);
        } else {
            le6.f("Adapter for type with cyclic dependency has been used before dependency has been resolved");
        }
    }
}
