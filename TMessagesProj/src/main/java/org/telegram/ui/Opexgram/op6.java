package org.telegram.ui.Opexgram;
import java.io.IOException;
import java.net.URL;

public class op6 extends zo6 {
    @Override // zo6
    public final void write(cq2 cq2Var, Object obj) throws IOException {
        URL url = (URL) obj;
        cq2Var.r(url == null ? null : url.toExternalForm());
    }
}
