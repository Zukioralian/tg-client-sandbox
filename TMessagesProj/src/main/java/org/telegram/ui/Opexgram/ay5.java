package org.telegram.ui.Opexgram;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;

public final class ay5 implements Iterator {
    public String b;
    public final CharSequence c;
    public final ae0 d;
    public final /* synthetic */ j95 h;
    public int a = 2;
    public int e = 0;
    public int f = ConnectionsManager.DEFAULT_DATACENTER_ID;

    public ay5(j95 j95Var, by5 by5Var, CharSequence charSequence) {
        this.h = j95Var;
        this.d = (ae0) by5Var.b;
        this.c = charSequence;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        String str;
        int i;
        wy8.p(this.a != 4);
        int E = yz4.E(this.a);
        if (E == 0) {
            return true;
        }
        if (E != 2) {
            this.a = 4;
            int i2 = this.e;
            while (true) {
                int i3 = this.e;
                if (i3 == -1) {
                    this.a = 3;
                    str = null;
                    break;
                }
                de0 de0Var = (de0) this.h.b;
                CharSequence charSequence = this.c;
                int length = charSequence.length();
                wy8.m(i3, length);
                while (true) {
                    if (i3 >= length) {
                        i3 = -1;
                        break;
                    }
                    if (de0Var.b(charSequence.charAt(i3))) {
                        break;
                    }
                    i3++;
                }
                if (i3 == -1) {
                    i3 = charSequence.length();
                    this.e = -1;
                    i = -1;
                } else {
                    i = i3 + 1;
                    this.e = i;
                }
                if (i == i2) {
                    int i4 = i + 1;
                    this.e = i4;
                    if (i4 > charSequence.length()) {
                        this.e = -1;
                    }
                } else {
                    ae0 ae0Var = this.d;
                    if (i2 < i3) {
                        charSequence.charAt(i2);
                        ae0Var.getClass();
                        charSequence.charAt(i3 - 1);
                        ae0Var.getClass();
                    }
                    int i5 = this.f;
                    if (i5 == 1) {
                        i3 = charSequence.length();
                        this.e = -1;
                        if (i3 > i2) {
                            charSequence.charAt(i3 - 1);
                            ae0Var.getClass();
                        }
                    } else {
                        this.f = i5 - 1;
                    }
                    str = charSequence.subSequence(i2, i3).toString();
                }
            }
            this.b = str;
            if (this.a != 3) {
                this.a = 1;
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
        this.a = 2;
        String str = this.b;
        this.b = null;
        return str;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
