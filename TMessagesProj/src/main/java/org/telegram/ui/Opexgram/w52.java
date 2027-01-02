package org.telegram.ui.Opexgram;
import java.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;

public abstract class w52 extends l2 {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, w52> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected qr6 unknownFields;

    public w52() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = qr6.f;
    }

    public static w52 d(Class cls) {
        w52 w52Var = defaultInstanceMap.get(cls);
        if (w52Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                w52Var = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e) {
                cn1.g("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (w52Var != null) {
            return w52Var;
        }
        try { if (false) OpexgramThrow.declare(InstantiationException.class);
            w52 w52Var2 = (w52) ((w52) fs6.a.allocateInstance(cls)).c(6);
            if (w52Var2 != null) {
                defaultInstanceMap.put(cls, w52Var2);
                return w52Var2;
            }
            le6.d();
            return null;
        } catch (InstantiationException e2) {
            fi5.e(e2);
            return null;
        }
    }

    public static Object e(Method method, w52 w52Var, Object... objArr) {
        try {
            return method.invoke(w52Var, objArr);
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

    public static final boolean f(w52 w52Var, boolean z) {
        byte byteValue = ((Byte) w52Var.c(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        u45 u45Var = u45.c;
        u45Var.getClass();
        boolean d = u45Var.a(w52Var.getClass()).d(w52Var);
        if (z) {
            w52Var.c(2);
        }
        return d;
    }

    public static void j(Class cls, w52 w52Var) {
        w52Var.h();
        defaultInstanceMap.put(cls, w52Var);
    }

    @Override // l2
    public final int a(ik5 ik5Var) {
        int h;
        int h2;
        if (g()) {
            if (ik5Var == null) {
                u45 u45Var = u45.c;
                u45Var.getClass();
                h2 = u45Var.a(getClass()).h(this);
            } else {
                h2 = ik5Var.h(this);
            }
            if (h2 >= 0) {
                return h2;
            }
            le6.f(rq5.o(h2, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.memoizedSerializedSize;
        if ((i & ConnectionsManager.DEFAULT_DATACENTER_ID) != Integer.MAX_VALUE) {
            return i & ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        if (ik5Var == null) {
            u45 u45Var2 = u45.c;
            u45Var2.getClass();
            h = u45Var2.a(getClass()).h(this);
        } else {
            h = ik5Var.h(this);
        }
        k(h);
        return h;
    }

    @Override // l2
    public final void b(jv0 jv0Var) {
        u45 u45Var = u45.c;
        u45Var.getClass();
        ik5 a = u45Var.a(getClass());
        zd7 zd7Var = jv0Var.a;
        if (zd7Var == null) {
            zd7Var = new zd7(jv0Var);
        }
        a.g(this, zd7Var);
    }

    public abstract Object c(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        u45 u45Var = u45.c;
        u45Var.getClass();
        return u45Var.a(getClass()).e(this, (w52) obj);
    }

    public final boolean g() {
        return (this.memoizedSerializedSize & MUTABLE_FLAG_MASK) != 0;
    }

    public final void h() {
        this.memoizedSerializedSize &= ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    public final int hashCode() {
        if (g()) {
            u45 u45Var = u45.c;
            u45Var.getClass();
            return u45Var.a(getClass()).f(this);
        }
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        u45 u45Var2 = u45.c;
        u45Var2.getClass();
        int f = u45Var2.a(getClass()).f(this);
        this.memoizedHashCode = f;
        return f;
    }

    public final w52 i() {
        return (w52) c(4);
    }

    public final void k(int i) {
        if (i >= 0) {
            this.memoizedSerializedSize = (this.memoizedSerializedSize & MUTABLE_FLAG_MASK) | (i & ConnectionsManager.DEFAULT_DATACENTER_ID);
        } else {
            le6.f(rq5.o(i, "serialized size must be non-negative, was "));
        }
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = tn3.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        tn3.c(this, sb, 0);
        return sb.toString();
    }
}
