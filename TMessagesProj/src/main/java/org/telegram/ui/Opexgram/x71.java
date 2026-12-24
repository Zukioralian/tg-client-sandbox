package org.telegram.ui.Opexgram;
import com.google.android.gms.common.data.DataHolder;
import java.util.Arrays;

public abstract class x71 {
    public final DataHolder a;
    public final int b;
    public final int c;

    public x71(DataHolder dataHolder, int i) {
        vy8.h(dataHolder);
        this.a = dataHolder;
        boolean z = false;
        if (i >= 0 && i < dataHolder.getCount()) {
            z = true;
        }
        vy8.k(z);
        this.b = i;
        this.c = dataHolder.getWindowIndex(i);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof x71) {
            x71 x71Var = (x71) obj;
            if (rx8.a(Integer.valueOf(x71Var.b), Integer.valueOf(this.b)) && rx8.a(Integer.valueOf(x71Var.c), Integer.valueOf(this.c)) && x71Var.a == this.a) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.b), Integer.valueOf(this.c), this.a});
    }
}
