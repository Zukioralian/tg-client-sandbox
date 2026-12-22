package org.telegram.ui.Opexgram;
import android.view.MotionEvent;
import org.telegram.messenger.MessageObject;
import org.telegram.ui.Cells.ChatMessageCell;

public final class p75 extends ChatMessageCell {
    public final boolean checkNeedDrawShareButton(MessageObject messageObject) {
        return false;
    }

    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }
}
