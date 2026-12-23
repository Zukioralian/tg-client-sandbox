package org.telegram.ui.Opexgram;
import java.io.IOException;
import java.util.BitSet;

public class xp6 extends zo6 {
    @Override // zo6
    public final void write(cq2 cq2Var, Object obj) throws IOException {
        BitSet bitSet = (BitSet) obj;
        cq2Var.b();
        int length = bitSet.length();
        for (int i = 0; i < length; i++) {
            cq2Var.o(bitSet.get(i) ? 1L : 0L);
        }
        cq2Var.e();
    }
}
