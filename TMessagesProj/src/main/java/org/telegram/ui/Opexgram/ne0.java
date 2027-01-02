package org.telegram.ui.Opexgram;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.PushListenerController;
import org.telegram.ui.Charts.view_data.ChartHeaderView;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.ChatAttachAlert;
import org.telegram.ui.Components.ItemOptions;
import org.telegram.ui.Components.SharedMediaLayout;
import org.telegram.ui.Components.StickerTabView;
import org.telegram.ui.Components.UniversalFragment;
import org.telegram.ui.Components.UniversalRecyclerView;
import org.telegram.ui.Gifts.GiftRecipientSheet;
import org.telegram.ui.SettingsActivity;
import org.telegram.ui.Stories.recorder.KeyboardNotifier;
import org.telegram.ui.Wallet.WalletImportFragment;

public final /* synthetic */ class ne0 implements View.OnLayoutChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ne0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        UniversalRecyclerView universalRecyclerView;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ChartHeaderView) obj).opex_lambda$new$0(view, i, i2, i3, i4, i5, i6, i7, i8);
                break;
            case 1:
                view.post((o20) obj);
                break;
            case 2:
                ((ChatActivity) obj).opex_lambda$createView$32(view, i, i2, i3, i4, i5, i6, i7, i8);
                break;
            case 3:
                ChatAttachAlert.O((ChatAttachAlert) obj, view, i, i2, i3, i4, i5, i6, i7, i8);
                break;
            case 4:
                GiftRecipientSheet.l0((GiftRecipientSheet) obj, view, i, i2, i3, i4, i5, i6, i7, i8);
                break;
            case 5:
                ItemOptions.e((ItemOptions) obj, view, i, i2, i3, i4, i5, i6, i7, i8);
                break;
            case 6:
                KeyboardNotifier.b((KeyboardNotifier) obj, view, i, i2, i3, i4, i5, i6, i7, i8);
                break;
            case 7:
                j84 j84Var = (j84) obj;
                int i9 = i4 - i2;
                if (i9 > 0 && (universalRecyclerView = ((UniversalFragment) j84Var).listView) != null && universalRecyclerView.getPaddingBottom() != i9) {
                    ((UniversalFragment) j84Var).listView.setPadding(0, 0, 0, i9);
                    break;
                }
                break;
            case 8:
                y84 y84Var = (y84) obj;
                int i10 = i4 - i2;
                if (i10 > 0 && i10 != y84Var.h) {
                    y84Var.h = i10;
                    AndroidUtilities.runOnUIThread(new x84(y84Var, (byte) 0));
                    break;
                }
                break;
            case 9:
                jf4 jf4Var = (jf4) obj;
                int i11 = i4 - i2;
                UniversalRecyclerView universalRecyclerView2 = ((UniversalFragment) jf4Var).listView;
                if (universalRecyclerView2 != null) {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) universalRecyclerView2.getLayoutParams();
                    if (layoutParams.topMargin != i11) {
                        layoutParams.topMargin = i11;
                        ((UniversalFragment) jf4Var).listView.setLayoutParams(layoutParams);
                        break;
                    }
                }
                break;
            case 10:
                ((wv4) obj).run();
                break;
            case 11:
                ((SettingsActivity) obj).opex_lambda$createView$3(view, i, i2, i3, i4, i5, i6, i7, i8);
                break;
            case 12:
                SharedMediaLayout.I0((SharedMediaLayout) obj, view, i, i2, i3, i4, i5, i6, i7, i8);
                break;
            case PushListenerController.PUSH_TYPE_HUAWEI /* 13 */:
                StickerTabView.a((StickerTabView) obj, view, i, i2, i3, i4, i5, i6, i7, i8);
                break;
            default:
                WalletImportFragment.l((WalletImportFragment) obj, view, i, i2, i3, i4, i5, i6, i7, i8);
                break;
        }
    }
}
