package org.telegram.ui.Opexgram;
import java.util.concurrent.atomic.AtomicInteger;

public final class cd0 extends qb6 implements j42 {
    public final /* synthetic */ byte a;
    public boolean b;
    public /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cd0(Object obj, Object obj2, j21 j21Var, byte b) {
        super(2, j21Var);
        this.a = b;
        this.d = obj;
        this.e = obj2;
    }

    @Override // ju
    public final j21 create(Object obj, j21 j21Var) {
        byte b = this.a;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                cd0 cd0Var = new cd0((cz1) obj3, (ed0) obj2, j21Var, (byte) 0);
                cd0Var.c = obj;
                return cd0Var;
            default:
                cd0 cd0Var2 = new cd0((z91) obj3, (j42) obj2, j21Var, (byte) 1);
                cd0Var2.c = obj;
                return cd0Var2;
        }
    }

    @Override // j42
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        kr6 kr6Var = kr6.a;
        b31 b31Var = (b31) obj;
        j21 j21Var = (j21) obj2;
        switch (b) {
        }
        return ((cd0) create(b31Var, j21Var)).invokeSuspend(kr6Var);
    }

    @Override // ju
    public final Object invokeSuspend(Object obj) {
        try {
        byte b = this.a;
        Object obj2 = this.e;
        c31 c31Var = c31.a;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                boolean z = this.b;
                kr6 kr6Var = kr6.a;
                if (!z) {
                    a09.b(obj);
                    b31 b31Var = (b31) this.c;
                    cz1 cz1Var = (cz1) obj3;
                    ed0 ed0Var = (ed0) obj2;
                    t21 t21Var = ed0Var.a;
                    int i = ed0Var.b;
                    if (i == -3) {
                        i = -2;
                    }
                    j40 j40Var = ed0Var.c;
                    j42 dd0Var = new dd0(ed0Var, null, (byte) 0);
                    j15 j15Var = new j15(w08.b(b31Var, t21Var), oy7.a(i, j40Var, 4));
                    j15Var.R(e31.b, j15Var, dd0Var);
                    this.b = true;
                    Object a = sn8.a(cz1Var, j15Var, true, this);
                    if (a != c31Var) {
                        a = kr6Var;
                    }
                    if (a == c31Var) {
                        return c31Var;
                    }
                } else {
                    if (!z) {
                        le6.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    a09.b(obj);
                }
                return kr6Var;
            default:
                z91 z91Var = (z91) obj3;
                boolean z2 = this.b;
                if (!z2) {
                    a09.b(obj);
                    b31 b31Var2 = (b31) this.c;
                    rx0 a2 = k08.a();
                    en3 en3Var = new en3((j42) obj2, a2, z91Var.l.l(), b31Var2.c());
                    ir5 ir5Var = z91Var.s;
                    Object d = ((l40) ir5Var.d).d(en3Var);
                    if (d instanceof sd0) {
                        Throwable th = ((sd0) d).a;
                        if (th == null) {
                            throw new vu0("Channel was closed normally");
                        }
                        throw th;
                    }
                    if (!(d instanceof td0)) {
                        if (((AtomicInteger) ((vg5) ir5Var.e).b).getAndIncrement() == 0) {
                            nw7.b((b31) ir5Var.b, new mv5(ir5Var, null));
                        }
                        this.b = true;
                        Object h = a2.h(this);
                        return h == c31Var ? c31Var : h;
                    }
                    le6.f("Check failed.");
                } else {
                    if (z2) {
                        a09.b(obj);
                        return obj;
                    }
                    le6.f("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}
}
