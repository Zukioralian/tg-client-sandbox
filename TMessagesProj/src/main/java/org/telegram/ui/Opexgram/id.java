package org.telegram.ui.Opexgram;
import android.view.KeyEvent;
import android.view.View;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.ui.Stories.recorder.GallerySheet;

public final /* synthetic */ class id implements gm1 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ float b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ KeyEvent.Callback d;

    public /* synthetic */ id(View view, float f, Runnable runnable) {
        this.c = runnable;
        this.d = view;
        this.b = f;
    }

    public final void onAnimationEnd(im1 im1Var, boolean z, float f, float f2) {
        byte b = this.a;
        Object obj = this.d;
        switch (b) {
            case 0:
                float f3 = this.b;
                AndroidUtilities.t(this.c, (View) obj, f3, im1Var, z, f, f2);
                break;
            default:
                ((GallerySheet) obj).opex_lambda$animate$3(this.b, this.c, im1Var, z, f, f2);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ id(GallerySheet gallerySheet, float f, Runnable runnable) {
        this.d = gallerySheet;
        this.b = f;
        this.c = runnable;
    }
}
