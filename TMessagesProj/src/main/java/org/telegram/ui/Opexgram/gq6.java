package org.telegram.ui.Opexgram;
import java.util.concurrent.atomic.AtomicBoolean;

public class gq6 extends zo6 {
    @Override // zo6
    public final void write(cq2 cq2Var, Object obj) {
        cq2Var.s(((AtomicBoolean) obj).get());
    }
}
