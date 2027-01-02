package org.telegram.ui.Opexgram;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.voip.Instance;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.Components.AlertsCreator;
import org.telegram.ui.Gifts.AuctionJoinSheet;
import org.telegram.ui.LaunchActivity;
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
                AlertsCreator.opex_lambda$createBotLaunchAlert$53(runnable, alertDialog, i);
                break;
            case 3:
                AlertsCreator.opex_lambda$createImportDialogAlert$51(runnable, alertDialog, i);
                break;
            case 4:
                AlertsCreator.opex_lambda$showBanGroupCreatorFromCommunityConfirmAlert$32(runnable, alertDialog, i);
                break;
            case Instance.NET_TYPE_ETHERNET /* 7 */:
                AlertsCreator.opex_lambda$showAddLinkToPoll$21(runnable, alertDialog, i);
                break;
            case 8:
                AlertsCreator.opex_lambda$createSimpleAlert$12(runnable, alertDialog, i);
                break;
            case Instance.NET_TYPE_OTHER_LOW_SPEED /* 9 */:
                AlertsCreator.opex_lambda$createSimpleConfirmAlert$30(runnable, alertDialog, i);
                break;
            case 10:
                AuctionJoinSheet.o0(runnable, alertDialog, i);
                break;
            case 17:
            case 19:
                if (runnable != null) {
                    runnable.run();
                }
                break;
            default:
                runnable.run();
                break;
        }
    }

    public final void onInvoiceStatusChanged(PaymentFormActivity.InvoiceStatus invoiceStatus) {
        LaunchActivity.Y(this.b, invoiceStatus);
    }

    public final boolean run(TLRPC.TL_error tL_error) {
        this.b.run();
        return true;
    }
}
