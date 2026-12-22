package org.telegram.ui.Opexgram;
import java.util.Map;

public final class xi7 extends j2 {
    public final Object b;
    public int c;
    public final /* synthetic */ jx0 d;

    public xi7(jx0 jx0Var, int i) {
        super((byte) 1, false);
        this.d = jx0Var;
        Object[] objArr = jx0Var.d;
        objArr.getClass();
        this.b = objArr[i];
        this.c = i;
    }

    public final void a() {
        int i = this.c;
        Object obj = this.b;
        jx0 jx0Var = this.d;
        if (i != -1 && i < jx0Var.size()) {
            int i2 = this.c;
            Object[] objArr = jx0Var.d;
            objArr.getClass();
            if (n99.a(obj, objArr[i2])) {
                return;
            }
        }
        Object obj2 = jx0.r;
        this.c = jx0Var.w(obj);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.b;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        jx0 jx0Var = this.d;
        Map m = jx0Var.m();
        if (m != null) {
            return m.get(this.b);
        }
        a();
        int i = this.c;
        if (i == -1) {
            return null;
        }
        Object[] objArr = jx0Var.e;
        objArr.getClass();
        return objArr[i];
    }

    @Override // j2, java.util.Map.Entry
    public final Object setValue(Object obj) {
        jx0 jx0Var = this.d;
        Map m = jx0Var.m();
        Object obj2 = this.b;
        if (m != null) {
            return m.put(obj2, obj);
        }
        a();
        int i = this.c;
        if (i == -1) {
            jx0Var.put(obj2, obj);
            return null;
        }
        Object[] objArr = jx0Var.e;
        objArr.getClass();
        Object obj3 = objArr[i];
        int i2 = this.c;
        Object[] objArr2 = jx0Var.e;
        objArr2.getClass();
        objArr2[i2] = obj;
        return obj3;
    }
}
