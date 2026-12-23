package org.telegram.ui.Opexgram;
import java.io.IOException;

public class gp6 extends zo6 {
    @Override // zo6
    public final void write(cq2 cq2Var, Object obj) throws IOException {
        Character ch = (Character) obj;
        cq2Var.r(ch == null ? null : String.valueOf(ch));
    }
}
