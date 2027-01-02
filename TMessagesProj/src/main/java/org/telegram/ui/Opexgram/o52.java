package org.telegram.ui.Opexgram;

import org.telegram.messenger.R;
import android.graphics.Bitmap;
import android.text.SpannableStringBuilder;
import android.view.TextureView;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.PushListenerController;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.*;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Business.GreetMessagesActivity;
import org.telegram.ui.Cells.HintDialogCell;
import org.telegram.ui.Cells.RadioButtonCell;
import org.telegram.ui.Components.EditTextCaption;
import org.telegram.ui.Components.MessagePreviewView;
import org.telegram.ui.Components.Paint.Input;
import org.telegram.ui.Components.Paint.Shape;
import org.telegram.ui.Components.Paint.Views.MessageEntityView;
import org.telegram.ui.Components.Premium.LimitReachedBottomSheet;
import org.telegram.ui.Components.Premium.boosts.adapters.GiftInfoAdapter;
import org.telegram.ui.Gifts.GiftSheet;
import org.telegram.ui.Gifts.OnchainGiftOffers;
import org.telegram.ui.GroupCallActivity;
import org.telegram.ui.LinkManager;
import org.telegram.ui.LiteModeSettingsActivity;
import org.telegram.ui.LoginActivity;
import org.telegram.ui.MessageSendPreview;
import org.telegram.ui.MultiContactsSelectorBottomSheet;
import org.telegram.ui.NewContactBottomSheet;
import org.telegram.ui.Stories.recorder.ButtonWithCounterView;
import org.telegram.ui.Stories.recorder.GalleryListView;
import org.telegram.ui.Stories.recorder.HintView2;
import org.telegram.ui.Stories.recorder.MultipleStoriesSelector;
import org.telegram.ui.Wallet.GramWalletWidget;
import org.telegram.ui.web.HistoryFragment;

public final /* synthetic */ class o52 implements Utilities.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ o52(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void run(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((GalleryListView) obj2).onKeyboardHeight(((Integer) obj).intValue());
                break;
            case 1:
                GiftInfoAdapter.dispatchObjectClicked((GiftInfoAdapter) obj2, (TLObject) obj);
                break;
            case 2:
                GiftSheet.showSimpleHeaderFragment((BaseFragment) obj2, (BaseFragment) obj);
                break;
            case 3:
                ((GramWalletWidget.Delegate) obj).sendOutcome((TLGen_WidgetQueryType_widgetQueryTypeSignData) obj2);
                break;
            case 4:
                ((GramWalletWidget.Delegate) obj).sendOutcome((TLGen_WidgetQueryType_widgetQueryTypeSentTransaction) obj2);
                break;
            case 5:
                ((GreetMessagesActivity) obj2).dispatchChooseInactivity(((Integer) obj).intValue());
                break;
            case 6:
                ((GroupCallActivity.EmojiSlot) obj2).onStickerSetLoaded((TLRPC.TL_messages_stickerSet) obj);
                break;
            case 7:
                ((HintDialogCell) obj2).opex_lambda$showPremiumBlocked$1((Object[]) obj);
                break;
            case 8:
                ((HintView2) obj2).onBlurBitmapReady((Bitmap) obj);
                break;
            case 9:
                ((HistoryFragment) obj2).onHistoryLoaded((ArrayList) obj);
                break;
            case 10:
                ((Input) obj2).onShapeDetected((Shape) obj);
                break;
            case 11:
                ((ws2) obj2).run();
                break;
            case 12:
                LimitReachedBottomSheet.N0((LimitReachedBottomSheet) obj2, (HashMap) obj);
                break;
            case PushListenerController.PUSH_TYPE_HUAWEI /* 13 */:
                ((LinkManager) obj2).opex_lambda$handleBotInvite$22((Long) obj);
                break;
            case 14:
                ((LiteModeSettingsActivity) obj2).opex_lambda$new$1((Boolean) obj);
                break;
            case 15:
                ((LoginActivity.LoginPayView) obj2).onPurchaseFinished((String) obj);
                break;
            case 16:
                ((LoginActivity.PhoneView) obj2).onFpnvSupportResults((List) obj);
                break;
            case 17:
                ((EditTextCaption) obj2).performMenuAction(((Integer) obj).intValue());
                break;
            case 18:
                ((MessageEntityView) obj2).onTextureViewAvailable((TextureView) obj);
                break;
            case 19:
                ((MessagePreviewView) obj2).onTabSelected((Integer) obj);
                break;
            case 20:
                ((MessageSendPreview) obj2).opex_lambda$allowEffectSelector$6((Integer) obj);
                break;
            case 21:
                ((jv3) obj2).f(true);
                break;
            case 22:
                ((MultiContactsSelectorBottomSheet) obj2).dispatchSearch((String) obj);
                break;
            case 23:
                ((MultipleStoriesSelector) obj2).updateStoryView((View) obj);
                break;
            case 24:
                ((NewContactBottomSheet) obj2).opex_lambda$doOnDone$21((Boolean) obj);
                break;
            case 25:
                ((View) obj2).invalidate();
                break;
            case 26:
                OnchainGiftOffers.onOfferSent((TL_stars.TL_starGiftUnique) obj2, (Boolean) obj);
                break;
            case 27:
                ((ButtonWithCounterView) obj2).setLoading(((Boolean) obj).booleanValue());
                break;
            case 28:
                f84 f84Var = (f84) obj2;
                byte[] bArr = (byte[]) obj;
                y74 y74Var = ((y84) f84Var).b;
                f84Var.z = bArr;
                boolean z = bArr != null;
                f84Var.E = z;
                if (!z) {
                    y74Var.a(LocaleController.getString(R.string.OpexgramAiImageMissing), LocaleController.getString(R.string.OpexgramAiImageAction));
                    y74Var.d.setTextColor(Theme.getColor(Theme.key_text_RedRegular, y74Var.a));
                }
                f84Var.w.setEnabled(f84Var.E);
                f84Var.u0(!f84Var.E);
                f84Var.p0(true);
                break;
            default:
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) obj2;
                View view = (View) obj;
                if (view instanceof RadioButtonCell) {
                    ((RadioButtonCell) view).getTextView().setText(spannableStringBuilder);
                    break;
                }
                break;
        }
    }
}
