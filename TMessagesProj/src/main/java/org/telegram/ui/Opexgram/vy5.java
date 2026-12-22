package org.telegram.ui.Opexgram;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;

public final class vy5 implements mf1 {
    public final char a;
    public int b = 0;
    public final LinkedList c = new LinkedList();

    public vy5(char c) {
        this.a = c;
    }

    @Override // mf1
    public final void a(ce6 ce6Var, ce6 ce6Var2, int i) {
        mf1 mf1Var;
        LinkedList linkedList = this.c;
        Iterator it = linkedList.iterator();
        while (true) {
            if (!it.hasNext()) {
                mf1Var = (mf1) linkedList.getFirst();
                break;
            } else {
                mf1Var = (mf1) it.next();
                if (mf1Var.c() <= i) {
                    break;
                }
            }
        }
        mf1Var.a(ce6Var, ce6Var2, i);
    }

    @Override // mf1
    public final char b() {
        return this.a;
    }

    @Override // mf1
    public final int c() {
        return this.b;
    }

    @Override // mf1
    public final int d(lf1 lf1Var, lf1 lf1Var2) {
        mf1 mf1Var;
        int i = lf1Var.g;
        LinkedList linkedList = this.c;
        Iterator it = linkedList.iterator();
        while (true) {
            if (!it.hasNext()) {
                mf1Var = (mf1) linkedList.getFirst();
                break;
            }
            mf1Var = (mf1) it.next();
            if (mf1Var.c() <= i) {
                break;
            }
        }
        return mf1Var.d(lf1Var, lf1Var2);
    }

    @Override // mf1
    public final char e() {
        return this.a;
    }

    public final void f(mf1 mf1Var) {
        int c = mf1Var.c();
        LinkedList linkedList = this.c;
        ListIterator listIterator = linkedList.listIterator();
        while (listIterator.hasNext()) {
            int c2 = ((mf1) listIterator.next()).c();
            if (c > c2) {
                listIterator.previous();
                listIterator.add(mf1Var);
                return;
            } else if (c == c2) {
                throw new IllegalArgumentException("Cannot add two delimiter processors for char '" + this.a + "' and minimum length " + c);
            }
        }
        linkedList.add(mf1Var);
        this.b = c;
    }
}
