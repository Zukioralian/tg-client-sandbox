package org.telegram.ui.Opexgram;
import android.graphics.Bitmap;

public final class ux extends na1 {
    public Bitmap a;
    public final /* synthetic */ wx b;

    public ux(wx wxVar) {
        this.b = wxVar;
    }

    @Override // na1, i40
    public final void clear() {
        this.a = null;
        super.clear();
    }

    @Override // na1
    public final void release() {
        this.b.o(this);
    }
}
