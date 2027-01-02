package org.telegram.ui.Opexgram;

import org.telegram.ui.Components.VideoSeekPreviewImage;

/* loaded from: /home/loth/projects/opexgram-foss/work/scratch/dex/classes2.dex */
public final /* synthetic */ class pv6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ VideoSeekPreviewImage b;

    public /* synthetic */ pv6(VideoSeekPreviewImage videoSeekPreviewImage, byte b) {
        this.a = b;
        this.b = videoSeekPreviewImage;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        VideoSeekPreviewImage videoSeekPreviewImage = this.b;
        switch (b) {
            case 0:
                videoSeekPreviewImage.lambda$close$8();
                break;
            case 1:
                videoSeekPreviewImage.lambda$open$6();
                break;
            default:
                videoSeekPreviewImage.lambda$open$4();
                break;
        }
    }
}
