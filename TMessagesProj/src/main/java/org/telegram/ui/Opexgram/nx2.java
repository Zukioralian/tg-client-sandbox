package org.telegram.ui.Opexgram;

public final class nx2 {
    public final Object a;
    public k50 b = new k50();
    public boolean c;
    public boolean d;

    public nx2(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || nx2.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((nx2) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
