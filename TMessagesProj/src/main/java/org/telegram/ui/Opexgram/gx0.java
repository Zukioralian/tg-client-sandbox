package org.telegram.ui.Opexgram;
import java.util.Objects;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

public final class gx0 extends AbstractSet {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jx0 b;

    public /* synthetic */ gx0(jx0 jx0Var, byte b) {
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
                Map c = jx0Var.c();
                if (c != null) {
                    return c.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int e = jx0Var.e(entry.getKey());
                    if (e != -1 && nx8.a(jx0Var.k(e), entry.getValue())) {
                        return true;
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
                Map c = jx0Var.c();
                return c != null ? c.entrySet().iterator() : new fx0(jx0Var, (byte) 1);
            default:
                Map c2 = jx0Var.c();
                return c2 != null ? c2.keySet().iterator() : new fx0(jx0Var, (byte) 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        byte b = this.a;
        jx0 jx0Var = this.b;
        switch (b) {
            case 0:
                Map c = jx0Var.c();
                if (c == null) {
                    if (obj instanceof Map.Entry) {
                        Map.Entry entry = (Map.Entry) obj;
                        if (!jx0Var.h()) {
                            int d = jx0Var.d();
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            Object obj2 = jx0Var.b;
                            Objects.requireNonNull(obj2);
                            int[] iArr = jx0Var.c;
                            Objects.requireNonNull(iArr);
                            Object[] objArr = jx0Var.d;
                            Objects.requireNonNull(objArr);
                            Object[] objArr2 = jx0Var.e;
                            Objects.requireNonNull(objArr2);
                            int c2 = e08.c(key, value, d, obj2, iArr, objArr, objArr2);
                            if (c2 != -1) {
                                jx0Var.g(c2, d);
                                jx0Var.h--;
                                jx0Var.f += 32;
                                break;
                            }
                        }
                    }
                } else {
                    break;
                }
                break;
            default:
                Map c3 = jx0Var.c();
                if (c3 == null) {
                    if (jx0Var.i(obj) != jx0.r) {
                        break;
                    }
                } else {
                    break;
                }
                break;
        }
        return true;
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
