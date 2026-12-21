package org.telegram.ui.Opexgram;
import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioAttributes;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import java.util.Objects;
import java.math.RoundingMode;
import java.util.List;

public final class np implements fn {
    public static final db6 k = n19.a(new mp(0));
    public final Context a;
    public final wv3 b;
    public final ya1 c;
    public final j53 d;
    public ox2 e;
    public qu0 f;
    public im g;
    public lm h;
    public Looper i;
    public Context j;

    public np(ir5 ir5Var) {
        Context context = (Context) ir5Var.b;
        this.a = context;
        ya1 ya1Var = (ya1) ir5Var.c;
        ya1Var.getClass();
        this.c = ya1Var;
        this.b = (wv3) ir5Var.d;
        this.g = (im) ir5Var.e;
        this.d = context == null ? null : new j53((Object) this, (byte) 5);
        this.f = qu0.a;
    }

    public final lp a(en enVar) {
        Context context;
        Context context2;
        try {
            int i = enVar.h;
            int i2 = enVar.i;
            if (i2 == -1 || (context2 = this.a) == null || Build.VERSION.SDK_INT < 34) {
                context = null;
            } else {
                Context context3 = this.j;
                if (context3 == null || context3.getDeviceId() != i2) {
                    this.j = context2.createDeviceContext(i2);
                }
                context = this.j;
                i = 0;
            }
            AudioTrack.Builder sessionId = new AudioTrack.Builder().setAudioAttributes(enVar.d ? new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build() : enVar.g.b()).setAudioFormat(new AudioFormat.Builder().setSampleRate(enVar.b).setChannelMask(enVar.c).setEncoding(enVar.a).build()).setTransferMode(1).setBufferSizeInBytes(enVar.f).setSessionId(i);
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 29) {
                sessionId.setOffloadedPlayback(enVar.e);
            }
            if (i3 >= 34 && context != null) {
                sessionId.setContext(context);
            }
            AudioTrack build = sessionId.build();
            if (build.getState() == 1) {
                return new lp(build, enVar, this.d, this.f);
            }
            try {
                build.release();
            } catch (Exception unused) {
            }
            throw new cn();
        } catch (IllegalArgumentException | UnsupportedOperationException e) {
            throw new cn(e);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x003c, code lost:

        if (android.os.Build.VERSION.SDK_INT < et6.s(r6)) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0045, code lost:

        if (r8.g.c(r1, r0) != null) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final bn b(an anVar) {
        e(anVar);
        t02 t02Var = anVar.a;
        fm fmVar = anVar.b;
        xm a = this.c.a(fmVar, t02Var);
        bn bnVar = new bn();
        byte b = 0;
        bnVar.d = (byte) 0;
        String str = t02Var.t;
        int i = t02Var.Q;
        if (Objects.equals(str, "audio/raw")) {
            if (i != 2) {
                if (anVar.d) {
                    if (!et6.N(i)) {
                        yz4.t(i, "Invalid PCM encoding: ", "ATAudioOutputProvider");
                    }
                }
            }
            b = 2;
        }
        bnVar.d = b;
        boolean z = a.a;
        bnVar.a = z;
        boolean z2 = a.b;
        bnVar.b = z2;
        boolean z3 = a.c;
        bnVar.c = z3;
        if (!z && (z2 || z3)) {
            le6.f("Secondary offload attribute fields are true but primary isFormatSupportedForOffload is false");
            return null;
        }
        bn bnVar2 = new bn();
        bnVar2.a = bnVar.a;
        bnVar2.b = bnVar.b;
        bnVar2.c = bnVar.c;
        bnVar2.d = bnVar.d;
        return bnVar2;
    }

    public final en c(an anVar) {
        int intValue;
        char c;
        int i;
        boolean z;
        boolean z2;
        int b;
        int i2;
        t02 t02Var = anVar.a;
        boolean z3 = anVar.f;
        boolean z4 = anVar.e;
        fm fmVar = anVar.b;
        e(anVar);
        String str = t02Var.t;
        int i3 = t02Var.O;
        int i4 = t02Var.N;
        int i5 = t02Var.P;
        int i6 = t02Var.Q;
        if (Objects.equals(str, "audio/raw")) {
            wy8.g(et6.N(i6));
            if (i3 == -1) {
                i3 = et6.t(i4);
            }
            i = et6.u(i6) * i4;
            intValue = i3;
            z = false;
            c = 0;
        } else {
            xm a = z3 ? this.c.a(fmVar, t02Var) : xm.d;
            if (z3 && a.a) {
                str.getClass();
                int c2 = ev3.c(str, t02Var.l);
                if (i3 == -1) {
                    i3 = et6.t(i4);
                }
                if ((c2 == 11 || c2 == 12) && i5 >= 16000 && !((Boolean) k.get()).booleanValue()) {
                    if (c2 == 12 && i4 == 2) {
                        i3 = 4;
                    }
                    i5 /= 2;
                    c2 = 10;
                }
                boolean z5 = a.b;
                i6 = c2;
                intValue = i3;
                i = -1;
                c = 1;
                z = z5;
                z4 = true;
            } else {
                Pair c3 = this.g.c(fmVar, t02Var);
                if (c3 == null) {
                    throw new zm("Unable to configure passthrough for: " + t02Var);
                }
                i6 = ((Integer) c3.first).intValue();
                intValue = ((Integer) c3.second).intValue();
                c = 2;
                i = -1;
                z = false;
            }
        }
        int i7 = t02Var.k;
        if (Objects.equals(str, "audio/vnd.dts.hd;profile=lbr") && i7 == -1) {
            i7 = 768000;
        }
        wy8.p(AudioTrack.getMinBufferSize(i5, intValue, i6) != -2);
        if (i == -1) {
            i = 1;
        }
        double d = z4 ? 8.0d : 1.0d;
        this.b.getClass();
        if (c == 0) {
            z2 = true;
            b = wr8.b(((500000 * i5) * i) / 1000000);
        } else if (c == 1) {
            z2 = true;
            int b2 = gn8.b(i6);
            wy8.p(b2 != -2147483647);
            b = wr8.b((50000000 * b2) / 1000000);
        } else {
            if (c != 2) {
                eu4.f();
                return null;
            }
            int i8 = i6 == 5 ? 500000 : i6 == 8 ? 1000000 : 250000;
            if (i7 != -1) {
                RoundingMode roundingMode = RoundingMode.CEILING;
                i2 = fr8.b(i7, 8);
            } else {
                int b3 = gn8.b(i6);
                wy8.p(b3 != -2147483647);
                i2 = b3;
            }
            z2 = true;
            b = wr8.b((i8 * i2) / 1000000);
        }
        int max = (((Math.max(r6, (int) (b * d)) + i) - 1) / i) * i;
        dn dnVar = new dn();
        fm fmVar2 = fm.i;
        dnVar.i = -1;
        dnVar.b = i5;
        dnVar.c = intValue;
        dnVar.a = i6;
        dnVar.f = max;
        dnVar.h = anVar.g;
        dnVar.g = fmVar;
        boolean z6 = z2;
        dnVar.e = c == z6 ? z6 : false;
        dnVar.d = anVar.i;
        dnVar.j = z4;
        dnVar.k = z;
        dnVar.i = anVar.h;
        return new en(dnVar);
    }

    public final void d() {
        lx5 lx5Var;
        ox2 ox2Var = this.e;
        if (ox2Var != null) {
            ox2Var.d();
        }
        lm lmVar = this.h;
        if (lmVar != null) {
            Context context = lmVar.a;
            if (lmVar.k) {
                lmVar.h = null;
                vm.c(context).unregisterAudioDeviceCallback(lmVar.d);
                if (Build.VERSION.SDK_INT >= 32 && (lx5Var = lmVar.g) != null) {
                    lx5Var.e();
                    lmVar.g = null;
                }
                context.unregisterReceiver(lmVar.e);
                km kmVar = lmVar.f;
                if (kmVar != null) {
                    kmVar.a.unregisterContentObserver(kmVar);
                }
                lmVar.k = false;
            }
        }
    }

    public final void e(an anVar) {
        im b;
        AudioDeviceInfo audioDeviceInfo = anVar.c;
        fm fmVar = anVar.b;
        f();
        lm lmVar = this.h;
        if (lmVar == null) {
            Context context = this.a;
            if (context != null) {
                lm lmVar2 = new lm(context, new g0(this, (byte) 17), fmVar, audioDeviceInfo);
                this.h = lmVar2;
                if (lmVar2.k) {
                    b = lmVar2.h;
                    b.getClass();
                } else {
                    lmVar2.k = true;
                    km kmVar = lmVar2.f;
                    if (kmVar != null) {
                        kmVar.a.registerContentObserver(kmVar.b, false, kmVar);
                    }
                    Context context2 = lmVar2.a;
                    AudioManager c = vm.c(context2);
                    jm jmVar = lmVar2.d;
                    Handler handler = lmVar2.c;
                    c.registerAudioDeviceCallback(jmVar, handler);
                    if (Build.VERSION.SDK_INT >= 32 && lmVar2.g == null) {
                        lmVar2.g = new lx5(context2, new p((Object) lmVar2, (byte) 26), Boolean.valueOf(et6.Q(context2)));
                    }
                    b = im.b(context2, context2.registerReceiver(lmVar2.e, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"), null, handler), lmVar2.j, lmVar2.i, lmVar2.a());
                    lmVar2.h = b;
                }
                this.g = b;
            }
        } else {
            if (audioDeviceInfo != null && !audioDeviceInfo.equals(lmVar.i)) {
                lmVar.i = audioDeviceInfo;
                Context context3 = lmVar.a;
                fm fmVar2 = lmVar.j;
                List a = lmVar.a();
                gb5 gb5Var = im.e;
                lmVar.b(im.b(context3, context3.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), fmVar2, audioDeviceInfo, a));
            }
            lm lmVar3 = this.h;
            if (!Objects.equals(fmVar, lmVar3.j)) {
                lmVar3.j = fmVar;
                Context context4 = lmVar3.a;
                AudioDeviceInfo audioDeviceInfo2 = lmVar3.i;
                List a2 = lmVar3.a();
                gb5 gb5Var2 = im.e;
                lmVar3.b(im.b(context4, context4.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), fmVar, audioDeviceInfo2, a2));
            }
        }
        this.g.getClass();
    }

    public final void f() {
        if (this.a == null) {
            return;
        }
        Looper myLooper = Looper.myLooper();
        Looper looper = this.i;
        boolean z = looper == null || looper == myLooper;
        String name = looper == null ? "null" : looper.getThread().getName();
        String name2 = myLooper != null ? myLooper.getThread().getName() : "null";
        if (z) {
            this.i = myLooper;
        } else {
            le6.f(e19.a("AudioTrackAudioOutputProvider accessed on multiple threads: %s and %s", name, name2));
        }
    }
}
