package org.telegram.ui.Opexgram;
import org.telegram.ui.Components.AlertsCreator;
import org.telegram.ui.Components.NumberPicker;

public final class t8 implements Runnable {
    public final NumberPicker a;
    public final int b;
    public final NumberPicker c;
    public final NumberPicker d;
    public final int e;
    public final int f;
    public final int h;

    public t8(NumberPicker numberPicker, int i, NumberPicker numberPicker2, NumberPicker numberPicker3, int i2, int i3, int i4) {
        this.a = numberPicker;
        this.b = i;
        this.c = numberPicker2;
        this.d = numberPicker3;
        this.e = i2;
        this.f = i3;
        this.h = i4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AlertsCreator.f0(this.a, this.b, this.c, this.d, this.e, this.f, this.h);
    }
}
