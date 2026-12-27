package org.telegram.ui.Opexgram;
import android.content.Context;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.os.Build;

public final class ya1 {
    public final Context a;
    public Boolean b;

    public ya1(Context context) {
        this.a = context == null ? null : context.getApplicationContext();
    }

    public final xm a(fm fmVar, t02 t02Var) {
        Boolean bool;
        boolean booleanValue;
        t02Var.getClass();
        int i = t02Var.P;
        fmVar.getClass();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 29 || i == -1) {
            return xm.d;
        }
        Boolean bool2 = this.b;
        if (bool2 != null) {
            booleanValue = bool2.booleanValue();
        } else {
            Context context = this.a;
            if (context != null) {
                String parameters = vm.c(context).getParameters("offloadVariableRateSupported");
                bool = Boolean.valueOf(parameters != null && parameters.equals("offloadVariableRateSupported=1"));
                this.b = bool;
            } else {
                bool = Boolean.FALSE;
                this.b = bool;
            }
            booleanValue = bool.booleanValue();
        }
        String str = t02Var.t;
        str.getClass();
        int c = ev3.c(str, t02Var.l);
        if (c == 0 || i2 < et6.s(c)) {
            return xm.d;
        }
        int i3 = t02Var.O;
        if (i3 == -1) {
            i3 = et6.t(t02Var.N);
        }
        if (i3 == 0) {
            return xm.d;
        }
        try {
            AudioFormat build = new AudioFormat.Builder().setSampleRate(i).setChannelMask(i3).setEncoding(c).build();
            if (i2 >= 33) {
                int directPlaybackSupport = AudioManager.getDirectPlaybackSupport(build, fmVar.b());
                if ((directPlaybackSupport & 1) == 0) {
                    return xm.d;
                }
                boolean supportsVariableRate = (directPlaybackSupport & 3) == 3;
                wm wmVar = new wm();
                wmVar.a = true;
                wmVar.b = supportsVariableRate;
                wmVar.c = booleanValue;
                return wmVar.a();
            }
            if (i2 < 31) {
                if (!AudioManager.isOffloadedPlaybackSupported(build, fmVar.b())) {
                    return xm.d;
                }
                wm wmVar2 = new wm();
                wmVar2.a = true;
                wmVar2.c = booleanValue;
                return wmVar2.a();
            }
            int playbackOffloadSupport = AudioManager.getPlaybackOffloadSupport(build, fmVar.b());
            if (playbackOffloadSupport == 0) {
                return xm.d;
            }
            wm wmVar3 = new wm();
            if (i2 > 32 && playbackOffloadSupport == 2) {
                r4 = true;
            }
            wmVar3.a = true;
            wmVar3.b = r4;
            wmVar3.c = booleanValue;
            return wmVar3.a();
        } catch (IllegalArgumentException unused) {
            return xm.d;
        }
    }
}
