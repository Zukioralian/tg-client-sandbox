package org.telegram.ui.Opexgram;
import java.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;

public abstract class vo9 extends in9 {
    private static final Map zzb = new ConcurrentHashMap();
    protected cr9 zzc;
    private int zzd;

    public vo9() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = cr9.e;
    }

    public static dp9 b(dp9 dp9Var) {
        int size = dp9Var.size();
        return dp9Var.zzg(size == 0 ? 10 : size << 1);
    }

    public static Object c(Method method, vo9 vo9Var, Object... objArr) {
        try {
            return method.invoke(vo9Var, objArr);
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

    public static void e(Class cls, vo9 vo9Var) {
        vo9Var.d();
        zzb.put(cls, vo9Var);
    }

    public static vo9 k(Class cls) {
        Map map = zzb;
        vo9 vo9Var = (vo9) map.get(cls);
        if (vo9Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                vo9Var = (vo9) map.get(cls);
            } catch (ClassNotFoundException e) {
                cn1.g("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (vo9Var != null) {
            return vo9Var;
        }
        try { if (false) OpexgramThrow.declare(InstantiationException.class);
            vo9 vo9Var2 = (vo9) ((vo9) gr9.a.allocateInstance(cls)).h(6, null);
            if (vo9Var2 != null) {
                map.put(cls, vo9Var2);
                return vo9Var2;
            }
            le6.d();
            return null;
        } catch (InstantiationException e2) {
            fi5.e(e2);
            return null;
        }
    }

    @Override // in9
    public final int a(uq9 uq9Var) {
        if (g()) {
            int d = uq9Var.d(this);
            if (d >= 0) {
                return d;
            }
            le6.f(rq5.o(d, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int d2 = uq9Var.d(this);
        if (d2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | d2;
            return d2;
        }
        le6.f(rq5.o(d2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final void d() {
        this.zzd &= ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return rq9.c.a(getClass()).b(this, (vo9) obj);
    }

    public final void f() {
        this.zzd = (this.zzd & Integer.MIN_VALUE) | ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    public final boolean g() {
        return (this.zzd & Integer.MIN_VALUE) != 0;
    }

    public abstract Object h(int i, vo9 vo9Var);

    public final int hashCode() {
        if (g()) {
            return rq9.c.a(getClass()).e(this);
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int e = rq9.c.a(getClass()).e(this);
        this.zza = e;
        return e;
    }

    public final int i() {
        if (g()) {
            int d = rq9.c.a(getClass()).d(this);
            if (d >= 0) {
                return d;
            }
            le6.f(rq5.o(d, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int d2 = rq9.c.a(getClass()).d(this);
        if (d2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | d2;
            return d2;
        }
        le6.f(rq5.o(d2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final uo9 j() {
        return (uo9) h(5, null);
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = fq9.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        fq9.c(this, sb, 0);
        return sb.toString();
    }
}
