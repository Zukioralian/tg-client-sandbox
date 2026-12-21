package org.telegram.ui.Opexgram;
import org.telegram.tgnet.ConnectionsManager;

public final class hd9 extends vo9 {
    private static final hd9 zzb;
    private int zzd;
    private dg9 zze;
    private boolean zzf;
    private long zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private qj9 zzm;
    private int zzn;
    private int zzo;
    private boolean zzp;
    private int zzq;
    private int zzr;
    private boolean zzs;

    static {
        hd9 hd9Var = new hd9();
        zzb = hd9Var;
        vo9.e(hd9.class, hd9Var);
    }

    public static gd9 l() {
        return (gd9) zzb.j();
    }

    public static gd9 m(hd9 hd9Var) {
        uo9 j = zzb.j();
        vo9 vo9Var = j.a;
        if (!vo9Var.equals(hd9Var)) {
            if (!j.b.g()) {
                vo9 vo9Var2 = (vo9) vo9Var.h(4, null);
                rq9.c.a(vo9Var2.getClass()).c(vo9Var2, j.b);
                j.b = vo9Var2;
            }
            vo9 vo9Var3 = j.b;
            rq9.c.a(vo9Var3.getClass()).c(vo9Var3, hd9Var);
        }
        return (gd9) j;
    }

    public static hd9 n() {
        return zzb;
    }

    public static /* synthetic */ void o(hd9 hd9Var, dg9 dg9Var) {
        hd9Var.zze = dg9Var;
        hd9Var.zzd |= 1;
    }

    public static /* synthetic */ void p(hd9 hd9Var, boolean z) {
        hd9Var.zzd |= 2;
        hd9Var.zzf = z;
    }

    public static /* synthetic */ void q(hd9 hd9Var, long j) {
        hd9Var.zzd |= 4;
        hd9Var.zzg = j;
    }

    public static /* synthetic */ void r(hd9 hd9Var, int i) {
        hd9Var.zzd |= 64;
        hd9Var.zzk = i;
    }

    public static /* synthetic */ void s(hd9 hd9Var, int i) {
        hd9Var.zzd |= ConnectionsManager.RequestFlagNeedQuickAck;
        hd9Var.zzl = i;
    }

    public static /* synthetic */ void t(hd9 hd9Var, int i) {
        hd9Var.zzd |= ConnectionsManager.RequestFlagDoNotWaitFloodWait;
        hd9Var.zzo = i;
    }

    public static /* synthetic */ void u(hd9 hd9Var, boolean z) {
        hd9Var.zzd |= ConnectionsManager.RequestFlagListenAfterCancel;
        hd9Var.zzp = z;
    }

    public static /* synthetic */ void v(hd9 hd9Var, int i) {
        hd9Var.zzd |= 4096;
        hd9Var.zzq = i;
    }

    public static /* synthetic */ void w(hd9 hd9Var, int i) {
        hd9Var.zzd |= 8192;
        hd9Var.zzr = i;
    }

    public static /* synthetic */ void x(hd9 hd9Var, boolean z) {
        hd9Var.zzd |= 16384;
        hd9Var.zzs = z;
    }

    @Override // vo9
    public final Object h(int i, vo9 vo9Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new tq9(zzb, "\u0001\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဇ\u0001\u0003စ\u0002\u0004ဆ\u0003\u0005᠌\u0004\u0006᠌\u0005\u0007င\u0006\bင\u0007\tဉ\b\n᠌\t\u000bင\n\fဇ\u000b\rင\f\u000eင\r\u000fဇ\u000e", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", ke2.h, "zzj", su0.h, "zzk", "zzl", "zzm", "zzn", cp9.n, "zzo", "zzp", "zzq", "zzr", "zzs"});
        }
        if (i2 == 3) {
            return new hd9();
        }
        if (i2 == 4) {
            return new gd9(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
