package org.telegram.ui.Opexgram;
import java.net.URI;

public class pp6 extends zo6 {
    @Override // zo6
    public final void write(cq2 cq2Var, Object obj) {
        URI uri = (URI) obj;
        cq2Var.r(uri == null ? null : uri.toASCIIString());
    }
}
