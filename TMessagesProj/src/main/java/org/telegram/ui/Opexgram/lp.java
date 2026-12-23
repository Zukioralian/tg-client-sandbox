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
    }    public final long a() {
        long writtenFrames = b();
        op tracker = this.e;
        qu0 clock = tracker.b;
        int sampleRate = tracker.e;
        cp poller = tracker.h;
        AudioTrack track = tracker.d;
        if (track.getPlayState() == 3) {
            ((ac6) clock).getClass();
            long nowUs = System.nanoTime() / 1000;
            boolean skipPoll = false;
            if (nowUs - tracker.l >= 30000) {
                long playbackUs = et6.Z(sampleRate, tracker.a());
                if (playbackUs == 0) {
                    skipPoll = true;
                } else {
                    tracker.c[tracker.s] = et6.H(tracker.i, playbackUs) - nowUs;
                    tracker.s = (tracker.s + 1) % 10;
                    if (tracker.t < 10) {
                        tracker.t++;
                    }
                    tracker.l = nowUs;
                    tracker.k = 0L;
                    for (int index = 0; index < tracker.t; index++) {
                        tracker.k += tracker.c[index] / tracker.t;
                    }
                }
            }
            if (!skipPoll) {
                long previousLatency = tracker.n;
                Method latencyMethod = tracker.m;
                if (tracker.g && latencyMethod != null && nowUs - tracker.o >= 500000) {
                    try {
                        Integer latencyMs = (Integer) latencyMethod.invoke(track, (Object[]) null);
                        String unused = et6.a;
                        tracker.n = Math.max((long) latencyMs.intValue() * 1000 - tracker.f, 0L);
                        if (tracker.n > 10000000) {
                            ak7.f("AudioTrackAudioOutput", "Ignoring impossibly large audio latency: " + tracker.n);
                            tracker.n = 0L;
                        }
                    } catch (Exception ignored) {
                        tracker.m = null;
                    }
                    tracker.o = nowUs;
                }
                float speed = tracker.i;
                long playbackUs = tracker.b(nowUs);
                bp timestampTracker = poller.a;
                if (previousLatency != tracker.n || nowUs - poller.g >= poller.f) {
                    poller.g = nowUs;
                    AudioTimestamp timestamp = timestampTracker.b;
                    boolean updated = timestampTracker.a.getTimestamp(timestamp);
                    if (updated) {
                        long framePosition = timestamp.framePosition;
                        if (timestampTracker.d > framePosition) {
                            if (timestampTracker.f) {
                                timestampTracker.g += timestampTracker.d;
                                timestampTracker.f = false;
                            } else {
                                timestampTracker.c++;
                            }
                        }
                        timestampTracker.d = framePosition;
                        timestampTracker.e = framePosition + timestampTracker.g + (timestampTracker.c << 32);
                        w72 listener = poller.c;
                        long timestampUs = timestamp.nanoTime / 1000;
                        long timestampPositionUs = et6.Z(poller.b, timestampTracker.e)
                                + et6.D(speed, nowUs - timestampUs);
                        if (Math.abs(timestampUs - nowUs) > 5000000) {
                            listener.getClass();
                            String warning = "Spurious audio timestamp (system clock mismatch): "
                                    + timestampTracker.e + ", " + timestampUs + ", " + nowUs + ", "
                                    + playbackUs + ", " + ((lp) listener.b).b();
                            HashSet unused = ae3.a;
                            ak7.f("AudioTrackAudioOutput", warning);
                            poller.a(4);
                        } else if (Math.abs(timestampPositionUs - playbackUs) > 5000000) {
                            listener.getClass();
                            String warning = "Spurious audio timestamp (frame position mismatch): "
                                    + timestampTracker.e + ", " + timestampUs + ", " + nowUs + ", "
                                    + playbackUs + ", " + ((lp) listener.b).b();
                            HashSet unused = ae3.a;
                            ak7.f("AudioTrackAudioOutput", warning);
                            poller.a(4);
                        } else if (poller.d == 4) {
                            poller.a(0);
                        }
                    }
                    switch (poller.d) {
                        case 0:
                            if (updated) {
                                long timestampUs = timestamp.nanoTime / 1000;
                                if (timestampUs >= poller.e) {
                                    poller.h = timestampTracker.e;
                                    poller.i = timestampUs;
                                    poller.a(1);
                                }
                            } else if (nowUs - poller.e > 500000) {
                                poller.a(3);
                            }
                            break;
                        case 1:
                            if (!updated) {
                                poller.a(0);
                                break;
                            }
                            if (timestampTracker.e > poller.h) {
                                long previousUs = et6.Z(poller.b, poller.h) + et6.D(speed, nowUs - poller.i);
                                long currentUs = et6.Z(poller.b, timestampTracker.e)
                                        + et6.D(speed, nowUs - timestampTracker.b.nanoTime / 1000);
                                if (Math.abs(currentUs - previousUs) < 1000) {
                                    poller.a(2);
                                    break;
                                }
                            }
                            if (nowUs - poller.e > 2000000) {
                                poller.a(3);
                            } else {
                                poller.h = timestampTracker.e;
                                poller.i = timestamp.nanoTime / 1000;
                            }
                            break;
                        case 2:
                            if (!updated) {
                                poller.a(0);
                            }
                            break;
                        case 3:
                            if (updated) {
                                poller.a(0);
                            }
                            break;
                        case 4:
                            break;
                        default:
                            le6.d();
                            return 0L;
                    }
                }
            }
        }
        ((ac6) clock).getClass();
        long nowUs = System.nanoTime() / 1000;
        boolean useTimestamp = poller.d == 2;
        long positionUs;
        if (useTimestamp) {
            bp timestampTracker = poller.a;
            positionUs = et6.Z(poller.b, timestampTracker.e)
                    + et6.D(tracker.i, nowUs - timestampTracker.b.nanoTime / 1000);
        } else {
            positionUs = tracker.b(nowUs);
        }
        long writtenUs = et6.Z(sampleRate, writtenFrames);
        if (positionUs >= writtenUs) {
            tracker.e();
            poller.a(0);
            return writtenUs;
        }
        int playState = track.getPlayState();
        if (playState == 3) {
            if (useTimestamp || (poller.d != 0 && poller.d != 1)) {
                tracker.d(positionUs);
            }
            if (tracker.z != -9223372036854775807L) {
                long positionDelta = positionUs - tracker.y;
                long elapsedPosition = et6.D(tracker.i, nowUs - tracker.z);
                long predictedUs = tracker.y + elapsedPosition;
                if (positionDelta != 0 && Math.abs(predictedUs - positionUs) < 1000000) {
                    long toleranceUs = elapsedPosition * 10 / 100;
                    positionUs = et6.j(positionUs, predictedUs - toleranceUs, predictedUs + toleranceUs);
                }
            }
            tracker.z = nowUs;
            tracker.y = positionUs;
        } else if (playState == 1) {
            tracker.d(positionUs);
        }
        return positionUs;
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

    public final boolean g(long j, int i, ByteBuffer byteBuffer) throws ym {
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
                write = writeAvSync(byteBuffer, remaining2, j2);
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
                this.l = ((long) this.p * i) + this.l;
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

    private int writeAvSync(ByteBuffer buffer, int size, long timestampUs) {
        if (this.n == null) {
            this.n = ByteBuffer.allocate(16).order(ByteOrder.BIG_ENDIAN);
            this.n.putInt(1431633921);
        }
        if (this.o == 0) {
            this.n.putInt(4, size);
            this.n.putLong(8, timestampUs * 1000);
            this.n.position(0);
            this.o = size;
        }
        int headerRemaining = this.n.remaining();
        if (headerRemaining > 0) {
            int written = this.a.write(this.n, headerRemaining, 1);
            if (written < 0) {
                this.o = 0;
                return written;
            }
            if (written < headerRemaining) {
                return 0;
            }
        }
        int written = this.a.write(buffer, size, 1);
        if (written < 0) {
            this.o = 0;
        } else {
            this.o -= written;
        }
        return written;
    }
}
