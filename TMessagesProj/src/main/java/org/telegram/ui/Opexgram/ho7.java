package org.telegram.ui.Opexgram;

import java.io.Serializable;
import java.util.Arrays;

public final class ho7 implements Serializable {
    public final Object a;
    public ho7(Object value) { this.a = value; }
    @Override public boolean equals(Object other) {
        return other instanceof ho7 && a59.a(this.a, ((ho7) other).a);
    }
    @Override public int hashCode() { return Arrays.hashCode(new Object[]{this.a}); }
    @Override public String toString() { return x93.j("Suppliers.ofInstance(", this.a.toString(), ")"); }
}
