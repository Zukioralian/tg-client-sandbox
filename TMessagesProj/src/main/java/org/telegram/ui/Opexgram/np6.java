package org.telegram.ui.Opexgram;
import java.io.IOException;

public class np6 extends zo6 {
    @Override // zo6
    public final void write(cq2 cq2Var, Object obj) throws IOException {
        StringBuffer stringBuffer = (StringBuffer) obj;
        cq2Var.r(stringBuffer == null ? null : stringBuffer.toString());
    }
}
