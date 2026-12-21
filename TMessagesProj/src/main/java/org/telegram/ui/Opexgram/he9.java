package org.telegram.ui.Opexgram;
import java.nio.charset.Charset;
import java.util.ArrayList;

public final class he9 extends vo9 {
    private static final he9 zzb;
    private int zzd;
    private dg9 zze;
    private long zzf;
    private int zzg;
    private dp9 zzh;
    private dp9 zzi;
    private dp9 zzj;
    private dp9 zzk;

    static {
        he9 he9Var = new he9();
        zzb = he9Var;
        vo9.e(he9.class, he9Var);
    }

    public he9() {
        sq9 sq9Var = sq9.d;
        this.zzh = sq9Var;
        this.zzi = sq9Var;
        this.zzj = sq9Var;
        this.zzk = sq9Var;
    }

    public static fe9 l() {
        return (fe9) zzb.j();
    }

    public static /* synthetic */ void m(he9 he9Var, dg9 dg9Var) {
        he9Var.zze = dg9Var;
        he9Var.zzd |= 1;
    }

    public static /* synthetic */ void n(he9 he9Var, long j) {
        he9Var.zzd |= 2;
        he9Var.zzf = j;
    }

    public static void o(he9 he9Var, ArrayList arrayList) {
        dp9 dp9Var = he9Var.zzh;
        if (!((kn9) dp9Var).a) {
            dp9Var = vo9.b(dp9Var);
            he9Var.zzh = dp9Var;
        }
        Charset charset = ep9.a;
        if (dp9Var instanceof ArrayList) {
            ((ArrayList) dp9Var).ensureCapacity(arrayList.size() + dp9Var.size());
        }
        int size = dp9Var.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String j = nv1.j(dp9Var.size() - size, "Element at index ", " is null.");
                int size3 = dp9Var.size();
                while (true) {
                    size3--;
                    if (size3 < size) {
                        f67.j(j);
                        return;
                    }
                    dp9Var.remove(size3);
                }
            } else {
                dp9Var.add(obj);
            }
        }
    }

    public static void p(he9 he9Var, ArrayList arrayList) {
        dp9 dp9Var = he9Var.zzi;
        if (!((kn9) dp9Var).a) {
            dp9Var = vo9.b(dp9Var);
            he9Var.zzi = dp9Var;
        }
        Charset charset = ep9.a;
        if (dp9Var instanceof ArrayList) {
            ((ArrayList) dp9Var).ensureCapacity(arrayList.size() + dp9Var.size());
        }
        int size = dp9Var.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String j = nv1.j(dp9Var.size() - size, "Element at index ", " is null.");
                int size3 = dp9Var.size();
                while (true) {
                    size3--;
                    if (size3 < size) {
                        f67.j(j);
                        return;
                    }
                    dp9Var.remove(size3);
                }
            } else {
                dp9Var.add(obj);
            }
        }
    }

    public static void q(he9 he9Var, ArrayList arrayList) {
        dp9 dp9Var = he9Var.zzj;
        if (!((kn9) dp9Var).a) {
            dp9Var = vo9.b(dp9Var);
            he9Var.zzj = dp9Var;
        }
        Charset charset = ep9.a;
        if (dp9Var instanceof ArrayList) {
            ((ArrayList) dp9Var).ensureCapacity(arrayList.size() + dp9Var.size());
        }
        int size = dp9Var.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String j = nv1.j(dp9Var.size() - size, "Element at index ", " is null.");
                int size3 = dp9Var.size();
                while (true) {
                    size3--;
                    if (size3 < size) {
                        f67.j(j);
                        return;
                    }
                    dp9Var.remove(size3);
                }
            } else {
                dp9Var.add(obj);
            }
        }
    }

    public static void r(he9 he9Var, ArrayList arrayList) {
        dp9 dp9Var = he9Var.zzk;
        if (!((kn9) dp9Var).a) {
            dp9Var = vo9.b(dp9Var);
            he9Var.zzk = dp9Var;
        }
        Charset charset = ep9.a;
        if (dp9Var instanceof ArrayList) {
            ((ArrayList) dp9Var).ensureCapacity(arrayList.size() + dp9Var.size());
        }
        int size = dp9Var.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String j = nv1.j(dp9Var.size() - size, "Element at index ", " is null.");
                int size3 = dp9Var.size();
                while (true) {
                    size3--;
                    if (size3 < size) {
                        f67.j(j);
                        return;
                    }
                    dp9Var.remove(size3);
                }
            } else {
                dp9Var.add(obj);
            }
        }
    }

    @Override // vo9
    public final Object h(int i, vo9 vo9Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new tq9(zzb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0004\u0000\u0001ဉ\u0000\u0002စ\u0001\u0003᠌\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007\u001b", new Object[]{"zzd", "zze", "zzf", "zzg", wv3.s, "zzh", de9.class, "zzi", zd9.class, "zzj", qe9.class, "zzk", le9.class});
        }
        if (i2 == 3) {
            return new he9();
        }
        if (i2 == 4) {
            return new fe9(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
