package org.telegram.ui.Opexgram;
import android.view.View;
import org.telegram.messenger.voip.Instance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.ActionBar.ActionBarMenuSubItem;
import org.telegram.ui.Cells.AudioPlayerCell;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.AudioPlayerAlert;
import org.telegram.ui.Components.ColorPicker;
import org.telegram.ui.Components.CustomPhoneKeyboardView;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.Components.Paint.Views.LPhotoPaintView;
import org.telegram.ui.Components.Reactions.BackSpaceButtonView;
import org.telegram.ui.Components.chat.layouts.ChatActivityActionsButtonsLayout;
import org.telegram.ui.DialogsActivity;
import org.telegram.ui.ExternalActionActivity;
import org.telegram.ui.Gifts.AuctionBidSheet;
import org.telegram.ui.Gifts.AuctionJoinSheet;
import org.telegram.ui.Gifts.AuctionWearingSheet;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.bots.BotAdView;

public final /* synthetic */ class wl implements View.OnClickListener {
    public final /* synthetic */ byte a;

    public wl(wz1 wz1Var) {
        this.a = (byte) 26;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ActionBarMenuSubItem actionBarMenuSubItem;
        switch (this.a) {
            case 0:
                AuctionBidSheet.y0(view);
                break;
            case 1:
                AuctionJoinSheet.l0(view);
                break;
            case 2:
                AuctionJoinSheet.A0(view);
                break;
            case 3:
                AuctionJoinSheet.C0(view);
                break;
            case 4:
                AuctionJoinSheet.w0(view);
                break;
            case 5:
                AuctionJoinSheet.n0(view);
                break;
            case 6:
                AuctionJoinSheet.v0(view);
                break;
            case Instance.NET_TYPE_ETHERNET /* 7 */:
                AuctionWearingSheet.v0(view);
                break;
            case 8:
                AuctionWearingSheet.t0(view);
                break;
            case Instance.NET_TYPE_OTHER_LOW_SPEED /* 9 */:
                AuctionWearingSheet.o0(view);
                break;
            case 10:
                AuctionWearingSheet.q0(view);
                break;
            case 11:
                AuctionWearingSheet.n0(view);
                break;
            case VoIPService.STATE_EXCHANGING_KEYS /* 12 */:
                AuctionWearingSheet.s0(view);
                break;
            case VoIPService.STATE_WAITING /* 13 */:
                AudioPlayerAlert.opex_lambda$new$7(view);
                break;
            case VoIPService.STATE_REQUESTING /* 14 */:
                AudioPlayerCell.a(view);
                break;
            case VoIPService.STATE_WAITING_INCOMING /* 15 */:
                BackSpaceButtonView.opex_lambda$new$0(view);
                break;
            case 16:
                BotAdView.c(view);
                break;
            case VoIPService.STATE_BUSY /* 17 */:
                ChatActivity.W0(view);
                break;
            case 18:
                ChatActivityActionsButtonsLayout.opex_lambda$new$0(view);
                break;
            case 19:
                ChatActivityActionsButtonsLayout.opex_lambda$new$1(view);
                break;
            case 20:
                ChatActivityActionsButtonsLayout.opex_lambda$new$2(view);
                break;
            case 21:
                ColorPicker.opex_lambda$new$4(view);
                break;
            case 22:
                CustomPhoneKeyboardView.opex_lambda$new$3(view);
                break;
            case 23:
                DialogsActivity.A2(view);
                break;
            case 24:
                DialogsActivity.C(view);
                break;
            case 25:
                ExternalActionActivity.h(view);
                break;
            case 26:
                if ((view instanceof uz1) && (actionBarMenuSubItem = ((uz1) view).d) != null) {
                    actionBarMenuSubItem.performClick();
                    break;
                }
                break;
            case 27:
                FragmentContextView.opex_lambda$checkCreateView$2(view);
                break;
            case 28:
                LPhotoPaintView.opex_lambda$new$4(view);
                break;
            default:
                LaunchActivity.A(view);
                break;
        }
    }

    public /* synthetic */ wl(byte b) {
        this.a = b;
    }
}
