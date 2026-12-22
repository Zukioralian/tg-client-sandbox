package org.telegram.ui.Opexgram;
import java.net.InetAddress;

public class qp6 extends zo6 {
    @Override // zo6
    public final void write(cq2 cq2Var, Object obj) {
        InetAddress inetAddress = (InetAddress) obj;
        cq2Var.r(inetAddress == null ? null : inetAddress.getHostAddress());
    }
}
