package org.telegram.ui.Opexgram;
import java.util.SortedSet;
import java.util.Collections;
import java.util.Comparator;
import java.util.NavigableSet;

public abstract class jt7 extends as7 implements NavigableSet, Iterable, SortedSet {
    public final transient Comparator p;
    public transient jt7 r;

    public jt7(Comparator comparator) {
        super((byte) 4);
        this.p = comparator;
    }

    public static nv7 E(Comparator comparator) {
        if (qu7.b == comparator) {
            return nv7.t;
        }
        qp7 qp7Var = lr7.l;
        return new nv7(bv7.r, comparator);
    }

    @Override // java.util.NavigableSet
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public final jt7 descendingSet() {
        jt7 jt7Var = this.r;
        if (jt7Var == null) {
            nv7 nv7Var = (nv7) this;
            Comparator reverseOrder = Collections.reverseOrder(nv7Var.p);
            jt7Var = nv7Var.isEmpty() ? E(reverseOrder) : new nv7(nv7Var.s.y(), reverseOrder);
            this.r = jt7Var;
            jt7Var.r = this;
        }
        return jt7Var;
    }

    @Override // java.util.NavigableSet
    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    public final nv7 subSet(Object obj, boolean z, Object obj2, boolean z2) {
        obj.getClass();
        obj2.getClass();
        if (this.p.compare(obj, obj2) > 0) {
            eu4.f();
            return null;
        }
        nv7 nv7Var = (nv7) this;
        nv7 H = nv7Var.H(nv7Var.G(obj, z), nv7Var.s.size());
        return H.H(0, H.F(obj2, z2));
    }

    public final void addFirst(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final void addLast(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return this.p;
    }

    @Override // java.util.SortedSet
    public abstract Object first();

    public final Object getFirst() {
        return first();
    }

    public final Object getLast() {
        return last();
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final java.util.SortedSet headSet(Object obj) {
        obj.getClass();
        nv7 nv7Var = (nv7) this;
        return nv7Var.H(0, nv7Var.F(obj, false));
    }

    @Override // java.util.SortedSet
    public abstract Object last();

    @Override // java.util.NavigableSet
    public final Object pollFirst() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet
    public final Object pollLast() {
        throw new UnsupportedOperationException();
    }

    public final Object removeFirst() {
        throw new UnsupportedOperationException();
    }

    public final Object removeLast() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final /* bridge */ /* synthetic */ java.util.SortedSet subSet(Object obj, Object obj2) {
        return subSet(obj, true, obj2, false);
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final java.util.SortedSet tailSet(Object obj) {
        obj.getClass();
        nv7 nv7Var = (nv7) this;
        return nv7Var.H(nv7Var.G(obj, true), nv7Var.s.size());
    }

    @Override // java.util.NavigableSet
    public final NavigableSet headSet(Object obj, boolean z) {
        obj.getClass();
        nv7 nv7Var = (nv7) this;
        return nv7Var.H(0, nv7Var.F(obj, z));
    }

    @Override // java.util.NavigableSet
    public final NavigableSet tailSet(Object obj, boolean z) {
        obj.getClass();
        nv7 nv7Var = (nv7) this;
        return nv7Var.H(nv7Var.G(obj, z), nv7Var.s.size());
    }
}
