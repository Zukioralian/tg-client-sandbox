package org.telegram.ui.Opexgram;
import java.util.Objects;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

public final class jx0 extends AbstractMap implements Serializable {
    public static final Object r = new Object();
    public static final Object s = new Object();
    public static final Object t = new Object();
    public final /* synthetic */ byte a;
    public transient Object b;
    public transient int[] c;
    public transient Object[] d;
    public transient Object[] e;
    public transient int f;
    public transient int h;
    public transient AbstractSet l;
    public transient AbstractSet n;
    public transient AbstractCollection p;

    public /* synthetic */ jx0(byte b) {
        this.a = b;
        this.f = 12;
    }

    public static jx0 a() {
        jx0 jx0Var = new jx0();
        jx0Var.f = 3;
        return jx0Var;
    }

    public static jx0 b(int i) {
        jx0 jx0Var = new jx0();
        wy8.f("Expected size must be >= 0", i >= 0);
        jx0Var.f = Math.min(Math.max(i, 1), 1073741823);
        return jx0Var;
    }

    public final Map c() {
        Object obj = this.b;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        switch (this.a) {
            case 0:
                if (!h()) {
                    this.f += 32;
                    Map c = c();
                    if (c == null) {
                        Object[] objArr = this.d;
                        Objects.requireNonNull(objArr);
                        Arrays.fill(objArr, 0, this.h, (Object) null);
                        Object[] objArr2 = this.e;
                        Objects.requireNonNull(objArr2);
                        Arrays.fill(objArr2, 0, this.h, (Object) null);
                        Object obj = this.b;
                        Objects.requireNonNull(obj);
                        if (obj instanceof byte[]) {
                            Arrays.fill((byte[]) obj, (byte) 0);
                        } else if (obj instanceof short[]) {
                            Arrays.fill((short[]) obj, (short) 0);
                        } else {
                            Arrays.fill((int[]) obj, 0);
                        }
                        int[] iArr = this.c;
                        Objects.requireNonNull(iArr);
                        Arrays.fill(iArr, 0, this.h, 0);
                        this.h = 0;
                        break;
                    } else {
                        this.f = Math.min(Math.max(size(), 3), 1073741823);
                        c.clear();
                        this.b = null;
                        this.h = 0;
                        break;
                    }
                }
                break;
            case 1:
                if (!o()) {
                    this.f += 32;
                    Map l = l();
                    if (l != null) {
                        this.f = Math.min(Math.max(size(), 3), 1073741823);
                        l.clear();
                        this.b = null;
                        this.h = 0;
                        break;
                    } else {
                        Object[] objArr3 = this.d;
                        objArr3.getClass();
                        Arrays.fill(objArr3, 0, this.h, (Object) null);
                        Object[] objArr4 = this.e;
                        objArr4.getClass();
                        Arrays.fill(objArr4, 0, this.h, (Object) null);
                        Object obj2 = this.b;
                        obj2.getClass();
                        if (obj2 instanceof byte[]) {
                            Arrays.fill((byte[]) obj2, (byte) 0);
                        } else if (obj2 instanceof short[]) {
                            Arrays.fill((short[]) obj2, (short) 0);
                        } else {
                            Arrays.fill((int[]) obj2, 0);
                        }
                        int[] iArr2 = this.c;
                        iArr2.getClass();
                        Arrays.fill(iArr2, 0, this.h, 0);
                        this.h = 0;
                        break;
                    }
                }
                break;
            default:
                if (!s()) {
                    this.f += 32;
                    Map m = m();
                    if (m == null) {
                        Object[] objArr5 = this.d;
                        objArr5.getClass();
                        Arrays.fill(objArr5, 0, this.h, (Object) null);
                        Object[] objArr6 = this.e;
                        objArr6.getClass();
                        Arrays.fill(objArr6, 0, this.h, (Object) null);
                        Object obj3 = this.b;
                        obj3.getClass();
                        if (obj3 instanceof byte[]) {
                            Arrays.fill((byte[]) obj3, (byte) 0);
                        } else if (obj3 instanceof short[]) {
                            Arrays.fill((short[]) obj3, (short) 0);
                        } else {
                            Arrays.fill((int[]) obj3, 0);
                        }
                        int[] iArr3 = this.c;
                        iArr3.getClass();
                        Arrays.fill(iArr3, 0, this.h, 0);
                        this.h = 0;
                        break;
                    } else {
                        this.f = Math.min(Math.max(size(), 3), 1073741823);
                        m.clear();
                        this.b = null;
                        this.h = 0;
                        break;
                    }
                }
                break;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        switch (this.a) {
            case 0:
                Map c = c();
                if (c == null) {
                    if (e(obj) == -1) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 1:
                Map l = l();
                if (l == null) {
                    if (r(obj) == -1) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            default:
                Map m = m();
                if (m == null) {
                    if (w(obj) == -1) {
                        break;
                    }
                } else {
                    break;
                }
                break;
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        switch (this.a) {
            case 0:
                Map c = c();
                if (c != null) {
                    return c.containsValue(obj);
                }
                for (int i = 0; i < this.h; i++) {
                    if (nx8.a(obj, k(i))) {
                        return true;
                    }
                }
                return false;
            case 1:
                Map l = l();
                if (l != null) {
                    return l.containsValue(obj);
                }
                for (int i2 = 0; i2 < this.h; i2++) {
                    Object[] objArr = this.e;
                    objArr.getClass();
                    if (j79.a(obj, objArr[i2])) {
                        return true;
                    }
                }
                return false;
            default:
                Map m = m();
                if (m != null) {
                    return m.containsValue(obj);
                }
                for (int i3 = 0; i3 < this.h; i3++) {
                    Object[] objArr2 = this.e;
                    objArr2.getClass();
                    if (n99.a(obj, objArr2[i3])) {
                        return true;
                    }
                }
                return false;
        }
    }

    public final int d() {
        return (1 << (this.f & 31)) - 1;
    }

    public final int e(Object obj) {
        if (h()) {
            return -1;
        }
        int b = yo8.b(obj);
        int d = d();
        Object obj2 = this.b;
        Objects.requireNonNull(obj2);
        int d2 = e08.d(b & d, obj2);
        if (d2 == 0) {
            return -1;
        }
        int i = ~d;
        int i2 = b & i;
        do {
            int i3 = d2 - 1;
            int[] iArr = this.c;
            Objects.requireNonNull(iArr);
            int i4 = iArr[i3];
            if ((i4 & i) == i2 && nx8.a(obj, f(i3))) {
                return i3;
            }
            d2 = i4 & d;
        } while (d2 != 0);
        return -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        byte b = 0;
        switch (this.a) {
            case 0:
                gx0 gx0Var = (gx0) this.n;
                if (gx0Var != null) {
                    return gx0Var;
                }
                gx0 gx0Var2 = new gx0(this, b);
                this.n = gx0Var2;
                return gx0Var2;
            case 1:
                ag7 ag7Var = (ag7) this.n;
                if (ag7Var != null) {
                    return ag7Var;
                }
                ag7 ag7Var2 = new ag7(this, b);
                this.n = ag7Var2;
                return ag7Var2;
            default:
                ji7 ji7Var = (ji7) this.n;
                if (ji7Var != null) {
                    return ji7Var;
                }
                ji7 ji7Var2 = new ji7(this, b);
                this.n = ji7Var2;
                return ji7Var2;
        }
    }

    public final Object f(int i) {
        Object[] objArr = this.d;
        Objects.requireNonNull(objArr);
        return objArr[i];
    }

    public final void g(int i, int i2) {
        Object obj = this.b;
        Objects.requireNonNull(obj);
        int[] iArr = this.c;
        Objects.requireNonNull(iArr);
        Object[] objArr = this.d;
        Objects.requireNonNull(objArr);
        Object[] objArr2 = this.e;
        Objects.requireNonNull(objArr2);
        int size = size();
        int i3 = size - 1;
        if (i >= i3) {
            objArr[i] = null;
            objArr2[i] = null;
            iArr[i] = 0;
            return;
        }
        Object obj2 = objArr[i3];
        objArr[i] = obj2;
        objArr2[i] = objArr2[i3];
        objArr[i3] = null;
        objArr2[i3] = null;
        iArr[i] = iArr[i3];
        iArr[i3] = 0;
        int b = yo8.b(obj2) & i2;
        int d = e08.d(b, obj);
        if (d == size) {
            e08.e(b, i + 1, obj);
            return;
        }
        while (true) {
            int i4 = d - 1;
            int i5 = iArr[i4];
            int i6 = i5 & i2;
            if (i6 == size) {
                iArr[i4] = e08.b(i5, i + 1, i2);
                return;
            }
            d = i6;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        switch (this.a) {
            case 0:
                Map c = c();
                if (c != null) {
                    return c.get(obj);
                }
                int e = e(obj);
                if (e != -1) {
                    return k(e);
                }
                return null;
            case 1:
                Map l = l();
                if (l != null) {
                    return l.get(obj);
                }
                int r2 = r(obj);
                if (r2 == -1) {
                    return null;
                }
                Object[] objArr = this.e;
                objArr.getClass();
                return objArr[r2];
            default:
                Map m = m();
                if (m != null) {
                    return m.get(obj);
                }
                int w = w(obj);
                if (w == -1) {
                    return null;
                }
                Object[] objArr2 = this.e;
                objArr2.getClass();
                return objArr2[w];
        }
    }

    public final boolean h() {
        return this.b == null;
    }

    public final Object i(Object obj) {
        if (!h()) {
            int d = d();
            Object obj2 = this.b;
            Objects.requireNonNull(obj2);
            int[] iArr = this.c;
            Objects.requireNonNull(iArr);
            Object[] objArr = this.d;
            Objects.requireNonNull(objArr);
            int c = e08.c(obj, null, d, obj2, iArr, objArr, null);
            if (c != -1) {
                Object k = k(c);
                g(c, d);
                this.h--;
                this.f += 32;
                return k;
            }
        }
        return r;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        switch (this.a) {
            case 0:
                if (size() == 0) {
                }
                break;
            case 1:
                if (size() == 0) {
                }
                break;
            default:
                if (size() == 0) {
                }
                break;
        }
        return false;
    }

    public final int j(int i, int i2, int i3, int i4) {
        Object a = e08.a(i2);
        int i5 = i2 - 1;
        if (i4 != 0) {
            e08.e(i3 & i5, i4 + 1, a);
        }
        Object obj = this.b;
        Objects.requireNonNull(obj);
        int[] iArr = this.c;
        Objects.requireNonNull(iArr);
        for (int i6 = 0; i6 <= i; i6++) {
            int d = e08.d(i6, obj);
            while (d != 0) {
                int i7 = d - 1;
                int i8 = iArr[i7];
                int i9 = ((~i) & i8) | i6;
                int i10 = i9 & i5;
                int d2 = e08.d(i10, a);
                e08.e(i10, d, a);
                iArr[i7] = e08.b(i9, d2, i5);
                d = i8 & i;
            }
        }
        this.b = a;
        this.f = e08.b(this.f, 32 - Integer.numberOfLeadingZeros(i5), 31);
        return i5;
    }

    public final Object k(int i) {
        Object[] objArr = this.e;
        Objects.requireNonNull(objArr);
        return objArr[i];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        byte b = 1;
        switch (this.a) {
            case 0:
                gx0 gx0Var = (gx0) this.l;
                if (gx0Var != null) {
                    return gx0Var;
                }
                gx0 gx0Var2 = new gx0(this, b);
                this.l = gx0Var2;
                return gx0Var2;
            case 1:
                ag7 ag7Var = (ag7) this.l;
                if (ag7Var != null) {
                    return ag7Var;
                }
                ag7 ag7Var2 = new ag7(this, b);
                this.l = ag7Var2;
                return ag7Var2;
            default:
                ji7 ji7Var = (ji7) this.l;
                if (ji7Var != null) {
                    return ji7Var;
                }
                ji7 ji7Var2 = new ji7(this, b);
                this.l = ji7Var2;
                return ji7Var2;
        }
    }

    public final Map l() {
        Object obj = this.b;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    public final Map m() {
        Object obj = this.b;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    public final void n(int i, int i2) {
        Object obj = this.b;
        obj.getClass();
        int[] iArr = this.c;
        iArr.getClass();
        Object[] objArr = this.d;
        objArr.getClass();
        Object[] objArr2 = this.e;
        objArr2.getClass();
        int size = size();
        int i3 = size - 1;
        if (i >= i3) {
            objArr[i] = null;
            objArr2[i] = null;
            iArr[i] = 0;
            return;
        }
        int i4 = i + 1;
        Object obj2 = objArr[i3];
        objArr[i] = obj2;
        objArr2[i] = objArr2[i3];
        objArr[i3] = null;
        objArr2[i3] = null;
        iArr[i] = iArr[i3];
        iArr[i3] = 0;
        int a = p49.a(obj2) & i2;
        int b = o49.b(a, obj);
        if (b == size) {
            o49.d(a, i4, obj);
            return;
        }
        while (true) {
            int i5 = b - 1;
            int i6 = iArr[i5];
            int i7 = i6 & i2;
            if (i7 == size) {
                iArr[i5] = (i6 & (~i2)) | (i4 & i2);
                return;
            }
            b = i7;
        }
    }

    public final boolean o() {
        return this.b == null;
    }

    public final int p() {
        return (1 << (this.f & 31)) - 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:132:0x028b, code lost:

        r15 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x0429, code lost:

        r15 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00f8, code lost:

        r15 = r17;
     */
    @Override // java.util.AbstractMap, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object put(Object obj, Object obj2) {
        int i;
        int i2;
        Object obj3;
        int i3;
        int min;
        int i4;
        int i5;
        int min2;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11 = 32;
        switch (this.a) {
            case 0:
                if (h()) {
                    wy8.o("Arrays already allocated", h());
                    int i12 = this.f;
                    i2 = 2;
                    int max = Math.max(i12 + 1, 2);
                    int highestOneBit = Integer.highestOneBit(max);
                    if (max <= ((int) (1.0d * highestOneBit)) || (highestOneBit = highestOneBit << 1) > 0) {
                        i4 = highestOneBit;
                        i = 4;
                    } else {
                        i = 4;
                        i4 = 1073741824;
                    }
                    int max2 = Math.max(i, i4);
                    this.b = e08.a(max2);
                    this.f = e08.b(this.f, 32 - Integer.numberOfLeadingZeros(max2 - 1), 31);
                    this.c = new int[i12];
                    this.d = new Object[i12];
                    this.e = new Object[i12];
                } else {
                    i = 4;
                    i2 = 2;
                }
                Map c = c();
                if (c != null) {
                    return c.put(obj, obj2);
                }
                int[] iArr = this.c;
                Objects.requireNonNull(iArr);
                Object[] objArr = this.d;
                Objects.requireNonNull(objArr);
                Object[] objArr2 = this.e;
                Objects.requireNonNull(objArr2);
                int i13 = this.h;
                int i14 = i13 + 1;
                int b = yo8.b(obj);
                int d = d();
                int i15 = b & d;
                Object obj4 = this.b;
                Objects.requireNonNull(obj4);
                int d2 = e08.d(i15, obj4);
                if (d2 == 0) {
                    if (i14 > d) {
                        d = j(d, (d + 1) * (d < 32 ? i : i2), b, i13);
                    } else {
                        Object obj5 = this.b;
                        Objects.requireNonNull(obj5);
                        e08.e(i15, i14, obj5);
                    }
                    obj3 = null;
                } else {
                    int i16 = ~d;
                    int i17 = b & i16;
                    int i18 = 0;
                    while (true) {
                        int i19 = d2 - 1;
                        int i20 = iArr[i19];
                        if ((i20 & i16) == i17 && nx8.a(obj, objArr[i19])) {
                            Object obj6 = objArr2[i19];
                            objArr2[i19] = obj2;
                            return obj6;
                        }
                        int i21 = i20 & d;
                        i18++;
                        if (i21 != 0) {
                            d2 = i21;
                        } else if (i18 >= 9) {
                            LinkedHashMap linkedHashMap = new LinkedHashMap(d() + 1, 1.0f);
                            if (!isEmpty()) {
                                i3 = 0;
                                while (i3 >= 0) {
                                    linkedHashMap.put(f(i3), k(i3));
                                    i3++;
                                    if (i3 >= this.h) {
                                    }
                                }
                                this.b = linkedHashMap;
                                this.c = null;
                                this.d = null;
                                this.e = null;
                                this.f += 32;
                                return linkedHashMap.put(obj, obj2);
                            }
                            i3 = -1;
                        } else {
                            obj3 = null;
                            if (i14 > d) {
                                d = j(d, (d + 1) * (d < 32 ? 4 : 2), b, i13);
                            } else {
                                iArr[i19] = e08.b(i20, i14, d);
                            }
                        }
                    }
                }
                int[] iArr2 = this.c;
                Objects.requireNonNull(iArr2);
                int length = iArr2.length;
                if (i14 > length && (min = Math.min(1073741823, (Math.max(1, length >>> 1) + length) | 1)) != length) {
                    int[] iArr3 = this.c;
                    Objects.requireNonNull(iArr3);
                    this.c = Arrays.copyOf(iArr3, min);
                    Object[] objArr3 = this.d;
                    Objects.requireNonNull(objArr3);
                    this.d = Arrays.copyOf(objArr3, min);
                    Object[] objArr4 = this.e;
                    Objects.requireNonNull(objArr4);
                    this.e = Arrays.copyOf(objArr4, min);
                }
                int b2 = e08.b(b, 0, d);
                int[] iArr4 = this.c;
                Objects.requireNonNull(iArr4);
                iArr4[i13] = b2;
                Object[] objArr5 = this.d;
                Objects.requireNonNull(objArr5);
                objArr5[i13] = obj;
                Object[] objArr6 = this.e;
                Objects.requireNonNull(objArr6);
                objArr6[i13] = obj2;
                this.h = i14;
                this.f += 32;
                return obj3;
            case 1:
                if (o()) {
                    if (!o()) {
                        le6.f("Arrays already allocated");
                        return null;
                    }
                    int i22 = this.f;
                    int max3 = Math.max(i22 + 1, 2);
                    int highestOneBit2 = Integer.highestOneBit(max3);
                    if (max3 <= highestOneBit2 || (highestOneBit2 = highestOneBit2 << 1) > 0) {
                        i6 = highestOneBit2;
                        i7 = 4;
                    } else {
                        i7 = 4;
                        i6 = 1073741824;
                    }
                    int max4 = Math.max(i7, i6);
                    this.b = o49.c(max4);
                    this.f = (this.f & (-32)) | ((32 - Integer.numberOfLeadingZeros(max4 - 1)) & 31);
                    this.c = new int[i22];
                    this.d = new Object[i22];
                    this.e = new Object[i22];
                }
                Map l = l();
                if (l != null) {
                    return l.put(obj, obj2);
                }
                int[] iArr5 = this.c;
                iArr5.getClass();
                Object[] objArr7 = this.d;
                objArr7.getClass();
                Object[] objArr8 = this.e;
                objArr8.getClass();
                int i23 = this.h;
                int i24 = i23 + 1;
                int a = p49.a(obj);
                int p = p();
                int i25 = a & p;
                Object obj7 = this.b;
                obj7.getClass();
                int b3 = o49.b(i25, obj7);
                if (b3 != 0) {
                    int i26 = ~p;
                    int i27 = a & i26;
                    int i28 = 0;
                    while (true) {
                        int i29 = b3 - 1;
                        int i30 = iArr5[i29];
                        int i31 = i30 & i26;
                        int i32 = i28;
                        if (i31 == i27 && j79.a(obj, objArr7[i29])) {
                            Object obj8 = objArr8[i29];
                            objArr8[i29] = obj2;
                            return obj8;
                        }
                        int i33 = i30 & p;
                        int i34 = i32 + 1;
                        if (i33 != 0) {
                            i28 = i34;
                            b3 = i33;
                        } else if (i34 >= 9) {
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap(p() + 1, 1.0f);
                            if (!isEmpty()) {
                                i5 = 0;
                                while (i5 >= 0) {
                                    Object[] objArr9 = this.d;
                                    objArr9.getClass();
                                    Object obj9 = objArr9[i5];
                                    Object[] objArr10 = this.e;
                                    objArr10.getClass();
                                    linkedHashMap2.put(obj9, objArr10[i5]);
                                    i5++;
                                    if (i5 >= this.h) {
                                    }
                                }
                                this.b = linkedHashMap2;
                                this.c = null;
                                this.d = null;
                                this.e = null;
                                this.f += 32;
                                return linkedHashMap2.put(obj, obj2);
                            }
                            i5 = -1;
                        } else if (i24 > p) {
                            p = t(p, (p + 1) * (p < 32 ? 4 : 2), a, i23);
                        } else {
                            iArr5[i29] = i31 | (i24 & p);
                        }
                    }
                } else if (i24 > p) {
                    p = t(p, (p + 1) * (p < 32 ? 4 : 2), a, i23);
                } else {
                    Object obj10 = this.b;
                    obj10.getClass();
                    o49.d(i25, i24, obj10);
                }
                int[] iArr6 = this.c;
                iArr6.getClass();
                int length2 = iArr6.length;
                if (i24 > length2 && (min2 = Math.min(1073741823, (Math.max(1, length2 >>> 1) + length2) | 1)) != length2) {
                    int[] iArr7 = this.c;
                    iArr7.getClass();
                    this.c = Arrays.copyOf(iArr7, min2);
                    Object[] objArr11 = this.d;
                    objArr11.getClass();
                    this.d = Arrays.copyOf(objArr11, min2);
                    Object[] objArr12 = this.e;
                    objArr12.getClass();
                    this.e = Arrays.copyOf(objArr12, min2);
                }
                int i35 = a & (~p);
                int[] iArr8 = this.c;
                iArr8.getClass();
                iArr8[i23] = i35;
                Object[] objArr13 = this.d;
                objArr13.getClass();
                objArr13[i23] = obj;
                Object[] objArr14 = this.e;
                objArr14.getClass();
                objArr14[i23] = obj2;
                this.h = i24;
                this.f += 32;
                return null;
            default:
                if (!s()) {
                    i8 = -1;
                } else {
                    if (!s()) {
                        le6.f("Arrays already allocated");
                        return null;
                    }
                    int i36 = this.f;
                    int max5 = Math.max(i36 + 1, 2);
                    i8 = -1;
                    int highestOneBit3 = Integer.highestOneBit(max5);
                    int max6 = Math.max(4, (max5 <= ((int) ((double) highestOneBit3)) || (highestOneBit3 = highestOneBit3 << 1) > 0) ? highestOneBit3 : 1073741824);
                    this.b = s49.c(max6);
                    this.f = (this.f & (-32)) | ((32 - Integer.numberOfLeadingZeros(max6 - 1)) & 31);
                    this.c = new int[i36];
                    this.d = new Object[i36];
                    this.e = new Object[i36];
                }
                Map m = m();
                if (m != null) {
                    return m.put(obj, obj2);
                }
                int[] iArr9 = this.c;
                iArr9.getClass();
                Object[] objArr15 = this.d;
                objArr15.getClass();
                Object[] objArr16 = this.e;
                objArr16.getClass();
                int i37 = this.h;
                int i38 = i37 + 1;
                int a2 = t49.a(obj);
                int v = v();
                int i39 = a2 & v;
                Object obj11 = this.b;
                obj11.getClass();
                int b4 = s49.b(i39, obj11);
                if (b4 == 0) {
                    if (i38 > v) {
                        v = x(v, (v + 1) * (v < 32 ? 4 : 2), a2, i37);
                    } else {
                        Object obj12 = this.b;
                        obj12.getClass();
                        s49.d(i39, i38, obj12);
                    }
                    i9 = 1;
                } else {
                    int i40 = ~v;
                    i9 = 1;
                    int i41 = a2 & i40;
                    int i42 = 0;
                    while (true) {
                        int i43 = b4 - 1;
                        int i44 = iArr9[i43];
                        int i45 = i11;
                        int i46 = i44 & i40;
                        if (i46 == i41 && n99.a(obj, objArr15[i43])) {
                            Object obj13 = objArr16[i43];
                            objArr16[i43] = obj2;
                            return obj13;
                        }
                        int i47 = i44 & v;
                        int[] iArr10 = iArr9;
                        int i48 = i42 + 1;
                        if (i47 != 0) {
                            i42 = i48;
                            b4 = i47;
                            iArr9 = iArr10;
                            i11 = 32;
                            i9 = 1;
                        } else if (i48 >= 9) {
                            LinkedHashMap linkedHashMap3 = new LinkedHashMap(v() + 1, 1.0f);
                            if (!isEmpty()) {
                                i10 = 0;
                                while (i10 >= 0) {
                                    Object[] objArr17 = this.d;
                                    objArr17.getClass();
                                    Object obj14 = objArr17[i10];
                                    Object[] objArr18 = this.e;
                                    objArr18.getClass();
                                    linkedHashMap3.put(obj14, objArr18[i10]);
                                    i10++;
                                    if (i10 >= this.h) {
                                    }
                                }
                                this.b = linkedHashMap3;
                                this.c = null;
                                this.d = null;
                                this.e = null;
                                this.f += 32;
                                return linkedHashMap3.put(obj, obj2);
                            }
                            i10 = i8;
                        } else if (i38 > v) {
                            v = x(v, (v + 1) * (v < i45 ? 4 : 2), a2, i37);
                        } else {
                            iArr10[i43] = i46 | (i38 & v);
                        }
                    }
                }
                int[] iArr11 = this.c;
                iArr11.getClass();
                int length3 = iArr11.length;
                if (i38 > length3) {
                    int i49 = i9;
                    int min3 = Math.min(1073741823, (Math.max(i49, length3 >>> 1) + length3) | i49);
                    if (min3 != length3) {
                        int[] iArr12 = this.c;
                        iArr12.getClass();
                        this.c = Arrays.copyOf(iArr12, min3);
                        Object[] objArr19 = this.d;
                        objArr19.getClass();
                        this.d = Arrays.copyOf(objArr19, min3);
                        Object[] objArr20 = this.e;
                        objArr20.getClass();
                        this.e = Arrays.copyOf(objArr20, min3);
                    }
                }
                int[] iArr13 = this.c;
                iArr13.getClass();
                iArr13[i37] = a2 & (~v);
                Object[] objArr21 = this.d;
                objArr21.getClass();
                objArr21[i37] = obj;
                Object[] objArr22 = this.e;
                objArr22.getClass();
                objArr22[i37] = obj2;
                this.h = i38;
                this.f += 32;
                return null;
        }
    }

    public final void q(int i, int i2) {
        Object obj = this.b;
        obj.getClass();
        int[] iArr = this.c;
        iArr.getClass();
        Object[] objArr = this.d;
        objArr.getClass();
        Object[] objArr2 = this.e;
        objArr2.getClass();
        int size = size();
        int i3 = size - 1;
        if (i >= i3) {
            objArr[i] = null;
            objArr2[i] = null;
            iArr[i] = 0;
            return;
        }
        Object obj2 = objArr[i3];
        objArr[i] = obj2;
        objArr2[i] = objArr2[i3];
        objArr[i3] = null;
        objArr2[i3] = null;
        iArr[i] = iArr[i3];
        iArr[i3] = 0;
        int a = t49.a(obj2) & i2;
        int b = s49.b(a, obj);
        if (b == size) {
            s49.d(a, i + 1, obj);
            return;
        }
        while (true) {
            int i4 = b - 1;
            int i5 = iArr[i4];
            int i6 = i5 & i2;
            if (i6 == size) {
                iArr[i4] = (i5 & (~i2)) | ((i + 1) & i2);
                return;
            }
            b = i6;
        }
    }

    public final int r(Object obj) {
        if (o()) {
            return -1;
        }
        int a = p49.a(obj);
        int p = p();
        Object obj2 = this.b;
        obj2.getClass();
        int b = o49.b(a & p, obj2);
        if (b != 0) {
            int i = ~p;
            int i2 = a & i;
            do {
                int i3 = b - 1;
                int[] iArr = this.c;
                iArr.getClass();
                int i4 = iArr[i3];
                if ((i4 & i) == i2) {
                    Object[] objArr = this.d;
                    objArr.getClass();
                    if (j79.a(obj, objArr[i3])) {
                        return i3;
                    }
                }
                b = i4 & p;
            } while (b != 0);
        }
        return -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        switch (this.a) {
            case 0:
                Map c = c();
                if (c != null) {
                    return c.remove(obj);
                }
                Object i = i(obj);
                if (i != r) {
                    return i;
                }
                return null;
            case 1:
                Map l = l();
                if (l != null) {
                    return l.remove(obj);
                }
                Object u = u(obj);
                if (u != s) {
                    return u;
                }
                return null;
            default:
                Map m = m();
                if (m != null) {
                    return m.remove(obj);
                }
                Object y = y(obj);
                if (y != t) {
                    return y;
                }
                return null;
        }
    }

    public final boolean s() {
        return this.b == null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        switch (this.a) {
            case 0:
                Map c = c();
                if (c == null) {
                    break;
                } else {
                    break;
                }
            case 1:
                Map l = l();
                if (l == null) {
                    break;
                } else {
                    break;
                }
            default:
                Map m = m();
                if (m == null) {
                    break;
                } else {
                    break;
                }
        }
        return this.h;
    }

    public final int t(int i, int i2, int i3, int i4) {
        int i5 = i2 - 1;
        Object c = o49.c(i2);
        if (i4 != 0) {
            o49.d(i3 & i5, i4 + 1, c);
        }
        Object obj = this.b;
        obj.getClass();
        int[] iArr = this.c;
        iArr.getClass();
        for (int i6 = 0; i6 <= i; i6++) {
            int b = o49.b(i6, obj);
            while (b != 0) {
                int i7 = b - 1;
                int i8 = iArr[i7];
                int i9 = ((~i) & i8) | i6;
                int i10 = i9 & i5;
                int b2 = o49.b(i10, c);
                o49.d(i10, b, c);
                iArr[i7] = (i9 & (~i5)) | (b2 & i5);
                b = i8 & i;
            }
        }
        this.b = c;
        this.f = (this.f & (-32)) | ((32 - Integer.numberOfLeadingZeros(i5)) & 31);
        return i5;
    }

    public final Object u(Object obj) {
        if (!o()) {
            int p = p();
            Object obj2 = this.b;
            obj2.getClass();
            int[] iArr = this.c;
            iArr.getClass();
            Object[] objArr = this.d;
            objArr.getClass();
            int a = o49.a(obj, null, p, obj2, iArr, objArr, null);
            if (a != -1) {
                Object[] objArr2 = this.e;
                objArr2.getClass();
                Object obj3 = objArr2[a];
                n(a, p);
                this.h--;
                this.f += 32;
                return obj3;
            }
        }
        return s;
    }

    public final int v() {
        return (1 << (this.f & 31)) - 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        switch (this.a) {
            case 0:
                m2 m2Var = (m2) this.p;
                if (m2Var != null) {
                    return m2Var;
                }
                m2 m2Var2 = new m2((Object) this, (byte) 2);
                this.p = m2Var2;
                return m2Var2;
            case 1:
                m2 m2Var3 = (m2) this.p;
                if (m2Var3 != null) {
                    return m2Var3;
                }
                m2 m2Var4 = new m2((Object) this, (byte) 4);
                this.p = m2Var4;
                return m2Var4;
            default:
                m2 m2Var5 = (m2) this.p;
                if (m2Var5 != null) {
                    return m2Var5;
                }
                m2 m2Var6 = new m2((Object) this, (byte) 5);
                this.p = m2Var6;
                return m2Var6;
        }
    }

    public final int w(Object obj) {
        if (s()) {
            return -1;
        }
        int a = t49.a(obj);
        int v = v();
        Object obj2 = this.b;
        obj2.getClass();
        int b = s49.b(a & v, obj2);
        if (b != 0) {
            int i = ~v;
            int i2 = a & i;
            do {
                int i3 = b - 1;
                int[] iArr = this.c;
                iArr.getClass();
                int i4 = iArr[i3];
                if ((i4 & i) == i2) {
                    Object[] objArr = this.d;
                    objArr.getClass();
                    if (n99.a(obj, objArr[i3])) {
                        return i3;
                    }
                }
                b = i4 & v;
            } while (b != 0);
        }
        return -1;
    }

    public final int x(int i, int i2, int i3, int i4) {
        Object c = s49.c(i2);
        int i5 = i2 - 1;
        if (i4 != 0) {
            s49.d(i3 & i5, i4 + 1, c);
        }
        Object obj = this.b;
        obj.getClass();
        int[] iArr = this.c;
        iArr.getClass();
        for (int i6 = 0; i6 <= i; i6++) {
            int b = s49.b(i6, obj);
            while (b != 0) {
                int i7 = b - 1;
                int i8 = iArr[i7];
                int i9 = ((~i) & i8) | i6;
                int i10 = i9 & i5;
                int b2 = s49.b(i10, c);
                s49.d(i10, b, c);
                iArr[i7] = (i9 & (~i5)) | (b2 & i5);
                b = i8 & i;
            }
        }
        this.b = c;
        this.f = (this.f & (-32)) | ((32 - Integer.numberOfLeadingZeros(i5)) & 31);
        return i5;
    }

    public final Object y(Object obj) {
        if (!s()) {
            int v = v();
            Object obj2 = this.b;
            obj2.getClass();
            int[] iArr = this.c;
            iArr.getClass();
            Object[] objArr = this.d;
            objArr.getClass();
            int a = s49.a(obj, null, v, obj2, iArr, objArr, null);
            if (a != -1) {
                Object[] objArr2 = this.e;
                objArr2.getClass();
                Object obj3 = objArr2[a];
                q(a, v);
                this.h--;
                this.f += 32;
                return obj3;
            }
        }
        return t;
    }

    public /* synthetic */ jx0() {
        this.a = (byte) 0;
    }
}
