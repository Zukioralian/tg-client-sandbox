package org.telegram.ui.Opexgram;
import java.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;

public abstract class wb8 extends k18 {
    private static final Map zzb = new ConcurrentHashMap();
    protected co8 zzc;
    private int zzd;

    public wb8() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = co8.f;
    }

    public static final boolean c(wb8 wb8Var, boolean z) {
        byte byteValue = ((Byte) wb8Var.d(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        boolean d = ck8.c.a(wb8Var.getClass()).d(wb8Var);
        if (z) {
            wb8Var.d(2);
        }
        return d;
    }

    public static wb8 h(Class cls) {
        Map map = zzb;
        wb8 wb8Var = (wb8) map.get(cls);
        if (wb8Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                wb8Var = (wb8) map.get(cls);
            } catch (ClassNotFoundException e) {
                cn1.g("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (wb8Var != null) {
            return wb8Var;
        }
        try { if (false) OpexgramThrow.declare(InstantiationException.class);
            wb8 wb8Var2 = (wb8) ((wb8) hp8.a.allocateInstance(cls)).d(6);
            if (wb8Var2 != null) {
                map.put(cls, wb8Var2);
                return wb8Var2;
            }
            le6.d();
            return null;
        } catch (InstantiationException e2) {
            fi5.e(e2);
            return null;
        }
    }

    public static Object i(Method method, wb8 wb8Var, Object... objArr) {
        try {
            return method.invoke(wb8Var, objArr);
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

    public static void k(Class cls, wb8 wb8Var) {
        wb8Var.j();
        zzb.put(cls, wb8Var);
    }

    @Override // k18
    public final int b(uk8 uk8Var) {
        if (m()) {
            int f = uk8Var.f(this);
            if (f >= 0) {
                return f;
            }
            le6.f(rq5.o(f, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int f2 = uk8Var.f(this);
        if (f2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | f2;
            return f2;
        }
        le6.f(rq5.o(f2, "serialized size must be non-negative, was "));
        return 0;
    }

    public abstract Object d(int i);

    public final int e() {
        if (m()) {
            int f = ck8.c.a(getClass()).f(this);
            if (f >= 0) {
                return f;
            }
            le6.f(rq5.o(f, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int f2 = ck8.c.a(getClass()).f(this);
        if (f2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | f2;
            return f2;
        }
        le6.f(rq5.o(f2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return ck8.c.a(getClass()).b(this, (wb8) obj);
    }

    public final x98 f() {
        return (x98) d(5);
    }

    public final x98 g() {
        x98 x98Var = (x98) d(5);
        if (!x98Var.a.equals(this)) {
            if (!x98Var.b.m()) {
                wb8 wb8Var = (wb8) x98Var.a.d(4);
                ck8.c.a(wb8Var.getClass()).zzg(wb8Var, x98Var.b);
                x98Var.b = wb8Var;
            }
            wb8 wb8Var2 = x98Var.b;
            ck8.c.a(wb8Var2.getClass()).zzg(wb8Var2, this);
        }
        return x98Var;
    }

    public final int hashCode() {
        if (m()) {
            return ck8.c.a(getClass()).c(this);
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int c = ck8.c.a(getClass()).c(this);
        this.zza = c;
        return c;
    }

    public final void j() {
        this.zzd &= ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    public final void l() {
        this.zzd = (this.zzd & Integer.MIN_VALUE) | ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    public final boolean m() {
        return (this.zzd & Integer.MIN_VALUE) != 0;
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = zi8.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        zi8.c(this, sb, 0);
        return sb.toString();
    }
}
