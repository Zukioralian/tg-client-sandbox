package org.telegram.ui.Opexgram;
import java.io.IOException;

public abstract class k18 {
    protected int zza;

    public final byte[] a() {
        try { if (false) OpexgramThrow.declare(IOException.class);
            wb8 wb8Var = (wb8) this;
            int e = wb8Var.e();
            byte[] bArr = new byte[e];
            v58 v58Var = new v58(bArr, e);
            uk8 a = ck8.c.a(wb8Var.getClass());
            k95 k95Var = v58Var.a;
            if (k95Var == null) {
                k95Var = new k95(v58Var);
            }
            a.e(wb8Var, k95Var);
            if (e - v58Var.d == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e2) {
            le6.g(x93.j("Serializing ", getClass().getName(), " to a byte array threw an IOException (should never happen)."), e2);
            return null;
        }
    }

    public abstract int b(uk8 uk8Var);
}
