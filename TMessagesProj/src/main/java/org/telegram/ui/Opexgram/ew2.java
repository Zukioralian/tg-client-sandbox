package org.telegram.ui.Opexgram;
import java.util.Map;

public final class ew2 implements Map.Entry {
    public ew2 a;
    public ew2 b;
    public ew2 c;
    public ew2 d;
    public ew2 e;
    public final Object f;
    public final boolean h;
    public Object l;
    public int n;

    public ew2(boolean z, ew2 ew2Var, Object obj, ew2 ew2Var2, ew2 ew2Var3) {
        this.a = ew2Var;
        this.f = obj;
        this.h = z;
        this.n = 1;
        this.d = ew2Var2;
        this.e = ew2Var3;
        ew2Var3.d = this;
        ew2Var2.e = this;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = this.f;
            if (obj2 != null ? obj2.equals(entry.getKey()) : entry.getKey() == null) {
                Object obj3 = this.l;
                if (obj3 == null) {
                    if (entry.getValue() == null) {
                        return true;
                    }
                } else if (obj3.equals(entry.getValue())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.l;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object obj = this.f;
        int hashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.l;
        return hashCode ^ (obj2 != null ? obj2.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (obj == null && !this.h) {
            f67.j("value == null");
            return null;
        }
        Object obj2 = this.l;
        this.l = obj;
        return obj2;
    }

    public final String toString() {
        return this.f + "=" + this.l;
    }

    public ew2(boolean z) {
        this.f = null;
        this.h = z;
        this.e = this;
        this.d = this;
    }
}
