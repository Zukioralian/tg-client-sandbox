package org.telegram.ui.Opexgram;
import android.view.DisplayCutout;
import android.view.WindowInsets;
import java.util.Objects;

public class e77 extends d77 {
    public e77(l77 l77Var, WindowInsets windowInsets) {
        super(l77Var, windowInsets);
    }

    @Override // i77
    public l77 a() {
        return l77.h(null, this.c.consumeDisplayCutout());
    }

    @Override // i77
    public ck1 e() {
        DisplayCutout displayCutout = this.c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new ck1(displayCutout);
    }

    @Override // c77, i77
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e77)) {
            return false;
        }
        e77 e77Var = (e77) obj;
        return Objects.equals(this.c, e77Var.c) && Objects.equals(this.g, e77Var.g) && c77.B(this.h, e77Var.h);
    }

    @Override // i77
    public int hashCode() {
        return this.c.hashCode();
    }
}
