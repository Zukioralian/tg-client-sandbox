package org.telegram.ui.Opexgram;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;

public class vp6 extends zo6 {
    public static void a(qp2 qp2Var, cq2 cq2Var) throws IOException {
        if (qp2Var == null || (qp2Var instanceof sp2)) {
            cq2Var.i();
            return;
        }
        if (qp2Var instanceof up2) {
            up2 up2Var = (up2) qp2Var;
            Serializable serializable = up2Var.a;
            if (serializable instanceof Number) {
                cq2Var.q(up2Var.i());
                return;
            } else if (serializable instanceof Boolean) {
                cq2Var.s(serializable instanceof Boolean ? ((Boolean) serializable).booleanValue() : Boolean.parseBoolean(up2Var.j()));
                return;
            } else {
                cq2Var.r(up2Var.j());
                return;
            }
        }
        if (qp2Var instanceof lp2) {
            cq2Var.b();
            ArrayList arrayList = ((lp2) qp2Var).a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                a((qp2) obj, cq2Var);
            }
            cq2Var.e();
            return;
        }
        if (!(qp2Var instanceof tp2)) {
            bw0.e(qp2Var.getClass(), "Couldn't write ");
            return;
        }
        cq2Var.c();
        Iterator it = ((dw2) ((tp2) qp2Var).a.entrySet()).iterator();
        while (((cw2) it).hasNext()) {
            ew2 a = ((cw2) it).a();
            cq2Var.g((String) a.getKey());
            a((qp2) a.getValue(), cq2Var);
        }
        cq2Var.f();
    }

    @Override // zo6
    public final /* bridge */ /* synthetic */ void write(cq2 cq2Var, Object obj) throws IOException {
        a((qp2) obj, cq2Var);
    }
}
