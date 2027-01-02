package org.telegram.ui.Opexgram;
import android.os.Handler;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

public abstract class ry0 extends bv {
    public final HashMap i = new HashMap();
    public Handler j;

    @Override // wk3
    public void c() {
        try {
        Iterator it = this.i.values().iterator();
        while (it.hasNext()) {
            ((qy0) it.next()).a.c();
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    @Override // bv
    public final void k() {
        for (Object value : this.i.values()) {
            qy0 qy0Var = (qy0) value;
            ((bv) qy0Var.a).j(qy0Var.b);
        }
    }

    @Override // bv
    public final void m() {
        for (Object value : this.i.values()) {
            qy0 qy0Var = (qy0) value;
            ((bv) qy0Var.a).l(qy0Var.b);
        }
    }

    @Override // bv
    public void r() {
        HashMap hashMap = this.i;
        for (Object value : hashMap.values()) {
            qy0 qy0Var = (qy0) value;
            wk3 wk3Var = qy0Var.a;
            py0 py0Var = qy0Var.c;
            ((bv) wk3Var).q(qy0Var.b);
            bv bvVar = (bv) wk3Var;
            bvVar.t(py0Var);
            bvVar.s(py0Var);
        }
        hashMap.clear();
    }

    public abstract uk3 u(Integer num, uk3 uk3Var);

    public abstract void x(Integer num, bv bvVar, kg6 kg6Var);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [oy0, vk3] */
    public final void y(final Integer num, wk3 wk3Var) {
        HashMap hashMap = this.i;
        wy8.g(!hashMap.containsKey(num));
        oy0 r1 = new oy0(this, num);
        py0 py0Var = new py0(this, num);
        hashMap.put(num, new qy0(wk3Var, r1, py0Var));
        Handler handler = this.j;
        handler.getClass();
        bv bvVar = (bv) wk3Var;
        bvVar.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) bvVar.c.d;
        yk3 yk3Var = new yk3();
        yk3Var.a = handler;
        yk3Var.b = py0Var;
        copyOnWriteArrayList.add(yk3Var);
        Handler handler2 = this.j;
        handler2.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList2 = bvVar.d.c;
        fl1 fl1Var = new fl1();
        fl1Var.a = handler2;
        fl1Var.b = py0Var;
        copyOnWriteArrayList2.add(fl1Var);
        ey4 ey4Var = this.g;
        ey4Var.getClass();
        gb1 gb1Var = this.h;
        gb1Var.getClass();
        bvVar.n(r1, ey4Var, gb1Var);
        if (this.b.isEmpty()) {
            bvVar.j(r1);
        }
    }

    public long v(long j, Integer num) {
        return j;
    }

    public int w(Integer num, int i) {
        return i;
    }
}
