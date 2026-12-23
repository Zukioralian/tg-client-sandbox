package org.telegram.ui.Opexgram;
import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioTrack;
import android.media.PlaybackParams;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.car.app.navigation.model.Maneuver;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.telegram.tgnet.ConnectionsManager;

public final class eb1 implements yo {
    public boolean A;
    public long B;
    public long C;
    public long D;
    public long E;
    public int F;
    public int G;
    public long H;
    public boolean I;
    public boolean J;
    public long K;
    public long L;
    public float M;
    public ByteBuffer N;
    public int O;
    public ByteBuffer P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public int V;
    public boolean W;
    public bs X;
    public AudioDeviceInfo Y;
    public int Z;
    public final Context a;
    public boolean a0;
    public final di b;
    public long b0;
    public final boolean c;
    public boolean c0;
    public final fd0 d;
    public boolean d0;
    public final un6 e;
    public long e0;
    public final ug6 f;
    public long f0;
    public final ug6 g;
    public Handler g0;
    public final gb5 h;
    public final ArrayDeque i;
    public final boolean j;
    public byte k;
    public ab1 l;
    public final t30<uo> m;
    public final t30<xo> n;
    public ey4 o;
    public vo p;
    public cb1 q;
    public cb1 r;
    public zn s;
    public fn t;
    public za1 u;
    public lp v;
    public fm w;
    public db1 x;
    public db1 y;
    public jx4 z;

    public eb1(bb1 bb1Var) {
        int deviceId;
        Context context = (Context) bb1Var.d;
        this.a = context == null ? null : context.getApplicationContext();
        this.w = fm.i;
        this.b = (di) bb1Var.f;
        this.c = bb1Var.a;
        this.j = bb1Var.b;
        this.k = (byte) 0;
        this.t = (np) bb1Var.h;
        fd0 fd0Var = new fd0();
        this.d = fd0Var;
        un6 un6Var = new un6();
        un6Var.m = et6.b;
        this.e = un6Var;
        this.f = new ug6((byte) 1);
        this.g = new ug6((byte) 0);
        this.h = sj2.v(un6Var, fd0Var);
        this.M = 1.0f;
        this.V = 0;
        this.X = new bs();
        jx4 jx4Var = jx4.d;
        this.y = new db1(jx4Var, 0L, 0L);
        this.z = jx4Var;
        this.A = false;
        this.i = new ArrayDeque();
        this.m = new t30<>(this);
        this.n = new t30<>(this);
        int i = -1;
        if (Build.VERSION.SDK_INT >= 34 && context != null && (deviceId = context.getDeviceId()) != 0 && deviceId != -1) {
            i = deviceId;
        }
        this.Z = i;
    }    public static int k(int i, ByteBuffer byteBuffer) {
        int i2;
        if (i == 20) {
            if ((byteBuffer.get(5) & 2) == 0) {
                i2 = 0;
            } else {
                byte b3 = byteBuffer.get(26);
                int i9 = 28;
                int i10 = 28;
                for (int i11 = 0; i11 < b3; i11++) {
                    i10 += byteBuffer.get(i11 + 27);
                }
                byte b4 = byteBuffer.get(i10 + 26);
                for (int i12 = 0; i12 < b4; i12++) {
                    i9 += byteBuffer.get(i10 + 27 + i12);
                }
                i2 = i10 + i9;
            }
            int i13 = byteBuffer.get(i2 + 26) + 27 + i2;
            return (int) ((jy8.b(byteBuffer.get(i13), byteBuffer.limit() - i13 > 1 ? byteBuffer.get(i13 + 1) : (byte) 0) * 48000) / 1000000);
        }
        int position = byteBuffer.position();
        switch (i) {
            case 5:
            case 6:
            case 18:
                if (((byteBuffer.get(position + 5) & 248) >> 3) > 10) {
                    int blocks = (byteBuffer.get(position + 4) & 192) >> 6;
                    if (blocks != 3) {
                        blocks = (byteBuffer.get(position + 4) & 48) >> 4;
                    }
                    return p30.a[blocks] << 8;
                }
                return 1536;
            case 7:
            case 8:
            case 30:
                if (byteBuffer.getInt(0) == -233094848 || byteBuffer.getInt(0) == -398277519) {
                    return 1024;
                }
                if (byteBuffer.getInt(0) == 622876772) {
                    return 4096;
                }
                int first = byteBuffer.get(position);
                int high;
                int low;
                if (first == -2) {
                    high = (byteBuffer.get(position + 5) & 1) << 6;
                    low = byteBuffer.get(position + 4) & 252;
                } else if (first == -1) {
                    high = (byteBuffer.get(position + 4) & 7) << 4;
                    low = byteBuffer.get(position + 7) & 60;
                } else if (first == 31) {
                    high = (byteBuffer.get(position + 5) & 7) << 4;
                    low = byteBuffer.get(position + 6) & 60;
                } else {
                    high = (byteBuffer.get(position + 4) & 1) << 6;
                    low = byteBuffer.get(position + 5) & 252;
                }
                return ((high | (low >> 2)) + 1) << 5;
            case 9:
                int header = byteBuffer.getInt(position);
                if (byteBuffer.order() != ByteOrder.BIG_ENDIAN) {
                    header = Integer.reverseBytes(header);
                }
                int version = (header >>> 19) & 3;
                int layer = (header >>> 17) & 3;
                int bitrate = (header >>> 12) & 15;
                int sampleRate = (header >>> 10) & 3;
                if ((header & -2097152) == -2097152 && version != 1 && layer != 0
                        && bitrate != 0 && bitrate != 15 && sampleRate != 3) {
                    if (layer == 3) {
                        return 384;
                    }
                    return layer == 1 && version != 3 ? 576 : 1152;
                }
                eu4.f();
                return 0;
            case 10:
            case 16:
                return 1024;
            case 11:
            case 12:
                return 2048;
            case 14:
                int offset = -1;
                for (int index = position; index <= byteBuffer.limit() - 10; index++) {
                    int sync = byteBuffer.getInt(index + 4);
                    if (byteBuffer.order() != ByteOrder.BIG_ENDIAN) {
                        sync = Integer.reverseBytes(sync);
                    }
                    if ((sync & -2) == -126718022) {
                        offset = index - position;
                        break;
                    }
                }
                if (offset == -1) {
                    return 0;
                }
                int sampleCountOffset = (byteBuffer.get(position + offset + 7) & 255) == 187 ? 9 : 8;
                return (40 << ((byteBuffer.get(position + offset + sampleCountOffset) >> 4) & 7)) << 4;
            case 15:
                return 512;
            case 17:
                byte[] headerBytes = new byte[16];
                byteBuffer.get(headerBytes);
                byteBuffer.position(position);
                return b50.c(new cb0(headerBytes, 16)).c;
            default:
                le6.f(rq5.o(i, "Unexpected audio encoding: "));
                return 0;
        }
    }

    public final void A(bs bsVar) {
        if (this.X.equals(bsVar)) {
            return;
        }
        bsVar.getClass();
        if (this.v != null) {
            this.X.getClass();
        }
        this.X = bsVar;
    }    public final void B(ByteBuffer input) {
        wy8.p(this.P == null);
        if (!input.hasRemaining()) {
            return;
        }
        if (!this.r.b()) {
            this.P = input;
            return;
        }
        int fadeFrames = (int) et6.b0(et6.T(20L), this.r.e.b, 1000000L, RoundingMode.UP);
        long writtenFrames = l();
        if (writtenFrames >= fadeFrames) {
            this.P = input;
            return;
        }
        int encoding = this.r.e.a;
        int bytesPerFrame = this.r.d;
        int frame = (int) writtenFrames;
        ByteBuffer output = ByteBuffer.allocateDirect(input.remaining()).order(ByteOrder.nativeOrder());
        int frameStart = input.position();
        while (input.hasRemaining() && frame < fadeFrames) {
            int sample;
            switch (encoding) {
                case 2:
                    sample = ((input.get() & 255) << 16) | ((input.get() & 255) << 24);
                    break;
                case 3:
                    sample = ((input.get() & 255) - 128) << 24;
                    break;
                case 4:
                case 1895825408:
                    float floatSample = encoding == 4 ? input.getFloat()
                            : Float.intBitsToFloat(Integer.reverseBytes(input.getInt()));
                    floatSample = et6.h(floatSample, -1.0f, 1.0f);
                    sample = (int) (floatSample < 0.0f
                            ? -floatSample * -2147483648.0f : floatSample * 2147483648.0f);
                    break;
                case 21:
                    sample = ((input.get() & 255) << 8) | ((input.get() & 255) << 16)
                            | ((input.get() & 255) << 24);
                    break;
                case 22:
                    sample = (input.get() & 255) | ((input.get() & 255) << 8)
                            | ((input.get() & 255) << 16) | ((input.get() & 255) << 24);
                    break;
                case 268435456:
                    sample = ((input.get() & 255) << 24) | ((input.get() & 255) << 16);
                    break;
                case 1342177280:
                    sample = ((input.get() & 255) << 24) | ((input.get() & 255) << 16)
                            | ((input.get() & 255) << 8);
                    break;
                case 1610612736:
                    sample = ((input.get() & 255) << 24) | ((input.get() & 255) << 16)
                            | ((input.get() & 255) << 8) | (input.get() & 255);
                    break;
                case 1879048192:
                case 1912602624:
                    double doubleSample = encoding == 1879048192 ? input.getDouble()
                            : Double.longBitsToDouble(Long.reverseBytes(input.getLong()));
                    doubleSample = Math.max(-1.0d, Math.min(doubleSample, 1.0d));
                    sample = (int) (doubleSample < 0.0d
                            ? -doubleSample * -2147483648.0d : doubleSample * 2147483647.0d);
                    break;
                default:
                    le6.d();
                    return;
            }
            sample = (int) (((long) sample * frame) / fadeFrames);
            switch (encoding) {
                case 2:
                    output.put((byte) (sample >> 16)).put((byte) (sample >> 24));
                    break;
                case 3:
                    output.put((byte) ((sample >> 24) + 128));
                    break;
                case 4:
                    output.putFloat(sample < 0 ? -(float) sample / -2147483648.0f
                            : (float) sample / 2147483648.0f);
                    break;
                case 21:
                    output.put((byte) (sample >> 8)).put((byte) (sample >> 16)).put((byte) (sample >> 24));
                    break;
                case 22:
                    output.put((byte) sample).put((byte) (sample >> 8))
                            .put((byte) (sample >> 16)).put((byte) (sample >> 24));
                    break;
                case 268435456:
                    output.put((byte) (sample >> 24)).put((byte) (sample >> 16));
                    break;
                case 1342177280:
                    output.put((byte) (sample >> 24)).put((byte) (sample >> 16)).put((byte) (sample >> 8));
                    break;
                case 1610612736:
                    output.put((byte) (sample >> 24)).put((byte) (sample >> 16))
                            .put((byte) (sample >> 8)).put((byte) sample);
                    break;
                case 1879048192:
                    output.putDouble(sample < 0 ? -(double) sample / -2147483648.0d
                            : (double) sample / 2147483647.0d);
                    break;
                case 1895825408:
                    float floatSample = sample < 0 ? -(float) sample / -2147483648.0f
                            : (float) sample / 2147483648.0f;
                    output.putInt(Integer.reverseBytes(Float.floatToIntBits(floatSample)));
                    break;
                case 1912602624:
                    double doubleSample = sample < 0 ? -(double) sample / -2147483648.0d
                            : (double) sample / 2147483647.0d;
                    output.putLong(Long.reverseBytes(Double.doubleToLongBits(doubleSample)));
                    break;
                default:
                    le6.d();
                    return;
            }
            if (input.position() == frameStart + bytesPerFrame) {
                frame++;
                frameStart = input.position();
            }
        }
        output.put(input);
        output.flip();
        this.P = output;
    }

    public final void C(jx4 jx4Var) {
        if (F()) {
            this.z = jx4Var;
            x();
            return;
        }
        jx4 jx4Var2 = new jx4(et6.h(jx4Var.a, 0.1f, 8.0f), et6.h(jx4Var.b, 0.1f, 8.0f));
        this.z = jx4Var2;
        db1 db1Var = new db1(jx4Var2, -9223372036854775807L, -9223372036854775807L);
        if (p()) {
            this.x = db1Var;
        } else {
            this.y = db1Var;
        }
    }

    public final void D(long j) {
        long j2;
        cb1 cb1Var = this.r;
        this.s = cb1Var.f;
        if (j == -9223372036854775807L) {
            j2 = 0;
        } else {
            j2 = j - this.L;
            if (cb1Var.g != kg6.a && cb1Var.h != null) {
                hg6 hg6Var = new hg6();
                cb1 cb1Var2 = this.r;
                cb1Var2.g.g(cb1Var2.h, hg6Var);
                j2 += hg6Var.e;
            }
        }
        zn znVar = this.s;
        bo boVar = new bo();
        cb1 cb1Var3 = this.r;
        boVar.b = cb1Var3.g;
        boVar.c = cb1Var3.h;
        boVar.a = j2;
        co a = boVar.a();
        gb5 gb5Var = znVar.a;
        ArrayList arrayList = znVar.b;
        arrayList.clear();
        znVar.d = false;
        for (int i = 0; i < gb5Var.d; i++) {
            fo foVar = (fo) gb5Var.get(i);
            foVar.b(a);
            if (foVar.isActive()) {
                bo boVar2 = new bo();
                long j3 = a.a;
                boVar2.a = j3;
                boVar2.b = a.b;
                boVar2.c = a.c;
                boVar2.a = foVar.f(j3);
                a = boVar2.a();
                arrayList.add(foVar);
            }
        }
        znVar.c = new ByteBuffer[arrayList.size()];
        for (int i2 = 0; i2 <= znVar.a(); i2++) {
            znVar.c[i2] = ((fo) arrayList.get(i2)).a();
        }
    }

    public final boolean E(int i) {
        if (!this.c) {
            return false;
        }
        String str = et6.a;
        return i == 21 || i == 1342177280 || i == 22 || i == 1610612736 || i == 4 || i == 1895825408 || i == 1879048192 || i == 1912602624;
    }

    public final boolean F() {
        cb1 cb1Var = this.r;
        return cb1Var != null && cb1Var.e.j;
    }

    public final void a(long j) {
        jx4 jx4Var;
        boolean F = F();
        boolean z = false;
        di diVar = this.b;
        if (F) {
            jx4Var = jx4.d;
        } else {
            if (this.a0 || !this.r.b() || E(this.r.a.Q)) {
                jx4Var = jx4.d;
            } else {
                jx4Var = this.z;
                fx5 fx5Var = (fx5) diVar.d;
                float f = jx4Var.a;
                wy8.g(f > 0.0f);
                if (fx5Var.b != f) {
                    fx5Var.b = f;
                    fx5Var.h = true;
                }
                float f2 = jx4Var.b;
                wy8.g(f2 > 0.0f);
                if (fx5Var.c != f2) {
                    fx5Var.c = f2;
                    fx5Var.h = true;
                }
            }
            this.z = jx4Var;
        }
        jx4 jx4Var2 = jx4Var;
        if (!this.a0 && this.r.b() && !E(this.r.a.Q)) {
            z = this.A;
            ((gv5) diVar.c).j = z;
        }
        this.A = z;
        this.i.add(new db1(jx4Var2, Math.max(0L, j), et6.Z(this.r.e.b, l())));
        D(j);
        vo voVar = this.p;
        if (voVar != null) {
            voVar.d(this.A);
        }
    }

    public final lp b(en enVar) throws uo {
        try {
            return ((np) this.t).a(enVar);
        } catch (cn e) {
            uo uoVar = new uo(enVar.b, enVar.c, enVar.a, enVar.f, this.r.a, enVar.e, e);
            vo voVar = this.p;
            if (voVar == null) {
                throw uoVar;
            }
            voVar.A(uoVar);
            throw uoVar;
        }
    }

    public final void c(so soVar) throws to {
        int i;
        zn znVar;
        t02 t02Var;
        int i2;
        if (this.u == null && this.a != null) {
            za1 za1Var = new za1(this);
            this.u = za1Var;
            np npVar = (np) this.t;
            npVar.f();
            ox2 ox2Var = npVar.e;
            if (ox2Var == null) {
                ox2Var = new ox2(Thread.currentThread());
                npVar.e = ox2Var;
            }
            ox2Var.a(za1Var);
        }
        t02 t02Var2 = soVar.a;
        String str = t02Var2.t;
        int i3 = t02Var2.N;
        int i4 = t02Var2.Q;
        if ("audio/raw".equals(str)) {
            wy8.g(et6.N(i4));
            int u = et6.u(i4) * i3;
            pj2 pj2Var = new pj2(4);
            pj2Var.d(this.h);
            if (E(i4)) {
                pj2Var.c(this.g);
            } else {
                pj2Var.c(this.f);
                fo[] foVarArr = (fo[]) this.b.b;
                int length = foVarArr.length;
                mx8.a(length, foVarArr);
                pj2Var.e(length);
                System.arraycopy(foVarArr, 0, pj2Var.a, pj2Var.b, length);
                pj2Var.b += length;
            }
            zn znVar2 = new zn(pj2Var.f());
            if (znVar2.equals(this.s)) {
                znVar2 = this.s;
            }
            int i5 = t02Var2.R;
            int i6 = t02Var2.S;
            un6 un6Var = this.e;
            un6Var.i = i5;
            un6Var.j = i6;
            this.d.i = soVar.b;
            ao aoVar = new ao(t02Var2.P, i3, i4);
            try {
                gb5 gb5Var = znVar2.a;
                if (aoVar.equals(ao.e)) {
                    throw new eo(aoVar);
                }
                for (int i7 = 0; i7 < gb5Var.d; i7++) {
                    fo foVar = (fo) gb5Var.get(i7);
                    ao d = foVar.d(aoVar);
                    if (foVar.isActive()) {
                        wy8.p(!d.equals(ao.e));
                        aoVar = d;
                    }
                }
                int i8 = aoVar.b;
                int i9 = aoVar.c;
                s02 a = t02Var2.a();
                a.P = i9;
                a.O = aoVar.a;
                a.M = i8;
                a.N = i8 == i3 ? t02Var2.O : -1;
                t02 t02Var3 = new t02(a);
                i = u;
                znVar = znVar2;
                i2 = et6.u(i9) * i8;
                t02Var = t02Var3;
            } catch (eo e) {
                throw new to(e, t02Var2);
            }
        } else {
            qj2 qj2Var = sj2.b;
            i = -1;
            znVar = new zn(gb5.e);
            t02Var = t02Var2;
            i2 = -1;
        }
        an i10 = i(t02Var);
        t02 t02Var4 = i10.a;
        try {
            en c = ((np) this.t).c(i10);
            boolean z = c.e;
            if (c.a == 0) {
                throw new to("Invalid output encoding (isOffload=" + z + ")", t02Var4);
            }
            if (c.c == 0) {
                throw new to("Invalid output channel config (isOffload=" + z + ")", t02Var4);
            }
            this.c0 = false;
            kg6 kg6Var = soVar.c;
            uk3 uk3Var = soVar.d;
            cb1 cb1Var = new cb1(t02Var2, t02Var, i, i2, c, znVar, kg6Var, uk3Var != null ? uk3Var.a : null);
            if (p()) {
                this.q = cb1Var;
            } else {
                this.r = cb1Var;
            }
        } catch (zm e2) {
            throw new to(e2, t02Var2);
        }
    }    public final void d(long j) throws xo {
        vo voVar;
        vo voVar2;
        boolean z;
        t30<xo> t30Var = this.n;
        if (this.P == null) {
            return;
        }
        if (((Exception) t30Var.c) != null) {
            ((np) ((eb1) t30Var.d).t).getClass();
            synchronized (lp.s) {
                z = lp.u > 0;
            }
            if (z || SystemClock.elapsedRealtime() < t30Var.b) {
                return;
            }
        }
        int remaining = this.P.remaining();
        try {
            boolean g = this.v.g(j, this.O, this.P);
            this.b0 = SystemClock.elapsedRealtime();
            t30Var.c = null;
            t30Var.a = -9223372036854775807L;
            t30Var.b = -9223372036854775807L;
            if (this.v.c()) {
                if (this.E > 0) {
                    this.d0 = false;
                }
                if (this.T && (voVar2 = this.p) != null && !g && !this.d0) {
                    voVar2.q();
                }
            }
            int remaining2 = remaining - this.P.remaining();
            if (this.r.b()) {
                this.D += remaining2;
            }
            cb1 cb1Var = this.r;
            if (g) {
                if (!cb1Var.b()) {
                    wy8.p(this.P == this.N);
                    this.E = (((long) this.F * this.O) - this.H) + this.E;
                    this.H = 0L;
                }
                this.P = null;
                return;
            }
            if (cb1Var.b() || remaining2 <= 0) {
                return;
            }
            wy8.p(this.G > 0);
            long b0 = et6.b0(this.G - this.P.remaining(), (long) this.O * this.F, this.G, RoundingMode.CEILING);
            this.E += b0 - this.H;
            this.H = b0;
        } catch (ym e) {
            boolean recoverable = e.b;
            boolean offload = false;
            if (recoverable) {
                if (l() > 0) {
                    offload = true;
                } else if (this.v.c()) {
                    offload = true;
                    if (this.r.e.e) {
                        this.c0 = true;
                    }
                }
            }
            xo error = new xo(e.a, this.r.a, offload);
            voVar = this.p;
            if (voVar != null) {
                voVar.A(error);
            }
            if (recoverable) {
                throw error;
            }
            t30Var.b(error);
        }
    }    public final boolean e() throws xo {
        if (!this.s.c()) {
            d(Long.MIN_VALUE);
            return this.P == null;
        }
        zn pipeline = this.s;
        if (pipeline.c() && !pipeline.d) {
            pipeline.d = true;
            ((fo) pipeline.b.get(0)).e();
        }
        u(Long.MIN_VALUE);
        return this.s.b() && (this.P == null || !this.P.hasRemaining());
    }

    public final void f() {
        gp gpVar;
        if (p()) {
            this.B = 0L;
            this.C = 0L;
            this.D = 0L;
            this.E = 0L;
            this.d0 = false;
            this.F = 0;
            this.G = 0;
            this.H = 0L;
            this.y = new db1(this.z, 0L, 0L);
            this.K = 0L;
            this.x = null;
            this.i.clear();
            this.N = null;
            this.O = 0;
            this.P = null;
            this.R = false;
            this.Q = false;
            this.S = false;
            this.e.o = 0L;
            D(-9223372036854775807L);
            this.l = null;
            cb1 cb1Var = this.q;
            if (cb1Var != null) {
                this.r = cb1Var;
                this.q = null;
            }
            lp lpVar = this.v;
            if (lpVar.e.d.getPlayState() == 3) {
                lpVar.a.pause();
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 29 && lpVar.c()) {
                kp kpVar = lpVar.h;
                kpVar.getClass();
                kpVar.a();
            }
            if (i >= 24 && (gpVar = lpVar.d) != null) {
                gpVar.b();
                lpVar.d = null;
            }
            AudioTrack audioTrack = lpVar.a;
            ox2 ox2Var = lpVar.i;
            Handler q = et6.q(null);
            synchronized (lp.s) {
                ScheduledExecutorService scheduledExecutorService = lp.t;
                if (scheduledExecutorService == null) {
                    scheduledExecutorService = Executors.newSingleThreadScheduledExecutor(new io((byte) 9));
                    lp.t = scheduledExecutorService;
                }
                lp.u++;
                scheduledExecutorService.schedule((Runnable) new o(audioTrack, q, ox2Var, (byte) 6), 20L, TimeUnit.MILLISECONDS);
            }
            this.v = null;
        }
        t30<xo> t30Var = this.n;
        t30Var.c = null;
        t30Var.a = -9223372036854775807L;
        t30Var.b = -9223372036854775807L;
        t30<uo> t30Var2 = this.m;
        t30Var2.c = null;
        t30Var2.a = -9223372036854775807L;
        t30Var2.b = -9223372036854775807L;
        this.e0 = 0L;
        this.f0 = 0L;
        Handler handler = this.g0;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    public final long g() {
        if (!p()) {
            return -9223372036854775807L;
        }
        if (this.r.b()) {
            return et6.Z(this.r.e.b, this.v.a.getBufferSizeInFrames());
        }
        long bufferSizeInFrames = this.v.a.getBufferSizeInFrames();
        int b = gn8.b(this.r.e.a);
        wy8.p(b != -2147483647);
        return et6.b0(bufferSizeInFrames, 1000000L, b, RoundingMode.DOWN);
    }

    public final long h() {
        ArrayDeque arrayDeque;
        long j;
        if (!p() || this.J) {
            return Long.MIN_VALUE;
        }
        long min = Math.min(this.v.a(), et6.Z(this.r.e.b, l()));
        while (true) {
            arrayDeque = this.i;
            if (arrayDeque.isEmpty() || min < ((db1) arrayDeque.getFirst()).c) {
                break;
            }
            this.y = (db1) arrayDeque.remove();
        }
        db1 db1Var = this.y;
        long j2 = min - db1Var.c;
        long D = et6.D(db1Var.a.a, j2);
        boolean isEmpty = arrayDeque.isEmpty();
        di diVar = this.b;
        if (isEmpty) {
            fx5 fx5Var = (fx5) diVar.d;
            if (fx5Var.isActive()) {
                if (fx5Var.m >= 1024) {
                    long j3 = fx5Var.l;
                    fx5Var.i.getClass();
                    ex5 ex5Var = fx5Var.i;
                    long o = j3 - (ex5Var.i.o() * (ex5Var.j * ex5Var.b));
                    int i = fx5Var.g.a;
                    int i2 = fx5Var.f.a;
                    long j4 = fx5Var.m;
                    j2 = i == i2 ? et6.b0(j2, o, j4, RoundingMode.DOWN) : et6.b0(j2, o * i, j4 * i2, RoundingMode.DOWN);
                } else {
                    j2 = (long) (fx5Var.b * j2);
                }
            }
            db1 db1Var2 = this.y;
            j = db1Var2.b + j2;
            db1Var2.d = j2 - D;
        } else {
            db1 db1Var3 = this.y;
            j = db1Var3.b + D + db1Var3.d;
        }
        long j5 = ((gv5) diVar.c).l;
        long Z = et6.Z(this.r.e.b, j5) + j;
        long j6 = this.e0;
        if (j5 > j6) {
            long Z2 = et6.Z(this.r.e.b, j5 - j6);
            this.e0 = j5;
            this.f0 += Z2;
            Handler handler = this.g0;
            if (handler == null) {
                handler = new Handler(Looper.myLooper());
                this.g0 = handler;
            }
            handler.removeCallbacksAndMessages(null);
            this.g0.postDelayed(new i31(this, (byte) 6), 100L);
        }
        return Z;
    }

    public final an i(t02 t02Var) {
        an anVar = new an(t02Var);
        anVar.b = this.w;
        anVar.d = this.c;
        anVar.e = this.j;
        anVar.f = this.k != 0;
        anVar.c = this.Y;
        anVar.g = this.V;
        anVar.i = this.a0;
        anVar.h = this.Z;
        return new an(anVar);
    }

    public final int j(t02 t02Var) {
        boolean z;
        int i = t02Var.Q;
        if (et6.N(i)) {
            boolean E = E(i);
            if (!E || i == 4) {
                z = false;
            } else {
                s02 a = t02Var.a();
                a.P = 4;
                t02Var = new t02(a);
                z = true;
            }
            if (!E && t02Var.Q != 2) {
                s02 a2 = t02Var.a();
                a2.P = 2;
                t02Var = new t02(a2);
                z = true;
            }
        } else {
            z = false;
        }
        byte b = ((np) this.t).b(i(t02Var)).d;
        if (b != 1) {
            if (b != 2) {
                return 0;
            }
            if (!z) {
                return 2;
            }
        }
        return 1;
    }

    public final long l() {
        if (!this.r.b()) {
            return this.E;
        }
        long j = this.D;
        long j2 = this.r.d;
        return ((j + j2) - 1) / j2;
    }    public final boolean m(long timestampUs, int bufferCount, ByteBuffer buffer) throws uo, xo {
        wy8.g(this.N == null || buffer == this.N);
        if (this.q != null) {
            if (!e()) {
                return false;
            }
            boolean replaceOutput = false;
            if (this.v != null) {
                en outputConfig = this.r.e;
                i(this.q.b);
                replaceOutput = !this.q.e.equals(outputConfig);
            }
            if (replaceOutput) {
                s();
                if (n()) {
                    return false;
                }
                f();
            } else {
                this.r = this.q;
                this.q = null;
                if (this.v != null && this.v.c() && this.r.e.k) {
                    this.v.e();
                    this.v.d(this.r.a.R, this.r.a.S);
                    this.d0 = true;
                }
            }
            a(timestampUs);
        }
        t30<uo> pendingError = this.m;
        if (!p()) {
            try {
                if (!o()) {
                    return false;
                }
            } catch (uo error) {
                if (error.a) {
                    throw error;
                }
                pendingError.b(error);
                return false;
            }
        }
        pendingError.c = null;
        pendingError.a = -9223372036854775807L;
        pendingError.b = -9223372036854775807L;
        if (this.J) {
            this.K = Math.max(0L, timestampUs);
            this.I = false;
            this.J = false;
            if (F()) {
                x();
            }
            a(timestampUs);
            if (this.T) {
                r();
            }
        }
        if (this.N == null) {
            wy8.g(buffer.order() == ByteOrder.LITTLE_ENDIAN);
            if (!buffer.hasRemaining()) {
                return true;
            }
            if (!this.r.b() && this.F == 0) {
                this.F = k(this.r.e.a, buffer);
                if (this.F == 0) {
                    return true;
                }
            }
            if (this.x != null) {
                if (!e()) {
                    return false;
                }
                a(timestampUs);
                this.x = null;
            }
            cb1 config = this.r;
            long expectedUs = this.K + et6.Z(config.a.P,
                    (config.b() ? this.B / config.c : this.C) - this.e.o);
            if (!this.I && Math.abs(expectedUs - timestampUs) > 200000) {
                if (this.p != null) {
                    this.p.A(new wo("Unexpected audio track timestamp discontinuity: expected "
                            + expectedUs + ", got " + timestampUs));
                }
                this.I = true;
            }
            if (this.I) {
                if (!e()) {
                    return false;
                }
                long adjustmentUs = timestampUs - expectedUs;
                this.K += adjustmentUs;
                this.I = false;
                a(timestampUs);
                if (this.p != null && adjustmentUs != 0) {
                    this.p.B();
                }
            }
            if (this.r.b()) {
                this.B += buffer.remaining();
            } else {
                this.C += (long) this.F * bufferCount;
            }
            this.N = buffer;
            this.O = bufferCount;
            this.G = buffer.remaining();
            this.H = 0L;
        }
        u(timestampUs);
        if (!this.N.hasRemaining()) {
            this.N = null;
            this.O = 0;
            return true;
        }
        lp output = this.v;
        op tracker = output.e;
        if (tracker.v != -9223372036854775807L && output.b() > 0) {
            ((ac6) tracker.b).getClass();
            if (SystemClock.elapsedRealtime() - tracker.v >= 200) {
                ak7.f("DefaultAudioSink", "Resetting stalled audio output");
                f();
                return true;
            }
        }
        return false;
    }

    public final boolean n() {
        if (!p()) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 29 && this.v.c() && this.S) {
            return false;
        }
        long l = l();
        long a = this.v.a();
        lp lpVar = this.v;
        lpVar.getClass();
        return l > et6.b0(a, (long) lpVar.a.getSampleRate(), 1000000L, RoundingMode.UP);
    }

    public final boolean o() throws uo {
        t30<uo> pendingError = this.m;
        if (pendingError.c != null) {
            ((np) ((eb1) pendingError.d).t).getClass();
            boolean releasing;
            synchronized (lp.s) {
                releasing = lp.u > 0;
            }
            if (releasing || SystemClock.elapsedRealtime() < pendingError.b) {
                return false;
            }
        }
        lp lpVar = createAudioOutput();
        this.v = lpVar;
        ab1 ab1Var = new ab1(this, this.r.e);
        this.l = ab1Var;
        lpVar.i.a(ab1Var);
        if (this.v.c()) {
            cb1 cb1Var2 = this.r;
            if (cb1Var2.e.k) {
                lp lpVar2 = this.v;
                t02 t02Var = cb1Var2.a;
                lpVar2.d(t02Var.R, t02Var.S);
            }
        }
        ey4 ey4Var = this.o;
        if (ey4Var != null) {
            this.v.f(ey4Var);
        }
        if (p()) {
            this.v.a.setVolume(this.M);
        }
        this.X.getClass();
        AudioDeviceInfo audioDeviceInfo = this.Y;
        if (audioDeviceInfo != null) {
            this.v.a.setPreferredDevice(audioDeviceInfo);
        }
        this.J = true;
        int audioSessionId = this.v.a.getAudioSessionId();
        boolean z2 = audioSessionId != this.V;
        this.V = audioSessionId;
        vo voVar = this.p;
        if (voVar != null) {
            en enVar4 = this.r.e;
            voVar.w(new dc9((byte) 13));
            if (z2) {
                this.W = true;
                cb1 cb1Var3 = this.r;
                dn a2 = cb1Var3.e.a();
                a2.h = this.V;
                this.r = cb1Var3.a(new en(a2));
                cb1 cb1Var4 = this.q;
                if (cb1Var4 != null) {
                    dn a3 = cb1Var4.e.a();
                    a3.h = this.V;
                    this.q = cb1Var4.a(new en(a3));
                }
                this.p.a(this.V);
            }
        }
        return true;
    }

    private lp createAudioOutput() throws uo {
        try {
            return b(this.r.e);
        } catch (uo original) {
            cb1 config = this.r;
            en outputConfig = config.e;
            int bufferSize = outputConfig.f;
            int bytesPerSecond;
            if (et6.N(outputConfig.a)) {
                bytesPerSecond = outputConfig.b * config.d;
            } else if (config.a.k != -1) {
                bytesPerSecond = config.a.k / 8;
            } else {
                bytesPerSecond = gn8.b(outputConfig.a);
                if (bytesPerSecond == -2147483647) {
                    bytesPerSecond = 1000000;
                }
            }
            int minimum = Math.max(bytesPerSecond,
                    AudioTrack.getMinBufferSize(outputConfig.b, outputConfig.c, outputConfig.a));
            int alignment = config.d == -1 ? 1 : config.d;
            while (bufferSize > minimum) {
                bufferSize = Math.max(minimum, bufferSize / 2);
                int remainder = bufferSize % alignment;
                if (remainder != 0) {
                    bufferSize += alignment - remainder;
                }
                dn builder = this.r.e.a();
                builder.f = bufferSize;
                en retryConfig = new en(builder);
                try {
                    lp output = b(retryConfig);
                    this.r = this.r.a(retryConfig);
                    return output;
                } catch (uo retryError) {
                    original.addSuppressed(retryError);
                }
            }
            if (this.r.e.e) {
                this.c0 = true;
            }
            throw original;
        }
    }

    public final boolean p() {
        return this.v != null;
    }

    public final void q() {
        this.T = false;
        if (p()) {
            lp lpVar = this.v;
            op opVar = lpVar.e;
            opVar.e();
            if (opVar.u == -9223372036854775807L) {
                opVar.h.a(0);
            }
            opVar.w = opVar.a();
            if (!lpVar.j || lpVar.c()) {
                lpVar.a.pause();
            }
        }
    }

    public final void r() {
        this.T = true;
        if (p()) {
            lp lpVar = this.v;
            op opVar = lpVar.e;
            if (opVar.u != -9223372036854775807L) {
                ((ac6) opVar.b).getClass();
                opVar.u = et6.T(SystemClock.elapsedRealtime());
            }
            opVar.j = et6.Z(opVar.e, opVar.a());
            opVar.h.a(0);
            if (!lpVar.j || lpVar.c()) {
                lpVar.a.play();
            }
        }
    }

    public final void s() {
        if (this.R) {
            return;
        }
        this.R = true;
        if (this.v.c()) {
            this.S = false;
        }
        lp lpVar = this.v;
        if (lpVar.j) {
            return;
        }
        lpVar.j = true;
        op opVar = lpVar.e;
        long b = lpVar.b();
        opVar.w = opVar.a();
        ((ac6) opVar.b).getClass();
        opVar.u = et6.T(SystemClock.elapsedRealtime());
        opVar.x = b;
        lpVar.a.stop();
        lpVar.o = 0;
    }

    public final void t() throws xo {
        if (!this.Q && p() && e()) {
            s();
            this.Q = true;
        }
    }

    public final void u(long timestampUs) throws xo {
        d(timestampUs);
        if (this.P != null) {
            return;
        }
        if (!this.s.c()) {
            if (this.N != null) {
                B(this.N);
                d(timestampUs);
            }
            return;
        }
        while (!this.s.b()) {
            ByteBuffer output;
            zn pipeline = this.s;
            if (pipeline.c()) {
                output = pipeline.c[pipeline.a()];
                if (!output.hasRemaining()) {
                    pipeline.d(fo.a);
                    output = pipeline.c[pipeline.a()];
                }
            } else {
                output = fo.a;
            }
            if (output.hasRemaining()) {
                B(output);
                d(timestampUs);
                if (this.P != null) {
                    return;
                }
            } else {
                if (this.N == null || !this.N.hasRemaining()) {
                    return;
                }
                if (pipeline.c() && !pipeline.d) {
                    pipeline.d(this.N);
                }
            }
        }
    }

    public final void v() {
        cb1 cb1Var = this.r;
        if (cb1Var != null) {
            cb1 cb1Var2 = this.q;
            if (cb1Var2 != null) {
                this.r = cb1Var2;
                this.q = null;
                cb1Var = cb1Var2;
            }
            try {
                this.r = this.r.a(((np) this.t).c(i(cb1Var.b)));
            } catch (zm e) {
                fi5.e(new to(e, this.r.a));
                return;
            }
        }
        f();
    }

    public final void w() {
        f();
        qj2 listIterator = this.h.listIterator(0);
        while (listIterator.hasNext()) {
            ((fo) listIterator.next()).reset();
        }
        this.f.reset();
        this.g.reset();
        zn znVar = this.s;
        if (znVar != null) {
            gb5 gb5Var = znVar.a;
            for (int i = 0; i < gb5Var.d; i++) {
                fo foVar = (fo) gb5Var.get(i);
                foVar.b(co.d);
                foVar.reset();
            }
            znVar.b.clear();
            znVar.c = new ByteBuffer[0];
            ao aoVar = ao.e;
            znVar.d = false;
        }
        this.T = false;
        this.c0 = false;
    }

    public final void x() {
        if (p()) {
            lp lpVar = this.v;
            jx4 jx4Var = this.z;
            AudioTrack audioTrack = lpVar.a;
            try {
                audioTrack.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(et6.h(jx4Var.a, 0.1f, 8.0f)).setPitch(et6.h(jx4Var.b, 0.1f, 8.0f)).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e) {
                ak7.g("AudioTrackAudioOutput", "Failed to set playback params", e);
            }
            op opVar = lpVar.e;
            opVar.i = audioTrack.getPlaybackParams().getSpeed();
            opVar.h.a(0);
            opVar.e();
            PlaybackParams playbackParams = this.v.a.getPlaybackParams();
            this.z = new jx4(playbackParams.getSpeed(), playbackParams.getPitch());
        }
    }

    public final void y(fn fnVar) {
        if (fnVar.equals(this.t)) {
            return;
        }
        ((np) this.t).d();
        this.t = fnVar;
        za1 za1Var = this.u;
        if (za1Var != null) {
            np npVar = (np) fnVar;
            npVar.f();
            ox2 ox2Var = npVar.e;
            if (ox2Var == null) {
                ox2Var = new ox2(Thread.currentThread());
                npVar.e = ox2Var;
            }
            ox2Var.a(za1Var);
        }
        v();
    }

    public final void z(int i) {
        if (this.W) {
            if (this.V != i) {
                return;
            } else {
                this.W = false;
            }
        }
        if (this.V != i) {
            this.V = i;
            this.U = i != 0;
            v();
        }
    }
}
