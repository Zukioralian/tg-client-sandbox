package org.telegram.ui.Opexgram;
import java.nio.ByteBuffer;

public final class un6 extends gu {
    public int i;
    public int j;
    public boolean k;
    public int l;
    public byte[] m;
    public int n;
    public long o;

    @Override // gu, fo
    public final ByteBuffer a() {
        int i;
        if (super.isEnded() && (i = this.n) > 0) {
            k(i).put(this.m, 0, this.n).flip();
            this.n = 0;
        }
        return super.a();
    }

    @Override // fo
    public final void c(ByteBuffer byteBuffer) {
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        int i = limit - position;
        if (i != 0) {
            int min = Math.min(i, this.l);
            this.o += min / this.b.d;
            this.l -= min;
            byteBuffer.position(position + min);
            if (this.l > 0) {
                return;
            }
            int i2 = i - min;
            int length = (this.n + i2) - this.m.length;
            ByteBuffer k = k(length);
            int i3 = et6.i(length, 0, this.n);
            k.put(this.m, 0, i3);
            int i4 = et6.i(length - i3, 0, i2);
            byteBuffer.limit(byteBuffer.position() + i4);
            k.put(byteBuffer);
            byteBuffer.limit(limit);
            int i5 = i2 - i4;
            int i6 = this.n - i3;
            this.n = i6;
            byte[] bArr = this.m;
            System.arraycopy(bArr, i3, bArr, 0, i6);
            byteBuffer.get(this.m, this.n, i5);
            this.n += i5;
            k.flip();
        }
    }

    @Override // gu, fo
    public final long f(long j) {
        return Math.max(0L, j - et6.Z(this.b.a, this.j + this.i));
    }

    @Override // gu
    public final ao g(ao aoVar) throws eo {
        if (!et6.N(aoVar.c)) {
            throw new eo(aoVar);
        }
        this.k = true;
        return (this.i == 0 && this.j == 0) ? ao.e : aoVar;
    }

    @Override // gu
    public final void h() {
        if (this.k) {
            this.k = false;
            int i = this.j;
            int i2 = this.b.d;
            this.m = new byte[i * i2];
            this.l = this.i * i2;
        }
        this.n = 0;
    }

    @Override // gu
    public final void i() {
        if (this.k) {
            if (this.n > 0) {
                this.o += this.n / this.b.d;
            }
            this.n = 0;
        }
    }

    @Override // gu, fo
    public final boolean isEnded() {
        return super.isEnded() && this.n == 0;
    }

    @Override // gu
    public final void j() {
        this.m = et6.b;
    }
}
