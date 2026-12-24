package org.telegram.ui.Opexgram;

import android.content.Context;
import android.widget.LinearLayout;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.AccountInstance;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.VoIPPreNotificationService;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestTimeDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.ActionBarMenuSubItem;
import org.telegram.ui.Components.ItemOptions;
import org.telegram.ui.Wallet.GramWallet;
import org.telegram.ui.Wallet.WalletActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.utils.proxy.ProxySettings;
import org.telegram.utils.proxy.WebProxyConnectionTester;
import org.telegram.utils.twidget.WidgetStressRunner;

/* loaded from: classes4.dex */
public final /* synthetic */ class ky6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ky6(AccountInstance accountInstance, VoIPService voIPService, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 2;
        this.d = voIPService;
        this.c = tLObject;
        this.e = accountInstance;
        this.b = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.b;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                VoIPPreNotificationService.lambda$acknowledge$2((TLObject) obj4, (TLRPC.TL_error) obj3, (Context) obj2, (Runnable) obj);
                break;
            case 1:
                ((VoIPService) obj2).lambda$startGroupCheckShortpoll$66((TLRPC.TL_error) obj3, (TLObject) obj4, (TL_phone.checkGroupCall) obj);
                break;
            case 2:
                ((VoIPService) obj2).lambda$startConferenceGroupCall$34((TLObject) obj4, (AccountInstance) obj, (TLRPC.TL_error) obj3);
                break;
            case 3:
                ((VoIPService) obj2).lambda$startOutgoingCall$9((TLRPC.TL_error) obj3, (TLObject) obj4, (byte[]) obj);
                break;
            case 4:
                ((VoIPService) obj3).lambda$startConferenceGroupCall$47((TLObject) obj4, (TL_phone.PhoneCall) obj2, (TL_phone.exportGroupCallInvite) obj);
                break;
            case 5:
                ((WalletActivity) obj4).lambda$createView$6((LinearLayout) obj3, (GramWallet) obj2, (ItemOptions) obj);
                break;
            case 6:
                WalletActivity.lambda$createView$8((GramWallet) obj4, (boolean[]) obj3, (ActionBarMenuSubItem) obj2, (ky6) obj);
                break;
            case 7:
                ((WalletEngine2) obj4).lambda$signMessage$13((Utilities.Callback2) obj3, (String) obj2, (String) obj);
                break;
            case 8:
                ((WalletEngine2) obj4).lambda$decryptTransactionComment$48((String) obj3, (byte[]) obj2, (Utilities.Callback2) obj);
                break;
            case 9:
                ((WalletEngine2) obj4).lambda$prepareRotateKey$38((byte[]) obj3, (String) obj2, (Utilities.Callback4) obj);
                break;
            case 10:
                WalletEngine2.lambda$emulateSend$18((AtomicBoolean) obj4, (Utilities.Callback2) obj3, (TL_wallet.walletTransaction) obj2, (String) obj);
                break;
            case 11:
                ((WebProxyConnectionTester) obj4).lambda$checkProxy$0((WebProxyConnectionTester.TestImplementation) obj3, (ProxySettings) obj2, (RequestTimeDelegate) obj);
                break;
            default:
                WidgetStressRunner.lambda$ui$5((Object[]) obj4, (Callable) obj3, (Exception[]) obj2, (CountDownLatch) obj);
                break;
        }
    }

    public /* synthetic */ ky6(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ ky6(VoIPService voIPService, TLObject tLObject, TL_phone.PhoneCall phoneCall, TL_phone.exportGroupCallInvite exportgroupcallinvite) {
        this.a = (byte) 4;
        this.b = voIPService;
        this.c = tLObject;
        this.d = phoneCall;
        this.e = exportgroupcallinvite;
    }

    public /* synthetic */ ky6(VoIPService voIPService, TLRPC.TL_error tL_error, TLObject tLObject, Object obj, byte b) {
        this.a = b;
        this.d = voIPService;
        this.b = tL_error;
        this.c = tLObject;
        this.e = obj;
    }
}
