package org.telegram.ui.Opexgram;
import org.telegram.messenger.FileLog;

public final class yp6 implements ap6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ zo6 c;

    public /* synthetic */ yp6(Object obj, zo6 zo6Var, byte b) {
        this.a = b;
        this.b = obj;
        this.c = zo6Var;
    }

    @Override // ap6
    public final zo6 create(fd2 fd2Var, kq6 kq6Var) {
        byte b = this.a;
        zo6 zo6Var = this.c;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (kq6Var.a != ((Class) obj)) {
                    return null;
                }
                return zo6Var;
            case 1:
                if (((Class) obj).isAssignableFrom(kq6Var.a)) {
                    return new mv0(this);
                }
                return null;
            default:
                if (kq6Var.equals((kq6) obj)) {
                    return (FileLog.ByteArrayHexAdapter) zo6Var;
                }
                return null;
        }
    }

    public final String toString() {
        byte b = this.a;
        zo6 zo6Var = this.c;
        Object obj = this.b;
        switch (b) {
            case 0:
                return "Factory[type=" + ((Class) obj).getName() + ",adapter=" + zo6Var + "]";
            case 1:
                return "Factory[typeHierarchy=" + ((Class) obj).getName() + ",adapter=" + zo6Var + "]";
            default:
                return super.toString();
        }
    }
}
