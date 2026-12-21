package org.telegram.ui.Opexgram;
import android.graphics.drawable.Animatable;

public final class ee extends iu7 {
    public final /* synthetic */ byte a;
    public final Animatable b;

    public /* synthetic */ ee(Animatable animatable, byte b) {
        this.a = b;
        this.b = animatable;
    }

    @Override // iu7
    public final void c() {
        switch (this.a) {
            case 0:
                this.b.start();
                break;
            default:
                ((ne) this.b).start();
                break;
        }
    }

    @Override // iu7
    public final void d() {
        switch (this.a) {
            case 0:
                this.b.stop();
                break;
            default:
                ((ne) this.b).stop();
                break;
        }
    }
}
