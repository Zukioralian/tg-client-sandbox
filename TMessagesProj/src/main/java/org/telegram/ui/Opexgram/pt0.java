package org.telegram.ui.Opexgram;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public final class pt0 implements ot0, fq2, dq2 {
    public static final Map b;
    public final Class a;

    static {
        int i = 0;
        List b2 = pv0.b(t32.class, v32.class, j42.class, l42.class, m42.class, n42.class, o42.class, p42.class, q42.class, r42.class, u32.class, w32.class, x32.class, y32.class, z32.class, a42.class, b42.class, c42.class, d42.class, e42.class, g42.class, h42.class, i42.class);
        ArrayList arrayList = new ArrayList(qv0.c(b2));
        for (Object obj : b2) {
            int i2 = i + 1;
            if (i < 0) {
                throw new ArithmeticException("Index overflow has happened.");
            }
            arrayList.add(new gr4((Class) obj, Integer.valueOf(i)));
            i = i2;
        }
        b = l63.d(arrayList);
    }

    public pt0(Class cls) {
        cls.getClass();
        this.a = cls;
    }

    @Override // ot0
    @Override // dq2
    public final java.util.List<java.lang.annotation.Annotation> getAnnotations() {
        return java.util.Collections.emptyList();
    }

    public final Class a() {
        return this.a;
    }

    public final String b() {
        String b2;
        Class cls = this.a;
        cls.getClass();
        String str = null;
        if (cls.isAnonymousClass()) {
            return null;
        }
        if (!cls.isLocalClass()) {
            if (!cls.isArray()) {
                String b3 = jz7.b(cls.getName());
                return b3 == null ? cls.getSimpleName() : b3;
            }
            Class<?> componentType = cls.getComponentType();
            if (componentType.isPrimitive() && (b2 = jz7.b(componentType.getName())) != null) {
                str = b2.concat("Array");
            }
            return str == null ? "Array" : str;
        }
        String simpleName = cls.getSimpleName();
        Method enclosingMethod = cls.getEnclosingMethod();
        if (enclosingMethod != null) {
            return q96.g(simpleName, enclosingMethod.getName() + '$', simpleName);
        }
        Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
        if (enclosingConstructor == null) {
            int indexOf = simpleName.indexOf(36, 0);
            return indexOf == -1 ? simpleName : simpleName.substring(indexOf + 1, simpleName.length());
        }
        return q96.g(simpleName, enclosingConstructor.getName() + '$', simpleName);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof pt0) && qs8.a(this).equals(qs8.a((pt0) obj));
    }

    public final int hashCode() {
        return qs8.a(this).hashCode();
    }

    public final String toString() {
        return this.a + " (Kotlin reflection is not available)";
    }
}
