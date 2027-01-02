package org.telegram.ui.Opexgram;
import java.util.concurrent.atomic.AtomicInteger;

public final class y91 extends qb6 implements j42 {
    public aa5 a;
    public byte b;
    public /* synthetic */ Object c;
    public final /* synthetic */ aa5 d;
    public final /* synthetic */ z91 e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ boolean h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y91(aa5 aa5Var, z91 z91Var, Object obj, boolean z, j21 j21Var) {
        super(2, j21Var);
        this.d = aa5Var;
        this.e = z91Var;
        this.f = obj;
        this.h = z;
    }

    @Override // ju
    public final j21 create(Object obj, j21 j21Var) {
        y91 y91Var = new y91(this.d, this.e, this.f, this.h, j21Var);
        y91Var.c = obj;
        return y91Var;
    }

    @Override // j42
    public final Object invoke(Object obj, Object obj2) {
        return ((y91) create((zv1) obj, (j21) obj2)).invokeSuspend(kr6.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x005f, code lost:

        if (r6.b(r2, r8) == r7) goto L15;
     */
    @Override // ju
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zv1 zv1Var;
        aa5 aa5Var;
        byte b = this.b;
        Object obj2 = this.f;
        z91 z91Var = this.e;
        aa5 aa5Var2 = this.d;
        c31 c31Var = c31.a;
        if (b == 0) {
            a09.b(obj);
            zv1 zv1Var2 = (zv1) this.c;
            yv5 b2 = z91Var.b();
            this.c = zv1Var2;
            this.a = aa5Var2;
            this.b = (byte) 1;
            Object num = Integer.valueOf(((AtomicInteger) b2.b.b).incrementAndGet());
            if (num != c31Var) {
                zv1Var = zv1Var2;
                obj = num;
                aa5Var = aa5Var2;
            }
            return c31Var;
        }
        if (b != 1) {
            if (b != 2) {
                le6.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            a09.b(obj);
            if (this.h) {
                z91Var.l.A(new u71(obj2, obj2 != null ? obj2.hashCode() : 0, aa5Var2.a));
            }
            return kr6.a;
        }
        aa5Var = this.a;
        zv1Var = (zv1) this.c;
        a09.b(obj);
        aa5Var.a = ((Number) obj).intValue();
        this.c = null;
        this.a = null;
        this.b = (byte) 2;

        return null;
}
}
