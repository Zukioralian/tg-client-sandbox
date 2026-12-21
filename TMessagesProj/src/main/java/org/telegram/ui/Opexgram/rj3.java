package org.telegram.ui.Opexgram;
import android.os.Build;
import android.text.TextUtils;

public final class rj3 {
    public vj3 a;

    public rj3(String str, int i, int i2) {
        if (str == null) {
            f67.j("package shouldn't be null");
            throw null;
        }
        if (TextUtils.isEmpty(str)) {
            bq2.j("packageName should be nonempty");
            throw null;
        }
        if (Build.VERSION.SDK_INT < 28) {
            this.a = new vj3(str, i, i2);
            return;
        }
        uj3 uj3Var = new uj3(str, i, i2);
        na2.b(i, i2, str);
        this.a = uj3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof rj3) {
            return this.a.equals(((rj3) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
