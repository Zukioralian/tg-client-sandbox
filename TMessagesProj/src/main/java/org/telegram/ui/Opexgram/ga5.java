package org.telegram.ui.Opexgram;

public abstract class ga5 {
    public static final ha5 a;

    static {
        ha5 ha5Var = null;
        try {
            ha5Var = (ha5) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (ha5Var == null) {
            ha5Var = new ha5();
        }
        a = ha5Var;
    }

    public static pt0 a(Class cls) {
        a.getClass();
        return new pt0(cls);
    }
}
