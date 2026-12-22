package org.telegram.ui.Opexgram;
import java.util.HashMap;

public final class wy3 extends HashMap {
    public final /* synthetic */ az3 a;

    public wy3(az3 az3Var) {
        this.a = az3Var;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        String str = (String) obj;
        String str2 = (String) obj2;
        this.a.f.put(str == null ? str : str.toLowerCase(), str2);
        return (String) super.put(str, str2);
    }
}
