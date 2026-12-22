package org.telegram.ui.Opexgram;
import java.util.Map;

public final class zg7 extends j2 {
    public final Object b;
    public int c;
    public final /* synthetic */ jx0 d;

    public zg7(jx0 jx0Var, int i) {
        super((byte) 2, false);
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
            if (j79.a(obj, objArr[i2])) {
                return;
            }
        }
        Object obj2 = jx0.r;
        this.c = jx0Var.r(obj);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.b;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        jx0 jx0Var = this.d;
        Map l = jx0Var.l();
        if (l != null) {
            return l.get(this.b);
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
        Map l = jx0Var.l();
        Object obj2 = this.b;
        if (l != null) {
            return l.put(obj2, obj);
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
        objArr[i] = obj;
        return obj3;
    }
}
