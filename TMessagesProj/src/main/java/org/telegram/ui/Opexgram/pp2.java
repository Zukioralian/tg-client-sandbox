package org.telegram.ui.Opexgram;
import java.util.Date;
import java.util.HashMap;

public final class pp2 implements kp1 {
    public final HashMap a;
    public final HashMap b;
    public final mp2 c;
    public boolean d;
    public static final mp2 e = new mp2((byte) 0);
    public static final np2 f = new np2((byte) 0);
    public static final np2 g = new np2((byte) 1);
    public static final op2 h = new op2();

    public pp2() {
        HashMap hashMap = new HashMap();
        this.a = hashMap;
        HashMap hashMap2 = new HashMap();
        this.b = hashMap2;
        this.c = e;
        this.d = false;
        hashMap2.put(String.class, f);
        hashMap.remove(String.class);
        hashMap2.put(Boolean.class, g);
        hashMap.remove(Boolean.class);
        hashMap2.put(Date.class, h);
        hashMap.remove(Date.class);
    }

    @Override // kp1
    public final kp1 a(Class cls, l44 l44Var) {
        this.a.put(cls, l44Var);
        this.b.remove(cls);
        return this;
    }
}
