package org.telegram.ui.Opexgram;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

public final class gm extends BroadcastReceiver {
    public final sr1 a;
    public final cc6 b;
    public final /* synthetic */ ax1 c;

    public gm(ax1 ax1Var, cc6 cc6Var, sr1 sr1Var) {
        this.c = ax1Var;
        this.b = cc6Var;
        this.a = sr1Var;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
            this.b.e(new p((Object) this, (byte) 25));
        }
    }
}
