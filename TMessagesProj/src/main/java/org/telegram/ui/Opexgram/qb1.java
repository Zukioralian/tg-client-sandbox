package org.telegram.ui.Opexgram;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.Pair;
import java.io.FileNotFoundException;
import java.io.IOException;

public final class qb1 extends Handler {
    public final /* synthetic */ byte a = 1;
    public boolean b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qb1(rf3 rf3Var, Looper looper) {
        super(looper);
        this.c = rf3Var;
        this.b = false;
    }

    public final boolean a(Message message, jd3 jd3Var) {
        long min;
        rb1 rb1Var = (rb1) message.obj;
        if (rb1Var.b) {
            int i = rb1Var.e + 1;
            rb1Var.e = i;
            ((sb1) this.c).i.getClass();
            if (i <= 3) {
                ly2 ly2Var = new ly2(rb1Var.a, jd3Var.a, SystemClock.elapsedRealtime());
                ly2Var.d = jd3Var.b;
                ly2Var.e = jd3Var.c;
                ly2Var.f = SystemClock.elapsedRealtime() - rb1Var.c;
                ly2Var.g = jd3Var.d;
                my2 my2Var = new my2(ly2Var);
                kf9 kf9Var = ((sb1) this.c).i;
                int i2 = rb1Var.e;
                kf9Var.getClass();
                for (Throwable iv0Var = jd3Var.getCause() instanceof IOException ? (IOException) jd3Var.getCause() : new iv0(jd3Var.getCause()); iv0Var != null; iv0Var = iv0Var.getCause()) {
                    if ((iv0Var instanceof wr4) || (iv0Var instanceof FileNotFoundException) || (iv0Var instanceof ah2) || (iv0Var instanceof sy2) || ((iv0Var instanceof v81) && ((v81) iv0Var).a == 2008)) {
                        min = -9223372036854775807L;
                        break;
                    }
                }
                min = Math.min((i2 - 1) * 1000, 5000);
                if (min != -9223372036854775807L) {
                    synchronized (((sb1) this.c).o) {
                        j53 j53Var = ((sb1) this.c).y;
                        if (j53Var != null) {
                            ((pj2) j53Var.b).c(my2Var);
                        }
                    }
                    synchronized (this) {
                        if (this.b) {
                            return false;
                        }
                        sendMessageDelayed(Message.obtain(message), min);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final synchronized void b() {
        removeCallbacksAndMessages(null);
        this.b = true;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Object obj;
        my2 my2Var;
        switch (this.a) {
            case 0:
                rb1 rb1Var = (rb1) message.obj;
                try {
                    int i = message.what;
                    if (i == 1) {
                        obj = ((sb1) this.c).k.n((er1) rb1Var.d);
                    } else {
                        if (i != 2) {
                            throw new RuntimeException();
                        }
                        sb1 sb1Var = (sb1) this.c;
                        id3 m = sb1Var.k.m(sb1Var.l, (dr1) rb1Var.d);
                        obj = m;
                        synchronized (((sb1) this.c).o) {
                            try {
                                j53 j53Var = ((sb1) this.c).y;
                                if (j53Var != null && (my2Var = m.b) != null) {
                                    ly2 a = my2Var.a();
                                    a.a = rb1Var.a;
                                    a.f = SystemClock.elapsedRealtime() - rb1Var.c;
                                    ((pj2) j53Var.b).c(new my2(a));
                                }
                            } finally {
                            }
                        }
                    }
                } catch (jd3 e) {
                    boolean a2 = a(message, e);
                    obj = e;
                    if (a2) {
                        return;
                    }
                } catch (Exception e2) {
                    ak7.g("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e2);
                    obj = e2;
                }
                kf9 kf9Var = ((sb1) this.c).i;
                long j = rb1Var.a;
                kf9Var.getClass();
                synchronized (this) {
                    if (!this.b) {
                        ((sb1) this.c).n.obtainMessage(message.what, Pair.create(rb1Var.d, obj)).sendToTarget();
                    }
                }
                return;
            default:
                rf3 rf3Var = (rf3) this.c;
                if (this.b) {
                    switch (message.what) {
                        case 1:
                            oi3.a(message.getData());
                            return;
                        case 2:
                            rf3Var.b((PlaybackStateCompat) message.obj);
                            return;
                        case 3:
                            rf3Var.a((MediaMetadataCompat) message.obj);
                            return;
                        case 4:
                            return;
                        case 5:
                            return;
                        case 6:
                            return;
                        case 7:
                            oi3.a((Bundle) message.obj);
                            return;
                        case 8:
                            rf3Var.d();
                            return;
                        case 9:
                            ((Integer) message.obj).getClass();
                            return;
                        case 10:
                        default:
                            return;
                        case 11:
                            ((Boolean) message.obj).getClass();
                            return;
                        case 12:
                            ((Integer) message.obj).getClass();
                            return;
                    }
                }
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qb1(sb1 sb1Var, Looper looper) {
        super(looper);
        this.c = sb1Var;
    }
}
