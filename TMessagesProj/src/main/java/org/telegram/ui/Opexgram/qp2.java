package org.telegram.ui.Opexgram;
import java.io.IOException;
import java.io.StringWriter;

public abstract class qp2 {
    public final String toString() {
        try {
            StringWriter stringWriter = new StringWriter();
            cq2 cq2Var = new cq2(stringWriter);
            cq2Var.l = 1;
            a19.a(this, cq2Var);
            return stringWriter.toString();
        } catch (IOException e) {
            gk3.d(e);
            return null;
        }
    }
}
