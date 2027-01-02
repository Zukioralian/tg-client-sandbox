package org.telegram.ui.Opexgram;

import android.content.Context;
import android.os.Bundle;
import android.text.style.CharacterStyle;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.android.billingclient.api.Purchase;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.SecretChatHelper;
import org.telegram.messenger.SendMessagesHelper;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.browser.Browser;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.*;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.BottomSheet;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.CallLogActivity;
import org.telegram.ui.Cells.ChatMessageCell;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.BulletinFactory;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.LinkSpanDrawable;
import org.telegram.ui.Components.MessagePrivateSeenView;
import org.telegram.ui.Components.StickersAlert;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.LoginActivity;
import org.telegram.ui.NewsLinks;
import org.telegram.ui.SelectChatUserSheet;
import org.telegram.ui.Stars.StarsController;
import org.telegram.ui.Stories.recorder.ButtonWithCounterView;
import org.telegram.ui.Stories.recorder.Weather;
import org.telegram.ui.TwoStepVerificationActivity;

/* loaded from: classes3.dex */
public final /* synthetic */ class w70 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ w70(Context context, Theme.ResourcesProvider resourcesProvider, ButtonWithCounterView buttonWithCounterView, BottomSheet bottomSheet, Runnable runnable) {
        this.a = (byte) 5;
        this.b = context;
        this.f = resourcesProvider;
        this.c = buttonWithCounterView;
        this.e = bottomSheet;
        this.d = runnable;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        Object obj5 = this.b;
        switch (b) {
            case 0:
                CallLogActivity.opex_lambda$showCallLinkSheet$22((String[]) obj5, (FrameLayout) obj4, (LinkSpanDrawable.LinksTextView) obj3, (BottomSheet) obj2, (Theme.ResourcesProvider) obj, tLObject, tL_error);
                break;
            case 1:
                ((ChatActivity) obj5).opex_lambda$didLongPressCard$478((Browser.Progress) obj4, (ChatMessageCell) obj3, (String) obj2, (CharacterStyle) obj, tLObject, tL_error);
                break;
            case 2:
                ((ChatActivity) obj5).opex_lambda$didLongPressUsername$489((TLObject) obj4, (ig0) obj3, (String) obj2, (Browser.Progress) obj, tLObject, tL_error);
                break;
            case 3:
                ((LaunchActivity) obj5).opex_lambda$handleIntent$12((AlertDialog) obj4, (String) obj3, (Bundle) obj2, (TLMethod_account_sendConfirmPhoneCode) obj, tLObject, tL_error);
                break;
            case 4:
                ((LoginActivity.LoginPayView) obj5).opex_lambda$setParams$22((TLGen_InputStorePaymentPurpose_inputStorePaymentAuthCode) obj4, (Purchase) obj3, (TLMethod_payments_canPurchaseStore) obj2, (Runnable) obj, tLObject, tL_error);
                break;
            case 5:
                MessagePrivateSeenView.opex_lambda$showSheet$6((Context) obj5, (Theme.ResourcesProvider) obj, (ButtonWithCounterView) obj4, (BottomSheet) obj2, (Runnable) obj3, tLObject, tL_error);
                break;
            case 6:
                ((MessagesController) obj5).opex_lambda$didReceivedNotification$57((TLRPC.TL_theme) obj4, (Theme.ThemeInfo) obj3, (TLGen_InputThemeSettings) obj2, (Theme.ThemeAccent) obj, tLObject, tL_error);
                break;
            case 7:
                ((MessagesController) obj5).opex_lambda$checkCanOpenChat$476((AlertDialog) obj4, (Browser.Progress) obj3, (BaseFragment) obj2, (Bundle) obj, tLObject, tL_error);
                break;
            case 8:
                ((NewsLinks) obj5).opex_lambda$showCardMenu$34((Browser.Progress) obj4, (LinkSpanDrawable.LinksTextView) obj3, (String) obj2, (CharacterStyle) obj, tLObject, tL_error);
                break;
            case 9:
                ((SecretChatHelper) obj5).opex_lambda$startSecretChat$28((Context) obj4, (AlertDialog) obj3, (byte[]) obj2, (TLGen_User) obj, tLObject, tL_error);
                break;
            case 10:
                ((SelectChatUserSheet) obj5).opex_lambda$initTransfer$13((TLGen_InputCheckPasswordSRP) obj4, (TLGen_User) obj3, (TwoStepVerificationActivity) obj2, (TLMethod_channels_editCreator_layer222) obj, tLObject, tL_error);
                break;
            case 11:
                ((SendMessagesHelper) obj5).opex_lambda$performSendDelayedMessage$59((TLRPC.InputMedia) obj4, (SendMessagesHelper.DelayedMessage) obj3, (String) obj2, (MessageObject) obj, tLObject, tL_error);
                break;
            case 12:
                StarsController.a1((StarsController) obj5, (MessageObject) obj4, (TLGen_InputInvoice) obj3, (Utilities.Callback) obj2, (BulletinFactory) obj, tLObject, tL_error);
                break;
            case 13:
                ((StickersAlert) obj5).opex_lambda$showNameEnterAlert$42((EditTextBoldCursor) obj4, (TextView) obj3, (TextView) obj2, (int[]) obj, tLObject, tL_error);
                break;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public /* synthetic */ w70(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }
}
