package org.telegram.ui.Opexgram;
import android.content.SharedPreferences;
import android.view.View;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.messenger.MessagesStorage;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.TopicsController;
import org.telegram.messenger.TranslateController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.ActionBarPopupWindow;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Cells.ChatMessageCell;
import org.telegram.ui.Cells.TextCheckCell2;
import org.telegram.ui.Cells.ThemesHorizontalListCell;
import org.telegram.ui.Components.TopicsTabsView;
import org.telegram.ui.Components.TranslateAlert2;
import org.telegram.ui.Components.TranslateButton;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.Stories.StoryMediaAreasView;
import org.telegram.ui.Stories.recorder.HintView2;
import org.telegram.ui.Stories.recorder.StoryPrivacyBottomSheet;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.ThemePreviewActivity;
import org.telegram.ui.ThemeSetUrlActivity;
import org.telegram.ui.TodoItemMenu;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.TwoStepVerificationSetupActivity;

public final /* synthetic */ class d86 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ d86(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                StoryMediaAreasView.b((StoryMediaAreasView) obj2, (HintView2) obj);
                break;
            case 1:
                StoryPrivacyBottomSheet.k0((StoryPrivacyBottomSheet) obj2, (MessagesStorage) obj);
                break;
            case 2:
                StoryPrivacyBottomSheet.n0((StoryPrivacyBottomSheet) obj2, (HashMap) obj);
                break;
            case 3:
                ((Utilities.Callback) obj2).run((TLRPC.Chat) obj);
                break;
            case 4:
                Theme.ThemeInfo.d((Theme.ThemeInfo) obj2, (File) obj);
                break;
            case 5:
                ((ThemeActivity) obj2).opex_lambda$updateSunTime$22((String) obj);
                break;
            case 6:
                ((ThemeActivity) obj2).opex_lambda$createView$8((View) obj);
                break;
            case 7:
                ((ThemePreviewActivity) obj2).opex_lambda$showAnimationHint$34((SharedPreferences) obj);
                break;
            case 8:
                ((ThemeSetUrlActivity) obj2).opex_lambda$saveTheme$10((TLRPC.TL_theme) obj);
                break;
            case 9:
                ((ThemeSetUrlActivity) obj2).opex_lambda$checkUrl$8((String) obj);
                break;
            case 10:
                ((ThemesHorizontalListCell) obj2).opex_lambda$didReceivedNotification$2((Theme.ThemeInfo) obj);
                break;
            case 11:
                ((TodoItemMenu) obj2).opex_lambda$setCell$4((String) obj);
                break;
            case 12:
                ((TodoItemMenu) obj2).opex_lambda$setCell$5((TLRPC.TodoItem) obj);
                break;
            case PushListenerController.PUSH_TYPE_HUAWEI /* 13 */:
                ((TopicsController) obj2).updateReadOutbox((HashMap) obj);
                break;
            case 14:
                ((TopicsController) obj2).processUpdate((List) obj);
                break;
            case 15:
                ((TopicsController) obj2).onTopicsDeletedServerSide((ArrayList) obj);
                break;
            case 16:
                TopicsController.E((TopicsController) obj2, (BaseFragment) obj);
                break;
            case 17:
                TopicsTabsView.q((TopicsTabsView) obj2, (TLRPC.Updates) obj);
                break;
            case 18:
                if (obj2 != null) {
                    ((ChatMessageCell.ChatMessageCellDelegate) obj2).needShowPremiumBulletin(((TLRPC.TL_messages_transcribedAudio) obj).trial_remains_num > 0 ? 1 : 2);
                }
                break;
            case 19:
                ((NotificationCenter) obj2).removeObserver((NotificationCenter.NotificationCenterDelegate) obj, NotificationCenter.fileLoaded);
                ((NotificationCenter) obj2).removeObserver((NotificationCenter.NotificationCenterDelegate) obj, NotificationCenter.fileLoadFailed);
                break;
            case 20:
                TranslateAlert2.q0((TranslateAlert2) obj2, (TLObject) obj);
                break;
            case 21:
                TranslateButton.b((TranslateButton) obj2, (ActionBarPopupWindow) obj);
                break;
            case 22:
                TranslateButton.d((TranslateButton) obj2, (TranslateController) obj);
                break;
            case 23:
                ((TwoStepVerificationActivity) obj2).opex_lambda$processDone$35((byte[]) obj);
                break;
            case 24:
                ((TwoStepVerificationActivity) obj2).opex_lambda$processDone$33((TLRPC.TL_error) obj);
                break;
            case 25:
                ((TwoStepVerificationActivity) obj2).opex_lambda$clearPassword$27((TL_account.updatePasswordSettings) obj);
                break;
            case 26:
                ((TwoStepVerificationSetupActivity) obj2).opex_lambda$processNext$29((String) obj);
                break;
            case 27:
                ((TwoStepVerificationSetupActivity) obj2).opex_lambda$animateSuccess$22((Runnable) obj);
                break;
            case 28:
                UndoView.a((UndoView) obj2, (TLObject) obj);
                break;
            default:
                ((UItem) obj2).clickCallback.onClick((TextCheckCell2) obj);
                break;
        }
    }
}
