package org.telegram.ui.Opexgram;
import java.lang.reflect.Constructor;
import java.util.HashMap;

public final class pa5 extends ma5 {
    public static final HashMap e;
    public final Constructor b;
    public final Object[] c;
    public final HashMap d;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put(Byte.TYPE, (byte) 0);
        hashMap.put(Short.TYPE, (short) 0);
        hashMap.put(Integer.TYPE, 0);
        hashMap.put(Long.TYPE, 0L);
        hashMap.put(Float.TYPE, Float.valueOf(0.0f));
        hashMap.put(Double.TYPE, Double.valueOf(0.0d));
        hashMap.put(Character.TYPE, (char) 0);
        hashMap.put(Boolean.TYPE, Boolean.FALSE);
        e = hashMap;
    }

    public pa5(Class cls, oa5 oa5Var) {
        super(oa5Var);
        this.d = new HashMap();
        wz8 wz8Var = ka5.a;
        Constructor b = wz8Var.b(cls);
        this.b = b;
        ka5.f(b);
        String[] c = wz8Var.c(cls);
        for (int i = 0; i < c.length; i++) {
            this.d.put(c[i], Integer.valueOf(i));
        }
        Class<?>[] parameterTypes = this.b.getParameterTypes();
        this.c = new Object[parameterTypes.length];
        for (int i2 = 0; i2 < parameterTypes.length; i2++) {
            this.c[i2] = e.get(parameterTypes[i2]);
        }
    }
}
