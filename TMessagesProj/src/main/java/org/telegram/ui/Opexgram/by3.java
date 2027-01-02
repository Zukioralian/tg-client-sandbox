package org.telegram.ui.Opexgram;
import java.util.Collections;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

public final class by3 {
    public final LinkedHashMap a;
    public final zd7 b;

    public by3(LinkedHashMap linkedHashMap, boolean z) {
        this.a = linkedHashMap;
        this.b = new zd7(z);
    }

    public final Map a() {
        gr4 gr4Var;
        Set<Map.Entry> entrySet = this.a.entrySet();
        int a = l63.a(qv0.c(entrySet));
        if (a < 16) {
            a = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(a);
        for (Map.Entry entry : entrySet) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr = (byte[]) value;
                gr4Var = new gr4(entry.getKey(), Arrays.copyOf(bArr, bArr.length));
            } else {
                gr4Var = new gr4(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(gr4Var.a, gr4Var.b);
        }
        Map unmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        unmodifiableMap.getClass();
        return unmodifiableMap;
    }

    public final void b() {
        if (((AtomicBoolean) this.b.a).get()) {
            le6.f("Do mutate preferences once returned to DataStore.");
        }
    }

    public final void c(pz4 pz4Var, Object obj) {
        pz4Var.getClass();
        d(pz4Var, obj);
    }

    public final void d(pz4 pz4Var, Object obj) {
        pz4Var.getClass();
        b();
        LinkedHashMap linkedHashMap = this.a;
        if (obj == null) {
            b();
            linkedHashMap.remove(pz4Var);
        } else if (obj instanceof Set) {
            Set unmodifiableSet = Collections.unmodifiableSet(ov0.l((Set) obj));
            unmodifiableSet.getClass();
            linkedHashMap.put(pz4Var, unmodifiableSet);
        } else if (!(obj instanceof byte[])) {
            linkedHashMap.put(pz4Var, obj);
        } else {
            byte[] bArr = (byte[]) obj;
            linkedHashMap.put(pz4Var, Arrays.copyOf(bArr, bArr.length));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[LOOP:0: B:10:0x0026->B:24:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean equals(Object obj) {
        boolean z = false;
        if (obj instanceof by3) {
            LinkedHashMap linkedHashMap = ((by3) obj).a;
            LinkedHashMap linkedHashMap2 = this.a;
            if (linkedHashMap != linkedHashMap2) {
                if (linkedHashMap.size() == linkedHashMap2.size()) {
                    if (!linkedHashMap.isEmpty()) {
                        for (Object __obj1 : linkedHashMap.entrySet()) {
                            Map.Entry entry = (Map.Entry) __obj1;
                            Object obj2 = linkedHashMap2.get(entry.getKey());
                            if (obj2 != null) {
                                Object value = entry.getValue();
                                if (!(value instanceof byte[])) {
                                    z = em2.a(value, obj2);
                                } else if ((obj2 instanceof byte[]) && Arrays.equals((byte[]) value, (byte[]) obj2)) {
                                    z = true;
                                }
                                if (z) {
                                }
                            }
                            z = false;
                            if (z) {
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        Iterator it = this.a.entrySet().iterator();
        int i = 0;
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            i += value instanceof byte[] ? Arrays.hashCode((byte[]) value) : value.hashCode();
        }
        return i;
    }

    public final String toString() {
        return ov0.e(this.a.entrySet(), ",\n", "{\n", "\n}", ov1.d, 24);
    }

    public /* synthetic */ by3(boolean z) {
        this(new LinkedHashMap(), z);
    }
}
