package org.telegram.ui.Opexgram;
import java.util.Map;
import java.io.Serializable;
import java.util.Arrays;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;

public abstract class ug7 implements Map, Serializable {
    public final /* synthetic */ byte a;
    public transient AbstractCollection b;
    public transient AbstractCollection c;
    public transient AbstractCollection d;

    public /* synthetic */ ug7(byte b) {
        this.a = b;
    }

    public static void a(java.util.Set entries) {
        int initialSize = entries != null ? entries.size() : 4;
        Object[] alternating = new Object[initialSize << 1];
        if (entries != null) {
            int expectedSize = entries.size() << 1;
            if (expectedSize > alternating.length) {
                alternating = Arrays.copyOf(alternating, a89.a(alternating.length, expectedSize));
            }
        }

        int size = 0;
        for (Object element : entries) {
            Map.Entry entry = (Map.Entry) element;
            Object key = entry.getKey();
            Object value = entry.getValue();
            int nextSize = size + 1;
            int requiredLength = nextSize << 1;
            if (requiredLength > alternating.length) {
                alternating = Arrays.copyOf(alternating, a89.a(alternating.length, requiredLength));
            }
            if (key == null) {
                f67.j("null key in entry: null=" + String.valueOf(value));
            }
            if (value == null) {
                f67.j("null value in entry: " + key.toString() + "=null");
            }
            int offset = size << 1;
            alternating[offset] = key;
            alternating[offset + 1] = value;
            size = nextSize;
        }

        if (size < 2) {
            if (size == 1) {
                alternating[0].getClass();
                alternating[1].getClass();
            }
            return;
        }

        int tableSize = ke8.y(size);
        o79.b(size, tableSize);
        int mask = tableSize - 1;
        Object duplicateKey = null;
        Object duplicateValue = null;
        Object originalValue = null;

        if (tableSize <= 128) {
            byte[] table = new byte[tableSize];
            Arrays.fill(table, (byte) -1);
            for (int i = 0; i < size; i++) {
                Object key = alternating[i << 1];
                Object value = alternating[(i << 1) ^ 1];
                int slot = z79.a(key.hashCode()) & mask;
                while (true) {
                    int index = table[slot] & 0xff;
                    if (index == 0xff) {
                        table[slot] = (byte) (i << 1);
                        break;
                    }
                    if (key.equals(alternating[index])) {
                        duplicateKey = key;
                        duplicateValue = value;
                        originalValue = alternating[index ^ 1];
                        alternating[index ^ 1] = value;
                        break;
                    }
                    slot++;
                }
            }
        } else if (tableSize <= 0x8000) {
            short[] table = new short[tableSize];
            Arrays.fill(table, (short) -1);
            for (int i = 0; i < size; i++) {
                Object key = alternating[i << 1];
                Object value = alternating[(i << 1) ^ 1];
                int slot = z79.a(key.hashCode()) & mask;
                while (true) {
                    int index = table[slot] & 0xffff;
                    if (index == 0xffff) {
                        table[slot] = (short) (i << 1);
                        break;
                    }
                    if (key.equals(alternating[index])) {
                        duplicateKey = key;
                        duplicateValue = value;
                        originalValue = alternating[index ^ 1];
                        alternating[index ^ 1] = value;
                        break;
                    }
                    slot++;
                }
            }
        } else {
            int[] table = new int[tableSize];
            Arrays.fill(table, -1);
            for (int i = 0; i < size; i++) {
                Object key = alternating[i << 1];
                Object value = alternating[(i << 1) ^ 1];
                int slot = z79.a(key.hashCode()) & mask;
                while (true) {
                    int index = table[slot];
                    if (index == -1) {
                        table[slot] = i << 1;
                        break;
                    }
                    if (key.equals(alternating[index])) {
                        duplicateKey = key;
                        duplicateValue = value;
                        originalValue = alternating[index ^ 1];
                        alternating[index ^ 1] = value;
                        break;
                    }
                    slot++;
                }
            }
        }

        if (duplicateKey != null) {
            throw new IllegalArgumentException("Multiple entries with same key: "
                    + duplicateKey + "=" + duplicateValue + " and "
                    + duplicateKey + "=" + originalValue);
        }
    }

    @Override // java.util.Map
    public final void clear() {
        switch (this.a) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            case 2:
                throw new UnsupportedOperationException();
            case 3:
                throw new UnsupportedOperationException();
            case 4:
                throw new UnsupportedOperationException();
            case 5:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }




    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        switch (this.a) {
            case 0:
                if (get(obj) != null) {
                }
                break;
            case 1:
                if (get(obj) != null) {
                }
                break;
            case 2:
                if (get(obj) != null) {
                }
                break;
            case 3:
                if (get(obj) != null) {
                }
                break;
            case 4:
                if (get(obj) != null) {
                }
                break;
            case 5:
                if (get(obj) != null) {
                }
                break;
            default:
                if (get(obj) != null) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        switch (this.a) {
            case 0:
                hi7 hi7Var = (hi7) this.d;
                if (hi7Var == null) {
                    ki7 ki7Var = (ki7) this;
                    hi7 hi7Var2 = new hi7(1, ki7Var.h, ki7Var.f);
                    this.d = hi7Var2;
                    hi7Var = hi7Var2;
                }
                return hi7Var.contains(obj);
            case 1:
                vn7 vn7Var = (vn7) this.d;
                if (vn7Var == null) {
                    vn7 vn7Var2 = new vn7(1, ((yn7) this).e);
                    this.d = vn7Var2;
                    vn7Var = vn7Var2;
                }
                return vn7Var.contains(obj);
            case 2:
                np7 np7Var = (np7) this.d;
                if (np7Var == null) {
                    np7 np7Var2 = new np7(1, ((tp7) this).e);
                    this.d = np7Var2;
                    np7Var = np7Var2;
                }
                return np7Var.contains(obj);
            case 3:
                yr7 yr7Var = (yr7) this.d;
                if (yr7Var == null) {
                    es7 es7Var = (es7) this;
                    yr7 yr7Var2 = new yr7(1, es7Var.h, es7Var.f);
                    this.d = yr7Var2;
                    yr7Var = yr7Var2;
                }
                return yr7Var.contains(obj);
            case 4:
                ng8 ng8Var = (ng8) this.d;
                if (ng8Var == null) {
                    tg8 tg8Var = (tg8) this;
                    ng8 ng8Var2 = new ng8(1, tg8Var.h, tg8Var.f);
                    this.d = ng8Var2;
                    ng8Var = ng8Var2;
                }
                return ng8Var.contains(obj);
            case 5:
                tr9 tr9Var = (tr9) this.d;
                if (tr9Var == null) {
                    tr9 tr9Var2 = new tr9(1, ((bs9) this).e);
                    this.d = tr9Var2;
                    tr9Var = tr9Var2;
                }
                return tr9Var.contains(obj);
            default:
                jf7 jf7Var = (jf7) this.d;
                if (jf7Var == null) {
                    jf7 jf7Var2 = new jf7(1, ((sf7) this).e);
                    this.d = jf7Var2;
                    jf7Var = jf7Var2;
                }
                return jf7Var.contains(obj);
        }
    }

    @Override // java.util.Map
    public final Set entrySet() {
        switch (this.a) {
            case 0:
                bi7 bi7Var = (bi7) this.b;
                if (bi7Var != null) {
                    return bi7Var;
                }
                ki7 ki7Var = (ki7) this;
                bi7 bi7Var2 = new bi7(ki7Var, ki7Var.f, ki7Var.h);
                this.b = bi7Var2;
                return bi7Var2;
            case 1:
                on7 on7Var = (on7) this.b;
                if (on7Var != null) {
                    return on7Var;
                }
                yn7 yn7Var = (yn7) this;
                on7 on7Var2 = new on7(yn7Var, yn7Var.e);
                this.b = on7Var2;
                return on7Var2;
            case 2:
                ep7 ep7Var = (ep7) this.b;
                if (ep7Var != null) {
                    return ep7Var;
                }
                tp7 tp7Var = (tp7) this;
                ep7 ep7Var2 = new ep7(tp7Var, tp7Var.e);
                this.b = ep7Var2;
                return ep7Var2;
            case 3:
                pr7 pr7Var = (pr7) this.b;
                if (pr7Var != null) {
                    return pr7Var;
                }
                es7 es7Var = (es7) this;
                pr7 pr7Var2 = new pr7(es7Var, es7Var.f, es7Var.h);
                this.b = pr7Var2;
                return pr7Var2;
            case 4:
                of8 of8Var = (of8) this.b;
                if (of8Var != null) {
                    return of8Var;
                }
                tg8 tg8Var = (tg8) this;
                of8 of8Var2 = new of8(tg8Var, tg8Var.f, tg8Var.h);
                this.b = of8Var2;
                return of8Var2;
            case 5:
                wq9 wq9Var = (wq9) this.b;
                if (wq9Var != null) {
                    return wq9Var;
                }
                bs9 bs9Var = (bs9) this;
                wq9 wq9Var2 = new wq9(bs9Var, bs9Var.e);
                this.b = wq9Var2;
                return wq9Var2;
            default:
                te7 te7Var = (te7) this.b;
                if (te7Var != null) {
                    return te7Var;
                }
                sf7 sf7Var = (sf7) this;
                te7 te7Var2 = new te7(sf7Var, sf7Var.e);
                this.b = te7Var2;
                return te7Var2;
        }
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        switch (this.a) {
            case 0:
                if (this != obj) {
                    if (obj instanceof java.util.Map) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 1:
                if (this != obj) {
                    if (obj instanceof java.util.Map) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 2:
                if (this != obj) {
                    if (obj instanceof java.util.Map) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 3:
                if (this != obj) {
                    if (obj instanceof java.util.Map) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 4:
                if (this != obj) {
                    if (obj instanceof java.util.Map) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 5:
                if (this != obj) {
                    if (obj instanceof java.util.Map) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            default:
                if (this != obj) {
                    if (obj instanceof java.util.Map) {
                        break;
                    }
                } else {
                    break;
                }
                break;
        }
        return entrySet().equals(((java.util.Map) obj).entrySet());
    }


    @Override // java.util.Map
    public abstract Object get(Object obj);

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                Object obj3 = get(obj);
                return obj3 != null ? obj3 : obj2;
            case 1:
                Object obj4 = get(obj);
                return obj4 != null ? obj4 : obj2;
            case 2:
                Object obj5 = get(obj);
                return obj5 != null ? obj5 : obj2;
            case 3:
                Object obj6 = get(obj);
                return obj6 != null ? obj6 : obj2;
            case 4:
                Object obj7 = get(obj);
                return obj7 != null ? obj7 : obj2;
            case 5:
                Object obj8 = get(obj);
                return obj8 != null ? obj8 : obj2;
            default:
                Object obj9 = get(obj);
                return obj9 != null ? obj9 : obj2;
        }
    }

    @Override // java.util.Map
    public final int hashCode() {
        switch (this.a) {
            case 0:
                bi7 bi7Var = (bi7) this.b;
                if (bi7Var == null) {
                    ki7 ki7Var = (ki7) this;
                    bi7 bi7Var2 = new bi7(ki7Var, ki7Var.f, ki7Var.h);
                    this.b = bi7Var2;
                    bi7Var = bi7Var2;
                }
                Iterator it = bi7Var.iterator();
                int i = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    i += next != null ? next.hashCode() : 0;
                }
                return i;
            case 1:
                on7 on7Var = (on7) this.b;
                if (on7Var == null) {
                    yn7 yn7Var = (yn7) this;
                    on7 on7Var2 = new on7(yn7Var, yn7Var.e);
                    this.b = on7Var2;
                    on7Var = on7Var2;
                }
                Iterator it2 = on7Var.iterator();
                int i2 = 0;
                while (it2.hasNext()) {
                    Object next2 = it2.next();
                    i2 += next2 != null ? next2.hashCode() : 0;
                }
                return i2;
            case 2:
                ep7 ep7Var = (ep7) this.b;
                if (ep7Var == null) {
                    tp7 tp7Var = (tp7) this;
                    ep7 ep7Var2 = new ep7(tp7Var, tp7Var.e);
                    this.b = ep7Var2;
                    ep7Var = ep7Var2;
                }
                Iterator it3 = ep7Var.iterator();
                int i3 = 0;
                while (it3.hasNext()) {
                    Object next3 = it3.next();
                    i3 += next3 != null ? next3.hashCode() : 0;
                }
                return i3;
            case 3:
                pr7 pr7Var = (pr7) this.b;
                if (pr7Var == null) {
                    es7 es7Var = (es7) this;
                    pr7 pr7Var2 = new pr7(es7Var, es7Var.f, es7Var.h);
                    this.b = pr7Var2;
                    pr7Var = pr7Var2;
                }
                Iterator it4 = pr7Var.iterator();
                int i4 = 0;
                while (it4.hasNext()) {
                    Object next4 = it4.next();
                    i4 += next4 != null ? next4.hashCode() : 0;
                }
                return i4;
            case 4:
                of8 of8Var = (of8) this.b;
                if (of8Var == null) {
                    tg8 tg8Var = (tg8) this;
                    of8 of8Var2 = new of8(tg8Var, tg8Var.f, tg8Var.h);
                    this.b = of8Var2;
                    of8Var = of8Var2;
                }
                Iterator it5 = of8Var.iterator();
                int i5 = 0;
                while (it5.hasNext()) {
                    Object next5 = it5.next();
                    i5 += next5 != null ? next5.hashCode() : 0;
                }
                return i5;
            case 5:
                wq9 wq9Var = (wq9) this.b;
                if (wq9Var == null) {
                    bs9 bs9Var = (bs9) this;
                    wq9 wq9Var2 = new wq9(bs9Var, bs9Var.e);
                    this.b = wq9Var2;
                    wq9Var = wq9Var2;
                }
                Iterator it6 = wq9Var.iterator();
                int i6 = 0;
                while (it6.hasNext()) {
                    Object next6 = it6.next();
                    i6 += next6 != null ? next6.hashCode() : 0;
                }
                return i6;
            default:
                te7 te7Var = (te7) this.b;
                if (te7Var == null) {
                    sf7 sf7Var = (sf7) this;
                    te7 te7Var2 = new te7(sf7Var, sf7Var.e);
                    this.b = te7Var2;
                    te7Var = te7Var2;
                }
                Iterator it7 = te7Var.iterator();
                int i7 = 0;
                while (it7.hasNext()) {
                    Object next7 = it7.next();
                    i7 += next7 != null ? next7.hashCode() : 0;
                }
                return i7;
        }
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        switch (this.a) {
            case 0:
                if (((ki7) this).size() == 0) {
                }
                break;
            case 3:
                if (((es7) this).size() == 0) {
                }
                break;
            case 4:
                if (((tg8) this).size() == 0) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.Map
    public final Set keySet() {
        switch (this.a) {
            case 0:
                di7 di7Var = (di7) this.c;
                if (di7Var != null) {
                    return di7Var;
                }
                ki7 ki7Var = (ki7) this;
                di7 di7Var2 = new di7(ki7Var, new hi7(0, ki7Var.h, ki7Var.f));
                this.c = di7Var2;
                return di7Var2;
            case 1:
                sn7 sn7Var = (sn7) this.c;
                if (sn7Var != null) {
                    return sn7Var;
                }
                yn7 yn7Var = (yn7) this;
                sn7 sn7Var2 = new sn7(yn7Var, new vn7(0, yn7Var.e));
                this.c = sn7Var2;
                return sn7Var2;
            case 2:
                jp7 jp7Var = (jp7) this.c;
                if (jp7Var != null) {
                    return jp7Var;
                }
                tp7 tp7Var = (tp7) this;
                jp7 jp7Var2 = new jp7(tp7Var, new np7(0, tp7Var.e));
                this.c = jp7Var2;
                return jp7Var2;
            case 3:
                vr7 vr7Var = (vr7) this.c;
                if (vr7Var != null) {
                    return vr7Var;
                }
                es7 es7Var = (es7) this;
                vr7 vr7Var2 = new vr7(es7Var, new yr7(0, es7Var.h, es7Var.f));
                this.c = vr7Var2;
                return vr7Var2;
            case 4:
                hg8 hg8Var = (hg8) this.c;
                if (hg8Var != null) {
                    return hg8Var;
                }
                tg8 tg8Var = (tg8) this;
                hg8 hg8Var2 = new hg8(tg8Var, new ng8(0, tg8Var.h, tg8Var.f));
                this.c = hg8Var2;
                return hg8Var2;
            case 5:
                kr9 kr9Var = (kr9) this.c;
                if (kr9Var != null) {
                    return kr9Var;
                }
                bs9 bs9Var = (bs9) this;
                kr9 kr9Var2 = new kr9(bs9Var, new tr9(0, bs9Var.e));
                this.c = kr9Var2;
                return kr9Var2;
            default:
                hf7 hf7Var = (hf7) this.c;
                if (hf7Var != null) {
                    return hf7Var;
                }
                sf7 sf7Var = (sf7) this;
                hf7 hf7Var2 = new hf7(sf7Var, new jf7(0, sf7Var.e));
                this.c = hf7Var2;
                return hf7Var2;
        }
    }


    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            case 2:
                throw new UnsupportedOperationException();
            case 3:
                throw new UnsupportedOperationException();
            case 4:
                throw new UnsupportedOperationException();
            case 5:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final void putAll(java.util.Map map) {
        switch (this.a) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            case 2:
                throw new UnsupportedOperationException();
            case 3:
                throw new UnsupportedOperationException();
            case 4:
                throw new UnsupportedOperationException();
            case 5:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }


    @Override // java.util.Map
    public final Object remove(Object obj) {
        switch (this.a) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            case 2:
                throw new UnsupportedOperationException();
            case 3:
                throw new UnsupportedOperationException();
            case 4:
                throw new UnsupportedOperationException();
            case 5:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }



    public final String toString() {
        boolean z = true;
        switch (this.a) {
            case 0:
                int i = ((ki7) this).h;
                if (i < 0) {
                    bq2.j(rq5.o(i, "size cannot be negative but was: "));
                    return null;
                }
                StringBuilder sb = new StringBuilder((int) Math.min(i << 3, 1073741824L));
                sb.append('{');
                Iterator it = ((bi7) entrySet()).iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    if (!z) {
                        sb.append(", ");
                    }
                    sb.append(entry.getKey());
                    sb.append('=');
                    sb.append(entry.getValue());
                    z = false;
                }
                sb.append('}');
                return sb.toString();
            case 1:
                StringBuilder sb2 = new StringBuilder((int) 8);
                sb2.append('{');
                Iterator it2 = ((on7) entrySet()).iterator();
                while (it2.hasNext()) {
                    Map.Entry entry2 = (Map.Entry) it2.next();
                    if (!z) {
                        sb2.append(", ");
                    }
                    sb2.append(entry2.getKey());
                    sb2.append('=');
                    sb2.append(entry2.getValue());
                    z = false;
                }
                sb2.append('}');
                return sb2.toString();
            case 2:
                StringBuilder sb3 = new StringBuilder((int) 8);
                sb3.append('{');
                Iterator it3 = ((ep7) entrySet()).iterator();
                while (it3.hasNext()) {
                    Map.Entry entry3 = (Map.Entry) it3.next();
                    if (!z) {
                        sb3.append(", ");
                    }
                    sb3.append(entry3.getKey());
                    sb3.append('=');
                    sb3.append(entry3.getValue());
                    z = false;
                }
                sb3.append('}');
                return sb3.toString();
            case 3:
                int i2 = ((es7) this).h;
                if (i2 < 0) {
                    bq2.j(rq5.o(i2, "size cannot be negative but was: "));
                    return null;
                }
                StringBuilder sb4 = new StringBuilder((int) Math.min(i2 << 3, 1073741824L));
                sb4.append('{');
                Iterator it4 = ((pr7) entrySet()).iterator();
                while (it4.hasNext()) {
                    Map.Entry entry4 = (Map.Entry) it4.next();
                    if (!z) {
                        sb4.append(", ");
                    }
                    sb4.append(entry4.getKey());
                    sb4.append('=');
                    sb4.append(entry4.getValue());
                    z = false;
                }
                sb4.append('}');
                return sb4.toString();
            case 4:
                int i3 = ((tg8) this).h;
                if (i3 < 0) {
                    bq2.j(rq5.o(i3, "size cannot be negative but was: "));
                    return null;
                }
                StringBuilder sb5 = new StringBuilder((int) Math.min(i3 << 3, 1073741824L));
                sb5.append('{');
                Iterator it5 = ((of8) entrySet()).iterator();
                while (it5.hasNext()) {
                    Map.Entry entry5 = (Map.Entry) it5.next();
                    if (!z) {
                        sb5.append(", ");
                    }
                    sb5.append(entry5.getKey());
                    sb5.append('=');
                    sb5.append(entry5.getValue());
                    z = false;
                }
                sb5.append('}');
                return sb5.toString();
            case 5:
                StringBuilder sb6 = new StringBuilder((int) 8);
                sb6.append('{');
                Iterator it6 = ((wq9) entrySet()).iterator();
                while (it6.hasNext()) {
                    Map.Entry entry6 = (Map.Entry) it6.next();
                    if (!z) {
                        sb6.append(", ");
                    }
                    sb6.append(entry6.getKey());
                    sb6.append('=');
                    sb6.append(entry6.getValue());
                    z = false;
                }
                sb6.append('}');
                return sb6.toString();
            default:
                StringBuilder sb7 = new StringBuilder((int) 8);
                sb7.append('{');
                Iterator it7 = ((te7) entrySet()).iterator();
                while (it7.hasNext()) {
                    Map.Entry entry7 = (Map.Entry) it7.next();
                    if (!z) {
                        sb7.append(", ");
                    }
                    sb7.append(entry7.getKey());
                    sb7.append('=');
                    sb7.append(entry7.getValue());
                    z = false;
                }
                sb7.append('}');
                return sb7.toString();
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        switch (this.a) {
            case 0:
                hi7 hi7Var = (hi7) this.d;
                if (hi7Var != null) {
                    return hi7Var;
                }
                ki7 ki7Var = (ki7) this;
                hi7 hi7Var2 = new hi7(1, ki7Var.h, ki7Var.f);
                this.d = hi7Var2;
                return hi7Var2;
            case 1:
                vn7 vn7Var = (vn7) this.d;
                if (vn7Var != null) {
                    return vn7Var;
                }
                vn7 vn7Var2 = new vn7(1, ((yn7) this).e);
                this.d = vn7Var2;
                return vn7Var2;
            case 2:
                np7 np7Var = (np7) this.d;
                if (np7Var != null) {
                    return np7Var;
                }
                np7 np7Var2 = new np7(1, ((tp7) this).e);
                this.d = np7Var2;
                return np7Var2;
            case 3:
                yr7 yr7Var = (yr7) this.d;
                if (yr7Var != null) {
                    return yr7Var;
                }
                es7 es7Var = (es7) this;
                yr7 yr7Var2 = new yr7(1, es7Var.h, es7Var.f);
                this.d = yr7Var2;
                return yr7Var2;
            case 4:
                ng8 ng8Var = (ng8) this.d;
                if (ng8Var != null) {
                    return ng8Var;
                }
                tg8 tg8Var = (tg8) this;
                ng8 ng8Var2 = new ng8(1, tg8Var.h, tg8Var.f);
                this.d = ng8Var2;
                return ng8Var2;
            case 5:
                tr9 tr9Var = (tr9) this.d;
                if (tr9Var != null) {
                    return tr9Var;
                }
                tr9 tr9Var2 = new tr9(1, ((bs9) this).e);
                this.d = tr9Var2;
                return tr9Var2;
            default:
                jf7 jf7Var = (jf7) this.d;
                if (jf7Var != null) {
                    return jf7Var;
                }
                jf7 jf7Var2 = new jf7(1, ((sf7) this).e);
                this.d = jf7Var2;
                return jf7Var2;
        }
    }


}
