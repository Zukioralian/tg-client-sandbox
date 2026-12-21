package org.telegram.ui.Opexgram;

public final class s91 extends qb6 implements v32 {
    public Throwable a;
    public byte b;
    public final /* synthetic */ z91 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s91(z91 z91Var, j21 j21Var) {
        super(1, j21Var);
        this.c = z91Var;
    }

    @Override // ju
    public final j21 create(j21 j21Var) {
        return new s91(this.c, j21Var);
    }

    @Override // v32
    public final Object invoke(Object obj) {
        return ((s91) create((j21) obj)).invokeSuspend(kr6.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0028, code lost:

        if (r7 != r4) goto L14;
     */
    @Override // ju
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Throwable th;
        h56 h56Var;
        byte b = this.b;
        z91 z91Var = this.c;
        c31 c31Var = c31.a;
        try {
        } catch (Throwable th2) {
            yv5 b2 = z91Var.b();
            this.a = th2;
            this.b = (byte) 2;
            Integer a = b2.a();
            if (a != c31Var) {
                obj = a;
                th = th2;
            }
            return c31Var;
        }
        if (b == 0) {
            a09.b(obj);
            this.b = (byte) 1;
            obj = z91Var.h(true, this);
        } else {
            if (b != 1) {
                if (b != 2) {
                    le6.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                th = this.a;
                a09.b(obj);
                h56Var = new r85(((Number) obj).intValue(), th);
                return new gr4(h56Var, Boolean.TRUE);
            }
            a09.b(obj);
        }
        h56Var = (h56) obj;
        return new gr4(h56Var, Boolean.TRUE);
    }
}
