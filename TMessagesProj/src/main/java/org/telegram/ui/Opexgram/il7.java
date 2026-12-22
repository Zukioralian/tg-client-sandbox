package org.telegram.ui.Opexgram;
import java.io.Serializable;

public final class il7 extends j2 implements Serializable {
    public final Object b;
    public final i2 c;

    public il7(Object obj, i2 i2Var) {
        super((byte) 1, false);
        this.b = obj;
        this.c = i2Var;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.b;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.c;
    }

    @Override // j2, java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException();
    }
}
