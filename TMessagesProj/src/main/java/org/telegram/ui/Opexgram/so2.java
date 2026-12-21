package org.telegram.ui.Opexgram;

public final class so2 extends le5 implements j42 {
    public p14 a;
    public vs0 b;
    public byte c;
    public /* synthetic */ Object d;
    public final /* synthetic */ wo2 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public so2(j21 j21Var, wo2 wo2Var) {
        super(j21Var);
        this.e = wo2Var;
    }

    @Override // ju
    public final j21 create(Object obj, j21 j21Var) {
        so2 so2Var = new so2(j21Var, this.e);
        so2Var.d = obj;
        return so2Var;
    }

    @Override // j42
    public final Object invoke(Object obj, Object obj2) {
        return ((so2) create((yq5) obj, (j21) obj2)).invokeSuspend(kr6.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x005d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x005f -> B:6:0x0071). Please report as a decompilation issue!!! */
    @Override // ju
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        p14 b;
        p14 p14Var;
        l03 l03Var;
        yq5 yq5Var;
        byte b2 = this.c;
        c31 c31Var = c31.a;
        if (b2 == 0) {
            a09.b(obj);
            yq5 yq5Var2 = (yq5) this.d;
            Object v = this.e.v();
            if (v instanceof vs0) {
                ys0 ys0Var = ((vs0) v).e;
                this.c = (byte) 1;
                yq5Var2.c(ys0Var, this);
                return c31Var;
            }
            if ((v instanceof hk2) && (b = ((hk2) v).b()) != null) {
                Object f = b.f();
                f.getClass();
                l03 l03Var2 = (l03) f;
                p14Var = b;
                l03Var = l03Var2;
                yq5Var = yq5Var2;
                if (!l03Var.equals(p14Var)) {
                }
            }
        } else if (b2 == 1) {
            a09.b(obj);
        } else {
            if (b2 != 2) {
                le6.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l03Var = this.b;
            p14Var = this.a;
            yq5Var = (yq5) this.d;
            a09.b(obj);
            l03Var = l03Var.g();
            if (!l03Var.equals(p14Var)) {
                if (l03Var instanceof vs0) {
                    vs0 vs0Var = (vs0) l03Var;
                    ys0 ys0Var2 = vs0Var.e;
                    this.d = yq5Var;
                    this.a = p14Var;
                    this.b = vs0Var;
                    this.c = (byte) 2;
                    yq5Var.c(ys0Var2, this);
                    return c31Var;
                }
                l03Var = l03Var.g();
                if (!l03Var.equals(p14Var)) {
                }
            }
        }
        return kr6.a;
    }
}
