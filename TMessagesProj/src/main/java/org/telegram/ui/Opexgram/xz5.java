package org.telegram.ui.Opexgram;

import android.app.Activity;
import android.text.SpannableStringBuilder;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.TopicsController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.ItemOptions;
import org.telegram.ui.Components.StickerCategoriesListView;
import org.telegram.ui.Components.TopicsTabsView;
import org.telegram.ui.DialogsActivity;
import org.telegram.ui.Stars.StarGiftSheet;
import org.telegram.ui.Stars.StarReactionsOverlay;
import org.telegram.ui.Stars.StarsController;
import org.telegram.ui.Stories.StoriesController;
import org.telegram.ui.Stories.StoriesUtilities;
import org.webrtc.CameraEnumerator;

/* loaded from: classes4.dex */
public final /* synthetic */ class xz5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ xz5(Object obj, long j, TLObject tLObject, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.d = tLObject;
        this.e = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((StarGiftSheet) obj3).lambda$doTransfer$209((StarsController) obj2, j, (Utilities.Callback) obj);
                break;
            case 1:
                ((StarGiftSheet) obj3).lambda$openSetAsTheme$18(j, (TL_stars.TL_starGiftUnique) obj2, (DialogsActivity) obj);
                break;
            case 2:
                ((StarGiftSheet) obj3).lambda$doTransfer$212((boolean[]) obj2, j, (Utilities.Callback) obj);
                break;
            case 3:
                ((StarReactionsOverlay) obj3).lambda$checkBalance$2((StarsController) obj2, (MessageObject) obj, j);
                break;
            case 4:
                StarsController.lambda$buyStarGift$129((ChatActivity) obj3, (TL_stars.StarGift) obj2, (SpannableStringBuilder) obj, j);
                break;
            case 5:
                ((StarsController) obj2).lambda$showStarsTopup$23((Activity) obj3, j, (String) obj);
                break;
            case 6:
                ((StarsController) obj2).lambda$getStarGiftPreview$143((TLObject) obj3, j, (Utilities.Callback) obj);
                break;
            case 7:
                ((StickerCategoriesListView) obj3).lambda$new$2((StickerCategoriesListView.EmojiCategory[]) obj2, (TLRPC.TL_messages_emojiGroups) obj, j);
                break;
            case 8:
                ((StoriesController) obj3).lambda$processUpdate$10(j, (TL_stories.TL_updateStory) obj2, (TLRPC.User) obj);
                break;
            case 9:
                ((StoriesUtilities.UserStoriesLoadOperation) obj3).lambda$load$1((View) obj2, j, (StoriesUtilities.AvatarStoryParams) obj);
                break;
            case 10:
                ((TopicsController) obj3).lambda$searchTopics$17((TLObject) obj2, j, (Utilities.Callback3) obj);
                break;
            case 11:
                ((TopicsTabsView) obj3).lambda$showTopicOptions$5((ItemOptions) obj2, j, (TLRPC.Chat) obj);
                break;
            case 12:
                ((TopicsTabsView) obj3).lambda$deleteTopics$18((HashSet) obj2, (ArrayList) obj, j);
                break;
            default:
                ((VideoCapturerDevice) obj3).lambda$init$3((CameraEnumerator) obj2, (String) obj, j);
                break;
        }
    }

    public /* synthetic */ xz5(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = j;
        this.e = obj3;
    }

    public /* synthetic */ xz5(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.c = j;
    }

    public /* synthetic */ xz5(StarsController starsController, Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.d = starsController;
        this.b = obj;
        this.c = j;
        this.e = obj2;
    }
}
