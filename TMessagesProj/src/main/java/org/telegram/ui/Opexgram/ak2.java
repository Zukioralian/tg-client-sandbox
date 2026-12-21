package org.telegram.ui.Opexgram;
import java.util.Objects;

public final class ak2 extends lj2 {
    public i44 a;
    public boolean b;

    @Override // lj2
    public final lj2 a(Object obj) {
        c(1, obj);
        return this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x001f, code lost:

        r3 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(int i, Object obj) {
        int i2;
        Objects.requireNonNull(this.a);
        if (i == 0) {
            return;
        }
        if (this.b) {
            i44 i44Var = this.a;
            i44 i44Var2 = new i44();
            i44Var2.d(i44Var.c);
            if (i44Var.c != 0) {
                i2 = 0;
                while (i2 != -1) {
                    wy8.j(i2, i44Var.c);
                    Object obj2 = i44Var.a[i2];
                    wy8.j(i2, i44Var.c);
                    i44Var2.e(i44Var.b[i2], obj2);
                    i2++;
                    if (i2 >= i44Var.c) {
                    }
                }
                this.a = i44Var2;
            }
            i2 = -1;
        }
        this.b = false;
        obj.getClass();
        i44 i44Var3 = this.a;
        i44Var3.e(i44Var3.b(obj) + i, obj);
    }
}
