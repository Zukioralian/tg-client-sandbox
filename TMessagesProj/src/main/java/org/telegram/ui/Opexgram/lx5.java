package org.telegram.ui.Opexgram;
import android.content.Context;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.Spatializer;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.Objects;
import java.util.List;

public final class lx5 {
    public final Spatializer a;
    public final boolean b;
    public final Handler c;
    public final kx5 d;

    public lx5(Context context, Runnable runnable, Boolean bool) {
        AudioManager c = context == null ? null : vm.c(context);
        if (c == null || (bool != null && bool.booleanValue())) {
            this.a = null;
            this.b = false;
            this.c = null;
            this.d = null;
            return;
        }
        Spatializer spatializer = c.getSpatializer();
        this.a = spatializer;
        this.b = spatializer.getImmersiveAudioLevel() != 0;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        Handler handler = new Handler(myLooper);
        this.c = handler;
        kx5 kx5Var = new kx5(runnable);
        this.d = kx5Var;
        spatializer.addOnSpatializerStateChangedListener(new ip(handler, (byte) 0), kx5Var);
    }

    public final boolean a(fm fmVar, t02 t02Var) {
        int i;
        if (this.a == null || !this.b || !c() || !d()) {
            return false;
        }
        String str = t02Var.t;
        int i2 = t02Var.N;
        if (Objects.equals(str, "audio/eac3-joc")) {
            if (i2 == 16) {
                i = 12;
            }
            i = i2;
        } else if (Objects.equals(str, "audio/iamf")) {
            if (i2 == -1) {
                i = 6;
            }
            i = i2;
        } else {
            if (Objects.equals(str, "audio/ac4") && (i2 == 18 || i2 == 21)) {
                i = 24;
            }
            i = i2;
        }
        int i3 = t02Var.O;
        if (i3 == -1 || i2 != i) {
            i3 = et6.t(i);
        }
        if (i3 == 0) {
            return false;
        }
        AudioFormat.Builder channelMask = new AudioFormat.Builder().setEncoding(2).setChannelMask(i3);
        int i4 = t02Var.P;
        if (i4 != -1) {
            channelMask.setSampleRate(i4);
        }
        Spatializer spatializer = this.a;
        spatializer.getClass();
        return spatializer.canBeSpatialized(fmVar.b(), channelMask.build());
    }

    public final List b() {
        if (this.a == null || !this.b || !c() || !d()) {
            qj2 qj2Var = sj2.b;
            return gb5.e;
        }
        if (Build.VERSION.SDK_INT < 36) {
            return sj2.u(252);
        }
        Spatializer spatializer = this.a;
        spatializer.getClass();
        return spatializer.getSpatializedChannelMasks();
    }

    public final boolean c() {
        Spatializer spatializer = this.a;
        return spatializer != null && spatializer.isAvailable();
    }

    public final boolean d() {
        Spatializer spatializer = this.a;
        return spatializer != null && spatializer.isEnabled();
    }

    public final void e() {
        kx5 kx5Var;
        Handler handler;
        Spatializer spatializer = this.a;
        if (spatializer == null || (kx5Var = this.d) == null || (handler = this.c) == null) {
            return;
        }
        spatializer.removeOnSpatializerStateChangedListener(kx5Var);
        handler.removeCallbacksAndMessages(null);
    }
}
