package org.telegram.ui.Opexgram;
import android.view.View;
import org.telegram.messenger.PushListenerController;
import org.telegram.ui.ChannelMonetizationLayout;
import org.telegram.ui.Components.OutlineTextContainerView;
import org.telegram.ui.Components.Reactions.CustomReactionEditText;
import org.telegram.ui.DialogsActivity;
import org.telegram.ui.LoginActivity;
import org.telegram.ui.NewsActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.Stars.BotStarsActivity;
import org.telegram.ui.Stars.MessageSuggestionOfferSheet;
import org.telegram.ui.Stars.SellGiftEnterPriceSheet;
import org.telegram.ui.ThemeSetUrlActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.WalletWordCell;
import org.telegram.ui.iv.RichTextCell;

public final /* synthetic */ class v10 implements View.OnFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ v10(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((BotStarsActivity) obj).opex_lambda$createView$1(view, z);
                break;
            case 1:
                ((ChannelMonetizationLayout) obj).opex_lambda$new$7(view, z);
                break;
            case 2:
                CustomReactionEditText.C((CustomReactionEditText) obj, view, z);
                break;
            case 3:
                ((DialogsActivity) obj).opex_lambda$createView$10(view, z);
                break;
            case 4:
                ((LoginActivity.LoginActivityEmailCodeView) obj).opex_lambda$setParams$14(view, z);
                break;
            case 5:
                LoginActivity.LoginActivityNewPasswordView.opex_lambda$new$0((OutlineTextContainerView) obj, view, z);
                break;
            case 6:
                ((LoginActivity.LoginActivityPasswordView) obj).opex_lambda$new$0(view, z);
                break;
            case 7:
                ((LoginActivity.LoginActivityPhraseView) obj).opex_lambda$new$0(view, z);
                break;
            case 8:
                ((LoginActivity.LoginActivityRecoverView) obj).opex_lambda$new$1(view, z);
                break;
            case 9:
                ((LoginActivity.LoginActivitySetupEmail) obj).opex_lambda$new$0(view, z);
                break;
            case 10:
                ((LoginActivity.LoginActivitySmsView) obj).opex_lambda$setParams$21(view, z);
                break;
            case 11:
                ((LoginActivity.PhoneView) obj).opex_lambda$new$3(view, z);
                break;
            case 12:
                MessageSuggestionOfferSheet.q0((MessageSuggestionOfferSheet) obj, view, z);
                break;
            case PushListenerController.PUSH_TYPE_HUAWEI /* 13 */:
                ((NewsActivity) obj).opex_lambda$createSearchField$70(view, z);
                break;
            case 14:
                ((wc4) obj).f.animateSelection(z ? 1.0f : 0.0f);
                break;
            case 15:
                ((PasscodeActivity) obj).opex_lambda$createView$9(view, z);
                break;
            case 16:
                RichTextCell.b((RichTextCell) obj, view, z);
                break;
            case 17:
                SellGiftEnterPriceSheet.k0((SellGiftEnterPriceSheet) obj, view, z);
                break;
            case 18:
                ((ThemeSetUrlActivity) obj).opex_lambda$createView$3(view, z);
                break;
            case 19:
                ((TwoStepVerificationActivity) obj).opex_lambda$createView$1(view, z);
                break;
            default:
                WalletWordCell.c((WalletWordCell) obj, view, z);
                break;
        }
    }
}
