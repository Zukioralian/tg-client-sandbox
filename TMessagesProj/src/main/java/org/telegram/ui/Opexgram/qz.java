package org.telegram.ui.Opexgram;

import android.app.Activity;
import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.MessagesStorage;
import org.telegram.messenger.SecretChatHelper;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.browser.Browser;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.*;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.Components.Premium.boosts.BoostRepository;
import org.telegram.ui.NewsLinks;
import org.telegram.ui.Stars.StarsController;
import org.telegram.ui.UserInfoActivity;

/* loaded from: classes4.dex */
public final /* synthetic */ class qz implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ qz(n15 n15Var, kw kwVar, Utilities.Callback2 callback2, Activity activity, TLGen_InputStorePaymentPurpose inputStorePaymentPurpose, List list, byte b) {
        this.a = b;
        this.b = n15Var;
        this.d = kwVar;
        this.e = callback2;
        this.f = activity;
        this.g = inputStorePaymentPurpose;
        this.c = list;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.g;
        Object obj2 = this.f;
        Object obj3 = this.d;
        Object obj4 = this.c;
        Object obj5 = this.e;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                BoostRepository.opex_lambda$payGiveAwayByGoogle$23((Utilities.Callback) obj6, (List) obj4, (kw) obj3, (Utilities.Callback) obj5, (BaseFragment) obj2, (TLGen_InputStorePaymentPurpose_inputStorePaymentPremiumGiveaway) obj, tLObject, tL_error);
                break;
            case 1:
                BoostRepository.opex_lambda$payGiftCodeByGoogle$10((Utilities.Callback) obj6, (List) obj4, (kw) obj3, (Utilities.Callback) obj5, (BaseFragment) obj2, (TLGen_InputStorePaymentPurpose_inputStorePaymentPremiumGiftCode) obj, tLObject, tL_error);
                break;
            case 2:
                ((MessagesController) obj6).opex_lambda$convertToGigaGroup$284((Context) obj5, (AlertDialog) obj4, (MessagesStorage.BooleanCallback) obj3, (BaseFragment) obj2, (TLMethod_channels_convertToGigagroup) obj, tLObject, tL_error);
                break;
            case 3:
                ((NewsLinks) obj6).opex_lambda$showUsernameMenu$17((TLObject) obj5, (ig0) obj4, (String) obj3, (ConnectionsManager) obj2, (Browser.Progress) obj, tLObject, tL_error);
                break;
            case 4:
                ((SecretChatHelper) obj6).opex_lambda$performSendEncryptedRequest$7((TLRPC.DecryptedMessage) obj5, (TLRPC.EncryptedChat) obj4, (TLRPC.Message) obj3, (MessageObject) obj2, (String) obj, tLObject, tL_error);
                break;
            case 5:
                StarsController.opex_lambda$buyGift$47((n15) obj6, (kw) obj3, (Utilities.Callback2) obj5, (Activity) obj2, (TLGen_InputStorePaymentPurpose_inputStorePaymentStarsGift) obj, (List) obj4, tLObject, tL_error);
                break;
            case 6:
                StarsController.opex_lambda$buyGiveaway$60((n15) obj6, (kw) obj3, (Utilities.Callback2) obj5, (Activity) obj2, (TLGen_InputStorePaymentPurpose_inputStorePaymentStarsGiveaway) obj, (List) obj4, tLObject, tL_error);
                break;
            default:
                ((UserInfoActivity) obj6).opex_lambda$processDone$7((TLObject) obj5, (TLGen_Birthday) obj4, (TLGen_UserFull) obj3, (int[]) obj2, (ArrayList) obj, tLObject, tL_error);
                break;
        }
    }

    public /* synthetic */ qz(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.c = obj3;
        this.d = obj4;
        this.f = obj5;
        this.g = obj6;
    }

    public /* synthetic */ qz(Utilities.Callback callback, List list, kw kwVar, Utilities.Callback callback2, BaseFragment baseFragment, TLGen_InputStorePaymentPurpose inputStorePaymentPurpose, byte b) {
        this.a = b;
        this.b = callback;
        this.c = list;
        this.d = kwVar;
        this.e = callback2;
        this.f = baseFragment;
        this.g = inputStorePaymentPurpose;
    }
}
