package org.telegram.ui.Opexgram;
import java.util.Collections;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

public final class k09 extends io8 implements y09, RandomAccess {
    public final ArrayList b;

    static {
        new k09(10).a = false;
    }

    public k09(int i) {
        this(new ArrayList(i));
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        g();
        this.b.add(i, (String) obj);
        modCount++;
    }

    @Override // io8, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        g();
        if (collection instanceof y09) {
            collection = ((y09) collection).zzd();
        }
        boolean addAll = this.b.addAll(i, collection);
        modCount++;
        return addAll;
    }

    @Override // io8, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        g();
        this.b.clear();
        modCount++;
    }

    @Override // y09
    public final Object d(int i) {
        return this.b.get(i);
    }

    @Override // y09
    public final void e(ms8 ms8Var) {
        g();
        this.b.add(ms8Var);
        modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        ArrayList arrayList = this.b;
        Object obj = arrayList.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (!(obj instanceof ms8)) {
            byte[] bArr = (byte[]) obj;
            String str = new String(bArr, ay8.a);
            if (ka9.a.c(0, bArr.length, bArr)) {
                arrayList.set(i, str);
            }
            return str;
        }
        ms8 ms8Var = (ms8) obj;
        String str2 = ms8Var.i() == 0 ? "" : new String(ms8Var.b, ms8Var.m(), ms8Var.i(), ay8.a);
        int m = ms8Var.m();
        if (ka9.a.c(m, ms8Var.i() + m, ms8Var.b)) {
            arrayList.set(i, str2);
        }
        return str2;
    }

    @Override // io8, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        g();
        Object remove = this.b.remove(i);
        modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (!(remove instanceof ms8)) {
            return new String((byte[]) remove, ay8.a);
        }
        ms8 ms8Var = (ms8) remove;
        return ms8Var.i() == 0 ? "" : new String(ms8Var.b, ms8Var.m(), ms8Var.i(), ay8.a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        g();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof ms8)) {
            return new String((byte[]) obj2, ay8.a);
        }
        ms8 ms8Var = (ms8) obj2;
        return ms8Var.i() == 0 ? "" : new String(ms8Var.b, ms8Var.m(), ms8Var.i(), ay8.a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    @Override // fz8
    public final fz8 zza(int i) {
        ArrayList arrayList = this.b;
        if (i < arrayList.size()) {
            eu4.f();
            return null;
        }
        ArrayList arrayList2 = new ArrayList(i);
        arrayList2.addAll(arrayList);
        return new k09(arrayList2);
    }

    @Override // y09
    public final List zzd() {
        return Collections.unmodifiableList(this.b);
    }

    @Override // y09
    public final y09 zze() {
        return this.a ? new m99(this) : this;
    }

    public k09(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override // io8, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
