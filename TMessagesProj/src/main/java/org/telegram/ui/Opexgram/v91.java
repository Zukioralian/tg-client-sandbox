package org.telegram.ui.Opexgram;
import java.io.Serializable;

public final class v91 extends qb6 implements v32 {
    public final /* synthetic */ byte a = 0;
    public byte b;
    public final /* synthetic */ z91 c;
    public Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v91(ca5 ca5Var, z91 z91Var, aa5 aa5Var, j21 j21Var) {
        super(1, j21Var);
        this.e = ca5Var;
        this.c = z91Var;
        this.f = aa5Var;
    }

    @Override // ju
    public final j21 create(j21 j21Var) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        z91 z91Var = this.c;
        switch (b) {
            case 0:
                return new v91((ca5) obj2, z91Var, (aa5) obj, j21Var);
            default:
                return new v91(z91Var, (t21) obj2, (j42) obj, j21Var);
        }
    }

    @Override // v32
    public final Object invoke(Object obj) {
        byte b = this.a;
        kr6 kr6Var = kr6.a;
        j21 j21Var = (j21) obj;
        switch (b) {
        }
        return ((v91) create(j21Var)).invokeSuspend(kr6Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005e  */
    @Override // ju
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ca5 ca5Var;
        aa5 aa5Var;
        u71 u71Var;
        Object obj2;
        byte b = this.a;
        Object obj3 = this.f;
        Object obj4 = this.e;
        c31 c31Var = c31.a;
        z91 z91Var = this.c;
        byte b2 = 1;
        j21 j21Var = null;
        switch (b) {
            case 0:
                aa5 aa5Var2 = (aa5) obj3;
                ca5 ca5Var2 = (ca5) obj4;
                byte b3 = this.b;
                try { if (false) OpexgramThrow.declare(g31.class);
                } catch (g31 unused) {
                    Object obj5 = ca5Var2.a;
                    this.d = aa5Var2;
                    this.b = (byte) 3;
                    obj = z91Var.i(obj5, true, this);
                    if (obj == c31Var) {
                        return c31Var;
                    }
                }
                if (b3 == 0) {
                    a09.b(obj);
                    this.d = ca5Var2;
                    this.b = (byte) 1;
                    obj = ((tv1) z91Var.p.a()).a(new i91(3, (j21) null), this);
                    if (obj == c31Var) {
                        return c31Var;
                    }
                    ca5Var = ca5Var2;
                } else {
                    if (b3 != 1) {
                        if (b3 == 2) {
                            aa5Var = (aa5) ((Serializable) this.d);
                            a09.b(obj);
                            aa5Var.a = ((Number) obj).intValue();
                            return kr6.a;
                        }
                        if (b3 != 3) {
                            le6.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        aa5Var2 = (aa5) ((Serializable) this.d);
                        a09.b(obj);
                        aa5Var2.a = ((Number) obj).intValue();
                        return kr6.a;
                    }
                    ca5Var = (ca5) ((Serializable) this.d);
                    a09.b(obj);
                }
                ca5Var.a = obj;
                yv5 b4 = z91Var.b();
                this.d = aa5Var2;
                this.b = (byte) 2;
                obj = b4.a();
                if (obj == c31Var) {
                    return c31Var;
                }
                aa5Var = aa5Var2;
                aa5Var.a = ((Number) obj).intValue();
                return kr6.a;
            default:
                byte b5 = this.b;
                if (b5 == 0) {
                    a09.b(obj);
                    this.b = (byte) 1;
                    obj = z91Var.h(true, this);
                    if (obj == c31Var) {
                        return c31Var;
                    }
                } else {
                    if (b5 != 1) {
                        if (b5 != 2) {
                            if (b5 != 3) {
                                le6.f("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            Object obj6 = this.d;
                            a09.b(obj);
                            return obj6;
                        }
                        u71Var = (u71) this.d;
                        a09.b(obj);
                        obj2 = u71Var.b;
                        if ((obj2 == null ? obj2.hashCode() : 0) == u71Var.c) {
                            le6.f("Data in DataStore was mutated but DataStore is only compatible with Immutable types.");
                            return null;
                        }
                        if (!em2.a(u71Var.b, obj)) {
                            this.d = obj;
                            this.b = (byte) 3;
                            if (z91Var.i(obj, true, this) == c31Var) {
                                return c31Var;
                            }
                        }
                        return obj;
                    }
                    a09.b(obj);
                }
                u71Var = (u71) obj;
                f81 f81Var = new f81((j42) obj3, u71Var, j21Var, b2);
                this.d = u71Var;
                this.b = (byte) 2;
                obj = nw7.c((t21) obj4, f81Var, this);
                if (obj == c31Var) {
                    return c31Var;
                }
                obj2 = u71Var.b;
                if ((obj2 == null ? obj2.hashCode() : 0) == u71Var.c) {
                }
        }

        return null;
}

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v91(z91 z91Var, t21 t21Var, j42 j42Var, j21 j21Var) {
        super(1, j21Var);
        this.c = z91Var;
        this.e = t21Var;
        this.f = j42Var;
    }
}
