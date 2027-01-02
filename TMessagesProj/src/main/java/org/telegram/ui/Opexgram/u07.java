package org.telegram.ui.Opexgram;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.BottomSheet;
import org.telegram.ui.Cells.CheckBoxCell;
import org.telegram.ui.Stories.recorder.ButtonWithCounterView;
import org.telegram.ui.Wallet.NewBottomSheet;
import org.telegram.ui.Wallet.WalletActivity;
import org.telegram.ui.Wallet.WalletKeysBackupFragment;
import org.telegram.ui.Wallet.WalletStakeFragment;
import org.telegram.ui.WearAuthSheet;

/* loaded from: classes4.dex */
public final /* synthetic */ class u07 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ u07(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                WalletActivity.opex_lambda$openCollectibleSheet$57((BottomSheet) obj2, (TL_wallet.nftItem) obj, view);
                break;
            case 1:
                WalletActivity.opex_lambda$createTransactionSheetContent$92((Runnable) obj2, (NewBottomSheet[]) obj, view);
                break;
            case 2:
                WalletKeysBackupFragment.opex_lambda$onClick$9((CheckBoxCell) obj2, (TextView) obj, view);
                break;
            case 3:
                ((WalletStakeFragment) obj2).opex_lambda$createView$1((Context) obj, view);
                break;
            default:
                WearAuthSheet.opex_lambda$show$5((ButtonWithCounterView) obj2, (int[]) obj, view);
                break;
        }
    }
}
