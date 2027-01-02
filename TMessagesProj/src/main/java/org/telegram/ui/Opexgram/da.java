package org.telegram.ui.Opexgram;
import android.content.DialogInterface;
import android.widget.EditText;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.voip.Instance;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.*;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.Adapters.MentionsAdapter;
import org.telegram.ui.Components.AlertsCreator;
import org.telegram.ui.Components.Premium.boosts.BoostDialogs;
import org.telegram.ui.ExternalActionActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Stars.StarGiftSheet;
import org.telegram.ui.VoIPFragment;
import org.telegram.ui.Wallet.WalletActivity;
import org.telegram.ui.web.BotWebViewContainer;

public final /* synthetic */ class da implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ da(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                AlertsCreator.opex_lambda$createChangeNameAlert$94((EditText) obj2, (EditText) obj, dialogInterface);
                break;
            case 1:
                AlertsCreator.opex_lambda$createWebViewPermissionsRequestDialog$5((AtomicBoolean) obj2, (n01) obj, dialogInterface);
                break;
            case 2:
                BaseFragment.a((BaseFragment) obj2, (DialogInterface.OnDismissListener) obj, dialogInterface);
                break;
            case 3:
                BoostDialogs.opex_lambda$showPrivateChannelAlert$21((AtomicBoolean) obj2, (Runnable) obj, dialogInterface);
                break;
            case 4:
                BotWebViewContainer.J((BotWebViewContainer) obj2, (Runnable) obj, dialogInterface);
                break;
            case 5:
                boolean[] zArr = (boolean[]) obj2;
                uo0 uo0Var = (uo0) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    uo0Var.b();
                    break;
                }
                break;
            case 6:
                ExternalActionActivity.k((ExternalActionActivity) obj2, (TLRPC.TL_error) obj, dialogInterface);
                break;
            case Instance.NET_TYPE_ETHERNET /* 7 */:
                LaunchActivity.r((LaunchActivity) obj2, (AlertDialog) obj, dialogInterface);
                break;
            case 8:
                MentionsAdapter.h((MentionsAdapter) obj2, (boolean[]) obj, dialogInterface);
                break;
            case Instance.NET_TYPE_OTHER_LOW_SPEED /* 9 */:
                StarGiftSheet.N4((boolean[]) obj2, (Runnable[]) obj, dialogInterface);
                break;
            case 10:
                VoIPFragment.M((VoIPFragment) obj2, (boolean[]) obj, dialogInterface);
                break;
            default:
                WalletActivity.H((TLGen_User) obj2, (TL_wallet.walletTransactionPeerUser) obj, dialogInterface);
                break;
        }
    }
}
