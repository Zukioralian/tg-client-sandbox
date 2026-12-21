package org.telegram.ui.Opexgram;
import java.util.Iterator;

public final class ni implements Iterator {
    public int a;
    public int b;
    public boolean c;
    public final /* synthetic */ byte d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ni(qi qiVar, byte b) {
        this(qiVar.c);
        this.d = b;
        switch (b) {
            case 1:
                this.e = qiVar;
                this(qiVar.c);
                break;
            default:
                this.e = qiVar;
                break;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b < this.a;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object e;
        if (!hasNext()) {
            bq2.h();
            return null;
        }
        int i = this.b;
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                e = ((qi) obj).e(i);
                break;
            case 1:
                e = ((qi) obj).h(i);
                break;
            default:
                e = ((ri) obj).b[i];
                break;
        }
        this.b++;
        this.c = true;
        return e;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.c) {
            le6.f("Call next() before removing an element.");
            return;
        }
        int i = this.b - 1;
        this.b = i;
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                ((qi) obj).f(i);
                break;
            case 1:
                ((qi) obj).f(i);
                break;
            default:
                ((ri) obj).g(i);
                break;
        }
        this.a--;
        this.c = false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ni(ri riVar) {
        this(riVar.c);
        this.d = (byte) 2;
        this.e = riVar;
    }

    public ni(int i) {
        this.a = i;
    }
}
