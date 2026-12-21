package org.telegram.ui.Opexgram;
import android.os.Handler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

public final class il3 {
    public final ey4 a;
    public final gb1 b;
    public final gs1 f;
    public final xa1 i;
    public final cc6 j;
    public boolean l;
    public yu5 k = new yu5();
    public final IdentityHashMap d = new IdentityHashMap();
    public final HashMap e = new HashMap();
    public final ArrayList c = new ArrayList();
    public final HashMap g = new HashMap();
    public final HashSet h = new HashSet();

    public il3(gs1 gs1Var, xa1 xa1Var, cc6 cc6Var, ey4 ey4Var, gb1 gb1Var) {
        this.a = ey4Var;
        this.b = gb1Var;
        this.f = gs1Var;
        this.i = xa1Var;
        this.j = cc6Var;
    }

    public final kg6 a(int i, ArrayList arrayList, yu5 yu5Var) {
        if (!arrayList.isEmpty()) {
            this.k = yu5Var;
            for (int i2 = i; i2 < arrayList.size() + i; i2++) {
                hl3 hl3Var = (hl3) arrayList.get(i2 - i);
                ArrayList arrayList2 = this.c;
                if (i2 > 0) {
                    hl3 hl3Var2 = (hl3) arrayList2.get(i2 - 1);
                    hl3Var.d = hl3Var2.a.o.e.o() + hl3Var2.d;
                    hl3Var.e = false;
                    hl3Var.c.clear();
                } else {
                    hl3Var.d = 0;
                    hl3Var.e = false;
                    hl3Var.c.clear();
                }
                int o = hl3Var.a.o.e.o();
                for (int i3 = i2; i3 < arrayList2.size(); i3++) {
                    ((hl3) arrayList2.get(i3)).d += o;
                }
                arrayList2.add(i2, hl3Var);
                this.e.put(hl3Var.b, hl3Var);
                if (this.l) {
                    e(hl3Var);
                    if (this.d.isEmpty()) {
                        this.h.add(hl3Var);
                    } else {
                        gl3 gl3Var = (gl3) this.g.get(hl3Var);
                        if (gl3Var != null) {
                            ((bv) gl3Var.a).j(gl3Var.b);
                        }
                    }
                }
            }
        }
        return b();
    }

    public final kg6 b() {
        ArrayList arrayList = this.c;
        if (arrayList.isEmpty()) {
            return kg6.a;
        }
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            hl3 hl3Var = (hl3) arrayList.get(i2);
            hl3Var.d = i;
            i += hl3Var.a.o.e.o();
        }
        return new my4(arrayList, this.k);
    }

    public final void c() {
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            hl3 hl3Var = (hl3) it.next();
            if (hl3Var.c.isEmpty()) {
                gl3 gl3Var = (gl3) this.g.get(hl3Var);
                if (gl3Var != null) {
                    ((bv) gl3Var.a).j(gl3Var.b);
                }
                it.remove();
            }
        }
    }

    public final void d(hl3 hl3Var) {
        if (hl3Var.e && hl3Var.c.isEmpty()) {
            gl3 gl3Var = (gl3) this.g.remove(hl3Var);
            gl3Var.getClass();
            fl3 fl3Var = gl3Var.c;
            bv bvVar = (bv) gl3Var.a;
            bvVar.q(gl3Var.b);
            bvVar.t(fl3Var);
            bvVar.s(fl3Var);
            this.h.remove(hl3Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [bl3, vk3] */
    public final void e(hl3 hl3Var) {
        z63 z63Var = hl3Var.a;
        vk3 r1 = new vk3() { // from class: bl3
            @Override // vk3
            public final void a(bv bvVar, kg6 kg6Var) {
                cc6 cc6Var = il3.this.f.h;
                cc6Var.g(2);
                cc6Var.h(22);
            }
        };
        fl3 fl3Var = new fl3(this, hl3Var);
        this.g.put(hl3Var, new gl3(z63Var, r1, fl3Var));
        Handler handler = new Handler(et6.z(), null);
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) z63Var.c.d;
        yk3 yk3Var = new yk3();
        yk3Var.a = handler;
        yk3Var.b = fl3Var;
        copyOnWriteArrayList.add(yk3Var);
        Handler handler2 = new Handler(et6.z(), null);
        CopyOnWriteArrayList copyOnWriteArrayList2 = z63Var.d.c;
        fl1 fl1Var = new fl1();
        fl1Var.a = handler2;
        fl1Var.b = fl3Var;
        copyOnWriteArrayList2.add(fl1Var);
        z63Var.n(r1, this.a, this.b);
    }

    public final void f(int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            ArrayList arrayList = this.c;
            hl3 hl3Var = (hl3) arrayList.remove(i3);
            this.e.remove(hl3Var.b);
            int i4 = -hl3Var.a.o.e.o();
            for (int i5 = i3; i5 < arrayList.size(); i5++) {
                ((hl3) arrayList.get(i5)).d += i4;
            }
            hl3Var.e = true;
            if (this.l) {
                d(hl3Var);
            }
        }
    }
}
