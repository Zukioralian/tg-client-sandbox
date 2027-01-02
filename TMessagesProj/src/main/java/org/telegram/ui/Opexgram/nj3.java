package org.telegram.ui.Opexgram;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.text.TextUtils;
import java.util.Objects;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;

public final class nj3 implements y42, qh3 {
    public he3 a;
    public String b;
    public Uri c;
    public long d;
    public final /* synthetic */ Object e;

    public nj3(pj3 pj3Var) {
        this.e = pj3Var;
        this.a = he3.M;
        this.b = "";
        this.d = -9223372036854775807L;
    }

    @Override // qh3
    public final void a(int i, lr5 lr5Var) {
        Bundle bundle = Bundle.EMPTY;
        boolean isEmpty = bundle.isEmpty();
        Bundle bundle2 = lr5Var.c;
        if (isEmpty) {
            bundle = bundle2;
        } else if (!bundle2.isEmpty()) {
            Bundle bundle3 = new Bundle(bundle2);
            bundle3.putAll(bundle);
            bundle = bundle3;
        }
        ni3 ni3Var = ((pj3) this.e).o;
        String str = lr5Var.b;
        ni3Var.getClass();
        if (TextUtils.isEmpty(str)) {
            bq2.j("event cannot be null or empty");
        } else {
            ((di3) ni3Var.b).a.sendSessionEvent(str, bundle);
        }
    }

    @Override // qh3
    public final void b(int i) {
    }

    @Override // qh3
    public final void c(int i, int i2, int i3) {
    }

    @Override // qh3
    public final void d(int i, cu2 cu2Var) {
    }

    @Override // qh3
    public final void f(int i, vx4 vx4Var) {
        pj3 pj3Var = (pj3) this.e;
        wi3 wi3Var = pj3Var.i;
        wi3Var.t();
        ky4 ky4Var = wi3Var.t;
        byte b = ky4Var.f0(20) ? (byte) 4 : (byte) 0;
        if (pj3Var.u != b) {
            pj3Var.u = b;
            ((di3) pj3Var.o.b).a.setFlags(b | 3);
        }
        pj3Var.P(ky4Var);
    }

    @Override // qh3
    public final void g(int i, rr5 rr5Var) {
    }

    @Override // qh3
    public final void h(int i, gy4 gy4Var, vx4 vx4Var, boolean z, boolean z2) throws RemoteException {
    }

    @Override // qh3
    public final void i(int i, qr5 qr5Var, boolean z, boolean z2, int i2) throws RemoteException {
        pj3 pj3Var = (pj3) this.e;
        wi3 wi3Var = pj3Var.i;
        wi3Var.t();
        pj3Var.P(wi3Var.t);
    }

    public final void j() {
        pj3 pj3Var = (pj3) this.e;
        wi3 wi3Var = pj3Var.i;
        wi3Var.t();
        ky4 ky4Var = wi3Var.t;
        ky4Var.z().getClass();
        ((di3) pj3Var.o.b).a.setPlaybackToLocal((ky4Var.f0(21) ? ky4Var.x() : fm.i).b());
    }

    @Override // y42
    public final void k(Throwable th) {
        if (this != ((pj3) ((nj3) this.e).e).t) {
            return;
        }
        ak7.f("MediaSessionLegacyStub", "Failed to load bitmap: " + th.getMessage());
    }

    public final void l(zd3 zd3Var) {
        r();
        pj3 pj3Var = (pj3) this.e;
        ni3 ni3Var = pj3Var.o;
        if (zd3Var == null) {
            ((di3) ni3Var.b).a.setRatingType(0);
        } else {
            ((di3) ni3Var.b).a.setRatingType(yt2.e(zd3Var.d.i));
        }
        wi3 wi3Var = pj3Var.i;
        wi3Var.t();
        pj3Var.P(wi3Var.t);
    }

    public final void m(int i, ky4 ky4Var) {
        pj3 pj3Var = (pj3) this.e;
        q(ky4Var.L0());
        n(ky4Var.f0(18) ? ky4Var.Z() : he3.M);
        ky4Var.M0();
        r();
        p(ky4Var.x0());
        o(ky4Var.p0());
        ky4Var.z();
        j();
        byte b = ky4Var.f0(20) ? (byte) 4 : (byte) 0;
        if (pj3Var.u != b) {
            pj3Var.u = b;
            ((di3) pj3Var.o.b).a.setFlags(b | 3);
        }
        l(ky4Var.K0());
    }

    public final void n(he3 he3Var) {
        pj3 pj3Var = (pj3) this.e;
        ni3 ni3Var = pj3Var.o;
        CharSequence queueTitle = ((ca3) ((zd7) ni3Var.c).a).a.getQueueTitle();
        CharSequence charSequence = he3Var.a;
        if (TextUtils.equals(queueTitle, charSequence)) {
            return;
        }
        if (!pj3Var.K()) {
            charSequence = null;
        }
        ((di3) ni3Var.b).a.setQueueTitle(charSequence);
    }

    public final void o(int i) {
        ni3 ni3Var = ((pj3) this.e).o;
        int i2 = yt2.a;
        byte b = 0;
        if (i != 0) {
            if (i == 1) {
                b = 1;
            } else if (i != 2) {
                ak7.f("LegacyConversions", "Unrecognized RepeatMode: " + i + " was converted to `PlaybackStateCompat.REPEAT_MODE_NONE`");
            } else {
                b = 2;
            }
        }
        di3 di3Var = (di3) ni3Var.b;
        if (di3Var.j != b) {
            di3Var.j = b;
            synchronized (di3Var.d) {
                int beginBroadcast = di3Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = di3Var.f;
                    if (beginBroadcast >= 0) {
                        try { if (false) OpexgramThrow.declare(RemoteException.class);
                            ((oh2) remoteCallbackList.getBroadcastItem(beginBroadcast)).onRepeatModeChanged(b);
                        } catch (RemoteException | SecurityException e) {
                            ak7.d("MediaSessionCompat", "Dead object in setRepeatMode.", e);
                        }
                        beginBroadcast--;
                    } else {
                        remoteCallbackList.finishBroadcast();
                    }
                }
            }
        }
    }

    @Override // y42
    public final void onSuccess(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        pj3 pj3Var = (pj3) ((nj3) this.e).e;
        if (this != pj3Var.t) {
            return;
        }
        pj3Var.o.G(yt2.b(this.a, this.b, this.c, this.d, bitmap));
        wi3 wi3Var = pj3Var.i;
        et6.X(wi3Var.o, new pi3(wi3Var, (byte) 0));
    }

    public final void p(boolean z) {
        ni3 ni3Var = ((pj3) this.e).o;
        int i = yt2.a;
        di3 di3Var = (di3) ni3Var.b;
        if (di3Var.k != (z ? 1 : 0)) {
            di3Var.k = z ? 1 : 0;
            synchronized (di3Var.d) {
                int beginBroadcast = di3Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = di3Var.f;
                    if (beginBroadcast >= 0) {
                        try { if (false) OpexgramThrow.declare(RemoteException.class);
                            ((oh2) remoteCallbackList.getBroadcastItem(beginBroadcast)).h(z ? 1 : 0);
                        } catch (RemoteException | SecurityException e) {
                            ak7.d("MediaSessionCompat", "Dead object in setShuffleMode.", e);
                        }
                        beginBroadcast--;
                    } else {
                        remoteCallbackList.finishBroadcast();
                    }
                }
            }
        }
    }

    public final void q(kg6 kg6Var) {
        s(kg6Var);
        r();
    }

    public final void r() {
        long j;
        Uri uri;
        he3 he3Var;
        Uri uri2;
        pj3 pj3Var = (pj3) this.e;
        wi3 wi3Var = pj3Var.i;
        wi3Var.t();
        ky4 ky4Var = wi3Var.t;
        zd3 K0 = ky4Var.K0();
        he3 M0 = ky4Var.M0();
        long j2 = -9223372036854775807L;
        if ((!ky4Var.f0(16) || !ky4Var.H0()) && ky4Var.f0(16)) {
            j2 = ky4Var.getDuration();
        }
        String str = K0 != null ? K0.a : "";
        Bitmap bitmap = null;
        Uri uri3 = (K0 == null || (uri2 = K0.f.a) == null) ? null : uri2;
        if (Objects.equals(this.a, M0) && Objects.equals(this.b, str) && Objects.equals(this.c, uri3) && this.d == j2) {
            return;
        }
        this.b = str;
        this.c = uri3;
        this.a = M0;
        this.d = j2;
        hx2 i = wi3Var.m.i(M0);
        if (i != null) {
            pj3Var.t = null;
            if (!i.isDone()) {
                j = j2;
                uri = uri3;
                he3Var = M0;
                nj3 nj3Var = new nj3(this, he3Var, str, uri, j);
                str = str;
                pj3Var.t = nj3Var;
                Handler handler = wi3Var.l;
                Objects.requireNonNull(handler);
                i.a(new z42(i, nj3Var, (byte) 0), new ip(handler, (byte) 1));
                pj3Var.o.G(yt2.b(he3Var, str, uri, j, bitmap));
            }
            try {
                bitmap = (Bitmap) lo8.a(i);
            } catch (CancellationException | ExecutionException e) {
                ak7.f("MediaSessionLegacyStub", "Failed to load bitmap: " + e.getMessage());
            }
        }
        j = j2;
        uri = uri3;
        he3Var = M0;
        pj3Var.o.G(yt2.b(he3Var, str, uri, j, bitmap));
    }

    public final void s(kg6 kg6Var) {
        pj3 pj3Var = (pj3) this.e;
        wi3 wi3Var = pj3Var.i;
        if (!pj3Var.K() || kg6Var.p()) {
            pj3Var.o.J(null);
            return;
        }
        int i = yt2.a;
        ArrayList arrayList = new ArrayList();
        jg6 jg6Var = new jg6();
        for (int i2 = 0; i2 < kg6Var.o(); i2++) {
            arrayList.add(kg6Var.m(i2, jg6Var, 0L).b);
        }
        ArrayList arrayList2 = new ArrayList();
        g33 g33Var = new g33((Object) this, (Object) new AtomicInteger(0), (Object) arrayList, (Object) arrayList2, (byte) 10);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            byte[] bArr = ((zd3) arrayList.get(i3)).d.k;
            if (bArr == null) {
                arrayList2.add(null);
                g33Var.run();
            } else {
                hx2 l = wi3Var.m.l(bArr);
                arrayList2.add(l);
                Handler handler = wi3Var.l;
                Objects.requireNonNull(handler);
                l.a(g33Var, new ip(handler, (byte) 1));
            }
        }
    }

    public nj3(nj3 nj3Var, he3 he3Var, String str, Uri uri, long j) {
        this.e = nj3Var;
        this.a = he3Var;
        this.b = str;
        this.c = uri;
        this.d = j;
    }

    @Override // qh3
    public final void e() {
    }
}
