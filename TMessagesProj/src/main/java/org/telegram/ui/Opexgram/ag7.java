package org.telegram.ui.Opexgram;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

public final class ag7 extends AbstractSet {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jx0 b;

    public /* synthetic */ ag7(jx0 jx0Var, byte b) {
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
                Map l = jx0Var.l();
                if (l != null) {
                    return l.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int r = jx0Var.r(entry.getKey());
                    if (r != -1) {
                        Object[] objArr = jx0Var.e;
                        objArr.getClass();
                        if (j79.a(objArr[r], entry.getValue())) {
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
                Map l = jx0Var.l();
                return l != null ? l.entrySet().iterator() : new kf7(jx0Var, (byte) 1);
            default:
                Map l2 = jx0Var.l();
                return l2 != null ? l2.keySet().iterator() : new kf7(jx0Var, (byte) 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        byte b = this.a;
        jx0 jx0Var = this.b;
        switch (b) {
            case 0:
                Map l = jx0Var.l();
                if (l == null) {
                    if (obj instanceof Map.Entry) {
                        Map.Entry entry = (Map.Entry) obj;
                        if (!jx0Var.o()) {
                            int p = jx0Var.p();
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
                            int a = o49.a(key, value, p, obj2, iArr, objArr, objArr2);
                            if (a != -1) {
                                jx0Var.n(a, p);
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
                Map l2 = jx0Var.l();
                if (l2 == null) {
                    if (jx0Var.u(obj) == jx0.s) {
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
