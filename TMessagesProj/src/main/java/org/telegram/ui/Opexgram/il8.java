package org.telegram.ui.Opexgram;
import java.util.Arrays;
import java.util.List;

public abstract class il8 {
    public static final cp9 a;

    static {
        ck8 ck8Var = ck8.c;
        a = new cp9((byte) 27);
    }

    public static void a(int i, List list, k95 k95Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        v58 v58Var = (v58) k95Var.b;
        int i2 = 0;
        if (!(list instanceof bc8)) {
            if (!z) {
                while (i2 < list.size()) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    v58Var.n(i, (intValue << 1) ^ (intValue >> 31));
                    i2++;
                }
                return;
            }
            v58Var.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                int intValue2 = ((Integer) list.get(i4)).intValue();
                i3 += v58.b((intValue2 << 1) ^ (intValue2 >> 31));
            }
            v58Var.o(i3);
            while (i2 < list.size()) {
                int intValue3 = ((Integer) list.get(i2)).intValue();
                v58Var.o((intValue3 << 1) ^ (intValue3 >> 31));
                i2++;
            }
            return;
        }
        bc8 bc8Var = (bc8) list;
        if (!z) {
            while (i2 < bc8Var.c) {
                int i5 = bc8Var.i(i2);
                v58Var.n(i, (i5 << 1) ^ (i5 >> 31));
                i2++;
            }
            return;
        }
        v58Var.m(i, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < bc8Var.c; i7++) {
            int i8 = bc8Var.i(i7);
            i6 += v58.b((i8 << 1) ^ (i8 >> 31));
        }
        v58Var.o(i6);
        while (i2 < bc8Var.c) {
            int i9 = bc8Var.i(i2);
            v58Var.o((i9 << 1) ^ (i9 >> 31));
            i2++;
        }
    }

    public static void b(int i, List list, k95 k95Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        v58 v58Var = (v58) k95Var.b;
        if (list instanceof gg8) {
            be4.c();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                v58Var.p(i, (longValue << 1) ^ (longValue >> 63));
                i2++;
            }
            return;
        }
        v58Var.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            long longValue2 = ((Long) list.get(i4)).longValue();
            i3 += v58.c((longValue2 << 1) ^ (longValue2 >> 63));
        }
        v58Var.o(i3);
        while (i2 < list.size()) {
            long longValue3 = ((Long) list.get(i2)).longValue();
            v58Var.q((longValue3 << 1) ^ (longValue3 >> 63));
            i2++;
        }
    }

    public static void c(int i, List list, k95 k95Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        v58 v58Var = (v58) k95Var.b;
        int i2 = 0;
        if (!(list instanceof bc8)) {
            if (!z) {
                while (i2 < list.size()) {
                    v58Var.n(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            v58Var.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += v58.b(((Integer) list.get(i4)).intValue());
            }
            v58Var.o(i3);
            while (i2 < list.size()) {
                v58Var.o(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        bc8 bc8Var = (bc8) list;
        if (!z) {
            while (i2 < bc8Var.c) {
                v58Var.n(i, bc8Var.i(i2));
                i2++;
            }
            return;
        }
        v58Var.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < bc8Var.c; i6++) {
            i5 += v58.b(bc8Var.i(i6));
        }
        v58Var.o(i5);
        while (i2 < bc8Var.c) {
            v58Var.o(bc8Var.i(i2));
            i2++;
        }
    }

    public static void d(int i, List list, k95 k95Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        v58 v58Var = (v58) k95Var.b;
        if (list instanceof gg8) {
            be4.c();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                v58Var.p(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        v58Var.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += v58.c(((Long) list.get(i4)).longValue());
        }
        v58Var.o(i3);
        while (i2 < list.size()) {
            v58Var.q(((Long) list.get(i2)).longValue());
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
        if (!(list instanceof bc8)) {
            int i2 = 0;
            while (i < size) {
                i2 += v58.c(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        bc8 bc8Var = (bc8) list;
        int i3 = 0;
        while (i < size) {
            i3 += v58.c(bc8Var.i(i));
            i++;
        }
        return i3;
    }

    public static int g(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (v58.b(i << 3) + 4) * size;
    }

    public static int h(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (v58.b(i << 3) + 8) * size;
    }

    public static int i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof bc8)) {
            int i2 = 0;
            while (i < size) {
                i2 += v58.c(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        bc8 bc8Var = (bc8) list;
        int i3 = 0;
        while (i < size) {
            i3 += v58.c(bc8Var.i(i));
            i++;
        }
        return i3;
    }

    public static int j(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof gg8) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += v58.c(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static int k(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof bc8)) {
            int i2 = 0;
            while (i < size) {
                int intValue = ((Integer) list.get(i)).intValue();
                i2 += v58.b((intValue << 1) ^ (intValue >> 31));
                i++;
            }
            return i2;
        }
        bc8 bc8Var = (bc8) list;
        int i3 = 0;
        while (i < size) {
            int i4 = bc8Var.i(i);
            i3 += v58.b((i4 << 1) ^ (i4 >> 31));
            i++;
        }
        return i3;
    }

    public static int l(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof gg8) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            long longValue = ((Long) list.get(i2)).longValue();
            i += v58.c((longValue << 1) ^ (longValue >> 63));
        }
        return i;
    }

    public static int m(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof bc8)) {
            int i2 = 0;
            while (i < size) {
                i2 += v58.b(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        bc8 bc8Var = (bc8) list;
        int i3 = 0;
        while (i < size) {
            i3 += v58.b(bc8Var.i(i));
            i++;
        }
        return i3;
    }

    public static int n(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof gg8) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += v58.c(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void o(Object obj, Object obj2) {
        wb8 wb8Var = (wb8) obj;
        co8 co8Var = wb8Var.zzc;
        co8 co8Var2 = ((wb8) obj2).zzc;
        co8 co8Var3 = co8.f;
        if (!co8Var3.equals(co8Var2)) {
            if (co8Var3.equals(co8Var)) {
                int i = co8Var.a + co8Var2.a;
                int[] copyOf = Arrays.copyOf(co8Var.b, i);
                System.arraycopy(co8Var2.b, 0, copyOf, co8Var.a, co8Var2.a);
                Object[] copyOf2 = Arrays.copyOf(co8Var.c, i);
                System.arraycopy(co8Var2.c, 0, copyOf2, co8Var.a, co8Var2.a);
                co8Var = new co8(i, copyOf, copyOf2, true);
            } else {
                co8Var.getClass();
                if (!co8Var2.equals(co8Var3)) {
                    if (!co8Var.e) {
                        f67.c();
                        return;
                    }
                    int i2 = co8Var.a + co8Var2.a;
                    co8Var.e(i2);
                    System.arraycopy(co8Var2.b, 0, co8Var.b, co8Var.a, co8Var2.a);
                    System.arraycopy(co8Var2.c, 0, co8Var.c, co8Var.a, co8Var2.a);
                    co8Var.a = i2;
                }
            }
        }
        wb8Var.zzc = co8Var;
    }

    public static void p(int i, List list, k95 k95Var, boolean z) {
        try {
        if (list == null || list.isEmpty()) {
            return;
        }
        v58 v58Var = (v58) k95Var.b;
        int i2 = v58Var.c;
        byte[] bArr = v58Var.b;
        if (list instanceof m28) {
            be4.c();
            return;
        }
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                byte booleanValue = (byte) (((Boolean) list.get(i3)).booleanValue() ? 1 : 0);
                v58Var.o(i << 3);
                int i4 = v58Var.d;
                int i5 = i4 + 1;
                try {
                    bArr[i4] = booleanValue;
                    v58Var.d = i5;
                    i3++;
                } catch (IndexOutOfBoundsException e) {
                    throw new iv0(i5, i2, 1, e);
                }
            }
            return;
        }
        v58Var.m(i, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            ((Boolean) list.get(i7)).getClass();
            i6++;
        }
        v58Var.o(i6);
        while (i3 < list.size()) {
            byte booleanValue2 = (byte) (((Boolean) list.get(i3)).booleanValue() ? 1 : 0);
            int i8 = v58Var.d;
            int i9 = i8 + 1;
            try {
                bArr[i8] = booleanValue2;
                v58Var.d = i9;
                i3++;
            } catch (IndexOutOfBoundsException e2) {
                throw new iv0(i9, i2, 1, e2);
            }
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public static void q(int i, List list, k95 k95Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        v58 v58Var = (v58) k95Var.b;
        if (list instanceof s68) {
            be4.c();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                v58Var.h(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        v58Var.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        v58Var.o(i3);
        while (i2 < list.size()) {
            v58Var.i(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static void r(int i, List list, k95 k95Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        v58 v58Var = (v58) k95Var.b;
        int i2 = 0;
        if (!(list instanceof bc8)) {
            if (!z) {
                while (i2 < list.size()) {
                    v58Var.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            v58Var.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += v58.c(((Integer) list.get(i4)).intValue());
            }
            v58Var.o(i3);
            while (i2 < list.size()) {
                v58Var.k(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        bc8 bc8Var = (bc8) list;
        if (!z) {
            while (i2 < bc8Var.c) {
                v58Var.j(i, bc8Var.i(i2));
                i2++;
            }
            return;
        }
        v58Var.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < bc8Var.c; i6++) {
            i5 += v58.c(bc8Var.i(i6));
        }
        v58Var.o(i5);
        while (i2 < bc8Var.c) {
            v58Var.k(bc8Var.i(i2));
            i2++;
        }
    }

    public static void s(int i, List list, k95 k95Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        v58 v58Var = (v58) k95Var.b;
        int i2 = 0;
        if (!(list instanceof bc8)) {
            if (!z) {
                while (i2 < list.size()) {
                    v58Var.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            v58Var.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            v58Var.o(i3);
            while (i2 < list.size()) {
                v58Var.g(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        bc8 bc8Var = (bc8) list;
        if (!z) {
            while (i2 < bc8Var.c) {
                v58Var.f(i, bc8Var.i(i2));
                i2++;
            }
            return;
        }
        v58Var.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < bc8Var.c; i6++) {
            bc8Var.i(i6);
            i5 += 4;
        }
        v58Var.o(i5);
        while (i2 < bc8Var.c) {
            v58Var.g(bc8Var.i(i2));
            i2++;
        }
    }

    public static void t(int i, List list, k95 k95Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        v58 v58Var = (v58) k95Var.b;
        if (list instanceof gg8) {
            be4.c();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                v58Var.h(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        v58Var.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        v58Var.o(i3);
        while (i2 < list.size()) {
            v58Var.i(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void u(int i, List list, k95 k95Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        v58 v58Var = (v58) k95Var.b;
        if (list instanceof d98) {
            be4.c();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                v58Var.f(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        v58Var.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            i3 += 4;
        }
        v58Var.o(i3);
        while (i2 < list.size()) {
            v58Var.g(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    public static void v(int i, List list, k95 k95Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        v58 v58Var = (v58) k95Var.b;
        int i2 = 0;
        if (!(list instanceof bc8)) {
            if (!z) {
                while (i2 < list.size()) {
                    v58Var.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            v58Var.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += v58.c(((Integer) list.get(i4)).intValue());
            }
            v58Var.o(i3);
            while (i2 < list.size()) {
                v58Var.k(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        bc8 bc8Var = (bc8) list;
        if (!z) {
            while (i2 < bc8Var.c) {
                v58Var.j(i, bc8Var.i(i2));
                i2++;
            }
            return;
        }
        v58Var.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < bc8Var.c; i6++) {
            i5 += v58.c(bc8Var.i(i6));
        }
        v58Var.o(i5);
        while (i2 < bc8Var.c) {
            v58Var.k(bc8Var.i(i2));
            i2++;
        }
    }

    public static void w(int i, List list, k95 k95Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        v58 v58Var = (v58) k95Var.b;
        if (list instanceof gg8) {
            be4.c();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                v58Var.p(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        v58Var.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += v58.c(((Long) list.get(i4)).longValue());
        }
        v58Var.o(i3);
        while (i2 < list.size()) {
            v58Var.q(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void x(int i, List list, k95 k95Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        v58 v58Var = (v58) k95Var.b;
        int i2 = 0;
        if (!(list instanceof bc8)) {
            if (!z) {
                while (i2 < list.size()) {
                    v58Var.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            v58Var.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            v58Var.o(i3);
            while (i2 < list.size()) {
                v58Var.g(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        bc8 bc8Var = (bc8) list;
        if (!z) {
            while (i2 < bc8Var.c) {
                v58Var.f(i, bc8Var.i(i2));
                i2++;
            }
            return;
        }
        v58Var.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < bc8Var.c; i6++) {
            bc8Var.i(i6);
            i5 += 4;
        }
        v58Var.o(i5);
        while (i2 < bc8Var.c) {
            v58Var.g(bc8Var.i(i2));
            i2++;
        }
    }

    public static void y(int i, List list, k95 k95Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        v58 v58Var = (v58) k95Var.b;
        if (list instanceof gg8) {
            be4.c();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                v58Var.h(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        v58Var.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        v58Var.o(i3);
        while (i2 < list.size()) {
            v58Var.i(((Long) list.get(i2)).longValue());
            i2++;
        }
    }
}
