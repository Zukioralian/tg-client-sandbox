package org.telegram.ui.Opexgram;
import android.net.Uri;
import android.os.Bundle;
import java.util.Objects;

public final class vd3 {
    public static final vd3 d = new vd3(new di((byte) 27, false));
    public static final String e;
    public static final String f;
    public static final String g;
    public final Uri a;
    public final String b;
    public final Bundle c;

    static {
        String str = et6.a;
        e = "0";
        f = "1";
        g = "2";
    }

    public vd3(di diVar) {
        this.a = (Uri) diVar.b;
        this.b = (String) diVar.c;
        this.c = (Bundle) diVar.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vd3)) {
            return false;
        }
        vd3 vd3Var = (vd3) obj;
        if (Objects.equals(this.a, vd3Var.a) && Objects.equals(this.b, vd3Var.b)) {
            if ((this.c == null) == (vd3Var.c == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Uri uri = this.a;
        int hashCode = (uri == null ? 0 : uri.hashCode()) * 31;
        String str = this.b;
        return ((hashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.c != null ? 1 : 0);
    }
}
