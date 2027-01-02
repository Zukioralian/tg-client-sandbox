package org.telegram.ui.Opexgram;
import android.view.View;
import org.telegram.ui.AccountFrozenAlert;
import org.telegram.ui.ActionBar.BottomSheet;
import org.telegram.ui.Components.AlertsCreator;
import org.telegram.ui.Components.InviteLinkBottomSheet;
import org.telegram.ui.Components.TranslateButton;
import org.telegram.ui.Dictation.SpeechPrivacySheet;
import org.telegram.ui.Stars.StarsIntroActivity;
import org.telegram.ui.Wallet.WalletActivity;

public final /* synthetic */ class b4 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ BottomSheet[] b;

    public /* synthetic */ b4(BottomSheet[] bottomSheetArr, byte b) {
        this.a = b;
        this.b = bottomSheetArr;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        BottomSheet[] bottomSheetArr = this.b;
        switch (b) {
            case 0:
                AccountFrozenAlert.d(bottomSheetArr, view);
                break;
            case 1:
                AlertsCreator.o3(bottomSheetArr, view);
                break;
            case 2:
                InviteLinkBottomSheet.p0(bottomSheetArr, view);
                break;
            case 3:
                BottomSheet bottomSheet = bottomSheetArr[0];
                if (bottomSheet != null) {
                    bottomSheet.dismiss();
                    break;
                }
                break;
            case 4:
                SpeechPrivacySheet.a(bottomSheetArr, view);
                break;
            case 5:
                StarsIntroActivity.opex_lambda$showTransactionSheet$68(bottomSheetArr, view);
                break;
            case 6:
                StarsIntroActivity.opex_lambda$showBoostsSheet$90(bottomSheetArr, view);
                break;
            case 7:
                StarsIntroActivity.opex_lambda$showSoldOutGiftSheet$105(bottomSheetArr, view);
                break;
            case 8:
                TranslateButton.p(bottomSheetArr, view);
                break;
            case 9:
                WalletActivity.opex_lambda$openWalletFirstGramsAlert$56(bottomSheetArr, view);
                break;
            default:
                WalletActivity.opex_lambda$openWalletHowItWorksAlert$55(bottomSheetArr, view);
                break;
        }
    }
}
