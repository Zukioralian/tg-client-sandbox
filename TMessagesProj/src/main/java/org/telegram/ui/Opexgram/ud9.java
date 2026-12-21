package org.telegram.ui.Opexgram;
import org.telegram.tgnet.ConnectionsManager;

public final class ud9 extends vo9 {
    private static final ud9 zzb;
    private dp9 zzA;
    private dp9 zzB;
    private dp9 zzC;
    private wj9 zzD;
    private int zzE;
    private int zzF;
    private dg9 zzG;
    private int zzH;
    private rd9 zzI;
    private dp9 zzJ;
    private dg9 zzK;
    private int zzL;
    private int zzM;
    private int zzN;
    private int zzO;
    private int zzP;
    private int zzQ;
    private rk9 zzR;
    private hd9 zzS;
    private he9 zzT;
    private cc9 zzU;
    private xh9 zzV;
    private tj9 zzW;
    private di9 zzX;
    private dp9 zzY;
    private int zzZ;
    private pi9 zzaa;
    private dp9 zzab;
    private boolean zzac;
    private boolean zzad;
    private int zzae;
    private lc9 zzaf;
    private nj9 zzag;
    private oh9 zzah;
    private mf9 zzai;
    private mi9 zzaj;
    private fk9 zzak;
    private of9 zzal;
    private int zzam;
    private int zzan;
    private int zzao;
    private dp9 zzap;
    private gl9 zzaq;
    private int zzd;
    private int zze;
    private long zzf;
    private long zzg;
    private int zzh;
    private xg9 zzi;
    private zi9 zzj;
    private ug9 zzk;
    private ng9 zzl;
    private nd9 zzm;
    private wi9 zzn;
    private zc9 zzo;
    private ok9 zzp;
    private kg9 zzr;
    private qk8 zzs;
    private int zzv;
    private ji9 zzw;
    private dp9 zzz;
    private byte zzar = 2;
    private String zzq = "";
    private String zzt = "";
    private String zzu = "";
    private String zzx = "";
    private yo9 zzy = wo9.d;

    static {
        ud9 ud9Var = new ud9();
        zzb = ud9Var;
        vo9.e(ud9.class, ud9Var);
    }

    public ud9() {
        sq9 sq9Var = sq9.d;
        this.zzz = sq9Var;
        this.zzA = sq9Var;
        this.zzB = sq9Var;
        this.zzC = sq9Var;
        this.zzJ = sq9Var;
        this.zzY = sq9Var;
        this.zzab = sq9Var;
        this.zzap = sq9Var;
    }

    public static sd9 m() {
        return (sd9) zzb.j();
    }

    public static sd9 n(ud9 ud9Var) {
        uo9 j = zzb.j();
        vo9 vo9Var = j.a;
        if (!vo9Var.equals(ud9Var)) {
            if (!j.b.g()) {
                vo9 vo9Var2 = (vo9) vo9Var.h(4, null);
                rq9.c.a(vo9Var2.getClass()).c(vo9Var2, j.b);
                j.b = vo9Var2;
            }
            vo9 vo9Var3 = j.b;
            rq9.c.a(vo9Var3.getClass()).c(vo9Var3, ud9Var);
        }
        return (sd9) j;
    }

    public static /* synthetic */ void o(ud9 ud9Var, int i) {
        ud9Var.zzd |= Integer.MIN_VALUE;
        ud9Var.zzQ = i;
    }

    public static /* synthetic */ void p(ud9 ud9Var, hd9 hd9Var) {
        ud9Var.zzS = hd9Var;
        ud9Var.zze |= 2;
    }

    public static /* synthetic */ void q(ud9 ud9Var, he9 he9Var) {
        ud9Var.zzT = he9Var;
        ud9Var.zze |= 4;
    }

    public static void r(ud9 ud9Var, ed9 ed9Var) {
        dp9 dp9Var = ud9Var.zzY;
        if (!((kn9) dp9Var).a) {
            dp9Var = vo9.b(dp9Var);
            ud9Var.zzY = dp9Var;
        }
        dp9Var.add(ed9Var);
    }

    public static /* synthetic */ void s(ud9 ud9Var, lc9 lc9Var) {
        ud9Var.zzaf = lc9Var;
        ud9Var.zze |= 4096;
    }

    public static /* synthetic */ void t(ud9 ud9Var, long j) {
        ud9Var.zzd |= 2;
        ud9Var.zzg = j;
    }

    public static /* synthetic */ void u(ud9 ud9Var, String str) {
        ud9Var.zzd |= ConnectionsManager.RequestFlagListenAfterCancel;
        ud9Var.zzq = str;
    }

    public static /* synthetic */ void v(ud9 ud9Var, String str) {
        str.getClass();
        ud9Var.zzd |= 16384;
        ud9Var.zzt = str;
    }

    public static /* synthetic */ void w(ud9 ud9Var, String str) {
        str.getClass();
        ud9Var.zzd |= 32768;
        ud9Var.zzu = str;
    }

    public static /* synthetic */ void x(ud9 ud9Var, int i) {
        ud9Var.zzd |= ConnectionsManager.RequestFlagFailOnServerErrorsExceptFloodWait;
        ud9Var.zzv = i;
    }

    public static /* synthetic */ void y(ud9 ud9Var, String str) {
        ud9Var.zzd |= ConnectionsManager.RequestFlagDownloadByteBudget;
        ud9Var.zzx = str;
    }

    @Override // vo9
    public final Object h(int i, vo9 vo9Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzar);
        }
        if (i2 == 2) {
            return new tq9(zzb, "\u0001@\u0000\u0002\u0001@@\u0000\t\u0001\u0001ဂ\u0000\u0002ဂ\u0001\u0003᠌\u0002\u0004ဉ\u0003\u0005ဉ\u0004\u0006ဉ\u0005\u0007ဉ\u0006\bဉ\u0007\tဈ\u000e\nဉ\b\u000bဉ\t\fဉ\n\rဈ\u000b\u000eဉ\f\u000fဉ\r\u0010ဉ\u0011\u0011ဈ\u0012\u0012\u0016\u0013\u001b\u0014\u001b\u0015\u001b\u0016\u001b\u0017᠌\u0014\u0018ဉ\u0018\u0019\u001b\u001aဉ\u0019\u001b᠌\u001b\u001cင\u001c\u001dင\u001d\u001eင\u001e\u001fဆ\u001f ဉ !ဉ!\"ဉ##᠌\u0015$ဉ\u0016%ᐉ$&ဉ%'ဉ&(\u001b)᠌'*ဉ(+\u001b,᠌\u001a-ဇ).ဇ*/᠌+0ဉ,1င\u00172ဉ-3ဉ.4ဉ05ဉ16ဉ27᠌38᠌49᠌5:\u001b;ဈ\u000f<ဉ6=ဉ/>ဉ\u0013?ဉ\"@င\u0010", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", su0.s, "zzi", "zzj", "zzk", "zzl", "zzm", "zzt", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs", "zzw", "zzx", "zzy", "zzz", ah9.class, "zzA", rh9.class, "zzB", tf9.class, "zzC", zj9.class, "zzE", wf8.r, "zzI", "zzJ", dg9.class, "zzK", "zzM", dc9.n, "zzN", "zzO", "zzP", "zzQ", "zzR", "zzS", "zzU", "zzF", ke2.r, "zzG", "zzV", "zzW", "zzX", "zzY", ed9.class, "zzZ", wv3.r, "zzaa", "zzab", kd9.class, "zzL", b99.n, "zzac", "zzad", "zzae", ke2.n, "zzaf", "zzH", "zzag", "zzah", "zzaj", "zzak", "zzal", "zzam", do9.h, "zzan", wv3.p, "zzao", kf9.l, "zzap", ik9.class, "zzu", "zzaq", "zzai", "zzD", "zzT", "zzv"});
        }
        if (i2 == 3) {
            return new ud9();
        }
        if (i2 == 4) {
            return new sd9(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzar = vo9Var == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final hd9 l() {
        hd9 hd9Var = this.zzS;
        return hd9Var == null ? hd9.n() : hd9Var;
    }
}
