package org.telegram.ui.Opexgram;
import java.util.Objects;

public final class en {
    public final int a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final int f;
    public final fm g;
    public final int h;
    public final int i;
    public final boolean j;
    public final boolean k;

    public en(dn dnVar) {
        this.a = dnVar.a;
        this.b = dnVar.b;
        this.c = dnVar.c;
        this.d = dnVar.d;
        this.e = dnVar.e;
        this.f = dnVar.f;
        this.g = dnVar.g;
        this.h = dnVar.h;
        this.i = dnVar.i;
        this.j = dnVar.j;
        this.k = dnVar.k;
    }

    public final dn a() {
        dn dnVar = new dn();
        dnVar.a = this.a;
        dnVar.b = this.b;
        dnVar.c = this.c;
        dnVar.d = this.d;
        dnVar.e = this.e;
        dnVar.f = this.f;
        dnVar.g = this.g;
        dnVar.h = this.h;
        dnVar.i = this.i;
        dnVar.j = this.j;
        dnVar.k = this.k;
        return dnVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || en.class != obj.getClass()) {
            return false;
        }
        en enVar = (en) obj;
        return this.a == enVar.a && this.b == enVar.b && this.c == enVar.c && this.d == enVar.d && this.e == enVar.e && this.f == enVar.f && this.h == enVar.h && this.i == enVar.i && this.j == enVar.j && this.k == enVar.k && this.g.equals(enVar.g);
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{Integer.valueOf(this.a), Integer.valueOf(this.b), Integer.valueOf(this.c), Boolean.valueOf(this.d), Boolean.valueOf(this.e), Integer.valueOf(this.f), this.g, Integer.valueOf(this.h), Integer.valueOf(this.i), Boolean.valueOf(this.k), Boolean.valueOf(this.j)});
    }
}
