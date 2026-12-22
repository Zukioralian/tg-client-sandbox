package org.telegram.ui.Opexgram;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Stories.recorder.CaptionStory;

public final class m90 implements Utilities.Callback {
    public final byte a;
    public final CaptionStory b;

    public m90(CaptionStory captionStory, byte b) {
        this.a = b;
        this.b = captionStory;
    }

    public final void run(Object obj) {
        byte b = this.a;
        CaptionStory captionStory = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                CaptionStory.z(captionStory, num);
                break;
            default:
                CaptionStory.y(captionStory, num);
                break;
        }
    }
}
