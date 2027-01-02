package org.telegram.ui.Opexgram;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;

public abstract class b50 {
    public static final int[] a = {2002, 2000, 1920, 1601, 1600, 1001, 1000, 960, 800, 800, 480, 400, 400, ConnectionsManager.RequestFlagListenAfterCancel};

    public static gb5 a(f42 f42Var, ArrayList arrayList) {
        pj2 p = sj2.p();
        for (int i = 0; i < arrayList.size(); i++) {
            Bundle bundle = (Bundle) arrayList.get(i);
            bundle.getClass();
            p.c(f42Var.apply(bundle));
        }
        return p.f();
    }

    public static void b(sr4 sr4Var, int i) {
        sr4Var.K(7);
        byte[] bArr = sr4Var.a;
        bArr[0] = -84;
        bArr[1] = 64;
        bArr[2] = -1;
        bArr[3] = -1;
        bArr[4] = (byte) ((i >> 16) & 255);
        bArr[5] = (byte) ((i >> 8) & 255);
        bArr[6] = (byte) (i & 255);
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0080, code lost:

        if (r9 == 11) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0085, code lost:

        if (r9 != 11) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x008a, code lost:

        if (r9 != 8) goto L45;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static f3 c(cb0 cb0Var) {
        int i;
        int i2;
        int f = cb0Var.f(16);
        int f2 = cb0Var.f(16);
        if (f2 == 65535) {
            f2 = cb0Var.f(24);
            i = 7;
        } else {
            i = 4;
        }
        int i3 = f2 + i;
        if (f == 44097) {
            i3 += 2;
        }
        if (cb0Var.f(2) == 3) {
            do {
                cb0Var.f(2);
            } while (cb0Var.e());
        }
        int f3 = cb0Var.f(10);
        if (cb0Var.e() && cb0Var.f(3) > 0) {
            cb0Var.n(2);
        }
        int i4 = cb0Var.e() ? 48000 : 44100;
        int f4 = cb0Var.f(4);
        int[] iArr = a;
        if (i4 == 44100 && f4 == 13) {
            i2 = iArr[f4];
        } else if (i4 != 48000 || f4 >= 14) {
            i2 = 0;
        } else {
            int i5 = iArr[f4];
            int i6 = f3 % 5;
            if (i6 != 1) {
                if (i6 == 2) {
                    if (f4 != 8) {
                    }
                    i2 = i5 + 1;
                } else if (i6 != 3) {
                    if (i6 == 4) {
                        if (f4 != 3) {
                            if (f4 != 8) {
                            }
                        }
                        i2 = i5 + 1;
                    }
                    i2 = i5;
                }
            }
            if (f4 != 3) {
            }
            i2 = i5 + 1;
        }
        return new f3(i4, i3, i2);
    }

    public static void d(cb0 cb0Var, e3 e3Var) {
        int f = cb0Var.f(5);
        cb0Var.n(2);
        if (cb0Var.e()) {
            cb0Var.n(5);
        }
        if (f >= 7 && f <= 10) {
            cb0Var.m();
        }
        if (cb0Var.e()) {
            int f2 = cb0Var.f(3);
            if (e3Var.b == -1 && f >= 0 && f <= 15 && (f2 == 0 || f2 == 1)) {
                e3Var.b = f;
            }
            if (cb0Var.e()) {
                f(cb0Var);
            }
        }
    }

    public static void e(cb0 cb0Var, e3 e3Var) {
        cb0Var.n(2);
        boolean e = cb0Var.e();
        int f = cb0Var.f(8);
        for (int i = 0; i < f; i++) {
            cb0Var.n(2);
            if (cb0Var.e()) {
                cb0Var.n(5);
            }
            if (e) {
                cb0Var.n(24);
            } else {
                if (cb0Var.e()) {
                    if (!cb0Var.e()) {
                        cb0Var.n(4);
                    }
                    e3Var.c = cb0Var.f(6) + 1;
                }
                cb0Var.n(4);
            }
        }
        if (cb0Var.e()) {
            cb0Var.n(3);
            if (cb0Var.e()) {
                f(cb0Var);
            }
        }
    }

    public static void f(cb0 cb0Var) {
        try {
        int f = cb0Var.f(6);
        if (f < 2 || f > 42) {
            throw wr4.d(String.format("Invalid language tag bytes number: %d. Must be between 2 and 42.", Integer.valueOf(f)));
        }
        cb0Var.n(f << 3);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public static ArrayList g(Collection collection, f42 f42Var) {
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add((Bundle) f42Var.apply(it.next()));
        }
        return arrayList;
    }
}
