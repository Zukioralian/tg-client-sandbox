package org.telegram.ui.Opexgram;
import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.BottomSheet;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.ItemOptions;
import org.telegram.ui.Components.Paint.Views.LinkView;
import org.telegram.ui.Components.Paint.Views.LocationView;
import org.telegram.ui.Components.Paint.Views.PhotoView;
import org.telegram.ui.Components.PhonebookShareAlert;
import org.telegram.ui.Components.Premium.boosts.ReassignBoostBottomSheet;
import org.telegram.ui.Components.ProximitySheet;
import org.telegram.ui.Components.QRCodeBottomSheet;
import org.telegram.ui.Components.RLottieDrawable;
import org.telegram.ui.Components.poll.PollAddOptionFieldLayout;
import org.telegram.ui.Components.voip.PrivateVideoPreviewDialog;
import org.telegram.ui.Gifts.ResaleGiftsFragment;
import org.telegram.ui.Gifts.SelectGiftsBottomSheet;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PaymentFormActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ProxySettingsActivity;
import org.telegram.ui.SelectStoriesBottomSheet;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.Stars.SellGiftEnterPriceSheet;
import org.telegram.ui.Stories.PeerStoriesView;
import org.telegram.ui.Stories.StoryCaptionView;
import org.telegram.ui.Stories.recorder.PaintView;
import org.telegram.ui.iv.RichEditor;

public final /* synthetic */ class v84 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ v84(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        CharSequence coerceToText;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                we4 we4Var = (we4) obj;
                BottomSheet bottomSheet = ((BottomSheet[]) obj2)[0];
                if (bottomSheet != null) {
                    bottomSheet.dismiss();
                }
                we4Var.presentFragment(new j84());
                break;
            case 1:
                Context context = (Context) obj2;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) obj;
                String str = null;
                try {
                    ClipboardManager clipboardManager = (ClipboardManager) context.getSystemService("clipboard");
                    ClipData primaryClip = clipboardManager == null ? null : clipboardManager.getPrimaryClip();
                    if (primaryClip != null && primaryClip.getItemCount() != 0 && (coerceToText = primaryClip.getItemAt(0).coerceToText(context)) != null) {
                        str = coerceToText.toString().trim();
                    }
                } catch (Throwable unused) {
                }
                if (!TextUtils.isEmpty(str)) {
                    editTextBoldCursor.setText(str);
                    editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
                    view.setVisibility(8);
                    break;
                }
                break;
            case 2:
                PaintView.F0((PaintView) obj2, (LocationView) obj, view);
                break;
            case 3:
                PaintView.c0((PaintView) obj2, (LinkView) obj, view);
                break;
            case 4:
                PaintView.q0((PaintView) obj2, (PhotoView) obj, view);
                break;
            case 5:
                ((PasscodeActivity) obj2).opex_lambda$createView$10((AtomicBoolean) obj, view);
                break;
            case 6:
                ((PaymentFormActivity) obj2).opex_lambda$createView$23((String) obj, view);
                break;
            case 7:
                PeerStoriesView.T((PeerStoriesView) obj2, (BottomSheet) obj, view);
                break;
            case 8:
                PeerStoriesView.q0((PeerStoriesView) obj2, (StoryCaptionView.Panel) obj, view);
                break;
            case 9:
                PhonebookShareAlert.n0((PhonebookShareAlert) obj2, (Theme.ResourcesProvider) obj, view);
                break;
            case 10:
                ((PhotoViewer) obj2).opex_lambda$openAdsMenu$163((ItemOptions) obj, view);
                break;
            case 11:
                ((PhotoViewer) obj2).opex_lambda$setParentActivity$74((Activity) obj, view);
                break;
            case 12:
                PollAddOptionFieldLayout.c((PollAddOptionFieldLayout) obj2, (BaseFragment) obj, view);
                break;
            case PushListenerController.PUSH_TYPE_HUAWEI /* 13 */:
                ((ItemOptions) obj2).openSwipeback((ItemOptions) obj);
                break;
            case 14:
                ((PrivacySettingsActivity) obj2).opex_lambda$createView$6((AlertDialog.Builder) obj, view);
                break;
            case 15:
                PrivateVideoPreviewDialog.a((PrivateVideoPreviewDialog) obj2, (RLottieDrawable) obj, view);
                break;
            case 16:
                ((ProfileActivity) obj2).opex_lambda$processOnClickOrPress$73((TL_fragment.TL_collectibleInfo) obj, view);
                break;
            case 17:
                ((ProfileActivity) obj2).opex_lambda$createView$38((TLRPC.Chat) obj, view);
                break;
            case 18:
                ProximitySheet.b((ProximitySheet) obj2, (ProximitySheet.onRadiusPickerChange) obj, view);
                break;
            case 19:
                ((ProxySettingsActivity) obj2).opex_lambda$createView$4((Context) obj, view);
                break;
            case 20:
                QRCodeBottomSheet.k0((QRCodeBottomSheet) obj2, (Context) obj, view);
                break;
            case 21:
                QRCodeBottomSheet.l0((String) obj2, (Context) obj, view);
                break;
            case 22:
                ReassignBoostBottomSheet.l0((ReassignBoostBottomSheet) obj2, (TLRPC.Chat) obj, view);
                break;
            case 23:
                ResaleGiftsFragment.i((ResaleGiftsFragment) obj2, (ResaleGiftsFragment.BalancePill) obj, view);
                break;
            case 24:
                ResaleGiftsFragment.SelectGiftSheet.p0((ResaleGiftsFragment.SelectGiftSheet) obj2, (ResaleGiftsFragment.SelectGiftSheet.State) obj, view);
                break;
            case 25:
                RichEditor.d0((RichEditor) obj2, (Context) obj, view);
                break;
            case 26:
                SelectGiftsBottomSheet.m0((SelectGiftsBottomSheet) obj2, (Utilities.Callback) obj, view);
                break;
            case 27:
                ((SelectStoriesBottomSheet) obj2).opex_lambda$new$0((Utilities.Callback) obj, view);
                break;
            case 28:
                SellGiftEnterPriceSheet.m0((SellGiftEnterPriceSheet) obj2, (Utilities.Callback) obj, view);
                break;
            default:
                ((SessionsActivity) obj2).opex_lambda$createView$2((AlertDialog.Builder) obj, view);
                break;
        }
    }
}
