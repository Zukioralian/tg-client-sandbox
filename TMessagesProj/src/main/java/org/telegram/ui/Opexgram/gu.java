package org.telegram.ui.Opexgram;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public abstract class gu implements fo {
    public ao b;
    public ao c;
    public ao d;
    public ao e;
    public ByteBuffer f;
    public ByteBuffer g;
    public boolean h;

    public gu() {
        ByteBuffer byteBuffer = fo.a;
        this.f = byteBuffer;
        this.g = byteBuffer;
        ao aoVar = ao.e;
        this.d = aoVar;
        this.e = aoVar;
        this.b = aoVar;
        this.c = aoVar;
    }

    @Override // fo
    public ByteBuffer a() {
        ByteBuffer byteBuffer = this.g;
        this.g = fo.a;
        return byteBuffer;
    }

    @Override // fo
    public final void b(co coVar) {
        this.g = fo.a;
        this.h = false;
        this.b = this.d;
        this.c = this.e;
        h();
    }

    @Override // fo
    public final ao d(ao aoVar) throws eo {
        this.d = aoVar;
        this.e = g(aoVar);
        return isActive() ? this.e : ao.e;
    }

    @Override // fo
    public final void e() {
        this.h = true;
        i();
    }

    @Override // fo
    public long f(long j) {
        return j;
    }

    public ao g(ao aoVar) throws eo {
        if (aoVar.c == 2) {
            return aoVar.a == -1 ? ao.e : aoVar;
        }
        throw new eo(aoVar);
    }

    @Override // fo
    public boolean isActive() {
        return this.e != ao.e;
    }

    @Override // fo
    public boolean isEnded() {
        return this.h && this.g == fo.a;
    }

    public final ByteBuffer k(int i) {
        if (this.f.capacity() < i) {
            this.f = ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
        } else {
            this.f.clear();
        }
        ByteBuffer byteBuffer = this.f;
        this.g = byteBuffer;
        return byteBuffer;
    }

    @Override // fo
    public final void reset() {
        ByteBuffer byteBuffer = fo.a;
        this.g = byteBuffer;
        this.h = false;
        this.f = byteBuffer;
        ao aoVar = ao.e;
        this.d = aoVar;
        this.e = aoVar;
        this.b = aoVar;
        this.c = aoVar;
        j();
    }

    public void h() {
    }

    public void i() {
    }

    public void j() {
    }
}
