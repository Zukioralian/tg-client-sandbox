package org.telegram.ui.Opexgram;

import androidx.mediarouter.app.uf3;
import android.widget.SeekBar;

public final class sf3 implements SeekBar.OnSeekBarChangeListener {
    public final cn2 a = new cn2(this, (byte) 15);
    public final /* synthetic */ uf3 b;

    public sf3(uf3 uf3Var) {
        this.b = uf3Var;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            ch3 ch3Var = (ch3) seekBar.getTag();
            short s = uf3.A0;
            ch3Var.j(i);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        uf3 uf3Var = this.b;
        if (uf3Var.X != null) {
            uf3Var.V.removeCallbacks(this.a);
        }
        uf3Var.X = (ch3) seekBar.getTag();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.b.V.postDelayed(this.a, 500L);
    }
}
