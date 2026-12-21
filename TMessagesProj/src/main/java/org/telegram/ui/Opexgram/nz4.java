package org.telegram.ui.Opexgram;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

public final class nz4 extends qb6 implements j42 {
    public final /* synthetic */ byte a;
    public boolean b;
    public /* synthetic */ Object c;
    public final /* synthetic */ j42 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nz4(j42 j42Var, j21 j21Var, byte b) {
        super(2, j21Var);
        this.a = b;
        this.d = j42Var;
    }

    @Override // ju
    public final j21 create(Object obj, j21 j21Var) {
        byte b = this.a;
        j42 j42Var = this.d;
        switch (b) {
            case 0:
                nz4 nz4Var = new nz4(j42Var, j21Var, (byte) 0);
                nz4Var.c = obj;
                return nz4Var;
            default:
                nz4 nz4Var2 = new nz4(j42Var, j21Var, (byte) 1);
                nz4Var2.c = obj;
                return nz4Var2;
        }
    }

    @Override // j42
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        kr6 kr6Var = kr6.a;
        by3 by3Var = (by3) obj;
        j21 j21Var = (j21) obj2;
        switch (b) {
        }
        return ((nz4) create(by3Var, j21Var)).invokeSuspend(kr6Var);
    }

    @Override // ju
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        j42 j42Var = this.d;
        c31 c31Var = c31.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    a09.b(obj);
                    by3 by3Var = (by3) this.c;
                    this.b = true;
                    obj = j42Var.invoke(by3Var, this);
                    if (obj == c31Var) {
                        return c31Var;
                    }
                } else {
                    if (!z) {
                        le6.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    a09.b(obj);
                }
                by3 by3Var2 = (by3) obj;
                by3Var2.getClass();
                ((AtomicBoolean) by3Var2.b.a).set(true);
                return by3Var2;
            default:
                boolean z2 = this.b;
                if (!z2) {
                    a09.b(obj);
                    by3 by3Var3 = new by3(new LinkedHashMap(((by3) this.c).a()), false);
                    this.c = by3Var3;
                    this.b = true;
                    return j42Var.invoke(by3Var3, this) == c31Var ? c31Var : by3Var3;
                }
                if (!z2) {
                    le6.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                by3 by3Var4 = (by3) this.c;
                a09.b(obj);
                return by3Var4;
        }
    }
}
