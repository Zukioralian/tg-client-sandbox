package org.telegram.ui.Opexgram;

import android.net.Uri;
import org.telegram.messenger.Utilities;
import org.telegram.ui.QrShare.QrShareActivity;

/* loaded from: /home/loth/projects/opexgram-foss/work/scratch/dex/classes4.dex */
public final /* synthetic */ class j65 implements Utilities.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ QrShareActivity b;

    public /* synthetic */ j65(QrShareActivity qrShareActivity, byte b) {
        this.a = b;
        this.b = qrShareActivity;
    }

    public final void run(Object obj) {
        byte b = this.a;
        QrShareActivity qrShareActivity = this.b;
        switch (b) {
            case 0:
                qrShareActivity.lambda$openScanner$4((String) obj);
                break;
            default:
                qrShareActivity.lambda$saveToGallery$1((Uri) obj);
                break;
        }
    }
}
