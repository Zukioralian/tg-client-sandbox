package org.telegram.ui.Opexgram;
import java.util.Objects;

public final class j47 {
    public final String a;
    public final byte[] b;
    public final boolean c;

    public j47(byte[] bArr) {
        Objects.requireNonNull(bArr);
        this.b = bArr;
        this.a = null;
        this.c = true;
    }

    public final void a(int i) {
        boolean z = this.c;
        if (i != 0 != z) {
            return;
        }
        StringBuilder sb = new StringBuilder("Wrong data accessor type detected. ");
        sb.append(z ? !z ? "Unknown" : "ArrayBuffer" : "String");
        sb.append(" expected, but got ");
        sb.append(i != 0 ? i != 1 ? "Unknown" : "ArrayBuffer" : "String");
        throw new IllegalStateException(sb.toString());
    }

    public j47(String str) {
        this.a = str;
        this.b = null;
        this.c = false;
    }
}
