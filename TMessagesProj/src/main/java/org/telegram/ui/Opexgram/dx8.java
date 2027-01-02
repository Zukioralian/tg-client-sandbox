package org.telegram.ui.Opexgram;
import java.io.IOException;

public abstract class dx8 implements Cloneable {
    public final hx8 a;
    public hx8 b;
    public boolean c = false;

    public dx8(hx8 hx8Var) {
        this.a = hx8Var;
        this.b = (hx8) hx8Var.d(4);
    }

    public static void b(hx8 hx8Var, hx8 hx8Var2) {
        y59 y59Var = y59.c;
        y59Var.getClass();
        y59Var.a(hx8Var.getClass()).e(hx8Var, hx8Var2);
    }

    public final void a(hx8 hx8Var) {
        if (this.c) {
            d();
            this.c = false;
        }
        b(this.b, hx8Var);
    }

    public final void c(byte[] bArr, int i, lu8 lu8Var) {
        try {
        if (this.c) {
            d();
            this.c = false;
        }
        try { if (false) OpexgramThrow.declare(IOException.class); if (false) OpexgramThrow.declare(az8.class);
            y59 y59Var = y59.c;
            hx8 hx8Var = this.b;
            y59Var.getClass();
            q69 a = y59Var.a(hx8Var.getClass());
            hx8 hx8Var2 = this.b;
            hk7 hk7Var = new hk7();
            lu8Var.getClass();
            a.c(hx8Var2, bArr, 0, i, hk7Var);
        } catch (az8 e) {
            throw e;
        } catch (IOException e2) {
            le6.g("Reading from byte array should not throw IOException.", e2);
        } catch (IndexOutOfBoundsException unused) {
            throw az8.a();
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public final /* synthetic */ Object clone() {
        dx8 dx8Var = (dx8) this.a.d(5);
        dx8Var.a(e());
        return dx8Var;
    }

    public final void d() {
        hx8 hx8Var = (hx8) this.b.d(4);
        b(hx8Var, this.b);
        this.b = hx8Var;
    }

    public final hx8 e() {
        boolean z = this.c;
        hx8 hx8Var = this.b;
        if (z) {
            return hx8Var;
        }
        y59 y59Var = y59.c;
        y59Var.getClass();
        y59Var.a(hx8Var.getClass()).b(hx8Var);
        this.c = true;
        return this.b;
    }

    public final hx8 f() {
        hx8 e = e();
        boolean z = true;
        byte byteValue = ((Byte) e.d(1)).byteValue();
        if (byteValue != 1) {
            if (byteValue == 0) {
                z = false;
            } else {
                y59 y59Var = y59.c;
                y59Var.getClass();
                z = y59Var.a(e.getClass()).a(e);
                e.d(2);
            }
        }
        if (z) {
            return e;
        }
        throw new vx0("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}
