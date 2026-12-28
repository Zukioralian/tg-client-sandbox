package org.telegram.ui.Opexgram;

import androidx.car.app.navigation.model.Maneuver;
import org.telegram.messenger.AccountInstance;
import org.telegram.messenger.BirthdayController;
import org.telegram.messenger.DownloadController;
import org.telegram.messenger.FileLoadOperation;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Adapters.DialogsSearchAdapter;
import org.telegram.ui.ArchivedStickersActivity;
import org.telegram.ui.Business.AwayMessagesActivity;
import org.telegram.ui.Business.BusinessChatbotController;
import org.telegram.ui.Business.BusinessIntroActivity;
import org.telegram.ui.Business.GreetMessagesActivity;
import org.telegram.ui.CallLogActivity;
import org.telegram.ui.ChatLinkActivity;
import org.telegram.ui.ChatUsersActivity;
import org.telegram.ui.Components.AlertsCreator;
import org.telegram.ui.Components.BlockingUpdateView;
import org.telegram.ui.Components.CreateRtmpStreamBottomSheet;
import org.telegram.ui.Components.DialogsBotsAdapter;
import org.telegram.ui.Components.InviteLinkBottomSheet;
import org.telegram.ui.Components.InviteMembersBottomSheet;
import org.telegram.ui.ContactAddActivity;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.FilterCreateActivity;
import org.telegram.ui.GroupStickersActivity;
import org.telegram.ui.LinkManager;
import org.telegram.ui.LoginActivity;
import org.telegram.ui.Stars.BotStarsController;
import org.telegram.ui.TON.GramEarningsWithdraw;
import org.telegram.ui.bots.ChatAttachAlertBotWebViewLayout;

/* loaded from: classes.dex */
public final /* synthetic */ class v9 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ v9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                AlertsCreator.t1((AccountInstance) obj, tLObject, tL_error);
                break;
            case 1:
                ArchivedStickersActivity.f(tLObject, tL_error, ((ArchivedStickersActivity) obj));
                break;
            case 2:
                AwayMessagesActivity.f(tLObject, tL_error, ((AwayMessagesActivity) obj));
                break;
            case 3:
                BirthdayController.d(((BirthdayController) obj), tLObject, tL_error);
                break;
            case 4:
                BlockingUpdateView.d(((BlockingUpdateView) obj), tLObject, tL_error);
                break;
            case 5:
                ((BotStarsController.ChannelConnectedBots) obj).lambda$load$1(tLObject, tL_error);
                break;
            case 6:
                ((BotStarsController.ChannelSuggestedBots) obj).lambda$load$1(tLObject, tL_error);
                break;
            case 7:
                BusinessChatbotController.a(((BusinessChatbotController) obj), tLObject, tL_error);
                break;
            case 8:
                BusinessIntroActivity.m(tLObject, tL_error, ((BusinessIntroActivity) obj));
                break;
            case 9:
                CallLogActivity.M(tLObject, tL_error, ((CallLogActivity) obj));
                break;
            case 10:
                ChatAttachAlertBotWebViewLayout.l(((ChatAttachAlertBotWebViewLayout) obj), tLObject, tL_error);
                break;
            case 11:
                ChatLinkActivity.n(((ChatLinkActivity) obj), tLObject, tL_error);
                break;
            case 12:
                ChatUsersActivity.D(((ChatUsersActivity) obj), tLObject, tL_error);
                break;
            case 13:
                ((ContactAddActivity) obj).lambda$createView$12(tLObject, tL_error);
                break;
            case 14:
                CreateRtmpStreamBottomSheet.m0(((CreateRtmpStreamBottomSheet) obj), tLObject, tL_error);
                break;
            case 15:
                ((DataSettingsActivity) obj).lambda$createView$7(tLObject, tL_error);
                break;
            case 16:
                DialogsBotsAdapter.PopularBots.b(((DialogsBotsAdapter.PopularBots) obj), tLObject, tL_error);
                break;
            case 17:
                DialogsSearchAdapter.L(((DialogsSearchAdapter) obj), tLObject, tL_error);
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                DownloadController.n(((DownloadController) obj), tLObject, tL_error);
                break;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                ((FileLoadOperation) obj).lambda$requestFileOffsets$22(tLObject, tL_error);
                break;
            case 20:
                FilterCreateActivity.FilterInvitesBottomSheet.o0(tLObject, tL_error, ((FilterCreateActivity.FilterInvitesBottomSheet) obj));
                break;
            case 21:
                GramEarningsWithdraw.lambda$loadStatus$4((Utilities.Callback2) obj, tLObject, tL_error);
                break;
            case 22:
                GreetMessagesActivity.i(tLObject, tL_error, ((GreetMessagesActivity) obj));
                break;
            case 23:
                GroupStickersActivity.e(((GroupStickersActivity) obj), tLObject, tL_error);
                break;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                InviteLinkBottomSheet.o0(((InviteLinkBottomSheet) obj), tLObject, tL_error);
                break;
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                InviteMembersBottomSheet.p0(tLObject, tL_error, ((InviteMembersBottomSheet) obj));
                break;
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                LinkManager.u(((LinkManager) obj), tLObject, tL_error);
                break;
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                ((LoginActivity.LoginActivityResetWaitView) obj).lambda$new$1(tLObject, tL_error);
                break;
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                ((LoginActivity.LoginActivitySmsView) obj).lambda$onNextPressed$25(tLObject, tL_error);
                break;
            default:
                ((LoginActivity.LoginPayView) obj).lambda$poll$32(tLObject, tL_error);
                break;
        }
    }
}
