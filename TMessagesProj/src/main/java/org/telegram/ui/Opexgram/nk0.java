package org.telegram.ui.Opexgram;

import android.view.KeyEvent;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.CaptionPhotoViewer;
import org.telegram.ui.Components.ChatAttachAlert;

/* loaded from: classes2.dex */
public final /* synthetic */ class nk0 implements Utilities.Callback4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ KeyEvent.Callback b;

    public /* synthetic */ nk0(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override // org.telegram.messenger.Utilities.Callback4
    public final void run(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                ((ChatAttachAlert) callback).opex_lambda$new$20((CharSequence) obj, (Integer) obj2, (Integer) obj3, (Boolean) obj4);
                break;
            case 1:
                ((ChatAttachAlert) callback).opex_lambda$new$16((CharSequence) obj, (Integer) obj2, (Integer) obj3, (Boolean) obj4);
                break;
            default:
                ((CaptionPhotoViewer) callback).opex_lambda$new$1((CharSequence) obj, (Integer) obj2, (Integer) obj3, (Boolean) obj4);
                break;
        }
    }
}
