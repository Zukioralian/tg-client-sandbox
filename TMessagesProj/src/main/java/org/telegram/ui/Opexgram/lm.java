package org.telegram.ui.Opexgram;
import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioDeviceInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.provider.Settings;
import java.util.List;

public final class lm {
    public final Context a;
    public final g0 b;
    public final Handler c;
    public final jm d;
    public final ad e;
    public final km f;
    public lx5 g;
    public im h;
    public AudioDeviceInfo i;
    public fm j;
    public boolean k;

    public lm(Context context, g0 g0Var, fm fmVar, AudioDeviceInfo audioDeviceInfo) {
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        this.b = g0Var;
        this.j = fmVar;
        this.i = audioDeviceInfo;
        Handler handler = new Handler(et6.z(), null);
        this.c = handler;
        this.d = new jm(this);
        this.e = new ad(this, (byte) 2);
        gb5 gb5Var = im.e;
        String str = Build.MANUFACTURER;
        Uri uriFor = (str.equals("Amazon") || str.equals("Xiaomi")) ? Settings.Global.getUriFor("external_surround_sound_enabled") : null;
        this.f = uriFor != null ? new km(this, handler, applicationContext.getContentResolver(), uriFor) : null;
    }

    public final List a() {
        lx5 lx5Var;
        if (Build.VERSION.SDK_INT >= 32 && (lx5Var = this.g) != null) {
            return lx5Var.b();
        }
        qj2 qj2Var = sj2.b;
        return gb5.e;
    }

    public final void b(im imVar) {
        if (!this.k || imVar.equals(this.h)) {
            return;
        }
        this.h = imVar;
        np npVar = (np) this.b.b;
        npVar.f();
        im imVar2 = npVar.g;
        if (imVar2 == null || imVar.equals(imVar2)) {
            return;
        }
        npVar.g = imVar;
        ox2 ox2Var = npVar.e;
        if (ox2Var != null) {
            ox2Var.e(-1, new sl((byte) 7));
        }
    }

    public final void c() {
        List a = a();
        fm fmVar = this.j;
        AudioDeviceInfo audioDeviceInfo = this.i;
        gb5 gb5Var = im.e;
        IntentFilter intentFilter = new IntentFilter("android.media.action.HDMI_AUDIO_PLUG");
        Context context = this.a;
        b(im.b(context, context.registerReceiver(null, intentFilter), fmVar, audioDeviceInfo, a));
    }
}
