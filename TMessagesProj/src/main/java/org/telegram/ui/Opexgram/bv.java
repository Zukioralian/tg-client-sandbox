package org.telegram.ui.Opexgram;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

public abstract class bv implements wk3 {
    public final ArrayList a = new ArrayList(1);
    public final HashSet b = new HashSet(1);
    public final gg c = new gg(new CopyOnWriteArrayList(), 0, (uk3) null);
    public final gl1 d = new gl1(new CopyOnWriteArrayList(), 0, null);
    public Looper e;
    public kg6 f;
    public ey4 g;
    public gb1 h;

    @Override // wk3
    public boolean d() {
        return true;
    }

    @Override // wk3
    public kg6 e() {
        return null;
    }

    public final gg i(uk3 uk3Var) {
        return new gg((CopyOnWriteArrayList) this.c.d, 0, uk3Var);
    }

    public final void j(vk3 vk3Var) {
        HashSet hashSet = this.b;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.remove(vk3Var);
        if (isEmpty || !hashSet.isEmpty()) {
            return;
        }
        k();
    }

    public final void l(vk3 vk3Var) {
        this.e.getClass();
        HashSet hashSet = this.b;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.add(vk3Var);
        if (isEmpty) {
            m();
        }
    }

    public final void n(vk3 vk3Var, ey4 ey4Var, gb1 gb1Var) {
        Looper myLooper = Looper.myLooper();
        Looper looper = this.e;
        wy8.g(looper == null || looper == myLooper);
        this.g = ey4Var;
        this.h = gb1Var;
        kg6 kg6Var = this.f;
        this.a.add(vk3Var);
        if (this.e == null) {
            this.e = myLooper;
            this.b.add(vk3Var);
            gb1Var.getClass();
            o(gb1Var);
            return;
        }
        if (kg6Var != null) {
            l(vk3Var);
            vk3Var.a(this, kg6Var);
        }
    }

    public abstract void o(um6 um6Var);

    public final void p(kg6 kg6Var) {
        this.f = kg6Var;
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((vk3) obj).a(this, kg6Var);
        }
    }

    public final void q(vk3 vk3Var) {
        ArrayList arrayList = this.a;
        arrayList.remove(vk3Var);
        if (!arrayList.isEmpty()) {
            j(vk3Var);
            return;
        }
        this.e = null;
        this.f = null;
        this.g = null;
        this.b.clear();
        r();
    }

    public abstract void r();

    public final void s(hl1 hl1Var) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.d.c;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            fl1 fl1Var = (fl1) it.next();
            if (fl1Var.b == hl1Var) {
                copyOnWriteArrayList.remove(fl1Var);
            }
        }
    }

    public final void t(zk3 zk3Var) {
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) this.c.d;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            yk3 yk3Var = (yk3) it.next();
            if (yk3Var.b == zk3Var) {
                copyOnWriteArrayList.remove(yk3Var);
            }
        }
    }

    public void k() {
    }

    public void m() {
    }
}
