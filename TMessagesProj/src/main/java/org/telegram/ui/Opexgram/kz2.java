package org.telegram.ui.Opexgram;
import android.net.Uri;
import java.util.Objects;

public final class kz2 {
    public final Uri a;
    public final String b;

    public kz2(Uri uri) {
        this(uri, uri.toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kz2)) {
            return false;
        }
        kz2 kz2Var = (kz2) obj;
        return Objects.equals(this.a, kz2Var.a) && Objects.equals(this.b, kz2Var.b);
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{this.a, this.b});
    }

    public kz2(Uri uri, String str) {
        this.a = uri;
        this.b = str;
    }
}
