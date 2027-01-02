package org.telegram.ui.Opexgram;

import java.util.ArrayList;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.LoginActivity;
import org.telegram.ui.Stars.StarsController;

/* loaded from: /home/loth/projects/opexgram-foss/work/scratch/dex/classes3.dex */
public final /* synthetic */ class yr2 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object p;

    public /* synthetic */ yr2(int i, k15 k15Var, n15 n15Var, String str, TLObject tLObject, TLRPC.TL_error tL_error, TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode, TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore, LoginActivity.LoginPayView loginPayView) {
        this.b = loginPayView;
        this.d = tLObject;
        this.f = tL_error;
        this.c = k15Var;
        this.e = i;
        this.h = n15Var;
        this.l = tL_inputStorePaymentAuthCode;
        this.n = str;
        this.p = tL_payments_canPurchaseStore;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.p;
        Object obj2 = this.n;
        Object obj3 = this.l;
        Object obj4 = this.h;
        Object obj5 = this.c;
        Object obj6 = this.f;
        Object obj7 = this.d;
        Object obj8 = this.b;
        switch (b) {
            case 0:
                ((LaunchActivity) obj8).lambda$runLinkRequest$111((TLObject) obj7, (int[]) obj6, this.e, (Runnable) obj5, (Integer) obj4, (Integer) obj3, (Long) obj, (Integer) obj2);
                break;
            case 1:
                ((LaunchActivity) obj8).lambda$runLinkRequest$97((Runnable) obj5, (TLObject) obj7, this.e, (TL_account.authorizationForm) obj6, (TL_account.getAuthorizationForm) obj4, (String) obj3, (String) obj2, (String) obj);
                break;
            case 2:
                ((LoginActivity.LoginPayView) obj8).lambda$setParams$26((TLObject) obj7, (TLRPC.TL_error) obj6, (k15) obj5, this.e, (n15) obj4, (TLRPC.TL_inputStorePaymentAuthCode) obj3, (String) obj2, (TLRPC.TL_payments_canPurchaseStore) obj);
                break;
            case 3:
                MessagesController.R4((MessagesController) obj8, (TLRPC.messages_Dialogs) obj7, (ArrayList) obj6, (TLRPC.messages_Dialogs) obj4, this.e, (ArrayList) obj3, (ArrayList) obj2, (ArrayList) obj, (Runnable) obj5);
                break;
            default:
                StarsController.W1((StarsController) obj8, (boolean[]) obj7, (MessageObject) obj6, (TLRPC.InputInvoice) obj5, (TLRPC.TL_payments_paymentFormStars) obj4, (boolean[]) obj3, this.e, (Utilities.Callback) obj2, (Utilities.Callback) obj);
                break;
        }
    }

    public /* synthetic */ yr2(MessagesController messagesController, TLRPC.messages_Dialogs messages_dialogs, ArrayList arrayList, TLRPC.messages_Dialogs messages_dialogs2, int i, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, Runnable runnable) {
        this.b = messagesController;
        this.d = messages_dialogs;
        this.f = arrayList;
        this.h = messages_dialogs2;
        this.e = i;
        this.l = arrayList2;
        this.n = arrayList3;
        this.p = arrayList4;
        this.c = runnable;
    }

    public /* synthetic */ yr2(LaunchActivity launchActivity, Runnable runnable, TLObject tLObject, int i, TL_account.authorizationForm authorizationform, TL_account.getAuthorizationForm getauthorizationform, String str, String str2, String str3) {
        this.b = launchActivity;
        this.c = runnable;
        this.d = tLObject;
        this.e = i;
        this.f = authorizationform;
        this.h = getauthorizationform;
        this.l = str;
        this.n = str2;
        this.p = str3;
    }

    public /* synthetic */ yr2(LaunchActivity launchActivity, TLObject tLObject, int[] iArr, int i, Runnable runnable, Integer num, Integer num2, Long l, Integer num3) {
        this.b = launchActivity;
        this.d = tLObject;
        this.f = iArr;
        this.e = i;
        this.c = runnable;
        this.h = num;
        this.l = num2;
        this.p = l;
        this.n = num3;
    }

    public /* synthetic */ yr2(StarsController starsController, boolean[] zArr, MessageObject messageObject, TLRPC.InputInvoice inputInvoice, TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, boolean[] zArr2, int i, Utilities.Callback callback, Utilities.Callback callback2) {
        this.b = starsController;
        this.d = zArr;
        this.f = messageObject;
        this.c = inputInvoice;
        this.h = tL_payments_paymentFormStars;
        this.l = zArr2;
        this.e = i;
        this.n = callback;
        this.p = callback2;
    }
}
