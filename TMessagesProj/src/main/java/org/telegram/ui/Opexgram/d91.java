package org.telegram.ui.Opexgram;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

public final class d91 extends qb6 implements v32 {
    public Object a;
    public Serializable b;
    public Object c;
    public Object d;
    public Iterator e;
    public int f;
    public byte h;
    public final /* synthetic */ z91 l;
    public final /* synthetic */ ir5 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d91(z91 z91Var, ir5 ir5Var, j21 j21Var) {
        super(1, j21Var);
        this.l = z91Var;
        this.n = ir5Var;
    }

    @Override // ju
    public final j21 create(j21 j21Var) {
        return new d91(this.l, this.n, j21Var);
    }

    @Override // v32
    public final Object invoke(Object obj) {
        return ((d91) create((j21) obj)).invokeSuspend(kr6.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d8  */
    @Override // ju
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        dy3 fy3Var;
        z95 z95Var;
        ca5 ca5Var;
        ca5 ca5Var2;
        Iterator it;
        dy3 dy3Var;
        z95 z95Var2;
        ca5 ca5Var3;
        c91 c91Var;
        fy3 fy3Var2;
        ca5 ca5Var4;
        z95 z95Var3;
        Object obj2;
        int hashCode = 0;
        Object a;
        Object obj3;
        byte b = this.h;
        ir5 ir5Var = this.n;
        z91 z91Var = this.l;
        c31 c31Var = c31.a;
        if (b == 0) {
            a09.b(obj);
            fy3Var = new fy3();
            z95Var = new z95();
            ca5Var = new ca5();
            this.a = fy3Var;
            this.b = z95Var;
            this.c = ca5Var;
            this.d = ca5Var;
            this.h = (byte) 1;
            obj = z91Var.h(true, this);
            if (obj != c31Var) {
                ca5Var2 = ca5Var;
            }
            return c31Var;
        }
        if (b != 1) {
            if (b != 2) {
                if (b != 3) {
                    if (b != 4) {
                        le6.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hashCode = this.f;
                    obj3 = this.a;
                    a09.b(obj);
                    return new u71(obj3, hashCode, ((Number) obj).intValue());
                }
                Object obj4 = (dy3) this.c;
                ca5Var4 = (ca5) this.b;
                z95Var3 = (z95) this.a;
                a09.b(obj);
                obj2 = obj4;
                try {
                    z95Var3.a = true;
                    ((fy3) obj2).e(null);
                    Object obj5 = ca5Var4.a;
                    hashCode = obj5 == null ? obj5.hashCode() : 0;
                    yv5 b2 = z91Var.b();
                    this.a = obj5;
                    this.b = null;
                    this.c = null;
                    this.f = hashCode;
                    this.h = (byte) 4;
                    a = b2.a();
                    if (a != c31Var) {
                        obj = a;
                        obj3 = obj5;
                        return new u71(obj3, hashCode, ((Number) obj).intValue());
                    }
                    return c31Var;
                } catch (Throwable th) {
                    ((fy3) obj2).e(null);
                    throw th;
                }
            }
            it = this.e;
            c91Var = (c91) this.d;
            ca5Var3 = (ca5) this.c;
            z95Var2 = (z95) this.b;
            dy3Var = (dy3) this.a;
            a09.b(obj);
            while (it.hasNext()) {
                j42 j42Var = (j42) it.next();
                this.a = dy3Var;
                this.b = z95Var2;
                this.c = ca5Var3;
                this.d = c91Var;
                this.e = it;
                this.h = (byte) 2;
                if (j42Var.invoke(c91Var, this) == c31Var) {
                    break;
                }
            }
            ca5Var2 = ca5Var3;
            z95Var = z95Var2;
            fy3Var = dy3Var;
            ir5Var.d = null;
            this.a = z95Var;
            this.b = ca5Var2;
            this.c = fy3Var;
            this.d = null;
            this.e = null;
            this.h = (byte) 3;
            fy3Var2 = (fy3) fy3Var;
            if (fy3Var2.c(this) != c31Var) {
                ca5Var4 = ca5Var2;
                z95Var3 = z95Var;
                obj2 = fy3Var2;
                z95Var3.a = true;
                ((fy3) obj2).e(null);
                Object obj52 = ca5Var4.a;
                if (obj52 == null) {
                }
                yv5 b22 = z91Var.b();
                this.a = obj52;
                this.b = null;
                this.c = null;
                this.f = hashCode;
                this.h = (byte) 4;
                a = b22.a();
                if (a != c31Var) {
                }
            }
            return c31Var;
        }
        ca5Var = (ca5) this.d;
        ca5Var2 = (ca5) this.c;
        z95Var = (z95) this.b;
        fy3Var = (dy3) this.a;
        a09.b(obj);
        ca5Var.a = ((u71) obj).b;
        c91 c91Var2 = new c91(fy3Var, z95Var, ca5Var2, z91Var);
        List list = (List) ir5Var.d;
        if (list != null) {
            it = list.iterator();
            dy3Var = fy3Var;
            z95Var2 = z95Var;
            ca5Var3 = ca5Var2;
            c91Var = c91Var2;
            while (it.hasNext()) {
            }
            ca5Var2 = ca5Var3;
            z95Var = z95Var2;
            fy3Var = dy3Var;
        }
        ir5Var.d = null;
        this.a = z95Var;
        this.b = ca5Var2;
        this.c = fy3Var;
        this.d = null;
        this.e = null;
        this.h = (byte) 3;
        fy3Var2 = (fy3) fy3Var;
        if (fy3Var2.c(this) != c31Var) {
        }
        return c31Var;
    }
}
