package org.telegram.ui.Opexgram;
import java.util.Objects;
import java.io.EOFException;
import java.util.Arrays;

public final class hg2 implements fm6 {
    public static final t02 f;
    public static final t02 g;
    public final fm6 a;
    public final t02 b;
    public t02 c;
    public byte[] d;
    public int e;

    static {
        s02 s02Var = new s02();
        s02Var.s = ev3.n("application/id3");
        f = new t02(s02Var);
        s02 s02Var2 = new s02();
        s02Var2.s = ev3.n("application/x-emsg");
        g = new t02(s02Var2);
    }

    public hg2(fm6 fm6Var, int i) {
        this.a = fm6Var;
        if (i == 1) {
            this.b = f;
        } else {
            if (i != 3) {
                bq2.j(rq5.o(i, "Unknown metadataType: "));
                throw null;
            }
            this.b = g;
        }
        this.d = new byte[0];
        this.e = 0;
    }

    @Override // fm6
    public final void durationUs(long j) {
    }

    @Override // fm6
    public final void format(t02 t02Var) {
        this.c = t02Var;
        this.a.format(this.b);
    }

    @Override // fm6
    public final int sampleData(j81 j81Var, int i, boolean z, int i2) throws java.io.IOException {
        int i3 = this.e + i;
        byte[] bArr = this.d;
        if (bArr.length < i3) {
            bArr = Arrays.copyOf(bArr, (i3 / 2) + i3);
            this.d = bArr;
        }
        int read = j81Var.read(bArr, this.e, i);
        if (read != -1) {
            this.e += read;
            return read;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // fm6
    public final void sampleMetadata(long j, int i, int i2, int i3, em6 em6Var) {
        this.c.getClass();
        int i4 = this.e - i3;
        sr4 sr4Var = new sr4(Arrays.copyOfRange(this.d, i4 - i2, i4));
        byte[] bArr = this.d;
        System.arraycopy(bArr, i4, bArr, 0, i3);
        this.e = i3;
        String str = this.c.t;
        t02 t02Var = this.b;
        String str2 = t02Var.t;
        String str3 = t02Var.t;
        if (!Objects.equals(str, str2)) {
            if (!"application/x-emsg".equals(this.c.t)) {
                ak7.f("HlsSampleStreamWrapper", "Ignoring sample for unsupported format: " + this.c.t);
                return;
            }
            jq1 c = ci.c(sr4Var);
            t02 a = c.a();
            if (a == null || !Objects.equals(str3, a.t)) {
                ak7.f("HlsSampleStreamWrapper", "Ignoring EMSG. Expected it to contain wrapped " + str3 + " but actual wrapped format: " + c.a());
                return;
            }
            byte[] c2 = c.c();
            c2.getClass();
            sr4Var = new sr4(c2);
        }
        int a2 = sr4Var.a();
        fm6 fm6Var = this.a;
        fm6Var.sampleData(sr4Var, a2);
        fm6Var.sampleMetadata(j, i, a2, 0, em6Var);
    }

    @Override // fm6
    public final /* synthetic */ void sampleData(sr4 sr4Var, int i) {
        rq5.g(this, sr4Var, i);
    }

    @Override // fm6
    public final /* synthetic */ int sampleData(j81 j81Var, int i, boolean z) throws java.io.IOException {
        return rq5.f(this, j81Var, i, z);
    }

    @Override // fm6
    public final void sampleData(sr4 sr4Var, int i, int i2) {
        int i3 = this.e + i;
        byte[] bArr = this.d;
        if (bArr.length < i3) {
            bArr = Arrays.copyOf(bArr, (i3 / 2) + i3);
            this.d = bArr;
        }
        sr4Var.k(this.e, i, bArr);
        this.e += i;
    }
}
