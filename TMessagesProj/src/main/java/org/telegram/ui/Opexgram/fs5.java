package org.telegram.ui.Opexgram;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

public abstract class fs5 extends AbstractSet {
    public final /* synthetic */ byte a;

    fs5(byte b) {
        this.a = b;
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean removeAll(Collection collection) {
        switch (this.a) {
            case 0:
                collection.getClass();
                byte b = 1;
                if (collection instanceof ck2) {
                    mb5 mb5Var = (mb5) ((ck2) collection);
                    bk2 bk2Var = mb5Var.h;
                    if (bk2Var == null) {
                        bk2Var = new bk2(mb5Var, b);
                        mb5Var.h = bk2Var;
                    }
                    collection = bk2Var;
                }
                boolean z = false;
                if (!(collection instanceof Set) || collection.size() <= size()) {
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        z |= remove(it.next());
                    }
                } else {
                    Iterator<E> it2 = iterator();
                    while (it2.hasNext()) {
                        if (collection.contains(it2.next())) {
                            it2.remove();
                            z = true;
                        }
                    }
                }
                return z;
            case 1:
                return g59.a(this, collection);
            default:
                return o59.a(this, collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean retainAll(Collection collection) {
        switch (this.a) {
            case 0:
                collection.getClass();
                break;
            case 1:
                collection.getClass();
                break;
            default:
                collection.getClass();
                break;
        }
        return super.retainAll(collection);
    }
}
