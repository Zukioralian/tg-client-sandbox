package org.telegram.ui.Opexgram;
import java.util.concurrent.atomic.AtomicIntegerArray;

public class cp6 extends zo6 {
    @Override // zo6
    public final void write(cq2 cq2Var, Object obj) {
        cq2Var.b();
        int length = ((AtomicIntegerArray) obj).length();
        for (int i = 0; i < length; i++) {
            cq2Var.o(r5.get(i));
        }
        cq2Var.e();
    }
}
