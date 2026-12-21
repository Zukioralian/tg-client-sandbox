package org.telegram.ui.Opexgram;
import org.scilab.forge.jlatexmath.FontInfo;
import org.telegram.tgnet.ConnectionsManager;

public final class ev8 extends wb8 {
    private static final ev8 zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";
    private String zzg = "";
    private int zzh;
    private long zzi;
    private long zzj;
    private boolean zzk;
    private int zzl;
    private int zzm;
    private long zzn;

    static {
        ev8 ev8Var = new ev8();
        zzb = ev8Var;
        wb8.k(ev8.class, ev8Var);
    }

    public static /* synthetic */ void n(ev8 ev8Var, int i) {
        ev8Var.zzd |= ConnectionsManager.RequestFlagNeedQuickAck;
        ev8Var.zzl = i;
    }

    public static /* synthetic */ void o(ev8 ev8Var, int i) {
        ev8Var.zzd |= FontInfo.NUMBER_OF_CHAR_CODES;
        ev8Var.zzm = i;
    }

    public static /* synthetic */ void p(ev8 ev8Var, int i) {
        ev8Var.zzd |= 8;
        ev8Var.zzh = i;
    }

    public static /* synthetic */ void q(ev8 ev8Var, long j) {
        ev8Var.zzd |= 16;
        ev8Var.zzi = j;
    }

    public static /* synthetic */ void r(ev8 ev8Var, long j) {
        ev8Var.zzd |= 32;
        ev8Var.zzj = j;
    }

    public static /* synthetic */ void s(ev8 ev8Var) {
        ev8Var.zzd |= t90.AUDIO_CONTENT_BUFFER_SIZE;
        ev8Var.zzn = 772604006L;
    }

    public static /* synthetic */ void t(ev8 ev8Var, String str) {
        str.getClass();
        ev8Var.zzd |= 4;
        ev8Var.zzg = str;
    }

    public static /* synthetic */ void u(ev8 ev8Var) {
        ev8Var.zzd |= 64;
        ev8Var.zzk = false;
    }

    public static /* synthetic */ void v(ev8 ev8Var) {
        ev8Var.zzd |= 1;
        ev8Var.zze = "8.0.0";
    }

    public static /* synthetic */ void w(ev8 ev8Var, String str) {
        ev8Var.zzd |= 2;
        ev8Var.zzf = str;
    }

    public static uu8 x() {
        return (uu8) zzb.f();
    }

    @Override // wb8
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ok8(zzb, "\u0004\n\u0000\u0001\u0001\n\n\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0002\u0003င\u0003\u0004ဂ\u0004\u0005ဈ\u0001\u0006ဂ\u0005\u0007ဇ\u0006\bင\u0007\tင\b\nဂ\t", new Object[]{"zzd", "zze", "zzg", "zzh", "zzi", "zzf", "zzj", "zzk", "zzl", "zzm", "zzn"});
        }
        if (i2 == 3) {
            return new ev8();
        }
        if (i2 == 4) {
            return new uu8(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
