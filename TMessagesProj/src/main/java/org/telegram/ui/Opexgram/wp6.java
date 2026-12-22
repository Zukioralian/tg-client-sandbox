package org.telegram.ui.Opexgram;

public class wp6 implements ap6 {
    @Override // ap6
    public final zo6 create(fd2 fd2Var, kq6 kq6Var) {
        Class cls = kq6Var.a;
        if (!Enum.class.isAssignableFrom(cls) || cls == Enum.class) {
            return null;
        }
        if (!cls.isEnum()) {
            cls = cls.getSuperclass();
        }
        return new bp6(cls);
    }
}
