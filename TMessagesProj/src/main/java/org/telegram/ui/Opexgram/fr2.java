package org.telegram.ui.Opexgram;
import java.io.Serializable;

public abstract class fr2 implements t42, Serializable {
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    public fr2(int i) {
        this.a = (byte) i;
    }

    @Override // t42
    public final int getArity() {
        return this.a;
    }

    public final String toString() {
        ga5.a.getClass();
        return ha5.a(this);
    }
}
