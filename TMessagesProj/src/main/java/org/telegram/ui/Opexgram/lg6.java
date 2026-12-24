package org.telegram.ui.Opexgram;

import org.telegram.ui.Stories.recorder.TimelineView;

/* loaded from: classes4.dex */
public final /* synthetic */ class lg6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TimelineView b;

    public /* synthetic */ lg6(TimelineView timelineView, byte b) {
        this.a = b;
        this.b = timelineView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TimelineView timelineView = this.b;
        switch (b) {
            case 0:
                timelineView.lambda$setupRoundThumbs$8();
                break;
            case 1:
                timelineView.lambda$new$1();
                break;
            default:
                timelineView.lambda$new$3();
                break;
        }
    }
}
