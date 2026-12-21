package org.telegram.ui.Opexgram;

import androidx.mediarouter.app.ig3;
import android.widget.SeekBar;

public final class pg3 implements SeekBar.OnSeekBarChangeListener {
    public final /* synthetic */ qg3 a;

    public pg3(qg3 qg3Var) {
        this.a = qg3Var;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            ch3 ch3Var = (ch3) seekBar.getTag();
            ig3 ig3Var = (ig3) this.a.G.get(ch3Var.c);
            if (ig3Var != null) {
                ig3Var.b(i == 0);
            }
            ch3Var.j(i);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        qg3 qg3Var = this.a;
        if (qg3Var.H != null) {
            qg3Var.y.removeMessages(2);
        }
        qg3Var.H = (ch3) seekBar.getTag();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.a.y.sendEmptyMessageDelayed(2, 500L);
    }
}
