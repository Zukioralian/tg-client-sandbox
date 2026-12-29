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
                StarGiftSheet.I4((StarGiftSheet) obj3, (StarsController) obj2, j, (Utilities.Callback) obj);
                break;
            case 1:
                StarGiftSheet.j2((StarGiftSheet) obj3, j, (TL_stars.TL_starGiftUnique) obj2, (DialogsActivity) obj);
                break;
            case 2:
                StarGiftSheet.C3((StarGiftSheet) obj3, (boolean[]) obj2, j, (Utilities.Callback) obj);
                break;
            case 3:
                StarReactionsOverlay.e((StarReactionsOverlay) obj3, (StarsController) obj2, (MessageObject) obj, j);
                break;
            case 4:
                StarsController.f0((ChatActivity) obj3, (TL_stars.StarGift) obj2, (SpannableStringBuilder) obj, j);
                break;
            case 5:
                StarsController.z1((StarsController) obj2, (Activity) obj3, j, (String) obj);
                break;
            case 6:
                StarsController.V1((StarsController) obj2, (TLObject) obj3, j, (Utilities.Callback) obj);
                break;
            case 7:
                StickerCategoriesListView.n0(j, (TLRPC.TL_messages_emojiGroups) obj, (StickerCategoriesListView) obj3, (StickerCategoriesListView.EmojiCategory[]) obj2);
                break;
            case 8:
                StoriesController.p((StoriesController) obj3, j, (TL_stories.TL_updateStory) obj2, (TLRPC.User) obj);
                break;
            case 9:
                StoriesUtilities.UserStoriesLoadOperation.b((StoriesUtilities.UserStoriesLoadOperation) obj3, (View) obj2, j, (StoriesUtilities.AvatarStoryParams) obj);
                break;
            case 10:
                TopicsController.v((TopicsController) obj3, (TLObject) obj2, j, (Utilities.Callback3) obj);
                break;
            case 11:
                TopicsTabsView.p((TopicsTabsView) obj3, (ItemOptions) obj2, j, (TLRPC.Chat) obj);
                break;
            case 12:
                TopicsTabsView.f((TopicsTabsView) obj3, (HashSet) obj2, (ArrayList) obj, j);
                break;
            default:
                VideoCapturerDevice.d((VideoCapturerDevice) obj3, (CameraEnumerator) obj2, (String) obj, j);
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
