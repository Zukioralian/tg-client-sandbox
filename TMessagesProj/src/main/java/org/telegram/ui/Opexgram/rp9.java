package org.telegram.ui.Opexgram;
import java.util.Collections;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

public final class rp9 extends kn9 implements RandomAccess, tp9 {
    public final List b;

    static {
        new rp9();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rp9(int i) {
        super(true);
        ArrayList arrayList = new ArrayList(i);
        this.b = arrayList;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ void add(int i, Object obj) {
        g();
        this.b.add(i, (String) obj);
        modCount++;
    }

    @Override // kn9, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        g();
        if (collection instanceof tp9) {
            collection = ((tp9) collection).zzh();
        }
        boolean addAll = this.b.addAll(i, collection);
        modCount++;
        return addAll;
    }

    @Override // tp9
    public final Object b(int i) {
        return this.b.get(i);
    }

    @Override // kn9, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        g();
        this.b.clear();
        modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public final String get(int i) {
        String str;
        List list = this.b;
        Object obj = list.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (!(obj instanceof wn9)) {
            byte[] bArr = (byte[]) obj;
            String str2 = new String(bArr, ep9.a);
            wv3 wv3Var = ir9.a;
            int length = bArr.length;
            wv3Var.getClass();
            if (wv3.q(length, bArr)) {
                list.set(i, str2);
            }
            return str2;
        }
        wn9 wn9Var = (wn9) obj;
        Charset charset = ep9.a;
        if (wn9Var.j() == 0) {
            str = "";
        } else {
            str = new String(wn9Var.b, 0, wn9Var.j(), charset);
        }
        int j = wn9Var.j();
        byte[] bArr2 = wn9Var.b;
        ir9.a.getClass();
        if (wv3.q(j, bArr2)) {
            list.set(i, str);
        }
        return str;
    }

    @Override // kn9, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        g();
        Object remove = this.b.remove(i);
        modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (!(remove instanceof wn9)) {
            return new String((byte[]) remove, ep9.a);
        }
        wn9 wn9Var = (wn9) remove;
        Charset charset = ep9.a;
        if (wn9Var.j() == 0) {
            return "";
        }
        return new String(wn9Var.b, 0, wn9Var.j(), charset);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        g();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof wn9)) {
            return new String((byte[]) obj2, ep9.a);
        }
        wn9 wn9Var = (wn9) obj2;
        Charset charset = ep9.a;
        if (wn9Var.j() == 0) {
            return "";
        }
        return new String(wn9Var.b, 0, wn9Var.j(), charset);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    @Override // tp9
    public final tp9 zzd() {
        return this.a ? new er9(this) : this;
    }

    @Override // dp9
    public final dp9 zzg(int i) {
        List list = this.b;
        if (i < list.size()) {
            eu4.f();
            return null;
        }
        ArrayList arrayList = new ArrayList(i);
        arrayList.addAll(list);
        return new rp9(arrayList);
    }

    @Override // tp9
    public final List zzh() {
        return Collections.unmodifiableList(this.b);
    }

    public rp9(ArrayList arrayList) {
        super(true);
        this.b = arrayList;
    }

    public rp9() {
        super(false);
        this.b = Collections.EMPTY_LIST;
    }

    @Override // kn9, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
