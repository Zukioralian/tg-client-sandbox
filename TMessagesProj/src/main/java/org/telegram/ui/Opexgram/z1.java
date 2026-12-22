package org.telegram.ui.Opexgram;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.RandomAccess;

public class z1 implements Iterator {
    public final /* synthetic */ byte a;
    public final Iterator b;
    public Object c;
    public final /* synthetic */ Object d;

    public z1(i2 i2Var, byte b) {
        this.a = (byte) 3;
        this.d = i2Var;
        Collection collection = i2Var.c;
        this.c = collection;
        this.b = collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }

    public final void a() {
        i2 i2Var = (i2) this.d;
        i2Var.i();
        if (i2Var.c == ((Collection) this.c)) {
            return;
        }
        za.c();
    }

    public final void b() {
        byte b = this.a;
        Object obj = this.d;
        switch (b) {
            case 3:
                i2 i2Var = (i2) obj;
                i2Var.zzb();
                if (i2Var.c != ((Collection) this.c)) {
                    za.c();
                    break;
                }
                break;
            default:
                i2 i2Var2 = (i2) obj;
                i2Var2.zzb();
                if (i2Var2.c != ((Collection) this.c)) {
                    za.c();
                    break;
                }
                break;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.a) {
            case 2:
                a();
                break;
            case 3:
                b();
                break;
            case 5:
                b();
                break;
        }
        return this.b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.a;
        Object obj = this.d;
        Iterator it = this.b;
        switch (b) {
            case 0:
                Map.Entry entry = (Map.Entry) it.next();
                this.c = (Collection) entry.getValue();
                return ((a2) obj).a(entry);
            case 1:
                Map.Entry entry2 = (Map.Entry) it.next();
                this.c = entry2;
                return entry2.getKey();
            case 2:
                a();
                return it.next();
            case 3:
                b();
                return it.next();
            case 4:
                Map.Entry entry3 = (Map.Entry) it.next();
                this.c = (Collection) entry3.getValue();
                Object key = entry3.getKey();
                Collection collection = (Collection) entry3.getValue();
                vr9 vr9Var = (vr9) ((a2) obj).e;
                List list = (List) collection;
                return new pi7(key, list instanceof RandomAccess ? new wk9(vr9Var, key, list, null) : new i2(vr9Var, key, list, (i2) null));
            case 5:
                b();
                return it.next();
            case 6:
                Map.Entry entry4 = (Map.Entry) it.next();
                this.c = (Collection) entry4.getValue();
                Object key2 = entry4.getKey();
                yg7 yg7Var = (yg7) ((a2) obj).e;
                List list2 = (List) ((Collection) entry4.getValue());
                return new il7(key2, list2 instanceof RandomAccess ? new bf7(yg7Var, key2, list2, null) : new i2(yg7Var, key2, list2, (i2) null));
            default:
                Map.Entry entry5 = (Map.Entry) it.next();
                this.c = entry5;
                return entry5.getKey();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        byte b = this.a;
        Object obj = this.d;
        Iterator it = this.b;
        switch (b) {
            case 0:
                wy8.o("no calls to next() since the last call to remove()", ((Collection) this.c) != null);
                it.remove();
                ((sx3) ((a2) obj).e).f -= ((Collection) this.c).size();
                ((Collection) this.c).clear();
                this.c = null;
                break;
            case 1:
                wy8.o("no calls to next() since the last call to remove()", ((Map.Entry) this.c) != null);
                Collection collection = (Collection) ((Map.Entry) this.c).getValue();
                it.remove();
                ((b2) obj).c.f -= collection.size();
                collection.clear();
                this.c = null;
                break;
            case 2:
                it.remove();
                i2 i2Var = (i2) obj;
                ((sx3) i2Var.f).f--;
                i2Var.j();
                break;
            case 3:
                it.remove();
                i2 i2Var2 = (i2) obj;
                yg7 yg7Var = (yg7) i2Var2.f;
                yg7Var.d--;
                i2Var2.l();
                break;
            case 4:
                if (!(((Collection) this.c) != null)) {
                    le6.f("no calls to next() since the last call to remove()");
                    break;
                } else {
                    it.remove();
                    ((Collection) this.c).size();
                    ((Collection) this.c).clear();
                    this.c = null;
                    break;
                }
            case 5:
                it.remove();
                ((i2) obj).l();
                break;
            case 6:
                if (!(((Collection) this.c) != null)) {
                    le6.f("no calls to next() since the last call to remove()");
                    break;
                } else {
                    it.remove();
                    ((yg7) ((a2) obj).e).d -= ((Collection) this.c).size();
                    ((Collection) this.c).clear();
                    this.c = null;
                    break;
                }
            default:
                Map.Entry entry = (Map.Entry) this.c;
                if (!(entry != null)) {
                    le6.f("no calls to next() since the last call to remove()");
                    break;
                } else {
                    Collection collection2 = (Collection) entry.getValue();
                    it.remove();
                    ((ue7) obj).c.d -= collection2.size();
                    collection2.clear();
                    this.c = null;
                    break;
                }
        }
    }

    public z1(i2 i2Var, ListIterator listIterator, char c) {
        this.a = (byte) 5;
        this.d = i2Var;
        this.c = i2Var.c;
        this.b = listIterator;
    }

    public /* synthetic */ z1(AbstractSet abstractSet, Iterator it, byte b) {
        this.a = b;
        this.b = it;
        this.d = abstractSet;
    }

    public z1(a2 a2Var, byte b) {
        this.a = (byte) 4;
        this.d = a2Var;
        this.b = ((jx0) a2Var.d).entrySet().iterator();
    }

    public z1(a2 a2Var, char c) {
        this.a = (byte) 6;
        this.d = a2Var;
        this.b = ((jx0) a2Var.d).entrySet().iterator();
    }

    public z1(i2 i2Var, ListIterator listIterator, byte b) {
        this.a = (byte) 3;
        this.d = i2Var;
        this.c = i2Var.c;
        this.b = listIterator;
    }

    public z1(i2 i2Var, char c) {
        Iterator it;
        this.a = (byte) 5;
        this.d = i2Var;
        Collection collection = i2Var.c;
        this.c = collection;
        if (collection instanceof List) {
            it = ((List) collection).listIterator();
        } else {
            it = collection.iterator();
        }
        this.b = it;
    }

    public z1(i2 i2Var) {
        Iterator it;
        this.a = (byte) 2;
        this.d = i2Var;
        Collection collection = i2Var.c;
        this.c = collection;
        if (collection instanceof List) {
            it = ((List) collection).listIterator();
        } else {
            it = collection.iterator();
        }
        this.b = it;
    }

    public z1(i2 i2Var, ListIterator listIterator) {
        this.a = (byte) 2;
        this.d = i2Var;
        this.c = i2Var.c;
        this.b = listIterator;
    }

    public z1(a2 a2Var) {
        this.a = (byte) 0;
        this.d = a2Var;
        this.b = a2Var.d.entrySet().iterator();
    }
}
