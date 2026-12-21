package org.telegram.ui.Opexgram;

public abstract class wi7 {
    public static final j01 a = new j01("UNDEFINED", (byte) 1);
    public static final j01 b = new j01("REUSABLE_CLAIMED", (byte) 1);

    public static final void a(j21 j21Var, Object obj) {
        if (!(j21Var instanceof yj1)) {
            j21Var.resumeWith(obj);
            return;
        }
        yj1 yj1Var = (yj1) j21Var;
        w21 w21Var = yj1Var.d;
        k21 k21Var = yj1Var.e;
        Throwable a2 = ne5.a(obj);
        Object ux0Var = a2 == null ? obj : new ux0(a2, false);
        if (w21Var.d(k21Var.getContext())) {
            yj1Var.f = ux0Var;
            yj1Var.c = 1;
            w21Var.c(k21Var.getContext(), yj1Var);
            return;
        }
        dq1 a3 = rf6.a();
        if (a3.c >= 4294967296L) {
            yj1Var.f = ux0Var;
            yj1Var.c = 1;
            li liVar = a3.e;
            if (liVar == null) {
                liVar = new li();
                a3.e = liVar;
            }
            liVar.addLast(yj1Var);
            return;
        }
        a3.g(true);
        try {
            io2 io2Var = (io2) k21Var.getContext().get(ke2.c);
            if (io2Var == null || io2Var.isActive()) {
                Object obj2 = yj1Var.h;
                t21 context = k21Var.getContext();
                Object c = qm7.c(context, obj2);
                er6 c2 = c != qm7.a ? w08.c(k21Var, context, c) : null;
                try {
                    k21Var.resumeWith(obj);
                } finally {
                    if (c2 == null || c2.S()) {
                        qm7.a(context, c);
                    }
                }
            } else {
                yj1Var.resumeWith(a09.a(io2Var.getCancellationException()));
            }
            while (a3.i()) {
            }
        } finally {
            try {
            } finally {
            }
        }
    }
}
