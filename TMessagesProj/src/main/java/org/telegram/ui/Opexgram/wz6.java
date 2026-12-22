package org.telegram.ui.Opexgram;
import android.media.VolumeProvider;

public final class wz6 extends VolumeProvider {
    public final /* synthetic */ eo1 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wz6(eo1 eo1Var, int i, int i2, int i3, String str) {
        super(i, i2, i3, str);
        this.a = eo1Var;
    }

    @Override // android.media.VolumeProvider
    public final void onAdjustVolume(int i) {
        eo1 eo1Var = this.a;
        ((a82) ((di) eo1Var.f).d).a.post(new y72(eo1Var, i, (byte) 1));
    }

    @Override // android.media.VolumeProvider
    public final void onSetVolumeTo(int i) {
        eo1 eo1Var = this.a;
        ((a82) ((di) eo1Var.f).d).a.post(new y72(eo1Var, i, (byte) 0));
    }
}
