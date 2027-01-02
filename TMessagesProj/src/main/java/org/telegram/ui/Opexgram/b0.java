package org.telegram.ui.Opexgram;
import android.view.View;
import org.telegram.messenger.voip.Instance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.Adapters.DialogsSearchAdapter;
import org.telegram.ui.ArchiveSettingsActivity;
import org.telegram.ui.ArchivedStickersActivity;
import org.telegram.ui.AudioRecorderSettingsActivity;
import org.telegram.ui.Business.ChatAttachAlertQuickRepliesLayout;
import org.telegram.ui.Business.ChatbotSheet;
import org.telegram.ui.ChatLinkActivity;
import org.telegram.ui.ChatReactionsEditActivity;
import org.telegram.ui.Components.AIEditorAlert;
import org.telegram.ui.Components.ChatThemeBottomSheet;
import org.telegram.ui.Components.CreateGroupCallBottomSheet;
import org.telegram.ui.Components.FiltersListBottomSheet;
import org.telegram.ui.Components.FloatingDebug.FloatingDebugView;
import org.telegram.ui.Components.FolderBottomSheet;
import org.telegram.ui.Components.GroupVoipInviteAlert;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.CountrySelectActivity;
import org.telegram.ui.FilterChatlistActivity;
import org.telegram.ui.FilterCreateActivity;
import org.telegram.ui.FilteredSearchView;
import org.telegram.ui.GroupInviteActivity;
import org.telegram.ui.GroupStickersActivity;
import org.telegram.ui.InviteContactsActivity;
import org.telegram.ui.Stories.DialogStoriesCell;
import org.telegram.ui.Stories.bots.BotPreviewsEditContainer;
import org.telegram.ui.Stories.recorder.CollageLayoutButton;
import org.telegram.ui.bots.AffiliateProgramFragment;
import org.telegram.ui.community.sheet.CommunityAddOptionsSheet;

public final /* synthetic */ class b0 implements RecyclerListView.OnItemClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // org.telegram.ui.Components.RecyclerListView.OnItemClickListener
    public final void onItemClick(View view, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((AIEditorAlert) obj).opex_lambda$new$14(view, i);
                break;
            case 1:
                ((AIEditorAlert.AiStyleAlert) obj).opex_lambda$new$1(view, i);
                break;
            case 2:
                AffiliateProgramFragment.K((AffiliateProgramFragment) obj, view, i);
                break;
            case 3:
                ArchiveSettingsActivity.e((ArchiveSettingsActivity) obj, view, i);
                break;
            case 4:
                ArchivedStickersActivity.g((ArchivedStickersActivity) obj, view, i);
                break;
            case 5:
                AudioRecorderSettingsActivity.f((AudioRecorderSettingsActivity) obj, view, i);
                break;
            case 6:
                BotPreviewsEditContainer.BotPreviewsEditLangContainer.f((BotPreviewsEditContainer.BotPreviewsEditLangContainer) obj, view, i);
                break;
            case Instance.NET_TYPE_ETHERNET /* 7 */:
                ChatAttachAlertQuickRepliesLayout.c((ChatAttachAlertQuickRepliesLayout) obj, view, i);
                break;
            case 8:
                ((mo0) obj).n0(i, view);
                break;
            case Instance.NET_TYPE_OTHER_LOW_SPEED /* 9 */:
                ChatLinkActivity.p((ChatLinkActivity) obj, view, i);
                break;
            case 10:
                ChatReactionsEditActivity.i((ChatReactionsEditActivity) obj, view, i);
                break;
            case 11:
                ((ChatThemeBottomSheet) obj).opex_lambda$new$2(view, i);
                break;
            case VoIPService.STATE_EXCHANGING_KEYS /* 12 */:
                ChatbotSheet.u0((ChatbotSheet) obj, view, i);
                break;
            case VoIPService.STATE_WAITING /* 13 */:
                CollageLayoutButton.CollageLayoutListView.b((CollageLayoutButton.CollageLayoutListView) obj, view, i);
                break;
            case VoIPService.STATE_REQUESTING /* 14 */:
                CommunityAddOptionsSheet.n0((CommunityAddOptionsSheet) obj, view, i);
                break;
            case VoIPService.STATE_WAITING_INCOMING /* 15 */:
                CountrySelectActivity.e((CountrySelectActivity) obj, view, i);
                break;
            case 16:
                ((CreateGroupCallBottomSheet) obj).opex_lambda$new$2(view, i);
                break;
            case VoIPService.STATE_BUSY /* 17 */:
                DialogStoriesCell.n((DialogStoriesCell) obj, view, i);
                break;
            case 18:
                DialogsSearchAdapter.B((DialogsSearchAdapter) obj, view, i);
                break;
            case 19:
                FilterChatlistActivity.n((FilterChatlistActivity) obj, view, i);
                break;
            case 20:
                FilterCreateActivity.w((FilterCreateActivity) obj, view, i);
                break;
            case 21:
                FilterCreateActivity.FilterInvitesBottomSheet.l0((FilterCreateActivity.FilterInvitesBottomSheet) obj, view, i);
                break;
            case 22:
                FilteredSearchView.a((FilteredSearchView) obj, view, i);
                break;
            case 23:
                ((FiltersListBottomSheet) obj).opex_lambda$new$0(view, i);
                break;
            case 24:
                ((FloatingDebugView) obj).opex_lambda$new$1(view, i);
                break;
            case 25:
                ((FolderBottomSheet) obj).opex_lambda$onViewCreated$19(view, i);
                break;
            case 26:
                GroupInviteActivity.f((GroupInviteActivity) obj, view, i);
                break;
            case 27:
                GroupStickersActivity.g((GroupStickersActivity) obj, view, i);
                break;
            case 28:
                ((GroupVoipInviteAlert) obj).opex_lambda$new$0(view, i);
                break;
            default:
                InviteContactsActivity.f((InviteContactsActivity) obj, view, i);
                break;
        }
    }
}
