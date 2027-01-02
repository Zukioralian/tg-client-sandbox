package org.telegram.ui.Opexgram;
import java.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;

public abstract class hx8 extends jn8 {
    private static Map<Object, hx8> zzd = new ConcurrentHashMap();
    protected i99 zzb;
    private int zzc;

    public hx8() {
        this.zza = 0;
        this.zzb = i99.f;
        this.zzc = -1;
    }

    public static Object e(Method method, hx8 hx8Var, Object... objArr) {
        try {
            return method.invoke(hx8Var, objArr);
        } catch (IllegalAccessException e) {
            le6.g("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            le6.g("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    public static hx8 f(Class cls) {
        hx8 hx8Var = zzd.get(cls);
        if (hx8Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                hx8Var = zzd.get(cls);
            } catch (ClassNotFoundException e) {
                cn1.g("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (hx8Var != null) {
            return hx8Var;
        }
        try { if (false) OpexgramThrow.declare(InstantiationException.class);
            hx8 hx8Var2 = (hx8) ((hx8) ca9.a.allocateInstance(cls)).d(6);
            if (hx8Var2 != null) {
                zzd.put(cls, hx8Var2);
                return hx8Var2;
            }
            le6.d();
            return null;
        } catch (InstantiationException e2) {
            fi5.e(e2);
            return null;
        }
    }

    public static void g(Class cls, hx8 hx8Var) {
        zzd.put(cls, hx8Var);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [qx8, uy8] */
    public static uy8 i() {
        return qx8.d;
    }

    @Override // jn8
    public final void b(int i) {
        this.zzc = i;
    }

    @Override // jn8
    public final int c() {
        return this.zzc;
    }

    public abstract Object d(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        y59 y59Var = y59.c;
        y59Var.getClass();
        return y59Var.a(getClass()).f(this, (hx8) obj);
    }

    public final int h() {
        int i = this.zzc;
        if (i != -1) {
            return i;
        }
        y59 y59Var = y59.c;
        y59Var.getClass();
        int zzb = y59Var.a(getClass()).zzb(this);
        this.zzc = zzb;
        return zzb;
    }

    public final int hashCode() {
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        y59 y59Var = y59.c;
        y59Var.getClass();
        int g = y59Var.a(getClass()).g(this);
        this.zza = g;
        return g;
    }

    public final String toString() {
        String obj = super.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        jo7.c(this, sb, 0);
        return sb.toString();
    }
}
