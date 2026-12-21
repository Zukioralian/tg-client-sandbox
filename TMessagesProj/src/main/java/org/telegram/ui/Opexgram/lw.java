package org.telegram.ui.Opexgram;
import java.util.Arrays;

public final class lw extends mi2 {
    public final byte[] b;

    public lw(String str, byte[] bArr) {
        super(str);
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || lw.class != obj.getClass()) {
            return false;
        }
        lw lwVar = (lw) obj;
        return this.a.equals(lwVar.a) && Arrays.equals(this.b, lwVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + xu0.n(527, 31, this.a);
    }
}
