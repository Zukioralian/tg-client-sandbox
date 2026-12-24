package org.telegram.ui.Opexgram;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

public final class st0 {
    public static final st0 c = new st0();
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();

    public static void b(HashMap hashMap, rt0 rt0Var, gu2 gu2Var, Class cls) {
        gu2 gu2Var2 = (gu2) hashMap.get(rt0Var);
        if (gu2Var2 == null) {
            hashMap.put(rt0Var, gu2Var);
            return;
        }
        if (gu2Var == gu2Var2) {
            return;
        }
        throw new IllegalArgumentException("Method " + rt0Var.b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + gu2Var2 + ", new value " + gu2Var);
    }

    public final qt0 a(Class cls, Method[] methodArr) {
        int i;
        Class superclass = cls.getSuperclass();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = this.a;
        if (superclass != null) {
            qt0 qt0Var = (qt0) hashMap2.get(superclass);
            if (qt0Var == null) {
                qt0Var = a(superclass, null);
            }
            hashMap.putAll(qt0Var.b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            qt0 qt0Var2 = (qt0) hashMap2.get(cls2);
            if (qt0Var2 == null) {
                qt0Var2 = a(cls2, null);
            }
            for (Map.Entry entry : ((Map<?, ?>) qt0Var2.b).entrySet()) {
                b(hashMap, (rt0) entry.getKey(), (gu2) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            try {
                methodArr = cls.getDeclaredMethods();
            } catch (NoClassDefFoundError e) {
                throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e);
            }
        }
        boolean z = false;
        for (Method method : methodArr) {
            r54 r54Var = (r54) method.getAnnotation(r54.class);
            if (r54Var != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i = 0;
                } else {
                    if (!qu2.class.isAssignableFrom(parameterTypes[0])) {
                        bq2.j("invalid parameter type. Must be one and instanceof LifecycleOwner");
                        return null;
                    }
                    i = 1;
                }
                gu2 value = r54Var.value();
                if (parameterTypes.length > 1) {
                    if (!gu2.class.isAssignableFrom(parameterTypes[1])) {
                        bq2.j("invalid parameter type. second arg must be an event");
                        return null;
                    }
                    if (value != gu2.ON_ANY) {
                        bq2.j("Second arg is supported only for ON_ANY value");
                        return null;
                    }
                    i = 2;
                }
                if (parameterTypes.length > 2) {
                    bq2.j("cannot have more than 2 params");
                    return null;
                }
                b(hashMap, new rt0(i, method), value, cls);
                z = true;
            }
        }
        qt0 qt0Var3 = new qt0(hashMap);
        hashMap2.put(cls, qt0Var3);
        this.b.put(cls, Boolean.valueOf(z));
        return qt0Var3;
    }
}
