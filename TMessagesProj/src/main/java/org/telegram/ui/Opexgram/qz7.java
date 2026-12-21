package org.telegram.ui.Opexgram;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;

public final class qz7 extends wb8 {
    private static final qz7 zzb;
    private uc8 zzd = ik8.e;

    static {
        qz7 qz7Var = new qz7();
        zzb = qz7Var;
        wb8.k(qz7.class, qz7Var);
    }

    public static kz7 n() {
        return (kz7) zzb.f();
    }

    public static void o(qz7 qz7Var, ArrayList arrayList) {
        uc8 uc8Var = qz7Var.zzd;
        if (!((u18) uc8Var).a) {
            uc8Var = uc8Var.zzd(uc8Var.size() << 1);
            qz7Var.zzd = uc8Var;
        }
        Charset charset = bd8.a;
        int size = arrayList.size();
        if (uc8Var instanceof ArrayList) {
            ((ArrayList) uc8Var).ensureCapacity(uc8Var.size() + size);
        } else if (uc8Var instanceof ik8) {
            ik8 ik8Var = (ik8) uc8Var;
            int i = ik8Var.c + size;
            int length = ik8Var.b.length;
            if (i > length) {
                if (length != 0) {
                    while (length < i) {
                        length = Math.max(((length * 3) / 2) + 1, 10);
                    }
                    ik8Var.b = Arrays.copyOf(ik8Var.b, length);
                } else {
                    ik8Var.b = new Object[Math.max(i, 10)];
                }
            }
        }
        int size2 = uc8Var.size();
        int size3 = arrayList.size();
        for (int i2 = 0; i2 < size3; i2++) {
            Object obj = arrayList.get(i2);
            if (obj == null) {
                String j = nv1.j(uc8Var.size() - size2, "Element at index ", " is null.");
                int size4 = uc8Var.size();
                while (true) {
                    size4--;
                    if (size4 < size2) {
                        f67.j(j);
                        return;
                    }
                    uc8Var.remove(size4);
                }
            } else {
                uc8Var.add(obj);
            }
        }
    }

    @Override // wb8
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ok8(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", dz7.class});
        }
        if (i2 == 3) {
            return new qz7();
        }
        if (i2 == 4) {
            return new kz7(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
