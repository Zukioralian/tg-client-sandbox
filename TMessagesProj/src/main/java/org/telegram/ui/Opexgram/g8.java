package org.telegram.ui.Opexgram;
import android.view.ViewTreeObserver;
import org.telegram.messenger.voip.Instance;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.Components.ChatAttachAlert;
import org.telegram.ui.Components.ChatAttachAlertLocationLayout;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.ItemOptions;
import org.telegram.ui.Components.SiblingRecyclerPagerLayout;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.StatisticActivity;
import org.telegram.ui.Wallet.WalletStakeFragment;

public final /* synthetic */ class g8 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        boolean lambda$new$64;
        boolean lambda$new$28;
        boolean lambda$startActionMode$2;
        boolean lambda$show$14;
        boolean lambda$new$0;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return AlertDialog.AlertDialogView.c((AlertDialog.AlertDialogView) obj);
            case 1:
                lambda$new$64 = ((ChatAttachAlert) obj).lambda$new$64();
                return lambda$new$64;
            case 2:
                lambda$new$28 = ((ChatAttachAlertLocationLayout) obj).lambda$new$28();
                return lambda$new$28;
            case 3:
                lambda$startActionMode$2 = ((EditTextBoldCursor) obj).lambda$startActionMode$2();
                return lambda$startActionMode$2;
            case 4:
                lambda$show$14 = ItemOptions.lambda$show$14((ItemOptions.DimView) obj);
                return lambda$show$14;
            case 5:
                q43 q43Var = (q43) obj;
                q43Var.getClass();
                xe4.d();
                if (!xe4.c || !q43Var.c()) {
                    return true;
                }
                q43Var.a.invalidate();
                return true;
            case 6:
                return ProfileActivity.L0((ProfileActivity) obj);
            case Instance.NET_TYPE_ETHERNET /* 7 */:
                lambda$new$0 = ((SiblingRecyclerPagerLayout) obj).lambda$new$0();
                return lambda$new$0;
            case 8:
                return StatisticActivity.f((StatisticActivity) obj);
            default:
                return WalletStakeFragment.k((WalletStakeFragment) obj);
        }
    }
}
