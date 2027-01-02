package org.telegram.ui.Opexgram;
import java.util.Objects;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

public final class dw2 extends AbstractSet {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fw2 b;

    public /* synthetic */ dw2(fw2 fw2Var, byte b) {
        this.a = b;
        this.b = fw2Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        byte b = this.a;
        fw2 fw2Var = this.b;
        switch (b) {
            case 0:
                fw2Var.clear();
                break;
            default:
                fw2Var.clear();
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0031 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean contains(Object obj) {
        ew2 a = null;
        byte b = this.a;
        fw2 fw2Var = this.b;
        switch (b) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                ew2 ew2Var = null;
                if (key != null) {
                    try {
                        a = fw2Var.a(key, false);
                    } catch (ClassCastException unused) {
                    }
                    if (a != null && Objects.equals(a.l, entry.getValue())) {
                        ew2Var = a;
                    }
                    return ew2Var == null;
                }
                a = null;
                if (a != null) {
                    ew2Var = a;
                }
                if (ew2Var == null) {
                }
            default:
                return fw2Var.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.a;
        fw2 fw2Var = this.b;
        switch (b) {
            case 0:
                return new cw2(fw2Var, (byte) 0);
            default:
                return new cw2(fw2Var, (byte) 1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x003c  */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean remove(Object obj) {
        ew2 a = null;
        byte b = this.a;
        ew2 ew2Var = null;
        fw2 fw2Var = this.b;
        switch (b) {
            case 0:
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    Object key = entry.getKey();
                    if (key != null) {
                        try {
                            a = fw2Var.a(key, false);
                        } catch (ClassCastException unused) {
                        }
                        if (a != null && Objects.equals(a.l, entry.getValue())) {
                            ew2Var = a;
                        }
                        if (ew2Var == null) {
                            fw2Var.c(ew2Var, true);
                            break;
                        }
                    }
                    a = null;
                    if (a != null) {
                        ew2Var = a;
                    }
                    if (ew2Var == null) {
                    }
                }
                break;
            default:
                if (obj != null) {
                    try {
                        ew2Var = fw2Var.a(obj, false);
                    } catch (ClassCastException unused2) {
                    }
                }
                if (ew2Var != null) {
                    fw2Var.c(ew2Var, true);
                }
                if (ew2Var != null) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        byte b = this.a;
        fw2 fw2Var = this.b;
        switch (b) {
        }
        return fw2Var.d;
    }
}
