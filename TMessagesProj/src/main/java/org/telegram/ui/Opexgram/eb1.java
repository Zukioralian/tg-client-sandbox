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
    public final t30 m;
    public final t30 n;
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
        this.m = new t30(this);
        this.n = new t30(this);
        int i = -1;
        if (Build.VERSION.SDK_INT >= 34 && context != null && (deviceId = context.getDeviceId()) != 0 && deviceId != -1) {
            i = deviceId;
        }
        this.Z = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x00e6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int k(int i, ByteBuffer byteBuffer) {
        int i2;
        int i3;
        byte b;
        int i4;
        byte b2;
        int i5;
        int i6;
        int i7;
        int i8;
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
        if (i != 30) {
            switch (i) {
                case 5:
                case 6:
                    break;
                case 7:
                case 8:
                    break;
                case 9:
                    int position = byteBuffer.position();
                    String str = et6.a;
                    int i14 = byteBuffer.getInt(position);
                    if (byteBuffer.order() != ByteOrder.BIG_ENDIAN) {
                        i14 = Integer.reverseBytes(i14);
                    }
                    if ((i14 & (-2097152)) == -2097152 && (i6 = (i14 >>> 19) & 3) != 1 && (i7 = (i14 >>> 17) & 3) != 0) {
                        int i15 = (i14 >>> 12) & 15;
                        int i16 = (i14 >>> 10) & 3;
                        if (i15 != 0 && i15 != 15 && i16 != 3) {
                            i5 = 1152;
                            if (i7 != 1) {
                                if (i7 != 2) {
                                    if (i7 != 3) {
                                        eu4.f();
                                        return 0;
                                    }
                                    i5 = 384;
                                }
                            } else if (i6 != 3) {
                                i5 = 576;
                            }
                            if (i5 == -1) {
                                return i5;
                            }
                            eu4.f();
                            return 0;
                        }
                    }
                    i5 = -1;
                    if (i5 == -1) {
                    }
                    break;
                case 10:
                    return ConnectionsManager.RequestFlagDoNotWaitFloodWait;
                case 11:
                case 12:
                    return ConnectionsManager.RequestFlagListenAfterCancel;
                default:
                    switch (i) {
                        case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                            int position2 = byteBuffer.position();
                            int limit = byteBuffer.limit() - 10;
                            int i17 = position2;
                            while (true) {
                                if (i17 <= limit) {
                                    String str2 = et6.a;
                                    int i18 = byteBuffer.getInt(i17 + 4);
                                    if (byteBuffer.order() != ByteOrder.BIG_ENDIAN) {
                                        i18 = Integer.reverseBytes(i18);
                                    }
                                    if ((i18 & (-2)) == -126718022) {
                                        i8 = i17 - position2;
                                    } else {
                                        i17++;
                                    }
                                } else {
                                    i8 = -1;
                                }
                            }
                            if (i8 == -1) {
                                return 0;
                            }
                            return (40 << ((byteBuffer.get((byteBuffer.position() + i8) + (((byteBuffer.get((byteBuffer.position() + i8) + 7) & 255) == 187 ? (byte) 1 : (byte) 0) != 0 ? 9 : 8)) >> 4) & 7)) << 4;
                        case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                            return t90.AUDIO_CONTENT_BUFFER_SIZE;
                        case 16:
                            return ConnectionsManager.RequestFlagDoNotWaitFloodWait;
                        case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                            byte[] bArr = new byte[16];
                            int position3 = byteBuffer.position();
                            byteBuffer.get(bArr);
                            byteBuffer.position(position3);
                            return b50.c(new cb0(bArr, 16)).c;
                        case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                            break;
                        default:
                            le6.f(rq5.o(i, "Unexpected audio encoding: "));
                            return 0;
                    }
            }
            if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
                return p30.a[((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] << 8;
            }
            return 1536;
        }
        if (byteBuffer.getInt(0) == -233094848 || byteBuffer.getInt(0) == -398277519) {
            return ConnectionsManager.RequestFlagDoNotWaitFloodWait;
        }
        if (byteBuffer.getInt(0) == 622876772) {
            return 4096;
        }
        int position4 = byteBuffer.position();
        byte b5 = byteBuffer.get(position4);
        if (b5 != -2) {
            if (b5 == -1) {
                i3 = (byteBuffer.get(position4 + 4) & 7) << 4;
                b2 = byteBuffer.get(position4 + 7);
            } else if (b5 != 31) {
                i3 = (byteBuffer.get(position4 + 4) & 1) << 6;
                b = byteBuffer.get(position4 + 5);
            } else {
                i3 = (byteBuffer.get(position4 + 5) & 7) << 4;
                b2 = byteBuffer.get(position4 + 6);
            }
            i4 = b2 & 60;
            return ((i3 | (i4 >> 2)) + 1) << 5;
        }
        i3 = (byteBuffer.get(position4 + 5) & 1) << 6;
        b = byteBuffer.get(position4 + 4);
        i4 = b & 252;
        return ((i3 | (i4 >> 2)) + 1) << 5;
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
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x00e5, code lost:

        if (r9 < 0.0d) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x017f, code lost:

        if (r9 < 0.0f) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00ba, code lost:

        if (r9 < 0.0d) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00ed, code lost:

        r9 = r9 * 2.147483647E9d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x00e7, code lost:

        r9 = (-r9) * (-2.147483648E9d);
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x00d3, code lost:

        if (r9 < 0.0f) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0186, code lost:

        r9 = r9 * 2.1474836E9f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0181, code lost:

        r9 = (-r9) * (-2.1474836E9f);
     */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x02a4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x005c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0290  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B(ByteBuffer byteBuffer) {
        ByteBuffer byteBuffer2;
        int i;
        byte b;
        int i2;
        int i3;
        float h;
        float f;
        double max;
        double d;
        wy8.p(this.P == null);
        if (byteBuffer.hasRemaining()) {
            if (this.r.b()) {
                int b0 = (int) et6.b0(et6.T(20L), this.r.e.b, 1000000L, RoundingMode.UP);
                long l = l();
                long j = b0;
                if (l < j) {
                    cb1 cb1Var = this.r;
                    int i4 = cb1Var.e.a;
                    int i5 = cb1Var.d;
                    int i6 = (int) l;
                    byteBuffer2 = ByteBuffer.allocateDirect(byteBuffer.remaining()).order(ByteOrder.nativeOrder());
                    int position = byteBuffer.position();
                    while (byteBuffer.hasRemaining() && i6 < b0) {
                        if (i4 != 2) {
                            if (i4 != 3) {
                                if (i4 == 4) {
                                    h = et6.h(byteBuffer.getFloat(), -1.0f, 1.0f);
                                } else if (i4 == 21) {
                                    i = ((byteBuffer.get() & 255) << 8) | ((byteBuffer.get() & 255) << 16);
                                    b = byteBuffer.get();
                                } else if (i4 != 22) {
                                    if (i4 == 268435456) {
                                        i = (byteBuffer.get() & 255) << 24;
                                        i2 = (byteBuffer.get() & 255) << 16;
                                    } else if (i4 == 1342177280) {
                                        i = ((byteBuffer.get() & 255) << 24) | ((byteBuffer.get() & 255) << 16);
                                        i2 = (byteBuffer.get() & 255) << 8;
                                    } else if (i4 != 1610612736) {
                                        if (i4 == 1879048192) {
                                            max = Math.max(-1.0d, Math.min(byteBuffer.getDouble(), 1.0d));
                                        } else if (i4 == 1895825408) {
                                            h = et6.h(Float.intBitsToFloat(Integer.reverseBytes(byteBuffer.getInt())), -1.0f, 1.0f);
                                        } else {
                                            if (i4 != 1912602624) {
                                                le6.d();
                                                return;
                                            }
                                            max = Math.max(-1.0d, Math.min(Double.longBitsToDouble(Long.reverseBytes(byteBuffer.getLong())), 1.0d));
                                        }
                                        i3 = (int) d;
                                    } else {
                                        i = ((byteBuffer.get() & 255) << 24) | ((byteBuffer.get() & 255) << 16) | ((byteBuffer.get() & 255) << 8);
                                        i2 = byteBuffer.get() & 255;
                                    }
                                    i3 = i | i2;
                                } else {
                                    i = (byteBuffer.get() & 255) | ((byteBuffer.get() & 255) << 8) | ((byteBuffer.get() & 255) << 16);
                                    b = byteBuffer.get();
                                }
                                i3 = (int) f;
                            } else {
                                i3 = ((byteBuffer.get() & 255) - 128) << 24;
                            }
                            int i7 = (int) ((i3 * i6) / j);
                            if (i4 != 2) {
                                byteBuffer2.put((byte) (i7 >> 16));
                                byteBuffer2.put((byte) (i7 >> 24));
                            } else if (i4 == 3) {
                                byteBuffer2.put((byte) ((i7 >> 24) + ConnectionsManager.RequestFlagNeedQuickAck));
                            } else if (i4 != 4) {
                                if (i4 == 21) {
                                    byteBuffer2.put((byte) (i7 >> 8));
                                    byteBuffer2.put((byte) (i7 >> 16));
                                    byteBuffer2.put((byte) (i7 >> 24));
                                } else if (i4 == 22) {
                                    byteBuffer2.put((byte) i7);
                                    byteBuffer2.put((byte) (i7 >> 8));
                                    byteBuffer2.put((byte) (i7 >> 16));
                                    byteBuffer2.put((byte) (i7 >> 24));
                                } else if (i4 == 268435456) {
                                    byteBuffer2.put((byte) (i7 >> 24));
                                    byteBuffer2.put((byte) (i7 >> 16));
                                } else if (i4 == 1342177280) {
                                    byteBuffer2.put((byte) (i7 >> 24));
                                    byteBuffer2.put((byte) (i7 >> 16));
                                    byteBuffer2.put((byte) (i7 >> 8));
                                } else if (i4 == 1610612736) {
                                    byteBuffer2.put((byte) (i7 >> 24));
                                    byteBuffer2.put((byte) (i7 >> 16));
                                    byteBuffer2.put((byte) (i7 >> 8));
                                    byteBuffer2.put((byte) i7);
                                } else if (i4 != 1879048192) {
                                    if (i4 == 1895825408) {
                                        byteBuffer2.putInt(Integer.reverseBytes(Float.floatToIntBits(i7 < 0 ? (-i7) / (-2.1474836E9f) : i7 / 2.1474836E9f)));
                                    } else {
                                        if (i4 != 1912602624) {
                                            le6.d();
                                            return;
                                        }
                                        byteBuffer2.putLong(Long.reverseBytes(Double.doubleToLongBits(i7 < 0 ? (-i7) / (-2.147483648E9d) : i7 / 2.147483647E9d)));
                                    }
                                } else if (i7 < 0) {
                                    byteBuffer2.putDouble((-i7) / (-2.147483648E9d));
                                } else {
                                    byteBuffer2.putDouble(i7 / 2.147483647E9d);
                                }
                            } else if (i7 < 0) {
                                byteBuffer2.putFloat((-i7) / (-2.1474836E9f));
                            } else {
                                byteBuffer2.putFloat(i7 / 2.1474836E9f);
                            }
                            if (byteBuffer.position() != position + i5) {
                                i6++;
                                position = byteBuffer.position();
                            }
                        } else {
                            i = (byteBuffer.get() & 255) << 16;
                            b = byteBuffer.get();
                        }
                        i2 = (b & 255) << 24;
                        i3 = i | i2;
                        int i72 = (int) ((i3 * i6) / j);
                        if (i4 != 2) {
                        }
                        if (byteBuffer.position() != position + i5) {
                        }
                    }
                    byteBuffer2.put(byteBuffer);
                    byteBuffer2.flip();
                    this.P = byteBuffer2;
                }
            }
            byteBuffer2 = byteBuffer;
            this.P = byteBuffer2;
        }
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

    public final lp b(en enVar) {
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

    public final void c(so soVar) {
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
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0122  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(long j) {
        vo voVar;
        vo voVar2;
        boolean z;
        t30 t30Var = this.n;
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
                    this.E = ((this.F * this.O) - this.H) + this.E;
                    this.H = 0L;
                }
                this.P = null;
                return;
            }
            if (cb1Var.b() || remaining2 <= 0) {
                return;
            }
            wy8.p(this.G > 0);
            long b0 = et6.b0(this.G - this.P.remaining(), this.O * this.F, this.G, RoundingMode.CEILING);
            this.E += b0 - this.H;
            this.H = b0;
        } catch (ym e) {
            boolean z2 = e.b;
            if (z2) {
                if (l() <= 0) {
                    if (this.v.c()) {
                        if (this.r.e.e) {
                            this.c0 = true;
                        }
                    }
                }
                xo xoVar = new xo(e.a, this.r.a, r2);
                voVar = this.p;
                if (voVar != null) {
                    voVar.A(xoVar);
                }
                if (!z2) {
                    throw xoVar;
                }
                t30Var.b(xoVar);
                return;
            }
            r2 = false;
            xo xoVar2 = new xo(e.a, this.r.a, r2);
            voVar = this.p;
            if (voVar != null) {
            }
            if (!z2) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0043 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0042 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean e() {
        ByteBuffer byteBuffer;
        if (!this.s.c()) {
            d(Long.MIN_VALUE);
            return this.P == null;
        }
        zn znVar = this.s;
        if (znVar.c() && !znVar.d) {
            znVar.d = true;
            ((fo) znVar.b.get(0)).e();
        }
        u(Long.MIN_VALUE);
        if (!this.s.b() || ((byteBuffer = this.P) != null && byteBuffer.hasRemaining())) {
        }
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
        t30 t30Var = this.n;
        t30Var.c = null;
        t30Var.a = -9223372036854775807L;
        t30Var.b = -9223372036854775807L;
        t30 t30Var2 = this.m;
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
                    long o = j3 - (r8.i.o() * (r8.j * r8.b));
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
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x00ee, code lost:

        if (r5 == 0) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0082, code lost:

        if (o() == false) goto L104;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m(long j, int i, ByteBuffer byteBuffer) {
        long j2;
        ByteBuffer byteBuffer2 = this.N;
        wy8.g(byteBuffer2 == null || byteBuffer == byteBuffer2);
        if (this.q != null) {
            if (e()) {
                if (this.v != null) {
                    en enVar = this.r.e;
                    i(this.q.b);
                    if (!this.q.e.equals(enVar)) {
                        s();
                        if (!n()) {
                            f();
                            a(j);
                        }
                    }
                }
                this.r = this.q;
                this.q = null;
                lp lpVar = this.v;
                if (lpVar != null && lpVar.c() && this.r.e.k) {
                    this.v.e();
                    lp lpVar2 = this.v;
                    t02 t02Var = this.r.a;
                    lpVar2.d(t02Var.R, t02Var.S);
                    this.d0 = true;
                }
                a(j);
            }
            return false;
        }
        boolean p = p();
        t30 t30Var = this.m;
        if (!p) {
            try {
            } catch (uo e) {
                if (e.a) {
                    throw e;
                }
                t30Var.b(e);
                return false;
            }
        }
        t30Var.c = null;
        t30Var.a = -9223372036854775807L;
        t30Var.b = -9223372036854775807L;
        if (this.J) {
            this.K = Math.max(0L, j);
            this.I = false;
            this.J = false;
            if (F()) {
                x();
            }
            a(j);
            if (this.T) {
                r();
            }
        }
        if (this.N == null) {
            wy8.g(byteBuffer.order() == ByteOrder.LITTLE_ENDIAN);
            if (byteBuffer.hasRemaining()) {
                if (!this.r.b() && this.F == 0) {
                    int k = k(this.r.e.a, byteBuffer);
                    this.F = k;
                }
                if (this.x != null) {
                    if (e()) {
                        a(j);
                        this.x = null;
                    }
                    return false;
                }
                long j3 = this.K;
                cb1 cb1Var = this.r;
                j2 = -9223372036854775807L;
                long Z = et6.Z(cb1Var.a.P, (cb1Var.b() ? this.B / this.r.c : this.C) - this.e.o) + j3;
                if (!this.I && Math.abs(Z - j) > 200000) {
                    vo voVar = this.p;
                    if (voVar != null) {
                        StringBuilder k2 = yz4.k(Z, "Unexpected audio track timestamp discontinuity: expected ", ", got ");
                        k2.append(j);
                        voVar.A(new wo(k2.toString()));
                    }
                    this.I = true;
                }
                if (this.I) {
                    if (e()) {
                        long j4 = j - Z;
                        this.K += j4;
                        this.I = false;
                        a(j);
                        vo voVar2 = this.p;
                        if (voVar2 != null && j4 != 0) {
                            voVar2.B();
                        }
                    }
                    return false;
                }
                if (this.r.b()) {
                    this.B += byteBuffer.remaining();
                } else {
                    this.C = (this.F * i) + this.C;
                }
                this.N = byteBuffer;
                this.O = i;
                this.G = byteBuffer.remaining();
                this.H = 0L;
            }
            return true;
        }
        j2 = -9223372036854775807L;
        u(j);
        if (!this.N.hasRemaining()) {
            this.N = null;
            this.O = 0;
            return true;
        }
        lp lpVar3 = this.v;
        op opVar = lpVar3.e;
        long b = lpVar3.b();
        if (opVar.v != j2 && b > 0) {
            ((ac6) opVar.b).getClass();
            if (SystemClock.elapsedRealtime() - opVar.v >= 200) {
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

    public final boolean o() {
        int b;
        lp lpVar;
        boolean z;
        t30 t30Var = this.m;
        if (((Exception) t30Var.c) != null) {
            ((np) ((eb1) t30Var.d).t).getClass();
            synchronized (lp.s) {
                z = lp.u > 0;
            }
            if (z || SystemClock.elapsedRealtime() < t30Var.b) {
                return false;
            }
        }
        try {
            lpVar = b(this.r.e);
        } catch (uo e) {
            en enVar = this.r.e;
            int i = enVar.f;
            boolean N = et6.N(enVar.a);
            cb1 cb1Var = this.r;
            if (N) {
                b = cb1Var.e.b * cb1Var.d;
            } else {
                int i2 = cb1Var.a.k;
                if (i2 != -1) {
                    b = i2 / 8;
                } else {
                    b = gn8.b(cb1Var.e.a);
                    if (b == -2147483647) {
                        b = 1000000;
                    }
                }
            }
            en enVar2 = this.r.e;
            int max = Math.max(b, AudioTrack.getMinBufferSize(enVar2.b, enVar2.c, enVar2.a));
            int i3 = this.r.d;
            if (i3 == -1) {
                i3 = 1;
            }
            while (i > max) {
                i = Math.max(max, i / 2);
                int i4 = i % i3;
                if (i4 != 0) {
                    i = (i3 - i4) + i;
                }
                dn a = this.r.e.a();
                a.f = i;
                en enVar3 = new en(a);
                try {
                    lp b2 = b(enVar3);
                    this.r = this.r.a(enVar3);
                    lpVar = b2;
                } catch (uo e2) {
                    e.addSuppressed(e2);
                }
            }
            if (!this.r.e.e) {
                throw e;
            }
            this.c0 = true;
            throw e;
        }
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

    public final void t() {
        if (!this.Q && p() && e()) {
            s();
            this.Q = true;
        }
    }

    public final void u(long j) {
        ByteBuffer byteBuffer;
        d(j);
        if (this.P == null) {
            if (!this.s.c()) {
                ByteBuffer byteBuffer2 = this.N;
                if (byteBuffer2 != null) {
                    B(byteBuffer2);
                    d(j);
                    return;
                }
                return;
            }
            while (!this.s.b()) {
                do {
                    zn znVar = this.s;
                    if (znVar.c()) {
                        ByteBuffer byteBuffer3 = znVar.c[znVar.a()];
                        if (byteBuffer3.hasRemaining()) {
                            byteBuffer = byteBuffer3;
                        } else {
                            znVar.d(fo.a);
                            byteBuffer = znVar.c[znVar.a()];
                        }
                    } else {
                        byteBuffer = fo.a;
                    }
                    if (byteBuffer.hasRemaining()) {
                        B(byteBuffer);
                        d(j);
                    } else {
                        ByteBuffer byteBuffer4 = this.N;
                        if (byteBuffer4 == null || !byteBuffer4.hasRemaining()) {
                            return;
                        }
                        zn znVar2 = this.s;
                        ByteBuffer byteBuffer5 = this.N;
                        if (znVar2.c() && !znVar2.d) {
                            znVar2.d(byteBuffer5);
                        }
                    }
                } while (this.P == null);
                return;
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
