package org.telegram.ui.Opexgram;
import java.util.Calendar;
import java.util.GregorianCalendar;

public final class u34 implements ap6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zo6 b;

    public /* synthetic */ u34(zo6 zo6Var, byte b) {
        this.a = b;
        this.b = zo6Var;
    }

    @Override // ap6
    public final zo6 create(fd2 fd2Var, kq6 kq6Var) {
        byte b = this.a;
        zo6 zo6Var = this.b;
        switch (b) {
            case 0:
                if (kq6Var.a == Number.class) {
                    return (v34) zo6Var;
                }
                return null;
            default:
                Class cls = kq6Var.a;
                if (cls == Calendar.class || cls == GregorianCalendar.class) {
                    return (tp6) zo6Var;
                }
                return null;
        }
    }

    public final String toString() {
        switch (this.a) {
            case 1:
                return "Factory[type=" + Calendar.class.getName() + "+" + GregorianCalendar.class.getName() + ",adapter=" + ((tp6) this.b) + "]";
            default:
                return super.toString();
        }
    }
}
