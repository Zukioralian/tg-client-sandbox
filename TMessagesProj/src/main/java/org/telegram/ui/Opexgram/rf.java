package org.telegram.ui.Opexgram;
import android.window.OnBackInvokedCallback;
import org.telegram.ui.Stories.recorder.StoryRecorder;

public final /* synthetic */ class rf implements OnBackInvokedCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rf(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void onBackInvoked() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((xf) obj).t();
                break;
            case 1:
                ((Runnable) obj).run();
                break;
            case 2:
                ((aw4) obj).run();
                break;
            case 3:
                ((y86) obj).run();
                break;
            default:
                ((StoryRecorder) obj).onBackPressed();
                break;
        }
    }
}
