package org.telegram.ui.Opexgram;
import android.view.View;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.voip.Instance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.Adapters.DialogsSearchAdapter;
import org.telegram.ui.Cells.FeedPromptCell;
import org.telegram.ui.Cells.TextCheckCell2;
import org.telegram.ui.Components.FolderBottomSheet;
import org.telegram.ui.Gifts.AuctionJoinSheet;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ReadAllMentionsMenu;
import org.telegram.ui.Stars.StarGiftSheet;
import org.telegram.ui.Stories.bots.BotPreviewsEditContainer;
import org.telegram.ui.Stories.recorder.LivePlayerView;
import org.telegram.ui.Wallet.WalletActivity;
import org.telegram.ui.Wallet.WalletStakingUI;
import org.telegram.ui.bots.BotAdView;

public final /* synthetic */ class ii implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Runnable b;

    public /* synthetic */ ii(Runnable runnable, byte b) {
        this.a = b;
        this.b = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.b;
        switch (b) {
            case 0:
                runnable.run();
                break;
            case 1:
                AuctionJoinSheet.x0(view, runnable);
                break;
            case 2:
                BotAdView.e(view, runnable);
                break;
            case 3:
                BotAdView.d(view, runnable);
                break;
            case 4:
                BotPreviewsEditContainer.BotPreviewsEditLangContainer.FooterView.b(view, runnable);
                break;
            case 5:
                BotPreviewsEditContainer.BotPreviewsEditLangContainer.FooterView.a(view, runnable);
                break;
            case 6:
                DialogsSearchAdapter.t(view, runnable);
                break;
            case Instance.NET_TYPE_ETHERNET /* 7 */:
                DialogsSearchAdapter.b(view, runnable);
                break;
            case 8:
                FeedPromptCell.i(view, runnable);
                break;
            case Instance.NET_TYPE_OTHER_LOW_SPEED /* 9 */:
                FolderBottomSheet.HeaderCell.lambda$setAction$0(runnable, view);
                break;
            case 10:
                runnable.run();
                break;
            case 11:
                runnable.run();
                break;
            case VoIPService.STATE_EXCHANGING_KEYS /* 12 */:
                runnable.run();
                break;
            case VoIPService.STATE_WAITING /* 13 */:
                runnable.run();
                break;
            case VoIPService.STATE_REQUESTING /* 14 */:
                runnable.run();
                break;
            case VoIPService.STATE_WAITING_INCOMING /* 15 */:
                LivePlayerView.a(view, runnable);
                break;
            case 16:
                runnable.run();
                break;
            case VoIPService.STATE_BUSY /* 17 */:
                runnable.run();
                break;
            case 18:
                runnable.run();
                break;
            case 19:
                ProfileActivity.J1(view, runnable);
                break;
            case 20:
                runnable.run();
                break;
            case 21:
                ReadAllMentionsMenu.a(view, runnable);
                break;
            case 22:
                StarGiftSheet.TopView.f(view, runnable);
                break;
            case 23:
                AndroidUtilities.runOnUIThread(runnable, 100L);
                break;
            case 24:
                TextCheckCell2.a(view, runnable);
                break;
            case 25:
                WalletActivity.Q0(view, runnable);
                break;
            default:
                WalletStakingUI.Card.a(view, runnable);
                break;
        }
    }
}
