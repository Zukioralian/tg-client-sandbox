package org.telegram.ui.Opexgram;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import java.util.function.UnaryOperator;

public abstract class sj2 extends mj2 implements List, RandomAccess {
    public static final qj2 b = new qj2(gb5.e, 0);

    public static gb5 o(int i, Object[] objArr) {
        return i == 0 ? gb5.e : new gb5(i, objArr);
    }

    public static pj2 p() {
        return new pj2(4);
    }

    public static sj2 q(Collection collection) {
        if (!(collection instanceof mj2)) {
            Object[] array = collection.toArray();
            mx8.a(array.length, array);
            return o(array.length, array);
        }
        sj2 g = ((mj2) collection).g();
        if (!g.m()) {
            return g;
        }
        Object[] array2 = g.toArray(mj2.a);
        return o(array2.length, array2);
    }

    public static gb5 r(Object[] objArr) {
        if (objArr.length == 0) {
            return gb5.e;
        }
        Object[] objArr2 = (Object[]) objArr.clone();
        mx8.a(objArr2.length, objArr2);
        return o(objArr2.length, objArr2);
    }

    public static gb5 t(Long l, Long l2, Long l3, Long l4, Long l5) {
        Object[] objArr = {l, l2, l3, l4, l5};
        mx8.a(5, objArr);
        return o(5, objArr);
    }

    public static gb5 u(Object obj) {
        Object[] objArr = {obj};
        mx8.a(1, objArr);
        return o(1, objArr);
    }

    public static gb5 v(Object obj, Object obj2) {
        Object[] objArr = {obj, obj2};
        mx8.a(2, objArr);
        return o(2, objArr);
    }

    public static gb5 w(Comparator comparator, List list) {
        List list2;
        comparator.getClass();
        if (list instanceof Collection) {
            list2 = list;
        } else {
            Iterator it = list.iterator();
            ArrayList arrayList = new ArrayList();
            it.getClass();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
            list2 = arrayList;
        }
        Object[] array = list2.toArray();
        mx8.a(array.length, array);
        Arrays.sort(array, comparator);
        return o(array.length, array);
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // mj2, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof List) {
                List list = (List) obj;
                int size = size();
                if (size == list.size()) {
                    if (!(list instanceof RandomAccess)) {
                        Iterator it = iterator();
                        Iterator it2 = list.iterator();
                        while (it.hasNext()) {
                            if (it2.hasNext() && nx8.a(it.next(), it2.next())) {
                            }
                        }
                        return !it2.hasNext();
                    }
                    for (int i = 0; i < size; i++) {
                        if (nx8.a(get(i), list.get(i))) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        int size = size();
        int i = 1;
        for (int i2 = 0; i2 < size; i2++) {
            i = ~(~(get(i2).hashCode() + (i * 31)));
        }
        return i;
    }

    @Override // mj2
    public int i(int i, Object[] objArr) {
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            objArr[i + i2] = get(i2);
        }
        return i + size;
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        int size = size();
        for (int i = 0; i < size; i++) {
            if (obj.equals(get(i))) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        for (int size = size() - 1; size >= 0; size--) {
            if (obj.equals(get(size))) {
                return size;
            }
        }
        return -1;
    }

    public ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // mj2
    /* renamed from: n */
    public final tr6 iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final /* synthetic */ void replaceAll(UnaryOperator unaryOperator) {
        List.super.replaceAll(unaryOperator);
    }

    @Override // java.util.List
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public final qj2 listIterator(int i) {
        wy8.m(i, size());
        return isEmpty() ? b : new qj2(this, i);
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final /* synthetic */ void sort(Comparator comparator) {
        List.super.sort(comparator);
    }

    @Override // java.util.List
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public sj2 subList(int i, int i2) {
        wy8.n(i, i2, size());
        int i3 = i2 - i;
        return i3 == size() ? this : i3 == 0 ? gb5.e : new rj2(this, i, i3);
    }

    @Override // mj2
    public final sj2 g() {
        return this;
    }
}
