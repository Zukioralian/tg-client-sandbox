package org.telegram.ui.Opexgram;
import java.util.Objects;
import java.util.Map;

public final class ix0 extends j2 {
    public final Object b;
    public int c;
    public final /* synthetic */ jx0 d;

    public ix0(jx0 jx0Var, int i) {
        super((byte) 0, false);
        this.d = jx0Var;
        Object obj = jx0.r;
        this.b = jx0Var.f(i);
        this.c = i;
    }

    public final void a() {
        int i = this.c;
        Object obj = this.b;
        jx0 jx0Var = this.d;
        if (i == -1 || i >= jx0Var.size() || !nx8.a(obj, jx0Var.f(this.c))) {
            Object obj2 = jx0.r;
            this.c = jx0Var.e(obj);
        }
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.b;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        jx0 jx0Var = this.d;
        Map c = jx0Var.c();
        if (c != null) {
            return c.get(this.b);
        }
        a();
        int i = this.c;
        if (i == -1) {
            return null;
        }
        return jx0Var.k(i);
    }

    @Override // j2, java.util.Map.Entry
    public final Object setValue(Object obj) {
        jx0 jx0Var = this.d;
        Map c = jx0Var.c();
        Object obj2 = this.b;
        if (c != null) {
            return c.put(obj2, obj);
        }
        a();
        int i = this.c;
        if (i == -1) {
            jx0Var.put(obj2, obj);
            return null;
        }
        Object k = jx0Var.k(i);
        int i2 = this.c;
        Object[] objArr = jx0Var.e;
        Objects.requireNonNull(objArr);
        objArr[i2] = obj;
        return k;
    }
}
