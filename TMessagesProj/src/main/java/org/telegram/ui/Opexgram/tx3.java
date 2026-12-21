package org.telegram.ui.Opexgram;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class tx3 extends n2 {
    public final n2 e;
    public final j53 f;

    public tx3(n2 n2Var, j53 j53Var) {
        n2Var.getClass();
        this.e = n2Var;
        this.f = j53Var;
    }

    @Override // n2
    public final void b() {
        this.e.b();
    }

    @Override // n2
    public final Map d() {
        return new j63(this.e.a(), new hr2(this, (byte) 27));
    }

    @Override // n2
    public final Collection e() {
        return new m2(this, (byte) 0);
    }

    @Override // n2
    public final Set f() {
        return this.e.j();
    }

    @Override // n2
    public final Iterator h() {
        return new on2(this.e.g().iterator(), new g63(this.f));
    }

    @Override // n2
    public final Collection i(Object obj) {
        return ut8.b((List) this.e.i(obj), new e63(this.f, obj));
    }

    @Override // n2
    public final boolean k(Object obj, Object obj2) {
        return i(obj).remove(obj2);
    }

    @Override // n2
    public final int l() {
        return this.e.l();
    }
}
