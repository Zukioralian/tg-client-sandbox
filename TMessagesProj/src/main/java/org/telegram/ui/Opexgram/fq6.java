package org.telegram.ui.Opexgram;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;

public class fq6 extends zo6 {
    @Override // zo6
    public final void write(cq2 cq2Var, Object obj) throws IOException {
        cq2Var.o(((AtomicInteger) obj).get());
    }
}
