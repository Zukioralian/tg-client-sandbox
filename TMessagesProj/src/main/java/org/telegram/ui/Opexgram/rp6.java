package org.telegram.ui.Opexgram;
import java.io.IOException;
import java.util.UUID;

public class rp6 extends zo6 {
    @Override // zo6
    public final void write(cq2 cq2Var, Object obj) throws IOException {
        UUID uuid = (UUID) obj;
        cq2Var.r(uuid == null ? null : uuid.toString());
    }
}
