package org.telegram.ui.Opexgram;
import java.io.IOException;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

public final class xo8 extends mp8 {
    public final int a;
    public final bt7 b;

    public xo8(bt7 bt7Var) {
        try {
        bt7Var.getClass();
        this.b = bt7Var;
        tr6 u = bt7Var.entrySet().u();
        int i = 0;
        while (u.hasNext()) {
            Map.Entry entry = (Map.Entry) u.next();
            int a = ((mp8) entry.getKey()).a();
            i = i < a ? a : i;
            int a2 = ((mp8) entry.getValue()).a();
            if (i < a2) {
                i = a2;
            }
        }
        int i2 = i + 1;
        this.a = i2;
        if (i2 > 8) {
            throw new iv0("Exceeded cutoff limit for max depth of cbor value");
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // mp8
    public final int a() {
        return this.a;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        int compareTo;
        mp8 mp8Var = (mp8) obj;
        int zza = mp8Var.zza();
        int c = mp8.c((byte) -96);
        if (c != zza) {
            return c - mp8Var.zza();
        }
        bt7 bt7Var = ((xo8) mp8Var).b;
        bt7 bt7Var2 = this.b;
        if (bt7Var2.d.size() != bt7Var.d.size()) {
            return bt7Var2.d.size() - bt7Var.d.size();
        }
        tr6 u = bt7Var2.entrySet().u();
        tr6 u2 = bt7Var.entrySet().u();
        do {
            if (!u.hasNext() && !u2.hasNext()) {
                return 0;
            }
            Map.Entry entry = (Map.Entry) u.next();
            Map.Entry entry2 = (Map.Entry) u2.next();
            int compareTo2 = ((mp8) entry.getKey()).compareTo((mp8) entry2.getKey());
            if (compareTo2 != 0) {
                return compareTo2;
            }
            compareTo = ((mp8) entry.getValue()).compareTo((mp8) entry2.getValue());
        } while (compareTo == 0);
        return compareTo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && xo8.class == obj.getClass()) {
            return this.b.equals(((xo8) obj).b);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(mp8.c((byte) -96)), this.b});
    }

    public final String toString() {
        bt7 bt7Var = this.b;
        if (bt7Var.isEmpty()) {
            return "{}";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        tr6 u = bt7Var.entrySet().u();
        while (u.hasNext()) {
            Map.Entry entry = (Map.Entry) u.next();
            linkedHashMap.put(((mp8) entry.getKey()).toString().replace("\n", "\n  "), ((mp8) entry.getValue()).toString().replace("\n", "\n  "));
        }
        kf9 kf9Var = new kf9((byte) 25);
        StringBuilder sb = new StringBuilder("{\n  ");
        try { if (false) OpexgramThrow.declare(IOException.class);
            v49.a(sb, linkedHashMap.entrySet().iterator(), kf9Var);
            sb.append("\n}");
            return sb.toString();
        } catch (IOException e) {
            gk3.d(e);
            return null;
        }
    }

    @Override // mp8
    public final int zza() {
        return mp8.c((byte) -96);
    }
}
