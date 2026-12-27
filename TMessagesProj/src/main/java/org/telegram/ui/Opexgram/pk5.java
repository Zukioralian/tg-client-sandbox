package org.telegram.ui.Opexgram;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

public final class pk5 extends x41 {
    public long b;
    public long[] c;
    public long[] d;

    public pk5(fm6 fm6Var) {
        super(fm6Var);
    }

    public static Serializable g(sr4 sr4Var, int i) {
        if (i == 0) {
            return Double.valueOf(Double.longBitsToDouble(sr4Var.u()));
        }
        if (i == 1) {
            return Boolean.valueOf(sr4Var.A() == 1);
        }
        if (i == 2) {
            return i(sr4Var);
        }
        if (i != 3) {
            if (i == 8) {
                return h(sr4Var);
            }
            if (i != 10) {
                if (i != 11) {
                    return null;
                }
                Date date = new Date((long) Double.longBitsToDouble(sr4Var.u()));
                sr4Var.O(2);
                return date;
            }
            int E = sr4Var.E();
            ArrayList arrayList = new ArrayList(E);
            for (int i2 = 0; i2 < E; i2++) {
                Serializable g = g(sr4Var, sr4Var.A());
                if (g != null) {
                    arrayList.add(g);
                }
            }
            return arrayList;
        }
        HashMap hashMap = new HashMap();
        while (true) {
            String i3 = i(sr4Var);
            int A = sr4Var.A();
            if (A == 9) {
                return hashMap;
            }
            Serializable g2 = g(sr4Var, A);
            if (g2 != null) {
                hashMap.put(i3, g2);
            }
        }
    }

    public static HashMap h(sr4 sr4Var) {
        int E = sr4Var.E();
        HashMap hashMap = new HashMap(E);
        for (int i = 0; i < E; i++) {
            String i2 = i(sr4Var);
            Serializable g = g(sr4Var, sr4Var.A());
            if (g != null) {
                hashMap.put(i2, g);
            }
        }
        return hashMap;
    }

    public static String i(sr4 sr4Var) {
        int H = sr4Var.H();
        int i = sr4Var.b;
        sr4Var.O(H);
        return new String(sr4Var.a, i, H);
    }
}
