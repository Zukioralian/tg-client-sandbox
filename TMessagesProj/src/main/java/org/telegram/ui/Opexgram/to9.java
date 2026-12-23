package org.telegram.ui.Opexgram;

/* loaded from: /home/loth/projects/opexgram-foss/work/scratch/dex/classes.dex */
public final class to9 implements eq9 {
    public static final to9 b = new to9((byte) 0);
    public final /* synthetic */ byte a;

    public /* synthetic */ to9(byte b2) {
        this.a = b2;
    }

    @Override // defpackage.eq9
    public final tq9 zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!vo9.class.isAssignableFrom(cls)) {
                    bq2.j("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (tq9) vo9.k(cls.asSubclass(vo9.class)).h(3, null);
                } catch (Exception e) {
                    le6.g("Unable to get message info for ".concat(cls.getName()), e);
                    return null;
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // defpackage.eq9
    public final boolean zzc(Class cls) {
        switch (this.a) {
            case 0:
                return vo9.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
