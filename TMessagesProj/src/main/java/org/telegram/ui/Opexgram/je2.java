package org.telegram.ui.Opexgram;
import java.io.Serializable;
import java.util.ArrayList;

public final class je2 extends v0 {
    public final /* synthetic */ byte a;
    public final zx b;
    public final Serializable c;

    public je2() {
        this.a = (byte) 1;
        this.b = new kk2();
        this.c = new ArrayList();
    }

    @Override // v0
    public final void a(CharSequence charSequence) {
        switch (this.a) {
            case 1:
                ((ArrayList) this.c).add(charSequence);
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003f A[LOOP:2: B:19:0x003b->B:21:0x003f, LOOP_END] */
    @Override // v0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d() {
        int i;
        int i2;
        switch (this.a) {
            case 1:
                ArrayList arrayList = (ArrayList) this.c;
                int size = arrayList.size();
                do {
                    size--;
                    if (size >= 0) {
                        CharSequence charSequence = (CharSequence) arrayList.get(size);
                        int length = charSequence.length();
                        i2 = 0;
                        while (true) {
                            if (i2 < length) {
                                char charAt = charSequence.charAt(i2);
                                if (charAt != ' ') {
                                    switch (charAt) {
                                    }
                                }
                                i2++;
                            } else {
                                i2 = -1;
                            }
                        }
                    }
                    StringBuilder sb = new StringBuilder();
                    for (i = 0; i < size + 1; i++) {
                        sb.append((CharSequence) arrayList.get(i));
                        sb.append('\n');
                    }
                    ((kk2) this.b).f = sb.toString();
                    break;
                } while (i2 == -1);
                StringBuilder sb2 = new StringBuilder();
                while (i < size + 1) {
                }
                ((kk2) this.b).f = sb2.toString();
                break;
        }
    }

    @Override // v0
    public final zx e() {
        byte b = this.a;
        zx zxVar = this.b;
        switch (b) {
            case 0:
                return (ie2) zxVar;
            default:
                return (kk2) zxVar;
        }
    }

    @Override // v0
    public final void g(sk2 sk2Var) {
        switch (this.a) {
            case 0:
                sk2Var.a((String) this.c, (ie2) this.b);
                break;
        }
    }

    @Override // v0
    public final cv0 h(jk1 jk1Var) {
        switch (this.a) {
            case 0:
                return null;
            default:
                if (jk1Var.g >= 4) {
                    return new cv0(-1, jk1Var.c + 4, false);
                }
                if (jk1Var.h) {
                    return cv0.a(jk1Var.e);
                }
                return null;
        }
    }

    public je2(int i, String str) {
        this.a = (byte) 0;
        ie2 ie2Var = new ie2();
        this.b = ie2Var;
        ie2Var.f = i;
        this.c = str;
    }
}
