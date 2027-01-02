package org.telegram.ui.Opexgram;
import java.io.IOException;

public final class ar8 extends wb8 {
    private static final ar8 zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private zs8 zzh;
    private int zzi;

    static {
        ar8 ar8Var = new ar8();
        zzb = ar8Var;
        wb8.k(ar8.class, ar8Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [uk8] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, wb8] */
    public static ar8 n(byte[] bArr, h78 h78Var) {
        try {
        ar8 ar8Var = zzb;
        int length = bArr.length;
        if (length != 0) {
            ar8 r2 = (ar8) ar8Var.d(4);
            try { if (false) OpexgramThrow.declare(IOException.class);
                uk8 a = ck8.c.a(r2.getClass());
                j87 j87Var = new j87();
                h78Var.getClass();
                a.a(r2, bArr, 0, length, j87Var);
                a.zzf(r2);
                ar8Var = r2;
            } catch (nd8 e2) {
                throw e2;
            } catch (IOException e) {
                if (e.getCause() instanceof nd8) {
                    throw ((nd8) e.getCause());
                }
                throw new nd8(e.getMessage(), e);
            } catch (IndexOutOfBoundsException unused) {
                f67.n("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return null;
            } catch (on8 e3) {
                f67.n(e3.getMessage());
                return null;
            }
        }
        if (ar8Var == null || wb8.c(ar8Var, true)) {
            return ar8Var;
        }
        f67.n(new on8().getMessage());
        return null;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public static void p(ar8 ar8Var, xt8 xt8Var) {
        ar8Var.zzi = xt8Var.a;
        ar8Var.zzd |= 4;
    }

    public static /* synthetic */ void q(ar8 ar8Var, zs8 zs8Var) {
        ar8Var.zzh = zs8Var;
        ar8Var.zzd |= 2;
    }

    public static /* synthetic */ void r(ar8 ar8Var, zx8 zx8Var) {
        ar8Var.zzf = zx8Var;
        ar8Var.zze = 7;
    }

    public static /* synthetic */ void s(ar8 ar8Var, x09 x09Var) {
        ar8Var.zzf = x09Var;
        ar8Var.zze = 6;
    }

    public static /* synthetic */ void t(ar8 ar8Var, int i) {
        ar8Var.zzg = i - 1;
        ar8Var.zzd |= 1;
    }

    public static oq8 u() {
        return (oq8) zzb.f();
    }

    @Override // wb8
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ok8(zzb, "\u0004\u0006\u0001\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0004<\u0000\u0005᠌\u0002\u0006<\u0000\u0007<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", q08.c, "zzh", fw8.class, "zzi", q08.e, x09.class, zx8.class});
        }
        if (i2 == 3) {
            return new ar8();
        }
        if (i2 == 4) {
            return new oq8(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }

    public final zx8 o() {
        return this.zze == 7 ? (zx8) this.zzf : zx8.o();
    }
}
