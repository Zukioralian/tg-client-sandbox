package org.telegram.ui.Opexgram;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

public final class ra6 implements xs1 {
    public final wa6 a;
    public final t02 b;
    public final ArrayList c;
    public fm6 f;
    public zs1 g;
    public lk2 h;
    public int i;
    public byte j;
    public long[] k;
    public long l;
    public byte[] e = et6.b;
    public final sr4 d = new sr4();

    public ra6(wa6 wa6Var, t02 t02Var) {
        t02 t02Var2;
        this.a = wa6Var;
        if (t02Var != null) {
            s02 a = t02Var.a();
            a.s = ev3.n("application/x-media3-cues");
            a.k = t02Var.t;
            a.T = wa6Var.F();
            t02Var2 = new t02(a);
        } else {
            t02Var2 = null;
        }
        this.b = t02Var2;
        this.c = new ArrayList();
        this.j = (byte) 0;
        this.k = et6.c;
        this.l = -9223372036854775807L;
    }

    public final void a(qa6 qa6Var) {
        this.f.getClass();
        byte[] bArr = qa6Var.b;
        int length = bArr.length;
        int length2 = bArr.length;
        sr4 sr4Var = this.d;
        sr4Var.L(length2, bArr);
        this.f.sampleData(sr4Var, length);
        this.f.sampleMetadata(qa6Var.a, 1, length, 0, null);
    }

    @Override // xs1
    public final List getSniffFailureDetails() {
        qj2 qj2Var = sj2.b;
        return gb5.e;
    }

    @Override // xs1
    public final xs1 getUnderlyingImplementation() {
        return this;
    }

    @Override // xs1
    public final void init(zs1 zs1Var) {
        wy8.p(this.j == 0);
        this.g = zs1Var;
        fm6 track = zs1Var.track(0, 3);
        this.f = track;
        t02 t02Var = this.b;
        if (t02Var != null) {
            track.format(t02Var);
            zs1Var.endTracks();
            lk2 lk2Var = new lk2(-9223372036854775807L, new long[]{0}, new long[]{0});
            this.h = lk2Var;
            zs1Var.seekMap(lk2Var);
        }
        this.j = (byte) 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0074, code lost:

        if (r20.i != r14) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0079, code lost:

        if (r2 == (-1)) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x007b, code lost:

        r4 = r20.l;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x007f, code lost:

        if (r4 == (-9223372036854775807L)) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0081, code lost:

        r2 = new va6(r4, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0089, code lost:

        r18 = r2;
        r2 = new java.util.concurrent.atomic.AtomicLong(-9223372036854775807L);
        r20.a.C(r20.e, 0, r20.i, r18, new a25(r20, r2, (byte) 22));
        java.util.Collections.sort(r9);
        r20.k = new long[r9.size()];
        r4 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00b7, code lost:

        if (r4 >= r9.size()) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00b9, code lost:

        r20.k[r4] = ((qa6) r9.get(r4)).a;
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00ce, code lost:

        if (r2.get() == (-9223372036854775807L)) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00d0, code lost:

        r4 = r20.f;
        r4.getClass();
        r4.durationUs(r2.get());
        r4 = r20.h;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00de, code lost:

        if (r4 == null) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00e0, code lost:

        r4.c = r2.get();
        r2 = r20.g;
        r2.getClass();
        r2.seekMap(r20.h);
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00f0, code lost:

        r20.e = et6.b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00f4, code lost:

        r20.j = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0087, code lost:

        r2 = va6.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00f7, code lost:

        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00fe, code lost:

        throw wr4.a("SubtitleParser failed.", r0);
     */
    @Override // xs1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int read(ys1 ys1Var, zy4 zy4Var) {
        try {
        int i;
        byte b = this.j;
        wy8.p((b == 0 || b == 5) ? false : true);
        byte b2 = this.j;
        if (b2 == 1) {
            int b3 = ys1Var.getLength() != -1 ? wr8.b(ys1Var.getLength()) : 1024;
            if (b3 > this.e.length) {
                this.e = new byte[b3];
            }
            this.i = 0;
            this.j = (byte) 2;
            b2 = 2;
        }
        ArrayList arrayList = this.c;
        if (b2 == 2) {
            byte[] bArr = this.e;
            if (bArr.length == this.i) {
                bArr = Arrays.copyOf(bArr, bArr.length + ConnectionsManager.RequestFlagDoNotWaitFloodWait);
                this.e = bArr;
            }
            int i2 = this.i;
            int read = ys1Var.read(bArr, i2, bArr.length - i2);
            if (read != -1) {
                this.i += read;
            }
            long length = ys1Var.getLength();
            if (length != -1) {
                i = 0;
            } else {
                i = 0;
            }
        } else {
            i = 0;
        }
        if (this.j == 3) {
            if (ys1Var.skip(ys1Var.getLength() != -1 ? wr8.b(ys1Var.getLength()) : ConnectionsManager.RequestFlagDoNotWaitFloodWait) == -1) {
                long j = this.l;
                for (int f = j == -9223372036854775807L ? i : et6.f(this.k, j, true); f < arrayList.size(); f++) {
                    a((qa6) arrayList.get(f));
                }
                this.j = (byte) 4;
            }
        }
        if (this.j == 4) {
            return -1;
        }
        return i;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // xs1
    public final void release() {
        if (this.j == 5) {
            return;
        }
        this.a.reset();
        this.j = (byte) 5;
    }

    @Override // xs1
    public final void seek(long j, long j2) {
        byte b = this.j;
        byte b2 = 1;
        wy8.p((b == 0 || b == 5) ? false : true);
        this.l = j2;
        byte b3 = this.j;
        if (b3 == 2) {
            this.j = (byte) 1;
        } else {
            b2 = b3;
        }
        if (b2 == 4) {
            this.j = (byte) 3;
        }
    }

    @Override // xs1
    public final boolean sniff(ys1 ys1Var) {
        return true;
    }
}
