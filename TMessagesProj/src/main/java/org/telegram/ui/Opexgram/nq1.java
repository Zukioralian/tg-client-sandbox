package org.telegram.ui.Opexgram;
import java.lang.reflect.Modifier;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public final class nq1 implements ap6, Cloneable {
    public static final nq1 c = new nq1();
    public List a;
    public final List b;

    public nq1() {
        List list = Collections.EMPTY_LIST;
        this.a = list;
        this.b = list;
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final nq1 clone() {
        try {
            return (nq1) super.clone();
        } catch (CloneNotSupportedException e) {
            gk3.d(e);
            return null;
        }
    }

    public final boolean b(Class cls, boolean z) {
        if (!z && !Enum.class.isAssignableFrom(cls)) {
            wz8 wz8Var = ka5.a;
            if (!Modifier.isStatic(cls.getModifiers()) && (cls.isAnonymousClass() || cls.isLocalClass())) {
                return true;
            }
        }
        Iterator it = (z ? this.a : this.b).iterator();
        while (it.hasNext()) {
            if (((oq1) it.next()).shouldSkipClass(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // ap6
    public final zo6 create(fd2 fd2Var, kq6 kq6Var) {
        Class cls = kq6Var.a;
        boolean b = b(cls, true);
        boolean b2 = b(cls, false);
        if (b || b2) {
            return new mq1(this, b, fd2Var, kq6Var);
        }
        return null;
    }
}
