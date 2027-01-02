package org.telegram.ui.Opexgram;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.car.app.navigation.model.Maneuver;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesStorage;
import org.telegram.messenger.NotificationsController;
import org.telegram.messenger.R;
import org.telegram.messenger.SavedMessagesController;
import org.telegram.messenger.SecretChatHelper;
import org.telegram.messenger.TopicsController;
import org.telegram.messenger.TranslateController;
import org.telegram.messenger.browser.Browser;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.*;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.BottomSheet;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.BulletinFactory;
import org.telegram.ui.Components.SharedMediaLayout;
import org.telegram.ui.PollItemMenu;
import org.telegram.ui.Stars.StarGiftSheet;
import org.telegram.ui.Stars.StarsIntroActivity;
import org.telegram.ui.Stories.StoriesController;
import org.telegram.ui.Stories.StoriesStorage;
import org.telegram.ui.Stories.StoriesUtilities;

public final /* synthetic */ class dt3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;

    public /* synthetic */ dt3(long j, g74 g74Var, r15 r15Var) {
        this.a = (byte) 11;
        this.c = j;
        this.b = g74Var;
        this.d = r15Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.d;
        long j = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((MessagesStorage) obj2).opex_lambda$loadPendingTasks$18((TLGen_Chat) obj, j);
                break;
            case 1:
                ((MessagesStorage) obj2).opex_lambda$createPendingTask$16(j, (NativeByteBuffer) obj);
                break;
            case 2:
                ((MessagesStorage) obj2).opex_lambda$saveStoryAlbumsCache$292(j, (List) obj);
                break;
            case 3:
                ((MessagesStorage) obj2).opex_lambda$updateMessageCustomParams$130((TLRPC.Message) obj, j);
                break;
            case 4:
                ((MessagesStorage) obj2).opex_lambda$prewarmForDeferredIndex$5((File) obj, j);
                break;
            case 5:
                ((MessagesStorage) obj2).opex_lambda$overwriteChannel$210(j, (TLGen_updates_ChannelDifference_channelDifferenceTooLong) obj);
                break;
            case 6:
                ((MessagesStorage) obj2).opex_lambda$isDialogHasTopMessage$196(j, (Runnable) obj);
                break;
            case 7:
                ((MessagesStorage) obj2).opex_lambda$deleteAllReactionsFromChat$100((SparseArray) obj, j);
                break;
            case 8:
                NativeInstance.e((NativeInstance) obj2, j, (int[]) obj);
                break;
            case 9:
                NotificationsController.R((NotificationsController) obj2, (String) obj, j);
                break;
            case 10:
                NotificationsController.x(((NotificationsController) obj2), j, (Consumer) obj);
                break;
            case 11:
                g74 g74Var = (g74) obj2;
                r15 r15Var = (r15) obj;
                h74.c.l(j);
                if (g74Var != null) {
                    h74.b.k(j, g74Var);
                }
                r15Var.run(g74Var);
                break;
            case 12:
                ViewGroup viewGroup = (ViewGroup) obj2;
                Theme.ResourcesProvider resourcesProvider = (Theme.ResourcesProvider) obj;
                String valueOf = String.valueOf(j);
                if (AndroidUtilities.addToClipboard(valueOf) && (viewGroup instanceof FrameLayout)) {
                    BulletinFactory.of((FrameLayout) viewGroup, resourcesProvider).createCopyBulletin(LocaleController.formatString(R.string.ExactTextCopied, valueOf)).show();
                    break;
                }
                break;
            case 13:
                PollItemMenu.f((PollItemMenu) obj2, j, (BaseFragment) obj);
                break;
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                ((SavedMessagesController) obj2).opex_lambda$hasSavedMessages$14((TLObject) obj, j);
                break;
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                ((SecretChatHelper) obj2).opex_lambda$processUpdateEncryption$1((TLGen_Dialog_dialog) obj, j);
                break;
            case 16:
                SharedMediaLayout.K((SharedMediaLayout) obj2, j, (MessageObject) obj);
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                StarGiftSheet.f4((StarGiftSheet) obj2, j, (Runnable) obj);
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                StarGiftSheet.r0((StarGiftSheet) obj2, (Browser.Progress) obj, j);
                break;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                StarsIntroActivity.u0((BottomSheet[]) obj2, j, (TL_stories.Boost) obj);
                break;
            case 20:
                StoriesController.q((StoriesController) obj2, j, (TLObject) obj);
                break;
            case 21:
                StoriesController.UploadingStory.b((StoriesController.UploadingStory) obj2, j, (TL_stories.StoryItem) obj);
                break;
            case 22:
                StoriesStorage.h((StoriesStorage) obj2, j, (TL_stories.StoryItem) obj);
                break;
            case 23:
                StoriesStorage.n((StoriesStorage) obj2, (ArrayList) obj, j);
                break;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                StoriesUtilities.UserStoriesLoadOperation.c((StoriesUtilities.UserStoriesLoadOperation) obj2, (View) obj, j);
                break;
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                ((TopicsController) obj2).opex_lambda$loadTopics$4(j, (TLGen_messages_SavedDialogs_savedDialogsNotModified) obj);
                break;
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                ((TopicsController) obj2).opex_lambda$loadTopIcons$19(j, (TLObject) obj);
                break;
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                ((TopicsController) obj2).opex_lambda$updateTopicsWithDeletedMessages$10((ArrayList) obj, j);
                break;
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                ((TranslateController) obj2).notifyTranslationInvalidated((MessageObject) obj, j);
                break;
            default:
                ((TranslateController) obj2).enableDialogTranslation(j, (String) obj);
                break;
        }
    }

    public /* synthetic */ dt3(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.d = obj2;
    }

    public /* synthetic */ dt3(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = j;
    }
}
