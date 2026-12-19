package org.telegram.ui.Opexgram;
import java.util.List;

public final class f81 extends qb6 implements j42 {
    public final /* synthetic */ byte a;
    public boolean b;
    public /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f81(Object obj, Object obj2, j21 j21Var, byte b) {
        super(2, j21Var);
        this.a = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override // ju
    public final j21 create(Object obj, j21 j21Var) {
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                f81 f81Var = new f81((List) obj2, j21Var, (byte) 0);
                f81Var.c = obj;
                return f81Var;
            case 1:
                return new f81((j42) this.c, (u71) obj2, j21Var, (byte) 1);
            case 2:
                f81 f81Var2 = new f81((z91) obj2, j21Var, (byte) 2);
                f81Var2.c = obj;
                return f81Var2;
            case 3:
                return new f81((co2) this.c, (v32) obj2, j21Var, (byte) 3);
            default:
                f81 f81Var3 = new f81((cz1) obj2, j21Var, (byte) 4);
                f81Var3.c = obj;
                return f81Var3;
        }
    }

    @Override // j42
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        kr6 kr6Var = kr6.a;
        switch (b) {
            case 0:
                return ((f81) create((c91) obj, (j21) obj2)).invokeSuspend(kr6Var);
            case 1:
                return ((f81) create((b31) obj, (j21) obj2)).invokeSuspend(kr6Var);
            case 2:
                return ((f81) create((en3) obj, (j21) obj2)).invokeSuspend(kr6Var);
            case 3:
                return ((f81) create((b31) obj, (j21) obj2)).invokeSuspend(kr6Var);
            default:
                return ((f81) create(obj, (j21) obj2)).invokeSuspend(kr6Var);
        }
    }

    @Override // ju
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        kr6 kr6Var = kr6.a;
        Object obj2 = this.d;
        c31 c31Var = c31.a;
        j21 j21Var = null;
        byte b2 = 1;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    a09.b(obj);
                    c91 c91Var = (c91) this.c;
                    this.b = true;
                    return m87.a.n((List) obj2, c91Var, this) == c31Var ? c31Var : kr6Var;
                }
                if (z) {
                    a09.b(obj);
                    return kr6Var;
                }
                le6.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        a09.b(obj);
                        return obj;
                    }
                    le6.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                a09.b(obj);
                j42 j42Var = (j42) this.c;
                Object obj3 = ((u71) obj2).b;
                this.b = true;
                Object invoke = j42Var.invoke(obj3, this);
                return invoke == c31Var ? c31Var : invoke;
            case 2:
                boolean z3 = this.b;
                if (!z3) {
                    a09.b(obj);
                    en3 en3Var = (en3) this.c;
                    this.b = true;
                    return ((z91) obj2).c(en3Var, this) == c31Var ? c31Var : kr6Var;
                }
                if (z3) {
                    a09.b(obj);
                    return kr6Var;
                }
                le6.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 3:
                co2 co2Var = (co2) this.c;
                ThreadLocal threadLocal = co2Var.b;
                boolean z4 = this.b;
                try {
                    if (z4) {
                        if (z4) {
                            a09.b(obj);
                            return (by3) obj;
                        }
                        le6.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    a09.b(obj);
                    Object obj4 = threadLocal.get();
                    Boolean bool = Boolean.TRUE;
                    if (em2.a(obj4, bool)) {
                        le6.f("Don't call JavaDataStorage.edit() from within an existing edit() callback.\nThis causes deadlocks, and is generally indicative of a code smell.\nInstead, either pass around the initial `MutablePreferences` instance, or don't do everything in a single callback. ");
                        return null;
                    }
                    threadLocal.set(bool);
                    j53 j53Var = co2Var.c;
                    h91 h91Var = new h91((v32) obj2, j21Var, b2);
                    this.b = true;
                    obj = j53Var.f(new nz4(h91Var, j21Var, b2), this);
                    if (obj == c31Var) {
                        return c31Var;
                    }
                    return (by3) obj;
                } finally {
                    threadLocal.set(Boolean.FALSE);
                }
                threadLocal.set(Boolean.FALSE);
            default:
                boolean z5 = this.b;
                if (!z5) {
                    a09.b(obj);
                    Object obj5 = this.c;
                    this.b = true;
                    return ((cz1) obj2).c(obj5, this) == c31Var ? c31Var : kr6Var;
                }
                if (z5) {
                    a09.b(obj);
                    return kr6Var;
                }
                le6.f("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f81(Object obj, j21 j21Var, byte b) {
        super(2, j21Var);
        this.a = b;
        this.d = obj;
    }
}
