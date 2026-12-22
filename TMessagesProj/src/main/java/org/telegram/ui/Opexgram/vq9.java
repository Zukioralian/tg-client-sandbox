package org.telegram.ui.Opexgram;

import java.util.Arrays;
import java.util.List;

/* loaded from: /home/loth/projects/opexgram-foss/work/scratch/dex/classes.dex */
public abstract class vq9 {
    public static final Class a;
    public static final dr9 b;
    public static final dr9 c;

    static {
        Class<?> cls;
        Class<?> cls2;
        dr9 dr9Var = null;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        a = cls;
        try {
            cls2 = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused2) {
            cls2 = null;
        }
        if (cls2 != null) {
            try {
                dr9Var = (dr9) cls2.getConstructor(null).newInstance(null);
            } catch (Throwable unused3) {
            }
        }
        b = dr9Var;
        c = new dr9();
    }

    public static void a(int i, List list, vn5 vn5Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        go9 go9Var = (go9) vn5Var.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                go9Var.j(i << 3);
                go9Var.j((intValue << 1) ^ (intValue >> 31));
                i2++;
            }
            return;
        }
        go9Var.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            int intValue2 = ((Integer) list.get(i4)).intValue();
            i3 += go9.o((intValue2 << 1) ^ (intValue2 >> 31));
        }
        go9Var.j(i3);
        while (i2 < list.size()) {
            int intValue3 = ((Integer) list.get(i2)).intValue();
            go9Var.j((intValue3 << 1) ^ (intValue3 >> 31));
            i2++;
        }
    }

    public static void b(int i, List list, vn5 vn5Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        go9 go9Var = (go9) vn5Var.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                go9Var.k(i, (longValue << 1) ^ (longValue >> 63));
                i2++;
            }
            return;
        }
        go9Var.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            long longValue2 = ((Long) list.get(i4)).longValue();
            i3 += go9.p((longValue2 << 1) ^ (longValue2 >> 63));
        }
        go9Var.j(i3);
        while (i2 < list.size()) {
            long longValue3 = ((Long) list.get(i2)).longValue();
            go9Var.l((longValue3 << 1) ^ (longValue3 >> 63));
            i2++;
        }
    }

    public static void c(int i, List list, vn5 vn5Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        go9 go9Var = (go9) vn5Var.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                go9Var.j(i << 3);
                go9Var.j(intValue);
                i2++;
            }
            return;
        }
        go9Var.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += go9.o(((Integer) list.get(i4)).intValue());
        }
        go9Var.j(i3);
        while (i2 < list.size()) {
            go9Var.j(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void d(int i, List list, vn5 vn5Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        go9 go9Var = (go9) vn5Var.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                go9Var.k(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        go9Var.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += go9.p(((Long) list.get(i4)).longValue());
        }
        go9Var.j(i3);
        while (i2 < list.size()) {
            go9Var.l(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static boolean e(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static int f(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof wo9)) {
            int i2 = 0;
            while (i < size) {
                i2 += go9.m(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        wo9 wo9Var = (wo9) list;
        int i3 = 0;
        while (i < size) {
            wo9Var.i(i);
            i3 += go9.m(wo9Var.b[i]);
            i++;
        }
        return i3;
    }

    public static int g(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (go9.o(i << 3) + 4) * size;
    }

    public static int h(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (go9.o(i << 3) + 8) * size;
    }

    public static int i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof wo9)) {
            int i2 = 0;
            while (i < size) {
                i2 += go9.m(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        wo9 wo9Var = (wo9) list;
        int i3 = 0;
        while (i < size) {
            wo9Var.i(i);
            i3 += go9.m(wo9Var.b[i]);
            i++;
        }
        return i3;
    }

    public static int j(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof aq9)) {
            int i2 = 0;
            while (i < size) {
                i2 += go9.p(((Long) list.get(i)).longValue());
                i++;
            }
            return i2;
        }
        aq9 aq9Var = (aq9) list;
        int i3 = 0;
        while (i < size) {
            aq9Var.i(i);
            i3 += go9.p(aq9Var.b[i]);
            i++;
        }
        return i3;
    }

    public static int k(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof wo9)) {
            int i2 = 0;
            while (i < size) {
                int intValue = ((Integer) list.get(i)).intValue();
                i2 += go9.o((intValue << 1) ^ (intValue >> 31));
                i++;
            }
            return i2;
        }
        wo9 wo9Var = (wo9) list;
        int i3 = 0;
        while (i < size) {
            wo9Var.i(i);
            int i4 = wo9Var.b[i];
            i3 += go9.o((i4 << 1) ^ (i4 >> 31));
            i++;
        }
        return i3;
    }

    public static int l(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof aq9)) {
            int i2 = 0;
            while (i < size) {
                long longValue = ((Long) list.get(i)).longValue();
                i2 += go9.p((longValue << 1) ^ (longValue >> 63));
                i++;
            }
            return i2;
        }
        aq9 aq9Var = (aq9) list;
        int i3 = 0;
        while (i < size) {
            aq9Var.i(i);
            long j = aq9Var.b[i];
            i3 += go9.p((j << 1) ^ (j >> 63));
            i++;
        }
        return i3;
    }

    public static int m(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof wo9)) {
            int i2 = 0;
            while (i < size) {
                i2 += go9.o(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        wo9 wo9Var = (wo9) list;
        int i3 = 0;
        while (i < size) {
            wo9Var.i(i);
            i3 += go9.o(wo9Var.b[i]);
            i++;
        }
        return i3;
    }

    public static int n(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof aq9)) {
            int i2 = 0;
            while (i < size) {
                i2 += go9.p(((Long) list.get(i)).longValue());
                i++;
            }
            return i2;
        }
        aq9 aq9Var = (aq9) list;
        int i3 = 0;
        while (i < size) {
            aq9Var.i(i);
            i3 += go9.p(aq9Var.b[i]);
            i++;
        }
        return i3;
    }

    public static void o(dr9 dr9Var, Object obj, Object obj2) {
        dr9Var.getClass();
        vo9 vo9Var = (vo9) obj;
        cr9 cr9Var = vo9Var.zzc;
        cr9 cr9Var2 = ((vo9) obj2).zzc;
        cr9 cr9Var3 = cr9.e;
        if (!cr9Var3.equals(cr9Var2)) {
            if (cr9Var3.equals(cr9Var)) {
                cr9Var.getClass();
                cr9Var2.getClass();
                int[] copyOf = Arrays.copyOf(cr9Var.a, 0);
                System.arraycopy(cr9Var2.a, 0, copyOf, 0, 0);
                Object[] copyOf2 = Arrays.copyOf(cr9Var.b, 0);
                System.arraycopy(cr9Var2.b, 0, copyOf2, 0, 0);
                cr9Var = new cr9(copyOf, copyOf2, true);
            } else {
                cr9Var.getClass();
                if (!cr9Var2.equals(cr9Var3)) {
                    if (!cr9Var.d) {
                        f67.c();
                        return;
                    } else {
                        System.arraycopy(cr9Var2.a, 0, cr9Var.a, 0, 0);
                        System.arraycopy(cr9Var2.b, 0, cr9Var.b, 0, 0);
                    }
                }
            }
        }
        vo9Var.zzc = cr9Var;
    }

    public static void p(int i, List list, vn5 vn5Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        go9 go9Var = (go9) vn5Var.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                boolean booleanValue = ((Boolean) list.get(i2)).booleanValue();
                go9Var.j(i << 3);
                go9Var.a(booleanValue ? (byte) 1 : (byte) 0);
                i2++;
            }
            return;
        }
        go9Var.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Boolean) list.get(i4)).getClass();
            i3++;
        }
        go9Var.j(i3);
        while (i2 < list.size()) {
            go9Var.a(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    public static void q(int i, List list, vn5 vn5Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        go9 go9Var = (go9) vn5Var.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                go9Var.f(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        go9Var.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        go9Var.j(i3);
        while (i2 < list.size()) {
            go9Var.g(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static void r(int i, List list, vn5 vn5Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        go9 go9Var = (go9) vn5Var.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                go9Var.j(i << 3);
                if (intValue >= 0) {
                    go9Var.j(intValue);
                } else {
                    go9Var.l(intValue);
                }
                i2++;
            }
            return;
        }
        go9Var.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += go9.m(((Integer) list.get(i4)).intValue());
        }
        go9Var.j(i3);
        while (i2 < list.size()) {
            int intValue2 = ((Integer) list.get(i2)).intValue();
            if (intValue2 >= 0) {
                go9Var.j(intValue2);
            } else {
                go9Var.l(intValue2);
            }
            i2++;
        }
    }

    public static void s(int i, List list, vn5 vn5Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        go9 go9Var = (go9) vn5Var.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                go9Var.d(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        go9Var.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        go9Var.j(i3);
        while (i2 < list.size()) {
            go9Var.e(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void t(int i, List list, vn5 vn5Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        go9 go9Var = (go9) vn5Var.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                go9Var.f(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        go9Var.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        go9Var.j(i3);
        while (i2 < list.size()) {
            go9Var.g(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void u(int i, List list, vn5 vn5Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        go9 go9Var = (go9) vn5Var.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                go9Var.d(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        go9Var.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            i3 += 4;
        }
        go9Var.j(i3);
        while (i2 < list.size()) {
            go9Var.e(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    public static void v(int i, List list, vn5 vn5Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        go9 go9Var = (go9) vn5Var.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                go9Var.j(i << 3);
                if (intValue >= 0) {
                    go9Var.j(intValue);
                } else {
                    go9Var.l(intValue);
                }
                i2++;
            }
            return;
        }
        go9Var.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += go9.m(((Integer) list.get(i4)).intValue());
        }
        go9Var.j(i3);
        while (i2 < list.size()) {
            int intValue2 = ((Integer) list.get(i2)).intValue();
            if (intValue2 >= 0) {
                go9Var.j(intValue2);
            } else {
                go9Var.l(intValue2);
            }
            i2++;
        }
    }

    public static void w(int i, List list, vn5 vn5Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        go9 go9Var = (go9) vn5Var.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                go9Var.k(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        go9Var.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += go9.p(((Long) list.get(i4)).longValue());
        }
        go9Var.j(i3);
        while (i2 < list.size()) {
            go9Var.l(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void x(int i, List list, vn5 vn5Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        go9 go9Var = (go9) vn5Var.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                go9Var.d(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        go9Var.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        go9Var.j(i3);
        while (i2 < list.size()) {
            go9Var.e(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void y(int i, List list, vn5 vn5Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        go9 go9Var = (go9) vn5Var.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                go9Var.f(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        go9Var.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        go9Var.j(i3);
        while (i2 < list.size()) {
            go9Var.g(((Long) list.get(i2)).longValue());
            i2++;
        }
    }
}
