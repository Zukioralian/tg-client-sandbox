package org.telegram.ui.Opexgram;

import android.graphics.Bitmap;
import org.telegram.ui.PhotoViewer;

/* loaded from: /home/loth/projects/opexgram-foss/work/scratch/dex/classes3.dex */
public final /* synthetic */ class vv4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;
    public final /* synthetic */ Bitmap c;

    public /* synthetic */ vv4(PhotoViewer photoViewer, Bitmap bitmap, byte b) {
        this.a = b;
        this.b = photoViewer;
        this.c = bitmap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Bitmap bitmap = this.c;
        PhotoViewer photoViewer = this.b;
        switch (b) {
            case 0:
                photoViewer.opex_lambda$setParentActivity$47(bitmap);
                break;
            case 1:
                photoViewer.opex_lambda$setParentActivity$49(bitmap);
                break;
            case 2:
                photoViewer.opex_lambda$setParentActivity$51(bitmap);
                break;
            case 3:
                photoViewer.opex_lambda$setParentActivity$52(bitmap);
                break;
            case 4:
                photoViewer.opex_lambda$setParentActivity$48(bitmap);
                break;
            case 5:
                photoViewer.opex_lambda$setParentActivity$46(bitmap);
                break;
            default:
                photoViewer.opex_lambda$setParentActivity$50(bitmap);
                break;
        }
    }
}
