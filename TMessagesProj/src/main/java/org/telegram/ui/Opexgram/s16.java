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
import org.telegram.tgnet.tl.TL_stars;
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
                ((StarsController) obj6).lambda$buyGiveaway$61((List) obj5, (Utilities.Callback2) obj4, (TLRPC.TL_inputStorePaymentStarsGiveaway) obj3, (kw) obj2, (Activity) obj);
                break;
            case 1:
                ((StarsController) obj6).lambda$payAfterConfirmed$81((boolean[]) obj5, (MessageObject) obj4, (TLRPC.InputInvoice) obj3, (TLRPC.TL_payments_paymentFormStars) obj2, (Utilities.Callback) obj);
                break;
            case 2:
                ((StarsController) obj6).lambda$openPaymentForm$66((Runnable) obj5, (MessageObject) obj4, (TLRPC.InputInvoice) obj3, (TLRPC.TL_payments_paymentFormStars) obj2, (Utilities.Callback) obj);
                break;
            case 3:
                ((StarsController) obj6).lambda$pay$63((TLObject) obj5, (MessageObject) obj4, (TLRPC.TL_inputInvoiceMessage) obj3, (Runnable) obj2, (TLRPC.TL_error) obj);
                break;
            case 4:
                ((StarsController.GiftsCollections) obj6).lambda$createCollection$2((TLObject) obj5, (TL_stars.TL_starGiftCollection) obj4, (StarsController.GiftsList) obj3, (Utilities.Callback) obj2, (TLRPC.TL_error) obj);
                break;
            case 5:
                ((StickersAlert) obj6).lambda$showNameEnterAlert$41((TLObject) obj5, (EditTextBoldCursor) obj4, (TextView) obj3, (TextView) obj2, (int[]) obj);
                break;
            case 6:
                ((StoriesController.StoriesList) obj6).lambda$preloadCache$2((ArrayList) obj5, (ArrayList) obj4, (ArrayList) obj3, (ArrayList) obj2, (HashSet) obj);
                break;
            case 7:
                ((VideoSource) obj6).lambda$adaptOutputFormat$0((VideoSource.AspectRatio) obj5, (Integer) obj4, (VideoSource.AspectRatio) obj3, (Integer) obj2, (Integer) obj);
                break;
            case 8:
                ((WalletEngine2) obj6).lambda$prepareTonConnectTransferPair$8((byte[]) obj5, (GramWalletTonConnect.Transaction) obj3, (String) obj2, (GramWalletTonConnect.Transaction) obj, (Utilities.Callback2) obj4);
                break;
            case 9:
                ((WalletEngine2) obj6).lambda$prepareSendNFT$29((String) obj5, (String) obj3, (String) obj2, (byte[]) obj, (Utilities.Callback2) obj4);
                break;
            default:
                Weather.lambda$fetch$6((int[]) obj6, (TLObject) obj5, (MessagesController) obj4, (TLRPC.User[]) obj3, (Runnable) obj2, (Utilities.Callback) obj);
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
