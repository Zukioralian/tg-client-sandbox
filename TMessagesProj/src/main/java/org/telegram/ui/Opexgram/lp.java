package org.telegram.ui.Opexgram;
import android.media.AudioTimestamp;
import android.media.AudioTrack;
import android.media.metrics.LogSessionId;
import android.os.Build;
import java.lang.reflect.Method;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.HashSet;
import java.util.concurrent.ScheduledExecutorService;

public final class lp {
    public static final Object s = new Object();
    public static ScheduledExecutorService t;
    public static int u;
    public final AudioTrack a;
    public final en b;
    public final j53 c;
    public gp d;
    public final op e;
    public final boolean f;
    public final int g;
    public final kp h;
    public final ox2 i = new ox2(Thread.currentThread());
    public boolean j;
    public long k;
    public long l;
    public long m;
    public ByteBuffer n;
    public int o;
    public int p;
    public int q;
    public boolean r;

    public lp(AudioTrack audioTrack, en enVar, j53 j53Var, qu0 qu0Var) {
        int i;
        this.a = audioTrack;
        this.b = enVar;
        this.c = j53Var;
        int i2 = enVar.a;
        boolean N = et6.N(i2);
        this.f = N;
        if (N) {
            i = et6.u(i2) * Integer.bitCount(enVar.c);
            this.g = i;
        } else {
            i = -1;
            this.g = -1;
        }
        this.e = new op(new w72((Object) this, (byte) 6), qu0Var, audioTrack, enVar.a, i, enVar.f);
        if (Build.VERSION.SDK_INT >= 24 && j53Var != null) {
            this.d = new gp(audioTrack, j53Var);
        }
        this.h = c() ? new kp(this) : null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0244  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long a() {
        long j;
        op opVar;
        qu0 qu0Var;
        int i;
        AudioTrack audioTrack;
        long j2;
        boolean z;
        long b;
        long j3;
        long Z;
        byte b2;
        String str;
        long j4;
        boolean z2;
        bp bpVar;
        bp bpVar2;
        boolean timestamp;
        boolean z3;
        long j5;
        AudioTimestamp audioTimestamp;
        bp bpVar3;
        byte b3;
        byte b4;
        Method method;
        Method method2;
        long intValue;
        long b5 = b();
        op opVar2 = this.e;
        qu0 qu0Var2 = opVar2.b;
        int i2 = opVar2.e;
        cp cpVar = opVar2.h;
        AudioTrack audioTrack2 = opVar2.d;
        if (audioTrack2.getPlayState() == 3) {
            long[] jArr = opVar2.c;
            ((ac6) qu0Var2).getClass();
            j2 = 1000;
            long nanoTime = System.nanoTime() / 1000;
            if (nanoTime - opVar2.l >= 30000) {
                long Z2 = et6.Z(i2, opVar2.a());
                if (Z2 != 0) {
                    jArr[opVar2.s] = et6.H(opVar2.i, Z2) - nanoTime;
                    opVar2.s = (opVar2.s + 1) % 10;
                    int i3 = opVar2.t;
                    if (i3 < 10) {
                        opVar2.t = i3 + 1;
                    }
                    opVar2.l = nanoTime;
                    opVar2.k = 0L;
                    int i4 = 0;
                    while (true) {
                        int i5 = opVar2.t;
                        if (i4 >= i5) {
                            break;
                        }
                        opVar2.k = (jArr[i4] / i5) + opVar2.k;
                        i4++;
                    }
                } else {
                    j = b5;
                    opVar = opVar2;
                    qu0Var = qu0Var2;
                    i = i2;
                    audioTrack = audioTrack2;
                }
            }
            long j6 = opVar2.n;
            if (!opVar2.g || (method = opVar2.m) == null) {
                str = "AudioTrackAudioOutput";
                j4 = 500000;
            } else {
                j4 = 500000;
                if (nanoTime - opVar2.o >= 500000) {
                    try {
                        Integer num = (Integer) method.invoke(audioTrack2, null);
                        String str2 = et6.a;
                        try {
                            intValue = (num.intValue() * 1000) - opVar2.f;
                            opVar2.n = intValue;
                            str = "AudioTrackAudioOutput";
                        } catch (Exception unused) {
                            str = "AudioTrackAudioOutput";
                        }
                    } catch (Exception unused2) {
                        str = "AudioTrackAudioOutput";
                        method2 = null;
                    }
                    try {
                        long max = Math.max(intValue, 0L);
                        opVar2.n = max;
                        if (max > 10000000) {
                            ak7.f(str, "Ignoring impossibly large audio latency: " + max);
                            opVar2.n = 0L;
                        }
                    } catch (Exception unused3) {
                        method2 = null;
                        opVar2.m = method2;
                        opVar2.o = nanoTime;
                        if (j6 == opVar2.n) {
                        }
                        float f = opVar2.i;
                        long b6 = opVar2.b(nanoTime);
                        bpVar = cpVar.a;
                        bpVar2 = cpVar.a;
                        qu0Var = qu0Var2;
                        int i6 = cpVar.b;
                        audioTrack = audioTrack2;
                        if (z2) {
                        }
                        cpVar.g = nanoTime;
                        AudioTrack audioTrack3 = bpVar.a;
                        AudioTimestamp audioTimestamp2 = bpVar.b;
                        timestamp = audioTrack3.getTimestamp(audioTimestamp2);
                        j = b5;
                        if (timestamp) {
                        }
                        if (z3) {
                        }
                        bpVar3 = bpVar2;
                        b3 = 4;
                        b4 = cpVar.d;
                        if (b4 == 0) {
                        }
                        ((ac6) qu0Var).getClass();
                        long nanoTime2 = System.nanoTime() / j2;
                        if (cpVar.d != 2) {
                        }
                        op opVar3 = opVar;
                        if (z) {
                        }
                        j3 = b;
                        Z = et6.Z(i, j);
                        if (j3 < Z) {
                        }
                    }
                    opVar2.o = nanoTime;
                } else {
                    str = "AudioTrackAudioOutput";
                }
            }
            z2 = j6 == opVar2.n;
            float f2 = opVar2.i;
            long b62 = opVar2.b(nanoTime);
            bpVar = cpVar.a;
            bpVar2 = cpVar.a;
            qu0Var = qu0Var2;
            int i62 = cpVar.b;
            audioTrack = audioTrack2;
            if (!z2 || nanoTime - cpVar.g >= cpVar.f) {
                cpVar.g = nanoTime;
                AudioTrack audioTrack32 = bpVar.a;
                AudioTimestamp audioTimestamp22 = bpVar.b;
                timestamp = audioTrack32.getTimestamp(audioTimestamp22);
                j = b5;
                if (timestamp) {
                    z3 = timestamp;
                    j5 = b62;
                } else {
                    long j7 = audioTimestamp22.framePosition;
                    j5 = b62;
                    long j8 = bpVar.d;
                    if (j8 > j7) {
                        z3 = timestamp;
                        if (bpVar.f) {
                            bpVar.g += j8;
                            bpVar.f = false;
                        } else {
                            bpVar.c++;
                        }
                    } else {
                        z3 = timestamp;
                    }
                    bpVar.d = j7;
                    bpVar.e = j7 + bpVar.g + (bpVar.c << 32);
                }
                if (z3) {
                    opVar = opVar2;
                    i = i2;
                    audioTimestamp = audioTimestamp22;
                } else {
                    w72 w72Var = cpVar.c;
                    long j9 = audioTimestamp22.nanoTime / 1000;
                    audioTimestamp = audioTimestamp22;
                    long Z3 = et6.Z(i62, bpVar2.e) + et6.D(f2, nanoTime - (bpVar2.b.nanoTime / 1000));
                    if (Math.abs(j9 - nanoTime) > 5000000) {
                        long j10 = bpVar.e;
                        w72Var.getClass();
                        i = i2;
                        String str3 = "Spurious audio timestamp (system clock mismatch): " + j10 + ", " + j9 + ", " + nanoTime + ", " + j5 + ", " + ((lp) w72Var.b).b();
                        HashSet hashSet = ae3.a;
                        ak7.f(str, str3);
                        cpVar.a(4);
                        opVar = opVar2;
                    } else {
                        long j11 = j5;
                        i = i2;
                        if (Math.abs(Z3 - j11) > 5000000) {
                            long j12 = bpVar.e;
                            w72Var.getClass();
                            opVar = opVar2;
                            bpVar3 = bpVar2;
                            String str4 = "Spurious audio timestamp (frame position mismatch): " + j12 + ", " + j9 + ", " + nanoTime + ", " + j11 + ", " + ((lp) w72Var.b).b();
                            HashSet hashSet2 = ae3.a;
                            ak7.f(str, str4);
                            b3 = 4;
                            cpVar.a(4);
                        } else {
                            opVar = opVar2;
                            bpVar3 = bpVar2;
                            b3 = 4;
                            if (cpVar.d == 4) {
                                cpVar.a(0);
                            }
                        }
                        b4 = cpVar.d;
                        if (b4 == 0) {
                            AudioTimestamp audioTimestamp3 = audioTimestamp;
                            if (z3) {
                                long j13 = audioTimestamp3.nanoTime;
                                if (j13 / 1000 >= cpVar.e) {
                                    cpVar.h = bpVar.e;
                                    cpVar.i = j13 / 1000;
                                    cpVar.a(1);
                                }
                            } else if (nanoTime - cpVar.e > j4) {
                                cpVar.a(3);
                            }
                        } else if (b4 != 1) {
                            if (b4 != 2) {
                                if (b4 != 3) {
                                    if (b4 != b3) {
                                        le6.d();
                                        return 0L;
                                    }
                                } else if (z3) {
                                    cpVar.a(0);
                                }
                            } else if (!z3) {
                                cpVar.a(0);
                            }
                        } else if (z3) {
                            long j14 = bpVar.e;
                            long j15 = cpVar.h;
                            if (j14 > j15) {
                                bp bpVar4 = bpVar3;
                                if (Math.abs((et6.D(f2, nanoTime - (bpVar4.b.nanoTime / 1000)) + et6.Z(i62, bpVar4.e)) - (et6.D(f2, nanoTime - cpVar.i) + et6.Z(i62, j15))) < 1000) {
                                    cpVar.a(2);
                                }
                            }
                            if (nanoTime - cpVar.e > 2000000) {
                                cpVar.a(3);
                            } else {
                                cpVar.h = bpVar.e;
                                cpVar.i = audioTimestamp.nanoTime / 1000;
                            }
                        } else {
                            cpVar.a(0);
                        }
                    }
                }
                bpVar3 = bpVar2;
                b3 = 4;
                b4 = cpVar.d;
                if (b4 == 0) {
                }
            } else {
                j = b5;
                opVar = opVar2;
                i = i2;
            }
        } else {
            j = b5;
            opVar = opVar2;
            qu0Var = qu0Var2;
            i = i2;
            audioTrack = audioTrack2;
            j2 = 1000;
        }
        ((ac6) qu0Var).getClass();
        long nanoTime22 = System.nanoTime() / j2;
        z = cpVar.d != 2;
        op opVar32 = opVar;
        if (z) {
            b = opVar32.b(nanoTime22);
        } else {
            float f3 = opVar32.i;
            bp bpVar5 = cpVar.a;
            b = et6.D(f3, nanoTime22 - (bpVar5.b.nanoTime / j2)) + et6.Z(cpVar.b, bpVar5.e);
        }
        j3 = b;
        Z = et6.Z(i, j);
        if (j3 < Z) {
            opVar32.e();
            cpVar.a(0);
            return Z;
        }
        int playState = audioTrack.getPlayState();
        if (playState == 3) {
            if (z || ((b2 = cpVar.d) != 0 && b2 != 1)) {
                opVar32.d(j3);
            }
            long j16 = opVar32.z;
            if (j16 != -9223372036854775807L) {
                long j17 = j3 - opVar32.y;
                long D = et6.D(opVar32.i, nanoTime22 - j16);
                long j18 = opVar32.y + D;
                long abs = Math.abs(j18 - j3);
                if (j17 != 0 && abs < 1000000) {
                    long j19 = (D * 10) / 100;
                    j3 = et6.j(j3, j18 - j19, j18 + j19);
                }
            }
            opVar32.z = nanoTime22;
            opVar32.y = j3;
        } else if (playState == 1) {
            opVar32.d(j3);
        }
        return j3;
    }

    public final long b() {
        if (!this.f) {
            return this.l;
        }
        long j = this.k;
        long j2 = this.g;
        String str = et6.a;
        return ((j + j2) - 1) / j2;
    }

    public final boolean c() {
        return Build.VERSION.SDK_INT >= 29 && this.a.isOffloadedPlayback();
    }

    public final void d(int i, int i2) {
        if (Build.VERSION.SDK_INT < 29) {
            return;
        }
        this.a.setOffloadDelayPadding(i, i2);
    }

    public final void e() {
        if (Build.VERSION.SDK_INT >= 29) {
            AudioTrack audioTrack = this.a;
            if (audioTrack.getPlayState() != 3) {
                return;
            }
            audioTrack.setOffloadEndOfStream();
            op opVar = this.e;
            opVar.A = true;
            opVar.h.a.f = true;
        }
    }

    public final void f(ey4 ey4Var) {
        if (Build.VERSION.SDK_INT >= 31) {
            LogSessionId a = ey4Var.a();
            if (a.equals(eu4.e())) {
                return;
            }
            this.a.setLogSessionId(a);
        }
    }

    public final boolean g(long j, int i, ByteBuffer byteBuffer) {
        AudioTrack audioTrack;
        int write;
        boolean z;
        j53 j53Var;
        np npVar;
        lm lmVar;
        int i2;
        long j2 = j;
        en enVar = this.b;
        boolean z2 = this.f;
        if (!z2 && this.p == 0) {
            this.p = eb1.k(enVar.a, byteBuffer);
        }
        ox2 ox2Var = this.i;
        ox2Var.getClass();
        Thread currentThread = Thread.currentThread();
        Thread thread = ox2Var.a;
        AudioTrack audioTrack2 = this.a;
        if (currentThread == thread) {
            long b = b();
            if (Build.VERSION.SDK_INT >= 24) {
                i2 = audioTrack2.getUnderrunCount();
                audioTrack = audioTrack2;
            } else {
                boolean z3 = this.r;
                audioTrack = audioTrack2;
                boolean z4 = b > et6.b0(a(), (long) audioTrack2.getSampleRate(), 1000000L, RoundingMode.UP);
                this.r = z4;
                i2 = (!z3 || z4 || audioTrack.getPlayState() == 1) ? this.q : this.q + 1;
            }
            boolean z5 = i2 > this.q;
            this.q = i2;
            if (z5) {
                ox2Var.e(-1, new sl((byte) 3));
            }
        } else {
            audioTrack = audioTrack2;
        }
        int remaining = byteBuffer.remaining();
        if (enVar.d) {
            if (j2 == Long.MIN_VALUE) {
                j2 = this.m;
            } else {
                this.m = j2;
            }
            int remaining2 = byteBuffer.remaining();
            if (Build.VERSION.SDK_INT >= 26) {
                write = audioTrack.write(byteBuffer, remaining2, 1, j2 * 1000);
            } else {
                AudioTrack audioTrack3 = audioTrack;
                if (this.n == null) {
                    ByteBuffer allocate = ByteBuffer.allocate(16);
                    this.n = allocate;
                    allocate.order(ByteOrder.BIG_ENDIAN);
                    this.n.putInt(1431633921);
                }
                if (this.o == 0) {
                    this.n.putInt(4, remaining2);
                    this.n.putLong(8, j2 * 1000);
                    this.n.position(0);
                    this.o = remaining2;
                }
                int remaining3 = this.n.remaining();
                if (remaining3 > 0) {
                    int write2 = audioTrack3.write(this.n, remaining3, 1);
                    if (write2 < 0) {
                        this.o = 0;
                        write = write2;
                    } else if (write2 < remaining3) {
                        write = 0;
                    }
                }
                write = audioTrack3.write(byteBuffer, remaining2, 1);
                if (write < 0) {
                    this.o = 0;
                } else {
                    this.o -= write;
                }
            }
        } else {
            write = audioTrack.write(byteBuffer, byteBuffer.remaining(), 1);
        }
        if (write >= 0) {
            z = write == remaining;
            if (z2) {
                this.k += write;
                return z;
            }
            if (z) {
                this.l = (this.p * i) + this.l;
            }
            return z;
        }
        z = (Build.VERSION.SDK_INT >= 24 && write == -6) || write == -32;
        if (z && (j53Var = this.c) != null && (lmVar = (npVar = (np) j53Var.b).h) != null) {
            im imVar = im.f;
            npVar.g = imVar;
            lmVar.b(imVar);
        }
        throw new ym(write, z);
    }
}
