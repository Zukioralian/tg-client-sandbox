package org.telegram.ui.Opexgram;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

public class i2 extends AbstractCollection implements List {
    public final /* synthetic */ byte a;
    public final Object b;
    public Collection c;
    public final Collection d;
    public final AbstractCollection e;
    public final /* synthetic */ Serializable f;
    public final /* synthetic */ Serializable h;

    public i2(yg7 yg7Var, Object obj, List list, i2 i2Var) {
        this.a = 1;
        this.h = yg7Var;
        this.f = yg7Var;
        this.b = obj;
        this.c = list;
        this.e = i2Var;
        this.d = i2Var == null ? null : i2Var.c;
    }

    public i2(sx3 owner, Object key, List list, i2 parent) {
        this.a = 0;
        this.h = owner;
        this.f = owner;
        this.b = key;
        this.c = list;
        this.e = parent;
        this.d = parent == null ? null : parent.c;
    }

    public i2(vr9 owner, Object key, List list, i2 parent) {
        this.a = 2;
        this.h = owner;
        this.f = owner;
        this.b = key;
        this.c = list;
        this.e = parent;
        this.d = parent == null ? null : parent.c;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        byte b = this.a;
        Serializable serializable = this.f;
        switch (b) {
            case 0:
                i();
                boolean isEmpty = this.c.isEmpty();
                boolean add = this.c.add(obj);
                if (add) {
                    ((sx3) serializable).f++;
                    if (isEmpty) {
                        g();
                    }
                }
                return add;
            case 1:
                zzb();
                boolean isEmpty2 = this.c.isEmpty();
                boolean add2 = this.c.add(obj);
                if (add2) {
                    ((yg7) serializable).d++;
                    if (isEmpty2) {
                        k();
                        return true;
                    }
                }
                return add2;
            default:
                zzb();
                boolean isEmpty3 = this.c.isEmpty();
                boolean add3 = this.c.add(obj);
                if (!add3 || !isEmpty3) {
                    return add3;
                }
                k();
                return true;
        }
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        byte b = this.a;
        Serializable serializable = this.h;
        boolean z = false;
        switch (b) {
            case 0:
                if (!collection.isEmpty()) {
                    int size = size();
                    z = ((List) this.c).addAll(i, collection);
                    if (z) {
                        ((sx3) serializable).f += this.c.size() - size;
                        if (size == 0) {
                            g();
                        }
                    }
                }
                return z;
            case 1:
                if (collection.isEmpty()) {
                    return false;
                }
                int size2 = size();
                boolean addAll = ((List) this.c).addAll(i, collection);
                if (addAll) {
                    ((yg7) serializable).d += this.c.size() - size2;
                    if (size2 == 0) {
                        k();
                        return true;
                    }
                }
                return addAll;
            default:
                if (collection.isEmpty()) {
                    return false;
                }
                int size3 = size();
                boolean addAll2 = ((List) this.c).addAll(i, collection);
                if (addAll2) {
                    this.c.size();
                    if (size3 == 0) {
                        k();
                        return true;
                    }
                }
                return addAll2;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        byte b = this.a;
        Serializable serializable = this.f;
        switch (b) {
            case 0:
                int size = size();
                if (size != 0) {
                    this.c.clear();
                    ((sx3) serializable).f -= size;
                    j();
                    break;
                }
                break;
            case 1:
                int size2 = size();
                if (size2 != 0) {
                    this.c.clear();
                    ((yg7) serializable).d -= size2;
                    l();
                    break;
                }
                break;
            default:
                if (size() != 0) {
                    this.c.clear();
                    l();
                    break;
                }
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        switch (this.a) {
            case 0:
                i();
                break;
            case 1:
                zzb();
                break;
            default:
                zzb();
                break;
        }
        return this.c.contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean containsAll(Collection collection) {
        switch (this.a) {
            case 0:
                i();
                break;
            case 1:
                zzb();
                break;
            default:
                zzb();
                break;
        }
        return this.c.containsAll(collection);
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        switch (this.a) {
            case 0:
                if (obj != this) {
                    i();
                    break;
                }
                break;
            case 1:
                if (obj != this) {
                    zzb();
                    break;
                }
                break;
            default:
                if (obj != this) {
                    zzb();
                    break;
                }
                break;
        }
        return this.c.equals(obj);
    }

    public final void g() {
        i2 i2Var = (i2) this.e;
        if (i2Var != null) {
            i2Var.g();
        } else {
            ((sx3) this.f).e.put(this.b, this.c);
        }
    }

    @Override // java.util.List
    public final Object get(int i) {
        switch (this.a) {
            case 0:
                i();
                break;
            case 1:
                zzb();
                break;
            default:
                zzb();
                break;
        }
        return ((List) this.c).get(i);
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        switch (this.a) {
            case 0:
                i();
                break;
            case 1:
                zzb();
                break;
            default:
                zzb();
                break;
        }
        return this.c.hashCode();
    }

    public final void i() {
        Collection collection;
        i2 i2Var = (i2) this.e;
        if (i2Var != null) {
            i2Var.i();
            if (i2Var.c != this.d) {
                za.c();
                return;
            }
            return;
        }
        if (!this.c.isEmpty() || (collection = (Collection) ((sx3) this.f).e.get(this.b)) == null) {
            return;
        }
        this.c = collection;
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        switch (this.a) {
            case 0:
                i();
                break;
            case 1:
                zzb();
                break;
            default:
                zzb();
                break;
        }
        return ((List) this.c).indexOf(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        switch (this.a) {
            case 0:
                i();
                return new z1(this);
            case 1:
                zzb();
                return new z1(this, (byte) 0);
            default:
                zzb();
                return new z1(this, (char) 0);
        }
    }

    public final void j() {
        i2 i2Var = (i2) this.e;
        if (i2Var != null) {
            i2Var.j();
        } else if (this.c.isEmpty()) {
            ((sx3) this.f).e.remove(this.b);
        }
    }

    public final void k() {
        byte b = this.a;
        Object obj = this.b;
        Serializable serializable = this.f;
        AbstractCollection abstractCollection = this.e;
        switch (b) {
            case 1:
                i2 i2Var = (i2) abstractCollection;
                if (i2Var == null) {
                    ((yg7) serializable).c.put(obj, this.c);
                    break;
                } else {
                    i2Var.k();
                    break;
                }
            default:
                i2 i2Var2 = (i2) abstractCollection;
                if (i2Var2 == null) {
                    ((vr9) serializable).c.put(obj, this.c);
                    break;
                } else {
                    i2Var2.k();
                    break;
                }
        }
    }

    public final void l() {
        byte b = this.a;
        Object obj = this.b;
        Serializable serializable = this.f;
        AbstractCollection abstractCollection = this.e;
        switch (b) {
            case 1:
                i2 i2Var = (i2) abstractCollection;
                if (i2Var == null) {
                    if (this.c.isEmpty()) {
                        ((yg7) serializable).c.remove(obj);
                        break;
                    }
                } else {
                    i2Var.l();
                    break;
                }
                break;
            default:
                i2 i2Var2 = (i2) abstractCollection;
                if (i2Var2 == null) {
                    if (this.c.isEmpty()) {
                        ((vr9) serializable).c.remove(obj);
                        break;
                    }
                } else {
                    i2Var2.l();
                    break;
                }
                break;
        }
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        switch (this.a) {
            case 0:
                i();
                break;
            case 1:
                zzb();
                break;
            default:
                zzb();
                break;
        }
        return ((List) this.c).lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        switch (this.a) {
            case 0:
                i();
                return new h2(this);
            case 1:
                zzb();
                return new yf7(this);
            default:
                zzb();
                return new gp9(this);
        }
    }

    @Override // java.util.List
    public final Object remove(int i) {
        byte b = this.a;
        Serializable serializable = this.h;
        switch (b) {
            case 0:
                i();
                Object remove = ((List) this.c).remove(i);
                sx3 sx3Var = (sx3) serializable;
                sx3Var.f--;
                j();
                return remove;
            case 1:
                zzb();
                Object remove2 = ((List) this.c).remove(i);
                yg7 yg7Var = (yg7) serializable;
                yg7Var.d--;
                l();
                return remove2;
            default:
                zzb();
                Object remove3 = ((List) this.c).remove(i);
                l();
                return remove3;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        byte b = this.a;
        Serializable serializable = this.f;
        boolean z = false;
        switch (b) {
            case 0:
                if (!collection.isEmpty()) {
                    int size = size();
                    z = this.c.removeAll(collection);
                    if (z) {
                        ((sx3) serializable).f += this.c.size() - size;
                        j();
                        break;
                    }
                }
                break;
            case 1:
                if (!collection.isEmpty()) {
                    int size2 = size();
                    z = this.c.removeAll(collection);
                    if (z) {
                        ((yg7) serializable).d += this.c.size() - size2;
                        l();
                        break;
                    }
                }
                break;
            default:
                if (!collection.isEmpty()) {
                    size();
                    z = this.c.removeAll(collection);
                    if (z) {
                        this.c.size();
                        l();
                        break;
                    }
                }
                break;
        }
        return z;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        byte b = this.a;
        Serializable serializable = this.f;
        switch (b) {
            case 0:
                collection.getClass();
                int size = size();
                boolean retainAll = this.c.retainAll(collection);
                if (retainAll) {
                    ((sx3) serializable).f += this.c.size() - size;
                    j();
                }
                return retainAll;
            case 1:
                collection.getClass();
                int size2 = size();
                boolean retainAll2 = this.c.retainAll(collection);
                if (retainAll2) {
                    ((yg7) serializable).d += this.c.size() - size2;
                    l();
                }
                return retainAll2;
            default:
                collection.getClass();
                size();
                boolean retainAll3 = this.c.retainAll(collection);
                if (retainAll3) {
                    this.c.size();
                    l();
                }
                return retainAll3;
        }
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        switch (this.a) {
            case 0:
                i();
                break;
            case 1:
                zzb();
                break;
            default:
                zzb();
                break;
        }
        return ((List) this.c).set(i, obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        switch (this.a) {
            case 0:
                i();
                break;
            case 1:
                zzb();
                break;
            default:
                zzb();
                break;
        }
        return this.c.size();
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        byte b = this.a;
        Serializable serializable = this.h;
        Object obj = this.b;
        AbstractCollection abstractCollection = this.e;
        switch (b) {
            case 0:
                i();
                sx3 sx3Var = (sx3) serializable;
                List subList = ((List) this.c).subList(i, i2);
                i2 i2Var = (i2) abstractCollection;
                if (i2Var != null) {
                    this = i2Var;
                }
                return subList instanceof RandomAccess ? new e2(sx3Var, obj, subList, this) : new i2(sx3Var, obj, subList, this);
            case 1:
                zzb();
                yg7 yg7Var = (yg7) serializable;
                List subList2 = ((List) this.c).subList(i, i2);
                i2 i2Var2 = (i2) abstractCollection;
                if (i2Var2 != null) {
                    this = i2Var2;
                }
                return subList2 instanceof RandomAccess ? new bf7(yg7Var, obj, subList2, this) : new i2(yg7Var, obj, subList2, this);
            default:
                zzb();
                List subList3 = ((List) this.c).subList(i, i2);
                i2 i2Var3 = (i2) abstractCollection;
                if (i2Var3 != null) {
                    this = i2Var3;
                }
                vr9 vr9Var = (vr9) serializable;
                return subList3 instanceof RandomAccess ? new wk9(vr9Var, obj, subList3, this) : new i2(vr9Var, obj, subList3, this);
        }
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        switch (this.a) {
            case 0:
                i();
                break;
            case 1:
                zzb();
                break;
            default:
                zzb();
                break;
        }
        return this.c.toString();
    }

    public final void zzb() {
        Collection collection;
        Collection collection2;
        byte b = this.a;
        Object obj = this.b;
        Serializable serializable = this.f;
        Collection collection3 = this.d;
        AbstractCollection abstractCollection = this.e;
        switch (b) {
            case 1:
                i2 i2Var = (i2) abstractCollection;
                if (i2Var == null) {
                    if (this.c.isEmpty() && (collection = (Collection) ((yg7) serializable).c.get(obj)) != null) {
                        this.c = collection;
                        break;
                    }
                } else {
                    i2Var.zzb();
                    if (i2Var.c != collection3) {
                        za.c();
                        break;
                    }
                }
                break;
            default:
                i2 i2Var2 = (i2) abstractCollection;
                if (i2Var2 == null) {
                    if (this.c.isEmpty() && (collection2 = (Collection) ((vr9) serializable).c.get(obj)) != null) {
                        this.c = collection2;
                        break;
                    }
                } else {
                    i2Var2.zzb();
                    if (i2Var2.c != collection3) {
                        za.c();
                        break;
                    }
                }
                break;
        }
    }

    public i2(vr9 vr9Var, Object obj, List list, i2 i2Var) {
        this.h = vr9Var;
        this.f = vr9Var;
        this.b = obj;
        this.c = list;
        this.e = i2Var;
        this.d = i2Var == null ? null : i2Var.c;
    }

    public i2(sx3 sx3Var, Object obj, List list, i2 i2Var) {
        this.h = sx3Var;
        this.f = sx3Var;
        this.b = obj;
        this.c = list;
        this.e = i2Var;
        this.d = i2Var == null ? null : i2Var.c;
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        switch (this.a) {
            case 0:
                i();
                return new h2(this, i);
            case 1:
                zzb();
                return new yf7(this, i);
            default:
                zzb();
                return new gp9(this, i);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        byte b = this.a;
        Serializable serializable = this.f;
        switch (b) {
            case 0:
                i();
                boolean remove = this.c.remove(obj);
                if (remove) {
                    sx3 sx3Var = (sx3) serializable;
                    sx3Var.f--;
                    j();
                }
                return remove;
            case 1:
                zzb();
                boolean remove2 = this.c.remove(obj);
                if (remove2) {
                    yg7 yg7Var = (yg7) serializable;
                    yg7Var.d--;
                    l();
                }
                return remove2;
            default:
                zzb();
                boolean remove3 = this.c.remove(obj);
                if (remove3) {
                    l();
                }
                return remove3;
        }
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        byte b = this.a;
        Serializable serializable = this.h;
        switch (b) {
            case 0:
                i();
                boolean isEmpty = this.c.isEmpty();
                ((List) this.c).add(i, obj);
                ((sx3) serializable).f++;
                if (isEmpty) {
                    g();
                    break;
                }
                break;
            case 1:
                zzb();
                boolean isEmpty2 = this.c.isEmpty();
                ((List) this.c).add(i, obj);
                ((yg7) serializable).d++;
                if (isEmpty2) {
                    k();
                    break;
                }
                break;
            default:
                zzb();
                boolean isEmpty3 = this.c.isEmpty();
                ((List) this.c).add(i, obj);
                if (isEmpty3) {
                    k();
                    break;
                }
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        byte b = this.a;
        Serializable serializable = this.f;
        boolean z = false;
        switch (b) {
            case 0:
                if (!collection.isEmpty()) {
                    int size = size();
                    z = this.c.addAll(collection);
                    if (z) {
                        ((sx3) serializable).f += this.c.size() - size;
                        if (size == 0) {
                            g();
                        }
                    }
                }
                return z;
            case 1:
                if (collection.isEmpty()) {
                    return false;
                }
                int size2 = size();
                boolean addAll = this.c.addAll(collection);
                if (addAll) {
                    ((yg7) serializable).d += this.c.size() - size2;
                    if (size2 == 0) {
                        k();
                        return true;
                    }
                }
                return addAll;
            default:
                if (collection.isEmpty()) {
                    return false;
                }
                int size3 = size();
                boolean addAll2 = this.c.addAll(collection);
                if (addAll2) {
                    this.c.size();
                    if (size3 == 0) {
                        k();
                        return true;
                    }
                }
                return addAll2;
        }
    }
}
