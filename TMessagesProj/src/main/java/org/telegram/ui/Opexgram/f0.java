package org.telegram.ui.Opexgram;
import android.content.Context;
import android.view.View;
import org.telegram.messenger.voip.Instance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.BoostsActivity;
import org.telegram.ui.ChannelColorActivity;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.ChatRightsEditActivity;
import org.telegram.ui.Components.AIEditorAlert;
import org.telegram.ui.Components.ChatAttachAlert;
import org.telegram.ui.Components.ChatAttachAlertContactsLayout;
import org.telegram.ui.Components.JoinCallAlert;
import org.telegram.ui.Components.MentionsContainerView;
import org.telegram.ui.Components.PollVotesAlert;
import org.telegram.ui.Components.Premium.boosts.BoostViaGiftsBottomSheet;
import org.telegram.ui.Components.Premium.boosts.ReassignBoostBottomSheet;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.Components.TopicsSidePanel;
import org.telegram.ui.Components.TranslateAlert3;
import org.telegram.ui.DefaultThemesPreviewCell;
import org.telegram.ui.EditWidgetActivity;
import org.telegram.ui.GroupCreateActivity;
import org.telegram.ui.ManageLinksActivity;
import org.telegram.ui.MessageSeenView;
import org.telegram.ui.NotificationsSoundActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.Stories.SelfStoryViewsPage;
import org.telegram.ui.Stories.StoryViewer;
import org.telegram.ui.UsersSelectActivity;
import org.telegram.ui.bots.ChannelAffiliateProgramsFragment;

public final /* synthetic */ class f0 implements RecyclerListView.OnItemClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ f0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // org.telegram.ui.Components.RecyclerListView.OnItemClickListener
    public final void onItemClick(View view, int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((AIEditorAlert.CreateAiStyleAlert) obj2).opex_lambda$new$5((Theme.ResourcesProvider) obj, view, i);
                break;
            case 1:
                ((BoostViaGiftsBottomSheet) obj2).opex_lambda$new$2((BaseFragment) obj, view, i);
                break;
            case 2:
                BoostsActivity.I((BoostsActivity) obj2, (Context) obj, view, i);
                break;
            case 3:
                ChannelAffiliateProgramsFragment.G((ChannelAffiliateProgramsFragment) obj2, (Context) obj, view, i);
                break;
            case 4:
                ChannelColorActivity.k((ChannelColorActivity) obj2, (TLRPC.ChatFull) obj, view, i);
                break;
            case 5:
                ChatActivity.W2((ChatActivity) obj2, (MessageSeenView) obj, view, i);
                break;
            case 6:
                ((ChatAttachAlert) obj2).opex_lambda$new$10((Theme.ResourcesProvider) obj, view, i);
                break;
            case Instance.NET_TYPE_ETHERNET /* 7 */:
                ((ChatAttachAlertContactsLayout) obj2).opex_lambda$new$1((Theme.ResourcesProvider) obj, view, i);
                break;
            case 8:
                ChatRightsEditActivity.e((ChatRightsEditActivity) obj2, (Context) obj, view, i);
                break;
            case Instance.NET_TYPE_OTHER_LOW_SPEED /* 9 */:
                DefaultThemesPreviewCell.a((DefaultThemesPreviewCell) obj2, (BaseFragment) obj, view, i);
                break;
            case 10:
                EditWidgetActivity.e((EditWidgetActivity) obj2, (Context) obj, view, i);
                break;
            case 11:
                GroupCreateActivity.k((GroupCreateActivity) obj2, (Context) obj, view, i);
                break;
            case VoIPService.STATE_EXCHANGING_KEYS /* 12 */:
                ((JoinCallAlert) obj2).opex_lambda$new$6((TLRPC.Chat) obj, view, i);
                break;
            case VoIPService.STATE_WAITING /* 13 */:
                ManageLinksActivity.j((ManageLinksActivity) obj2, (Context) obj, view, i);
                break;
            case VoIPService.STATE_REQUESTING /* 14 */:
                ((MentionsContainerView) obj2).opex_lambda$withDelegate$4((MentionsContainerView.Delegate) obj, view, i);
                break;
            case VoIPService.STATE_WAITING_INCOMING /* 15 */:
                NotificationsSoundActivity.e((NotificationsSoundActivity) obj2, (Context) obj, view, i);
                break;
            case 16:
                ((PollVotesAlert) obj2).opex_lambda$new$4((Context) obj, view, i);
                break;
            case VoIPService.STATE_BUSY /* 17 */:
                PrivacySettingsActivity.t((PrivacySettingsActivity) obj2, (Context) obj, view, i);
                break;
            case 18:
                ((ReassignBoostBottomSheet) obj2).opex_lambda$new$4((TLRPC.Chat) obj, view, i);
                break;
            case 19:
                SelfStoryViewsPage.a((SelfStoryViewsPage) obj2, (StoryViewer) obj, view, i);
                break;
            case 20:
                ((z46) obj2).l0(i, (Theme.ResourcesProvider) obj);
                break;
            case 21:
                ((TopicsSidePanel) obj2).opex_lambda$new$3((TopicsSidePanel.Delegate) obj, view, i);
                break;
            case 22:
                ((TranslateAlert3) obj2).opex_lambda$new$1((Theme.ResourcesProvider) obj, view, i);
                break;
            default:
                UsersSelectActivity.f((UsersSelectActivity) obj2, (Context) obj, view, i);
                break;
        }
    }
}
