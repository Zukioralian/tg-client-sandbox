package org.telegram.ui.Opexgram;

import android.app.Activity;
import android.widget.TextView;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.*;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.StickersAlert;
import org.telegram.ui.Stars.StarsController;
import org.telegram.ui.Stories.StoriesController;
import org.telegram.ui.Stories.recorder.Weather;
import org.telegram.ui.Wallet.GramWalletTonConnect;
import org.telegram.ui.Wallet.WalletEngine2;
import org.webrtc.VideoSource;

/* loaded from: classes4.dex */
public final /* synthetic */ class s16 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ s16(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        Object obj5 = this.c;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                StarsController.D0((kw) obj2, (Activity) obj, (List) obj5, (Utilities.Callback2) obj4, (TLGen_InputStorePaymentPurpose_inputStorePaymentStarsGiveaway) obj3, (StarsController) obj6);
                break;
            case 1:
                StarsController.t1((StarsController) obj6, (boolean[]) obj5, (MessageObject) obj4, (TLGen_InputInvoice) obj3, (TLGen_payments_PaymentForm_paymentFormStars) obj2, (Utilities.Callback) obj);
                break;
            case 2:
                StarsController.E0((StarsController) obj6, (Runnable) obj5, (MessageObject) obj4, (TLGen_InputInvoice) obj3, (TLGen_payments_PaymentForm_paymentFormStars) obj2, (Utilities.Callback) obj);
                break;
            case 3:
                StarsController.G1((Runnable) obj2, (MessageObject) obj4, (TLObject) obj5, (TLRPC.TL_error) obj, (TLGen_InputInvoice_inputInvoiceMessage) obj3, (StarsController) obj6);
                break;
            case 4:
                StarsController.GiftsCollections.f((Utilities.Callback) obj2, (TLObject) obj5, (TLRPC.TL_error) obj, (TLGen_StarGiftCollection) obj4, (StarsController.GiftsCollections) obj6, (StarsController.GiftsList) obj3);
                break;
            case 5:
                ((StickersAlert) obj6).opex_lambda$showNameEnterAlert$41((TLObject) obj5, (EditTextBoldCursor) obj4, (TextView) obj3, (TextView) obj2, (int[]) obj);
                break;
            case 6:
                StoriesController.StoriesList.j((StoriesController.StoriesList) obj6, (ArrayList) obj5, (ArrayList) obj4, (ArrayList) obj3, (ArrayList) obj2, (HashSet) obj);
                break;
            case 7:
                VideoSource.f((VideoSource) obj6, (VideoSource.AspectRatio) obj5, (Integer) obj4, (VideoSource.AspectRatio) obj3, (Integer) obj2, (Integer) obj);
                break;
            case 8:
                WalletEngine2.v((WalletEngine2) obj6, (byte[]) obj5, (GramWalletTonConnect.Transaction) obj3, (String) obj2, (GramWalletTonConnect.Transaction) obj, (Utilities.Callback2) obj4);
                break;
            case 9:
                WalletEngine2.e0((WalletEngine2) obj6, (String) obj5, (String) obj3, (String) obj2, (byte[]) obj, (Utilities.Callback2) obj4);
                break;
            default:
                Weather.g((int[]) obj6, (TLObject) obj5, (MessagesController) obj4, (TLGen_User[]) obj3, (Runnable) obj2, (Utilities.Callback) obj);
                break;
        }
    }

    public /* synthetic */ s16(WalletEngine2 walletEngine2, Serializable serializable, Object obj, String str, Object obj2, Utilities.Callback2 callback2, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = serializable;
        this.e = obj;
        this.f = str;
        this.h = obj2;
        this.d = callback2;
    }
}
