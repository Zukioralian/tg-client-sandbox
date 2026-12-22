package org.telegram.ui.Opexgram;
import android.content.res.Resources;
import java.util.Objects;

public final class ee5 {
    public final Resources a;
    public final Resources.Theme b;

    public ee5(Resources resources, Resources.Theme theme) {
        this.a = resources;
        this.b = theme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ee5.class == obj.getClass()) {
            ee5 ee5Var = (ee5) obj;
            if (this.a.equals(ee5Var.a) && Objects.equals(this.b, ee5Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{this.a, this.b});
    }
}
