package org.telegram.ui.Opexgram;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;

public abstract class y69 {
    public static final Class a;
    public static final f99 b;
    public static final f99 c;
    public static final f99 d;

    static {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        a = cls;
        b = d(false);
        c = d(true);
        d = new f99();
    }

    public static int A(List list) {
        return list.size() << 2;
    }

    public static void B(int i, List list, vn5 vn5Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ft8 ft8Var = (ft8) vn5Var.b;
        if (!z) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                int intValue = ((Integer) list.get(i2)).intValue();
                ft8Var.c(i, 0);
                ft8Var.b(intValue);
            }
            return;
        }
        ft8Var.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += ft8.p(((Integer) list.get(i4)).intValue());
        }
        ft8Var.g(i3);
        for (int i5 = 0; i5 < list.size(); i5++) {
            ft8Var.b(((Integer) list.get(i5)).intValue());
        }
    }

    public static int C(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return ft8.r(i) * size;
    }

    public static int D(List list) {
        return list.size() << 3;
    }

    public static void E(int i, List list, vn5 vn5Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ft8 ft8Var = (ft8) vn5Var.b;
        if (!z) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                int intValue = ((Integer) list.get(i2)).intValue();
                ft8Var.c(i, 0);
                ft8Var.g(intValue);
            }
            return;
        }
        ft8Var.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += ft8.t(((Integer) list.get(i4)).intValue());
        }
        ft8Var.g(i3);
        for (int i5 = 0; i5 < list.size(); i5++) {
            ft8Var.g(((Integer) list.get(i5)).intValue());
        }
    }

    public static void F(int i, List list, vn5 vn5Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ft8 ft8Var = (ft8) vn5Var.b;
        if (!z) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                int intValue = ((Integer) list.get(i2)).intValue();
                ft8Var.c(i, 0);
                ft8Var.g((intValue << 1) ^ (intValue >> 31));
            }
            return;
        }
        ft8Var.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            int intValue2 = ((Integer) list.get(i4)).intValue();
            i3 += ft8.t((intValue2 << 1) ^ (intValue2 >> 31));
        }
        ft8Var.g(i3);
        for (int i5 = 0; i5 < list.size(); i5++) {
            int intValue3 = ((Integer) list.get(i5)).intValue();
            ft8Var.g((intValue3 << 1) ^ (intValue3 >> 31));
        }
    }

    public static void G(int i, List list, vn5 vn5Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ft8 ft8Var = (ft8) vn5Var.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                ft8Var.c(i, 5);
                ft8Var.l(intValue);
                i2++;
            }
            return;
        }
        ft8Var.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        ft8Var.g(i3);
        while (i2 < list.size()) {
            ft8Var.l(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void H(int i, List list, vn5 vn5Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ft8 ft8Var = (ft8) vn5Var.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                ft8Var.c(i, 5);
                ft8Var.l(intValue);
                i2++;
            }
            return;
        }
        ft8Var.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        ft8Var.g(i3);
        while (i2 < list.size()) {
            ft8Var.l(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void I(int i, List list, vn5 vn5Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ft8 ft8Var = (ft8) vn5Var.b;
        if (!z) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                int intValue = ((Integer) list.get(i2)).intValue();
                ft8Var.c(i, 0);
                ft8Var.b(intValue);
            }
            return;
        }
        ft8Var.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += ft8.p(((Integer) list.get(i4)).intValue());
        }
        ft8Var.g(i3);
        for (int i5 = 0; i5 < list.size(); i5++) {
            ft8Var.b(((Integer) list.get(i5)).intValue());
        }
    }

    public static void J(int i, List list, vn5 vn5Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ft8 ft8Var = (ft8) vn5Var.b;
        if (!z) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                boolean booleanValue = ((Boolean) list.get(i2)).booleanValue();
                ft8Var.c(i, 0);
                ft8Var.a(booleanValue ? (byte) 1 : (byte) 0);
            }
            return;
        }
        ft8Var.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Boolean) list.get(i4)).getClass();
            i3++;
        }
        ft8Var.g(i3);
        for (int i5 = 0; i5 < list.size(); i5++) {
            ft8Var.a(((Boolean) list.get(i5)).booleanValue() ? (byte) 1 : (byte) 0);
        }
    }

    public static int a(int i, Object obj, q69 q69Var) {
        jn8 jn8Var = (jn8) obj;
        int t = ft8.t(i << 3);
        int c2 = jn8Var.c();
        if (c2 == -1) {
            c2 = q69Var.zzb(jn8Var);
            jn8Var.b(c2);
        }
        return s47.s(c2, c2, t);
    }

    public static int b(int i, List list, q69 q69Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int m = ft8.m(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            jn8 jn8Var = (jn8) list.get(i2);
            int c2 = jn8Var.c();
            if (c2 == -1) {
                c2 = q69Var.zzb(jn8Var);
                jn8Var.b(c2);
            }
            m = s47.s(c2, c2, m);
        }
        return m;
    }

    public static int c(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof k19) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += ft8.o(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static f99 d(boolean z) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls != null) {
            try {
                return (f99) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
            } catch (Throwable unused2) {
            }
        }
        return null;
    }

    public static void e(int i, List list, vn5 vn5Var) {
        try {
        if (list == null || list.isEmpty()) {
            return;
        }
        ft8 ft8Var = (ft8) vn5Var.b;
        byte[] bArr = ft8Var.b;
        if (!(list instanceof y09)) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                String str = (String) list.get(i2);
                ft8Var.c(i, 2);
                int i3 = ft8Var.d;
                try {
                    int t = ft8.t(str.length() * 3);
                    int t2 = ft8.t(str.length());
                    if (t2 == t) {
                        int i4 = i3 + t2;
                        ft8Var.d = i4;
                        int b2 = ka9.a.b(str, bArr, i4, ft8Var.e());
                        ft8Var.d = i3;
                        ft8Var.g((b2 - i3) - t2);
                        ft8Var.d = b2;
                    } else {
                        ft8Var.g(ka9.a(str));
                        ft8Var.d = ka9.a.b(str, bArr, ft8Var.d, ft8Var.e());
                    }
                } catch (IndexOutOfBoundsException e) {
                    throw new gt8(e);
                } catch (ta9 e2) {
                    ft8Var.d = i3;
                    ft8.e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e2);
                    byte[] bytes = str.getBytes(ay8.a);
                    try { if (false) OpexgramThrow.declare(gt8.class);
                        ft8Var.g(bytes.length);
                        ft8Var.k(bytes, 0, bytes.length);
                    } catch (gt8 e3) {
                        throw e3;
                    } catch (IndexOutOfBoundsException e4) {
                        throw new gt8(e4);
                    }
                }
            }
            return;
        }
        y09 y09Var = (y09) list;
        for (int i5 = 0; i5 < list.size(); i5++) {
            Object d2 = y09Var.d(i5);
            if (d2 instanceof String) {
                String str2 = (String) d2;
                ft8Var.c(i, 2);
                int i6 = ft8Var.d;
                try {
                    int t3 = ft8.t(str2.length() * 3);
                    int t4 = ft8.t(str2.length());
                    if (t4 == t3) {
                        int i7 = i6 + t4;
                        ft8Var.d = i7;
                        int b3 = ka9.a.b(str2, bArr, i7, ft8Var.e());
                        ft8Var.d = i6;
                        ft8Var.g((b3 - i6) - t4);
                        ft8Var.d = b3;
                    } else {
                        ft8Var.g(ka9.a(str2));
                        ft8Var.d = ka9.a.b(str2, bArr, ft8Var.d, ft8Var.e());
                    }
                } catch (IndexOutOfBoundsException e5) {
                    throw new gt8(e5);
                } catch (ta9 e6) {
                    ft8Var.d = i6;
                    ft8.e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e6);
                    byte[] bytes2 = str2.getBytes(ay8.a);
                    try { if (false) OpexgramThrow.declare(gt8.class);
                        ft8Var.g(bytes2.length);
                        ft8Var.k(bytes2, 0, bytes2.length);
                    } catch (gt8 e7) {
                        throw e7;
                    } catch (IndexOutOfBoundsException e8) {
                        throw new gt8(e8);
                    }
                }
            } else {
                ms8 ms8Var = (ms8) d2;
                ft8Var.c(i, 2);
                ft8Var.g(ms8Var.i());
                ft8Var.k(ms8Var.b, ms8Var.m(), ms8Var.i());
            }
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public static void f(int i, List list, vn5 vn5Var, q69 q69Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        vn5Var.getClass();
        for (int i2 = 0; i2 < list.size(); i2++) {
            vn5Var.g(i, list.get(i2), q69Var);
        }
    }

    public static void g(int i, List list, vn5 vn5Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ft8 ft8Var = (ft8) vn5Var.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long doubleToRawLongBits = Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue());
                ft8Var.c(i, 1);
                ft8Var.j(doubleToRawLongBits);
                i2++;
            }
            return;
        }
        ft8Var.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        ft8Var.g(i3);
        while (i2 < list.size()) {
            ft8Var.j(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static void h(f99 f99Var, hx8 hx8Var, hx8 hx8Var2) {
        f99Var.getClass();
        i99 i99Var = hx8Var.zzb;
        i99 i99Var2 = hx8Var2.zzb;
        if (!i99Var2.equals(i99.f)) {
            int i = i99Var.a + i99Var2.a;
            int[] copyOf = Arrays.copyOf(i99Var.b, i);
            System.arraycopy(i99Var2.b, 0, copyOf, i99Var.a, i99Var2.a);
            Object[] copyOf2 = Arrays.copyOf(i99Var.c, i);
            System.arraycopy(i99Var2.c, 0, copyOf2, i99Var.a, i99Var2.a);
            i99Var = new i99(i, copyOf, copyOf2, true);
        }
        hx8Var.zzb = i99Var;
    }

    public static boolean i(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static int j(int i, List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        int m = ft8.m(i) * size;
        if (!(list instanceof y09)) {
            while (i2 < size) {
                Object obj = list.get(i2);
                if (obj instanceof ms8) {
                    int i3 = ((ms8) obj).i();
                    m = s47.s(i3, i3, m);
                } else {
                    m = ft8.f((String) obj) + m;
                }
                i2++;
            }
            return m;
        }
        y09 y09Var = (y09) list;
        while (i2 < size) {
            Object d2 = y09Var.d(i2);
            if (d2 instanceof ms8) {
                int i4 = ((ms8) d2).i();
                m = s47.s(i4, i4, m);
            } else {
                m = ft8.f((String) d2) + m;
            }
            i2++;
        }
        return m;
    }

    public static int k(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof k19) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += ft8.o(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void l(int i, List list, vn5 vn5Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        vn5Var.getClass();
        for (int i2 = 0; i2 < list.size(); i2++) {
            ft8 ft8Var = (ft8) vn5Var.b;
            ms8 ms8Var = (ms8) list.get(i2);
            ft8Var.c(i, 2);
            ft8Var.g(ms8Var.i());
            ft8Var.k(ms8Var.b, ms8Var.m(), ms8Var.i());
        }
    }

    public static void m(int i, List list, vn5 vn5Var, q69 q69Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        vn5Var.getClass();
        for (int i2 = 0; i2 < list.size(); i2++) {
            vn5Var.i(i, list.get(i2), q69Var);
        }
    }

    public static void n(int i, List list, vn5 vn5Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ft8 ft8Var = (ft8) vn5Var.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int floatToRawIntBits = Float.floatToRawIntBits(((Float) list.get(i2)).floatValue());
                ft8Var.c(i, 5);
                ft8Var.l(floatToRawIntBits);
                i2++;
            }
            return;
        }
        ft8Var.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            i3 += 4;
        }
        ft8Var.g(i3);
        while (i2 < list.size()) {
            ft8Var.l(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    public static int o(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int m = ft8.m(i) * size;
        for (int i2 = 0; i2 < list.size(); i2++) {
            int i3 = ((ms8) list.get(i2)).i();
            m = s47.s(i3, i3, m);
        }
        return m;
    }

    public static int p(List list) {
        int size = list.size();
        if (size != 0) {
            if (!(list instanceof k19)) {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    long longValue = ((Long) list.get(i2)).longValue();
                    i += ft8.o((longValue << 1) ^ (longValue >> 63));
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

    public static void q(int i, List list, vn5 vn5Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ft8 ft8Var = (ft8) vn5Var.b;
        if (!z) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                long longValue = ((Long) list.get(i2)).longValue();
                ft8Var.c(i, 0);
                ft8Var.d(longValue);
            }
            return;
        }
        ft8Var.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += ft8.o(((Long) list.get(i4)).longValue());
        }
        ft8Var.g(i3);
        for (int i5 = 0; i5 < list.size(); i5++) {
            ft8Var.d(((Long) list.get(i5)).longValue());
        }
    }

    public static int r(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof qx8)) {
            int i2 = 0;
            while (i < size) {
                i2 += ft8.p(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        qx8 qx8Var = (qx8) list;
        int i3 = 0;
        while (i < size) {
            qx8Var.j(i);
            i3 += ft8.p(qx8Var.b[i]);
            i++;
        }
        return i3;
    }

    public static void s(int i, List list, vn5 vn5Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ft8 ft8Var = (ft8) vn5Var.b;
        if (!z) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                long longValue = ((Long) list.get(i2)).longValue();
                ft8Var.c(i, 0);
                ft8Var.d(longValue);
            }
            return;
        }
        ft8Var.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += ft8.o(((Long) list.get(i4)).longValue());
        }
        ft8Var.g(i3);
        for (int i5 = 0; i5 < list.size(); i5++) {
            ft8Var.d(((Long) list.get(i5)).longValue());
        }
    }

    public static int t(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof qx8)) {
            int i2 = 0;
            while (i < size) {
                i2 += ft8.p(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        qx8 qx8Var = (qx8) list;
        int i3 = 0;
        while (i < size) {
            qx8Var.j(i);
            i3 += ft8.p(qx8Var.b[i]);
            i++;
        }
        return i3;
    }

    public static void u(int i, List list, vn5 vn5Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ft8 ft8Var = (ft8) vn5Var.b;
        if (!z) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                long longValue = ((Long) list.get(i2)).longValue();
                ft8Var.c(i, 0);
                ft8Var.d((longValue << 1) ^ (longValue >> 63));
            }
            return;
        }
        ft8Var.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            long longValue2 = ((Long) list.get(i4)).longValue();
            i3 += ft8.o((longValue2 << 1) ^ (longValue2 >> 63));
        }
        ft8Var.g(i3);
        for (int i5 = 0; i5 < list.size(); i5++) {
            long longValue3 = ((Long) list.get(i5)).longValue();
            ft8Var.d((longValue3 << 1) ^ (longValue3 >> 63));
        }
    }

    public static int v(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof qx8)) {
            int i2 = 0;
            while (i < size) {
                i2 += ft8.t(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        qx8 qx8Var = (qx8) list;
        int i3 = 0;
        while (i < size) {
            qx8Var.j(i);
            i3 += ft8.t(qx8Var.b[i]);
            i++;
        }
        return i3;
    }

    public static void w(int i, List list, vn5 vn5Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ft8 ft8Var = (ft8) vn5Var.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                ft8Var.c(i, 1);
                ft8Var.j(longValue);
                i2++;
            }
            return;
        }
        ft8Var.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        ft8Var.g(i3);
        while (i2 < list.size()) {
            ft8Var.j(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static int x(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof qx8)) {
            int i2 = 0;
            while (i < size) {
                int intValue = ((Integer) list.get(i)).intValue();
                i2 += ft8.t((intValue << 1) ^ (intValue >> 31));
                i++;
            }
            return i2;
        }
        qx8 qx8Var = (qx8) list;
        int i3 = 0;
        while (i < size) {
            qx8Var.j(i);
            int i4 = qx8Var.b[i];
            i3 += ft8.t((i4 << 1) ^ (i4 >> 31));
            i++;
        }
        return i3;
    }

    public static void y(int i, List list, vn5 vn5Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ft8 ft8Var = (ft8) vn5Var.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                ft8Var.c(i, 1);
                ft8Var.j(longValue);
                i2++;
            }
            return;
        }
        ft8Var.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        ft8Var.g(i3);
        while (i2 < list.size()) {
            ft8Var.j(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static int z(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return ft8.v(i) * size;
    }
}
