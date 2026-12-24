package org.telegram.ui.Opexgram;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class ii2 implements su3 {
    public final byte[] a;
    public final String b;
    public final String c;

    public ii2(String str, String str2, byte[] bArr) {
        this.a = bArr;
        this.b = str;
        this.c = str2;
    }

    @Override // org.telegram.ui.Opexgram.su3
    public final t02 a() {
        return null;
    }

    @Override // org.telegram.ui.Opexgram.su3
    public final void b(fe3 fe3Var) {
        String str = this.b;
        if (str != null) {
            fe3Var.a = str;
        }
    }

    @Override // org.telegram.ui.Opexgram.su3
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ii2.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.a, ((ii2) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.a);
    }

    public final String toString() {
        return rq5.p(this.a.length, "\"", rq5.s("ICY: title=\"", this.b, "\", url=\"", this.c, "\", rawMetadata.length=\""));
    }
}
