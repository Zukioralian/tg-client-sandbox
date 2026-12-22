package org.telegram.ui.Opexgram;
import android.text.TextUtils;
import java.util.Collections;
import java.util.ArrayList;
import java.util.List;

public final class lg2 implements su3 {
    public final String a;
    public final String b;
    public final List c;

    public lg2(String str, String str2, List list) {
        this.a = str;
        this.b = str2;
        this.c = Collections.unmodifiableList(new ArrayList(list));
    }

    @Override // su3
    public final t02 a() {
        return null;
    }

    @Override // su3
    public final void b(fe3 fe3Var) {
    }

    @Override // su3
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && lg2.class == obj.getClass()) {
            lg2 lg2Var = (lg2) obj;
            if (TextUtils.equals(this.a, lg2Var.a) && TextUtils.equals(this.b, lg2Var.b) && this.c.equals(lg2Var.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.a;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.b;
        return this.c.hashCode() + ((hashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        String str = this.a;
        return "HlsTrackMetadataEntry".concat(str != null ? w80.m(yz4.m(" [", str, ", "), this.b, "]") : "");
    }
}
