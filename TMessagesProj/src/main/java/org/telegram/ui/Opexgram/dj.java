package org.telegram.ui.Opexgram;

import org.telegram.messenger.MediaController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.NotificationCenter;
import org.telegram.ui.ArticleViewer;
import org.telegram.ui.Components.ItemOptions;

/* loaded from: classes3.dex */
public final /* synthetic */ class dj implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ NotificationCenter.NotificationCenterDelegate c;
    public final /* synthetic */ Object d;

    public /* synthetic */ dj(NotificationCenter.NotificationCenterDelegate notificationCenterDelegate, Object obj, float f, byte b) {
        this.a = b;
        this.c = notificationCenterDelegate;
        this.d = obj;
        this.b = f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        float f = this.b;
        Object obj = this.d;
        NotificationCenter.NotificationCenterDelegate notificationCenterDelegate = this.c;
        switch (b) {
            case 0:
                ((ArticleViewer) notificationCenterDelegate).opex_lambda$setParentActivity$31((ItemOptions) obj, f);
                break;
            default:
                ((MediaController) notificationCenterDelegate).opex_lambda$setPlaybackSpeed$13((MessageObject) obj, f);
                break;
        }
    }
}
