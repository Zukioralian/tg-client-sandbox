package org.telegram.ui.Opexgram;
import java.util.HashMap;

public final class lt1 extends xi5 {
    public final HashMap e = new HashMap();

    @Override // xi5
    public final ui5 g(Object obj) {
        return (ui5) this.e.get(obj);
    }

    @Override // xi5
    public final Object i(Object obj) {
        Object i = super.i(obj);
        this.e.remove(obj);
        return i;
    }
}
