package org.telegram.ui.Opexgram;

public final class yj1 extends ak1 implements d31, j21 {
    public static final /* synthetic */ long l;
    static {
        try {
            l = ak.a.objectFieldOffset(yj1.class.getDeclaredField("_reusableCancellableContinuation$volatile"));
        } catch (Throwable _opexEx) {
            throw OpexgramThrow.sneaky(_opexEx);
        }
    }
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;
    public final w21 d;
    public final k21 e;
    public Object f;
    public final Object h;

    public yj1(w21 w21Var, k21 k21Var) {
        super(-1);
        this.d = w21Var;
        this.e = k21Var;
        this.f = wi7.a;
        this.h = qm7.b(k21Var.getContext());
    }

    @Override // d31
    public final d31 getCallerFrame() {
        return this.e;
    }

    @Override // j21
    public final t21 getContext() {
        return this.e.getContext();
    }

    @Override // ak1
    public final Object i() {
        Object obj = this.f;
        this.f = wi7.a;
        return obj;
    }

    @Override // j21
    public final void resumeWith(Object obj) {
        Throwable a = ne5.a(obj);
        Object ux0Var = a == null ? obj : new ux0(a, false);
        k21 k21Var = this.e;
        t21 context = k21Var.getContext();
        w21 w21Var = this.d;
        if (w21Var.d(context)) {
            this.f = ux0Var;
            this.c = 0;
            w21Var.c(k21Var.getContext(), this);
            return;
        }
        dq1 a2 = rf6.a();
        if (a2.c >= 4294967296L) {
            this.f = ux0Var;
            this.c = 0;
            li liVar = a2.e;
            if (liVar == null) {
                liVar = new li();
                a2.e = liVar;
            }
            liVar.addLast(this);
            return;
        }
        a2.g(true);
        try {
            t21 context2 = k21Var.getContext();
            Object c = qm7.c(context2, this.h);
            try {
                k21Var.resumeWith(obj);
                while (a2.i()) {
                }
            } finally {
                qm7.a(context2, c);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.d + ", " + ea1.d(this.e) + ']';
    }

    @Override // ak1
    public final j21 d() {
        return this;
    }
}
