package org.telegram.ui.Opexgram;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.voip.Instance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.AlertsCreator;
import org.telegram.ui.DialogsActivity;
import org.telegram.ui.Gifts.AuctionJoinSheet;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.LinkManager;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.PaymentFormActivity;

public final /* synthetic */ class p8 implements AlertDialog.OnButtonClickListener, MessagesController.ErrorDelegate, PaymentFormActivity.PaymentFormCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Runnable b;

    public /* synthetic */ p8(Runnable runnable, byte b) {
        this.a = b;
        this.b = runnable;
    }

    public final void onClick(AlertDialog alertDialog, int i) {
        byte b = this.a;
        Runnable runnable = this.b;
        switch (b) {
            case 0:
                AlertsCreator.lambda$createBotLaunchAlert$53(runnable, alertDialog, i);
                break;
            case 1:
                runnable.run();
                break;
            case 2:
                runnable.run();
                break;
            case 3:
                AlertsCreator.lambda$createImportDialogAlert$51(runnable, alertDialog, i);
                break;
            case 4:
                AlertsCreator.lambda$showBanGroupCreatorFromCommunityConfirmAlert$32(runnable, alertDialog, i);
                break;
            case 5:
                runnable.run();
                break;
            case 6:
                runnable.run();
                break;
            case Instance.NET_TYPE_ETHERNET /* 7 */:
                AlertsCreator.lambda$showAddLinkToPoll$21(runnable, alertDialog, i);
                break;
            case 8:
                AlertsCreator.lambda$createSimpleAlert$12(runnable, alertDialog, i);
                break;
            case Instance.NET_TYPE_OTHER_LOW_SPEED /* 9 */:
                AlertsCreator.lambda$createSimpleConfirmAlert$30(runnable, alertDialog, i);
                break;
            case 10:
                AuctionJoinSheet.o0(runnable, alertDialog, i);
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
                ChatActivity.I7(runnable, alertDialog, i);
                break;
            case VoIPService.STATE_WAITING_INCOMING /* 15 */:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            default:
                NotificationsSettingsActivity.k(runnable, alertDialog, i);
                break;
            case 16:
                DialogsActivity.M0(runnable, alertDialog, i);
                break;
            case VoIPService.STATE_BUSY /* 17 */:
                DialogsActivity.E(runnable, alertDialog, i);
                break;
            case 18:
                DialogsActivity.R0(runnable, alertDialog, i);
                break;
            case 19:
                DialogsActivity.B2(runnable, alertDialog, i);
                break;
            case 26:
                runnable.run();
                break;
        }
    }

    public final void onInvoiceStatusChanged(PaymentFormActivity.InvoiceStatus invoiceStatus) {
        byte b = this.a;
        Runnable runnable = this.b;
        switch (b) {
            case 27:
                LaunchActivity.Y(runnable, invoiceStatus);
                break;
            default:
                LinkManager.d(runnable, invoiceStatus);
                break;
        }
    }

    public final boolean run(TLRPC.TL_error tL_error) {
        byte b = this.a;
        Runnable runnable = this.b;
        switch (b) {
            case VoIPService.STATE_WAITING_INCOMING /* 15 */:
                return DialogsActivity.W0(runnable, tL_error);
            case 20:
                return DialogsActivity.N1(runnable, tL_error);
            case 21:
                return DialogsActivity.f1(runnable, tL_error);
            default:
                return DialogsActivity.v0(runnable, tL_error);
        }
    }
}
