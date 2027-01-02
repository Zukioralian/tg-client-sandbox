package org.telegram.ui.Opexgram;

public final class g22 {
    public static final nv5 b = new nv5(0);
    public final /* synthetic */ l22 a;

    public g22(l22 l22Var) {
        this.a = l22Var;
    }

    public static Class a(ClassLoader classLoader, String str) {
        try {
        nv5 nv5Var = b;
        nv5 nv5Var2 = (nv5) nv5Var.get(classLoader);
        if (nv5Var2 == null) {
            nv5Var2 = new nv5(0);
            nv5Var.put(classLoader, nv5Var2);
        }
        Class cls = (Class) nv5Var2.get(str);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        nv5Var2.put(str, cls2);
        return cls2;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public static Class b(ClassLoader classLoader, String str) {
        try { if (false) OpexgramThrow.declare(ClassNotFoundException.class);
            return a(classLoader, str);
        } catch (ClassCastException e) {
            throw new vx0(x93.j("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e);
        } catch (ClassNotFoundException e2) {
            throw new vx0(x93.j("Unable to instantiate fragment ", str, ": make sure class name exists"), e2);
        }
    }
}
