package org.telegram.ui.Opexgram;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;

/* loaded from: /home/loth/projects/opexgram-foss/work/scratch/dex/classes.dex */
public abstract class js7 extends vi7 {
    private static Map<Object, js7> zzjr = new ConcurrentHashMap();
    protected x78 zzjp;
    private int zzjq;

    public js7() {
        this.zzex = 0;
        this.zzjp = x78.e;
        this.zzjq = -1;
    }

    public static Object b(Method method, js7 js7Var, Object... objArr) {
        Throwable e;
        String str;
        try {
            return method.invoke(js7Var, objArr);
        } catch (IllegalAccessException e2) {
            e = e2;
            str = "Couldn't use Java reflection to implement protocol message reflection.";
            le6.g(str, e);
            return null;
        } catch (InvocationTargetException e3) {
            e = e3.getCause();
            if (e instanceof RuntimeException) {
                throw ((RuntimeException) e);
            }
            if (e instanceof Error) {
                throw ((Error) e);
            }
            str = "Unexpected exception thrown by generated accessor method.";
            le6.g(str, e);
            return null;
        }
    }

    public static void c(Class cls, js7 js7Var) {
        zzjr.put(cls, js7Var);
    }

    public static js7 d(Class cls) {
        js7 js7Var = zzjr.get(cls);
        if (js7Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                js7Var = zzjr.get(cls);
            } catch (ClassNotFoundException e) {
                cn1.g("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (js7Var != null) {
            return js7Var;
        }
        String name = cls.getName();
        throw new IllegalStateException(name.length() != 0 ? "Unable to get default instance for: ".concat(name) : new String("Unable to get default instance for: "));
    }

    public abstract Object a(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!((js7) a(6)).getClass().isInstance(obj)) {
            return false;
        }
        m38 m38Var = m38.c;
        m38Var.getClass();
        return m38Var.a(getClass()).f(this, (js7) obj);
    }

    public final int hashCode() {
        int i = this.zzex;
        if (i != 0) {
            return i;
        }
        m38 m38Var = m38.c;
        m38Var.getClass();
        int e = m38Var.a(getClass()).e(this);
        this.zzex = e;
        return e;
    }

    public final String toString() {
        String obj = super.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        rn7.b(this, sb, 0);
        return sb.toString();
    }
}
