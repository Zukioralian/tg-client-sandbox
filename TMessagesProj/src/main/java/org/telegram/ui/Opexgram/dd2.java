package org.telegram.ui.Opexgram;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

public final class dd2 extends zo6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zo6 b;

    public /* synthetic */ dd2(zo6 zo6Var, byte b) {
        this.a = b;
        this.b = zo6Var;
    }

    @Override // zo6
    public final void write(cq2 cq2Var, Object obj) throws IOException {
        byte b = this.a;
        zo6 zo6Var = this.b;
        switch (b) {
            case 0:
                zo6Var.write(cq2Var, Long.valueOf(((AtomicLong) obj).get()));
                break;
            case 1:
                AtomicLongArray atomicLongArray = (AtomicLongArray) obj;
                cq2Var.b();
                int length = atomicLongArray.length();
                for (int i = 0; i < length; i++) {
                    zo6Var.write(cq2Var, Long.valueOf(atomicLongArray.get(i)));
                }
                cq2Var.e();
                break;
            default:
                if (obj == null) {
                    cq2Var.i();
                    break;
                } else {
                    zo6Var.write(cq2Var, obj);
                    break;
                }
        }
    }
}
