package org.telegram.ui.Opexgram;
import java.util.Map;

public abstract class zg2 implements wg2 {
    public final String a;
    public final int b;
    public final Map c;
    public int d = -1;

    public zg2(int i, String str, Map map) {
        this.a = str;
        this.b = i;
        this.c = map;
    }

    @Override // wg2
    public Map a() {
        return this.c;
    }
}
