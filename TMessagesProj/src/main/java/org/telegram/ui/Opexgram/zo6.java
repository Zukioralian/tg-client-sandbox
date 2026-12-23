package org.telegram.ui.Opexgram;
import java.io.IOException;

public abstract class zo6 {
    public final zo6 nullSafe() {
        return new dd2(this, (byte) 2);
    }

    public final qp2 toJsonTree(Object obj) {
        try {
            yp2 yp2Var = new yp2();
            write(yp2Var, obj);
            return yp2Var.u();
        } catch (IOException e) {
            throw new rp2(e);
        }
    }

    public abstract void write(cq2 cq2Var, Object obj) throws IOException;
}
