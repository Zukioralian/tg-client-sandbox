package org.telegram.ui.Opexgram;
import java.io.IOException;

public class lp6 extends zo6 {
    @Override // zo6
    public final void write(cq2 cq2Var, Object obj) throws IOException {
        StringBuilder sb = (StringBuilder) obj;
        cq2Var.r(sb == null ? null : sb.toString());
    }
}
