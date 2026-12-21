package org.telegram.ui.Opexgram;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.style.URLSpan;
import android.util.SparseIntArray;
import android.view.View;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Cells.ChatMessageCell;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.AIEditorAlert;
import org.telegram.ui.Components.ChatAttachAlertPollLayout;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.Components.poll.attached.PollAttachedMediaMusic;
import org.telegram.ui.Stories.recorder.EmojiBottomSheet;
import org.telegram.ui.Stories.recorder.PaintView;

public final /* synthetic */ class y implements Utilities.CallbackReturn {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ y(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public final Object run(Object obj) {
        Boolean lambda$new$8;
        Drawable lambda$openEditOrReplaceMenu$19;
        Boolean lambda$openStickersView$29;
        Boolean lambda$cachedIsViewTypeShadow$3;
        byte b = this.a;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                lambda$new$8 = ((AIEditorAlert) obj4).lambda$new$8((Theme.ResourcesProvider) obj3, (Context) obj2, (AIEditorAlert.Tabs.Tab) obj);
                return lambda$new$8;
            case 1:
                return ChatActivity.f0((ChatActivity) obj4, (MessageObject) obj3, (ChatMessageCell) obj2, (URLSpan) obj);
            case 2:
                lambda$openEditOrReplaceMenu$19 = ChatAttachAlertPollLayout.lambda$openEditOrReplaceMenu$19((String) obj4, (String) obj3, (PollAttachedMediaMusic) obj2, (View) obj);
                return lambda$openEditOrReplaceMenu$19;
            case 3:
                lambda$openStickersView$29 = ((PaintView) obj4).lambda$openStickersView$29((boolean[]) obj3, (EmojiBottomSheet) obj2, (Integer) obj);
                return lambda$openStickersView$29;
            default:
                lambda$cachedIsViewTypeShadow$3 = RecyclerListView.lambda$cachedIsViewTypeShadow$3((RecyclerListView) obj4, (Utilities.CallbackReturn) obj3, (SparseIntArray) obj2, (View) obj);
                return lambda$cachedIsViewTypeShadow$3;
        }
    }
}
