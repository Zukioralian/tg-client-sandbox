package org.telegram.ui.Opexgram;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

public final class ji7 extends AbstractSet {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jx0 b;

    public /* synthetic */ ji7(jx0 jx0Var, byte b) {
        this.a = b;
        this.b = jx0Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        byte b = this.a;
        jx0 jx0Var = this.b;
        switch (b) {
            case 0:
                jx0Var.clear();
                break;
            default:
                jx0Var.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.a;
        jx0 jx0Var = this.b;
        switch (b) {
            case 0:
                Map m = jx0Var.m();
                if (m != null) {
                    return m.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int w = jx0Var.w(entry.getKey());
                    if (w != -1) {
                        Object[] objArr = jx0Var.e;
                        objArr.getClass();
                        if (n99.a(objArr[w], entry.getValue())) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return jx0Var.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.a;
        jx0 jx0Var = this.b;
        switch (b) {
            case 0:
                Map m = jx0Var.m();
                return m != null ? m.entrySet().iterator() : new zh7(jx0Var, (byte) 1);
            default:
                Map m2 = jx0Var.m();
                return m2 != null ? m2.keySet().iterator() : new zh7(jx0Var, (byte) 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        byte b = this.a;
        jx0 jx0Var = this.b;
        switch (b) {
            case 0:
                Map m = jx0Var.m();
                if (m == null) {
                    if (obj instanceof Map.Entry) {
                        Map.Entry entry = (Map.Entry) obj;
                        if (!jx0Var.s()) {
                            int v = jx0Var.v();
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            Object obj2 = jx0Var.b;
                            obj2.getClass();
                            int[] iArr = jx0Var.c;
                            iArr.getClass();
                            Object[] objArr = jx0Var.d;
                            objArr.getClass();
                            Object[] objArr2 = jx0Var.e;
                            objArr2.getClass();
                            int a = s49.a(key, value, v, obj2, iArr, objArr, objArr2);
                            if (a != -1) {
                                jx0Var.q(a, v);
                                jx0Var.h--;
                                jx0Var.f += 32;
                                break;
                            }
                        }
                    }
                    break;
                } else {
                    break;
                }
            default:
                Map m2 = jx0Var.m();
                if (m2 == null) {
                    if (jx0Var.y(obj) == jx0.t) {
                        break;
                    }
                } else {
                    break;
                }
                break;
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        byte b = this.a;
        jx0 jx0Var = this.b;
        switch (b) {
        }
        return jx0Var.size();
    }
}
