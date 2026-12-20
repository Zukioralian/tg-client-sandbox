package org.telegram.ui.Opexgram;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

public final class gl1 {
    public final int a;
    public final uk3 b;
    public final CopyOnWriteArrayList c;

    public gl1(CopyOnWriteArrayList copyOnWriteArrayList, int i, uk3 uk3Var) {
        this.c = copyOnWriteArrayList;
        this.a = i;
        this.b = uk3Var;
    }

    public final void a(ke2 ke2Var) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            fl1 fl1Var = (fl1) it.next();
            et6.X(fl1Var.a, new oz0((Object) this, (Object) fl1Var.b, (Object) ke2Var, (byte) 19));
        }
    }

    public final void b() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            fl1 fl1Var = (fl1) it.next();
            et6.X(fl1Var.a, new el1(this, fl1Var.b, (byte) 1));
        }
    }

    public final void c(int i) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            fl1 fl1Var = (fl1) it.next();
            et6.X(fl1Var.a, new uf1(this, fl1Var.b, i, (byte) 1));
        }
    }

    public final void d(Exception exc) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            fl1 fl1Var = (fl1) it.next();
            et6.X(fl1Var.a, new oz0((Object) this, (Object) fl1Var.b, (Object) exc, (byte) 18));
        }
    }

    public final void e() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            fl1 fl1Var = (fl1) it.next();
            et6.X(fl1Var.a, new el1(this, fl1Var.b, (byte) 0));
        }
    }
}
