package org.telegram.ui.Opexgram;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.messenger.ChatMessageSharedResources;
import android.content.Context;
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

    public p75(Context context, int i, boolean z, ChatMessageSharedResources chatMessageSharedResources, Theme.ResourcesProvider resourcesProvider) {
        super(context, i, z, chatMessageSharedResources, resourcesProvider);
    }
}
