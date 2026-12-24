package org.telegram.ui.Opexgram;

import android.graphics.Bitmap;
import android.webkit.WebView;
import java.io.File;
import org.telegram.messenger.ChatObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.WearAuthListenerService;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.messenger.voip.VoIPDebugToSend;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.messenger.voip.render.VoIPEglRenderer;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Components.ItemOptions;
import org.telegram.ui.Wallet.GramWallet;
import org.telegram.ui.Wallet.GramWalletTonConnect;
import org.telegram.ui.Wallet.NewBottomSheet;
import org.telegram.ui.Wallet.WalletActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.WalletKeysBackupFragment;
import org.telegram.ui.web.WebInstantView;
import org.telegram.utils.proxy.WebProxyTransport;
import org.webrtc.EglBase;

/* loaded from: classes4.dex */
public final /* synthetic */ class tx6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ tx6(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((VoIPDebugToSend) obj3).lambda$done$1((File) obj2, (TL_phone.saveCallDebug) obj);
                break;
            case 1:
                ((VoIPEglRenderer) obj3).lambda$init$0((EglBase.Context) obj2, (int[]) obj);
                break;
            case 2:
                ((VoIPService) obj3).lambda$startConferenceGroupCall$56((TLRPC.TL_error) obj2, (String) obj);
                break;
            case 3:
                ((VoIPService) obj3).lambda$onBroadcastStateChanged$17((ChatObject.Call) obj2, (NativeInstance) obj);
                break;
            case 4:
                WalletActivity.lambda$createView$7((ky6) obj3, (ItemOptions) obj2, (ItemOptions) obj);
                break;
            case 5:
                WalletActivity.lambda$createTransactionSheetContent$69((Utilities.Callback3) obj3, (NewBottomSheet[]) obj2, (TL_wallet.walletTransactionPeerUser) obj);
                break;
            case 6:
                WalletActivity.lambda$createTransactionSheetContent$73((NewBottomSheet[]) obj3, (TLRPC.User) obj2, (TL_wallet.walletTransactionPeerUser) obj);
                break;
            case 7:
                WalletActivity.lambda$createTransactionSheetContent$74((Utilities.Callback3) obj3, (NewBottomSheet[]) obj2, (TL_wallet.WalletTransactionPeer) obj);
                break;
            case 8:
                ((WalletEngine2) obj3).lambda$previewSignMessage$11((GramWalletTonConnect.Transaction) obj2, (Utilities.Callback) obj);
                break;
            case 9:
                ((Utilities.Callback2) obj3).run((Long) obj2, (String) obj);
                break;
            case 10:
                ((Utilities.Callback2) obj3).run((String) obj2, (String) obj);
                break;
            case 11:
                ((WalletEngine2) obj3).lambda$previewTonConnect$2((GramWalletTonConnect.Transaction) obj2, (Utilities.Callback2) obj);
                break;
            case 12:
                ((WalletKeysBackupFragment) obj3).lambda$onClick$18((GramWallet) obj2, (GramWallet.PreparedDisableBackup) obj);
                break;
            case 13:
                ((WalletKeysBackupFragment) obj3).lambda$onClick$27((Boolean) obj2, (GramWallet) obj);
                break;
            case 14:
                WearAuthListenerService.lambda$onMessageReceived$0((String) obj3, (String) obj2, (byte[]) obj);
                break;
            case 15:
                ((WebInstantView) obj3).lambda$loadPhotoInternal$3((WebInstantView.WebPhoto) obj2, (Bitmap) obj);
                break;
            default:
                ((WebProxyTransport) obj3).lambda$installBase64Bridge$5((WebView) obj2, (eo2) obj);
                break;
        }
    }
}
