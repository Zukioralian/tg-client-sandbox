package org.telegram.ui.Opexgram;
import java.util.Date;
import java.util.HashMap;

public final class pp2 implements kp1 {
    public static final np2 f;
    public static final np2 g;
    public final HashMap a;
    public final HashMap b;
    public final mp2 c;
    public boolean d;
    public static final mp2 e = new mp2((byte) 0);
    public static final op2 h = new op2();

    /* JADX WARN: Type inference failed for: r0v1, types: [np2] */
    /* JADX WARN: Type inference failed for: r0v2, types: [np2] */
    static {
        final byte b = 0;
        f = new it6() { // from class: np2
            @Override // jp1
            public final void a(Object obj, Object obj2) {
                switch (b) {
                    case 0:
                        ((jt6) obj2).b((String) obj);
                        break;
                    default:
                        ((jt6) obj2).add(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
        final byte b2 = 1;
        g = new it6() { // from class: np2
            @Override // jp1
            public final void a(Object obj, Object obj2) {
                switch (b2) {
                    case 0:
                        ((jt6) obj2).b((String) obj);
                        break;
                    default:
                        ((jt6) obj2).add(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
    }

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
