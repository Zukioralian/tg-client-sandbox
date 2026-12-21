package org.telegram.ui.Opexgram;
import java.util.Arrays;

public final class ao2 extends qb6 implements j42 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ co2 c;
    public final /* synthetic */ pz4 d;
    public final /* synthetic */ Long e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ao2(co2 co2Var, pz4 pz4Var, Long l, j21 j21Var, byte b) {
        super(2, j21Var);
        this.a = b;
        this.c = co2Var;
        this.d = pz4Var;
        this.e = l;
    }

    @Override // ju
    public final j21 create(Object obj, j21 j21Var) {
        switch (this.a) {
            case 0:
                return new ao2(this.c, this.d, this.e, j21Var, (byte) 0);
            default:
                return new ao2(this.c, this.d, this.e, j21Var, (byte) 1);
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
        return ((ao2) create(b31Var, j21Var)).invokeSuspend(kr6Var);
    }

    @Override // ju
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Long l = this.e;
        pz4 pz4Var = this.d;
        co2 co2Var = this.c;
        c31 c31Var = c31.a;
        byte b2 = 1;
        j21 j21Var = null;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    a09.b(obj);
                    bz1 data = ((z81) co2Var.c.b).getData();
                    this.b = true;
                    obj = zn8.a(data, this);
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
                by3 by3Var = (by3) obj;
                if (by3Var == null) {
                    return l;
                }
                pz4Var.getClass();
                Object obj2 = by3Var.a.get(pz4Var);
                if (obj2 instanceof byte[]) {
                    byte[] bArr = (byte[]) obj2;
                    obj2 = Arrays.copyOf(bArr, bArr.length);
                }
                return obj2 != null ? obj2 : l;
            default:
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
                j53 j53Var = co2Var.c;
                bo2 bo2Var = new bo2(pz4Var, l, null);
                this.b = true;
                Object f = j53Var.f(new nz4(bo2Var, j21Var, b2), this);
                return f == c31Var ? c31Var : f;
        }
    }
}
