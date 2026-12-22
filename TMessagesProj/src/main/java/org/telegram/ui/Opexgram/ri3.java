package org.telegram.ui.Opexgram;

public final class ri3 implements y42 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ rh3 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ wi3 d;

    public ri3(wi3 wi3Var, rh3 rh3Var, boolean z) {
        this.d = wi3Var;
        this.b = rh3Var;
        this.c = z;
    }

    @Override // y42
    public final void k(Throwable th) {
        switch (this.a) {
            case 0:
                ak7.d("MediaSessionImpl", "Failed calling onPlayRequested", th);
                break;
            default:
                if (th instanceof UnsupportedOperationException) {
                    ak7.g("MediaSessionImpl", "UnsupportedOperationException: Make sure to implement MediaSession.Callback.onPlaybackResumption() if you add a media button receiver to your manifest or if you implement the recent media item contract with your MediaLibraryService.", th);
                } else {
                    ak7.d("MediaSessionImpl", "Failure calling MediaSession.Callback.onPlaybackResumption(): " + th.getMessage(), th);
                }
                wi3 wi3Var = this.d;
                et6.L(wi3Var.t);
                if (this.c) {
                    wi3Var.n(this.b);
                    break;
                }
                break;
        }
    }

    @Override // y42
    public final void onSuccess(Object obj) {
        byte b = this.a;
        wi3 wi3Var = this.d;
        boolean z = this.c;
        rh3 rh3Var = this.b;
        switch (b) {
            case 0:
                if (((Boolean) obj).booleanValue()) {
                    boolean z2 = wi3Var.t.f0(16) && wi3Var.t.m() != null;
                    boolean z3 = wi3Var.t.f0(31) || wi3Var.t.f0(20);
                    rh3 q = wi3Var.q(rh3Var);
                    ux4 ux4Var = new ux4();
                    ux4Var.a.b(1);
                    vx4 b2 = ux4Var.b();
                    if (!z2) {
                        if (z3) {
                            wi3Var.e.getClass();
                            gj2 b3 = lo8.b(new UnsupportedOperationException());
                            b3.a(new z42(b3, new ri3(wi3Var, q, z, b2), (byte) 0), new zr0(wi3Var, (byte) 3));
                            break;
                        } else {
                            ak7.f("MediaSessionImpl", "Play requested without current MediaItem, but playback resumption prevented by missing available commands");
                        }
                    }
                    et6.L(wi3Var.t);
                    if (z) {
                        wi3Var.n(q);
                        break;
                    }
                }
                break;
            default:
                uv8.b(wi3Var.t, (sh3) obj);
                et6.L(wi3Var.t);
                if (z) {
                    wi3Var.n(rh3Var);
                    break;
                }
                break;
        }
    }

    public ri3(wi3 wi3Var, rh3 rh3Var, boolean z, vx4 vx4Var) {
        this.d = wi3Var;
        this.b = rh3Var;
        this.c = z;
    }
}
