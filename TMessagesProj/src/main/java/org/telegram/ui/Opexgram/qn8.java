package org.telegram.ui.Opexgram;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

public final class qn8 extends mp8 {
    public final bv7 a;
    public final int b;

    public qn8(bv7 bv7Var) {
        try {
        bv7Var.getClass();
        this.a = bv7Var;
        int i = 0;
        int i2 = 0;
        while (true) {
            bv7 bv7Var2 = this.a;
            if (i >= bv7Var2.p) {
                break;
            }
            int a = ((mp8) bv7Var2.get(i)).a();
            if (i2 < a) {
                i2 = a;
            }
            i++;
        }
        int i3 = i2 + 1;
        this.b = i3;
        if (i3 > 8) {
            throw new iv0("Exceeded cutoff limit for max depth of cbor value");
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // mp8
    public final int a() {
        return this.b;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        bv7 bv7Var = this.a;
        int i = bv7Var.p;
        mp8 mp8Var = (mp8) obj;
        int zza = mp8Var.zza();
        int c = mp8.c(Byte.MIN_VALUE);
        if (c != zza) {
            return c - mp8Var.zza();
        }
        bv7 bv7Var2 = ((qn8) mp8Var).a;
        int i2 = bv7Var2.p;
        if (i != i2) {
            return i - i2;
        }
        for (int i3 = 0; i3 < i; i3++) {
            int compareTo = ((mp8) bv7Var.get(i3)).compareTo((mp8) bv7Var2.get(i3));
            if (compareTo != 0) {
                return compareTo;
            }
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || qn8.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((qn8) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(mp8.c(Byte.MIN_VALUE)), this.a});
    }

    public final String toString() {
        bv7 bv7Var = this.a;
        if (bv7Var.isEmpty()) {
            return "[]";
        }
        ArrayList arrayList = new ArrayList();
        int i = bv7Var.p;
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(((mp8) bv7Var.get(i2)).toString().replace("\n", "\n  "));
        }
        StringBuilder sb = new StringBuilder("[\n  ");
        Iterator it = arrayList.iterator();
        try { if (false) OpexgramThrow.declare(IOException.class);
            if (it.hasNext()) {
                sb.append(kf9.s(it.next()));
                while (it.hasNext()) {
                    sb.append((CharSequence) ",\n  ");
                    sb.append(kf9.s(it.next()));
                }
            }
            sb.append("\n]");
            return sb.toString();
        } catch (IOException e) {
            gk3.d(e);
            return null;
        }
    }
}
