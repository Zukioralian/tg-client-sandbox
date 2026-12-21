package org.telegram.ui.Opexgram;
import java.util.Arrays;
import java.util.List;

public abstract class lk5 {
    public static final Class a;
    public static final rr6 b;
    public static final rr6 c;

    static {
        Class<?> cls;
        Class<?> cls2;
        u45 u45Var = u45.c;
        rr6 rr6Var = null;
        try {
            cls = Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        a = cls;
        try {
            u45 u45Var2 = u45.c;
            try {
                cls2 = Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
            } catch (Throwable unused2) {
                cls2 = null;
            }
            if (cls2 != null) {
                rr6Var = (rr6) cls2.getConstructor(null).newInstance(null);
            }
        } catch (Throwable unused3) {
        }
        b = rr6Var;
        c = new rr6();
    }

    public static int a(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof tl2) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += jv0.i(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int b(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (jv0.g(i) + 4) * size;
    }

    public static int c(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (jv0.g(i) + 8) * size;
    }

    public static int d(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof tl2) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += jv0.i(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int e(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof i33) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += jv0.i(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static int f(List list) {
        int size = list.size();
        if (size != 0) {
            if (!(list instanceof tl2)) {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    i += jv0.h((intValue << 1) ^ (intValue >> 31));
                }
                return i;
            }
            xu0.u(list);
            if (size > 0) {
                throw null;
            }
        }
        return 0;
    }

    public static int g(List list) {
        int size = list.size();
        if (size != 0) {
            if (!(list instanceof i33)) {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    long longValue = ((Long) list.get(i2)).longValue();
                    i += jv0.i((longValue << 1) ^ (longValue >> 63));
                }
                return i;
            }
            xu0.u(list);
            if (size > 0) {
                throw null;
            }
        }
        return 0;
    }

    public static int h(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof tl2) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += jv0.h(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int i(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof i33) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += jv0.i(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void k(rr6 rr6Var, Object obj, Object obj2) {
        rr6Var.getClass();
        w52 w52Var = (w52) obj;
        qr6 qr6Var = w52Var.unknownFields;
        qr6 qr6Var2 = ((w52) obj2).unknownFields;
        qr6 qr6Var3 = qr6.f;
        if (!qr6Var3.equals(qr6Var2)) {
            if (qr6Var3.equals(qr6Var)) {
                int i = qr6Var.a + qr6Var2.a;
                int[] copyOf = Arrays.copyOf(qr6Var.b, i);
                System.arraycopy(qr6Var2.b, 0, copyOf, qr6Var.a, qr6Var2.a);
                Object[] copyOf2 = Arrays.copyOf(qr6Var.c, i);
                System.arraycopy(qr6Var2.c, 0, copyOf2, qr6Var.a, qr6Var2.a);
                qr6Var = new qr6(i, copyOf, copyOf2, true);
            } else {
                qr6Var.getClass();
                if (!qr6Var2.equals(qr6Var3)) {
                    if (!qr6Var.e) {
                        f67.c();
                        return;
                    }
                    int i2 = qr6Var.a + qr6Var2.a;
                    qr6Var.a(i2);
                    System.arraycopy(qr6Var2.b, 0, qr6Var.b, qr6Var.a, qr6Var2.a);
                    System.arraycopy(qr6Var2.c, 0, qr6Var.c, qr6Var.a, qr6Var2.a);
                    qr6Var.a = i2;
                }
            }
        }
        w52Var.unknownFields = qr6Var;
    }

    public static boolean l(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static void m(int i, List list, zd7 zd7Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        jv0 jv0Var = (jv0) zd7Var.a;
        if (list instanceof sy) {
            be4.c();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                jv0Var.n(i, ((Boolean) list.get(i2)).booleanValue());
                i2++;
            }
            return;
        }
        jv0Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Boolean) list.get(i4)).getClass();
            i3++;
        }
        jv0Var.C(i3);
        while (i2 < list.size()) {
            jv0Var.l(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    public static void n(int i, List list, zd7 zd7Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        jv0 jv0Var = (jv0) zd7Var.a;
        if (list instanceof kk1) {
            be4.c();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                jv0Var.s(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        jv0Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        jv0Var.C(i3);
        while (i2 < list.size()) {
            jv0Var.t(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static void o(int i, List list, zd7 zd7Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        jv0 jv0Var = (jv0) zd7Var.a;
        if (list instanceof tl2) {
            be4.c();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                jv0Var.u(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        jv0Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += jv0.i(((Integer) list.get(i4)).intValue());
        }
        jv0Var.C(i3);
        while (i2 < list.size()) {
            jv0Var.v(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void p(int i, List list, zd7 zd7Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        jv0 jv0Var = (jv0) zd7Var.a;
        if (list instanceof tl2) {
            be4.c();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                jv0Var.q(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        jv0Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        jv0Var.C(i3);
        while (i2 < list.size()) {
            jv0Var.r(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void q(int i, List list, zd7 zd7Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        jv0 jv0Var = (jv0) zd7Var.a;
        if (list instanceof i33) {
            be4.c();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                jv0Var.s(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        jv0Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        jv0Var.C(i3);
        while (i2 < list.size()) {
            jv0Var.t(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void r(int i, List list, zd7 zd7Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        jv0 jv0Var = (jv0) zd7Var.a;
        if (list instanceof qy1) {
            be4.c();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                jv0Var.q(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        jv0Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            i3 += 4;
        }
        jv0Var.C(i3);
        while (i2 < list.size()) {
            jv0Var.r(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    public static void s(int i, List list, zd7 zd7Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        jv0 jv0Var = (jv0) zd7Var.a;
        if (list instanceof tl2) {
            be4.c();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                jv0Var.u(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        jv0Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += jv0.i(((Integer) list.get(i4)).intValue());
        }
        jv0Var.C(i3);
        while (i2 < list.size()) {
            jv0Var.v(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void t(int i, List list, zd7 zd7Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        jv0 jv0Var = (jv0) zd7Var.a;
        if (list instanceof i33) {
            be4.c();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                jv0Var.D(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        jv0Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += jv0.i(((Long) list.get(i4)).longValue());
        }
        jv0Var.C(i3);
        while (i2 < list.size()) {
            jv0Var.E(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void u(int i, List list, zd7 zd7Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        jv0 jv0Var = (jv0) zd7Var.a;
        if (list instanceof tl2) {
            be4.c();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                jv0Var.q(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        jv0Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        jv0Var.C(i3);
        while (i2 < list.size()) {
            jv0Var.r(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void v(int i, List list, zd7 zd7Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        jv0 jv0Var = (jv0) zd7Var.a;
        if (list instanceof i33) {
            be4.c();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                jv0Var.s(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        jv0Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        jv0Var.C(i3);
        while (i2 < list.size()) {
            jv0Var.t(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void w(int i, List list, zd7 zd7Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        jv0 jv0Var = (jv0) zd7Var.a;
        if (list instanceof tl2) {
            be4.c();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                jv0Var.B(i, (intValue << 1) ^ (intValue >> 31));
                i2++;
            }
            return;
        }
        jv0Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            int intValue2 = ((Integer) list.get(i4)).intValue();
            i3 += jv0.h((intValue2 << 1) ^ (intValue2 >> 31));
        }
        jv0Var.C(i3);
        while (i2 < list.size()) {
            int intValue3 = ((Integer) list.get(i2)).intValue();
            jv0Var.C((intValue3 << 1) ^ (intValue3 >> 31));
            i2++;
        }
    }

    public static void x(int i, List list, zd7 zd7Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        jv0 jv0Var = (jv0) zd7Var.a;
        if (list instanceof i33) {
            be4.c();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                jv0Var.D(i, (longValue << 1) ^ (longValue >> 63));
                i2++;
            }
            return;
        }
        jv0Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            long longValue2 = ((Long) list.get(i4)).longValue();
            i3 += jv0.i((longValue2 << 1) ^ (longValue2 >> 63));
        }
        jv0Var.C(i3);
        while (i2 < list.size()) {
            long longValue3 = ((Long) list.get(i2)).longValue();
            jv0Var.E((longValue3 << 1) ^ (longValue3 >> 63));
            i2++;
        }
    }

    public static void y(int i, List list, zd7 zd7Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        jv0 jv0Var = (jv0) zd7Var.a;
        if (list instanceof tl2) {
            be4.c();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                jv0Var.B(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        jv0Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += jv0.h(((Integer) list.get(i4)).intValue());
        }
        jv0Var.C(i3);
        while (i2 < list.size()) {
            jv0Var.C(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void z(int i, List list, zd7 zd7Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        jv0 jv0Var = (jv0) zd7Var.a;
        if (list instanceof i33) {
            be4.c();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                jv0Var.D(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        jv0Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += jv0.i(((Long) list.get(i4)).longValue());
        }
        jv0Var.C(i3);
        while (i2 < list.size()) {
            jv0Var.E(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static Object j(Object obj, int i, yl2 yl2Var, Object obj2, rr6 rr6Var) {
        return obj2;
    }
}
