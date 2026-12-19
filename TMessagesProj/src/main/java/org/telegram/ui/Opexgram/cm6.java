package org.telegram.ui.Opexgram;

public final class cm6 {
    public static final cm6 d = new cm6(new bm6[0]);
    public static final String e;
    public final int a;
    public final gb5 b;
    public int c;

    static {
        String str = et6.a;
        e = "0";
    }

    public cm6(bm6... bm6VarArr) {
        gb5 r = sj2.r(bm6VarArr);
        this.b = r;
        this.a = bm6VarArr.length;
        int i = 0;
        while (i < r.d) {
            int i2 = i + 1;
            for (int i3 = i2; i3 < r.d; i3++) {
                if (((bm6) r.get(i)).equals(r.get(i3))) {
                    ak7.d("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i = i2;
        }
    }

    public final bm6 a(int i) {
        return (bm6) this.b.get(i);
    }

    public final int b(bm6 bm6Var) {
        int indexOf = this.b.indexOf(bm6Var);
        if (indexOf >= 0) {
            return indexOf;
        }
        return -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || cm6.class != obj.getClass()) {
            return false;
        }
        cm6 cm6Var = (cm6) obj;
        return this.a == cm6Var.a && this.b.equals(cm6Var.b);
    }

    public final int hashCode() {
        int i = this.c;
        if (i != 0) {
            return i;
        }
        int hashCode = this.b.hashCode();
        this.c = hashCode;
        return hashCode;
    }

    public final String toString() {
        return this.b.toString();
    }
}
