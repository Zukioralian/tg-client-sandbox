package org.telegram.ui.Opexgram;
import java.util.Iterator;

public final class nn2 extends tr6 {
    public int b;
    public Object c;
    public final /* synthetic */ byte d;
    public final Iterator e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public nn2(cs5 cs5Var) {
        this();
        this.d = (byte) 1;
        this.f = cs5Var;
        this.e = cs5Var.a.iterator();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.util.Iterator
    public final boolean hasNext() {
        Object next;
        wy8.p(this.b != 4);
        int E = yz4.E(this.b);
        if (E == 0) {
            return true;
        }
        if (E != 2) {
            this.b = 4;
            byte b = this.d;
            Object obj = null;
            Object obj2 = this.f;
            Iterator it = this.e;
            switch (b) {
                case 0:
                    while (it.hasNext()) {
                        next = it.next();
                        if (((gz4) obj2).apply(next)) {
                            obj = next;
                            break;
                        }
                    }
                    this.b = 3;
                    break;
                default:
                    while (it.hasNext()) {
                        next = it.next();
                        if (((cs5) obj2).b.contains(next)) {
                            obj = next;
                            break;
                        }
                    }
                    this.b = 3;
                    break;
            }
            this.c = obj;
            if (this.b != 3) {
                this.b = 1;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            bq2.h();
            return null;
        }
        this.b = 2;
        Object obj = this.c;
        this.c = null;
        return obj;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public nn2(Iterator it, gz4 gz4Var) {
        this();
        this.d = (byte) 0;
        this.e = it;
        this.f = gz4Var;
    }

    public nn2() {
        super((byte) 0);
        this.b = 2;
    }
}
