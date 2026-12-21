package org.telegram.ui.Opexgram;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.os.PowerManager;
import android.text.SpannableString;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.VoipAudioManager;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.ActionBarMenuSubItem;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Stories.recorder.Weather;
import org.telegram.ui.VoiceLive.VoiceFieldOverlay;
import org.telegram.ui.VoiceLive.VoiceLiveController;
import org.telegram.ui.Wallet.GramWallet;
import org.telegram.ui.Wallet.GramWalletStorage;
import org.telegram.ui.Wallet.NewBottomSheet;
import org.telegram.ui.Wallet.WalletActivity;
import org.telegram.ui.Wallet.WalletChatSendTransition;
import org.telegram.ui.Wallet.WalletImportFragment;
import org.telegram.ui.Wallet.WalletKeysBackupFragment;
import org.telegram.ui.Wallet.WalletRecipientView;
import org.telegram.ui.Wallet.WalletSendTransition;
import org.telegram.ui.WebviewActivity;
import org.telegram.ui.WidgetConformanceActivity;
import org.telegram.ui.web.WebActionBar;
import org.telegram.ui.web.WebBrowserSettings;
import org.telegram.ui.web.WebInstantView;
import org.telegram.utils.proxy.WebProxyTransport;
import org.telegram.utils.twidget.WidgetAttackRunner;
import org.telegram.utils.twidget.WidgetBootRunner;
import org.webrtc.PeerConnectionFactory;

public final /* synthetic */ class pz6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ pz6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PowerManager.WakeLock wakeLock;
        switch (this.a) {
            case 0:
                ((VoiceLiveController) this.b).lambda$handOff$1((VoiceFieldOverlay) this.c);
                return;
            case 1:
                ((VoiceLiveController) this.b).lambda$startEditing$3((EditTextBoldCursor) this.c);
                return;
            case 2:
                ((VoiceLiveController) this.b).lambda$fieldRestyle$4((String) this.c);
                return;
            case 3:
                VoipAudioManager.c((AudioManager) this.b, (AudioDeviceInfo) this.c);
                return;
            case 4:
                VoipAudioManager.b((VoipAudioManager) this.b, (Utilities.Callback2) this.c);
                return;
            case 5:
                h07 h07Var = (h07) this.b;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
                by5 by5Var = (by5) h07Var.c;
                if (atomicBoolean.get()) {
                    new Thread(new pz6(by5Var, atomicBoolean, (byte) 6), "ExoPlayer:WakeLockManager").start();
                    return;
                }
                return;
            case 6:
                by5 by5Var2 = (by5) this.b;
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) this.c;
                synchronized (by5Var2) {
                    if (atomicBoolean2.get() && (wakeLock = (PowerManager.WakeLock) by5Var2.c) != null) {
                        wakeLock.release();
                    }
                }
                return;
            case 7:
                WalletActivity.lambda$openTransactionSheet$60((Utilities.Callback2) this.b, (TL_wallet.walletTransaction) this.c);
                return;
            case 8:
                WalletActivity.lambda$createTransactionSheetContent$63((TextView[]) this.b, (SpannableString[]) this.c);
                return;
            case 9:
                WalletActivity.lambda$createTransactionSheetContent$88((a17) this.b, (TL_wallet.walletTransaction[]) this.c);
                return;
            case 10:
                WalletActivity.lambda$createTransactionSheetContent$71((NewBottomSheet[]) this.b, (TLRPC.User) this.c);
                return;
            case 11:
                ((WalletChatSendTransition) this.b).lambda$finish$2((ViewGroup) this.c);
                return;
            case 12:
                ((Utilities.Callback) this.b).run((TL_wallet.walletTransaction) this.c);
                return;
            case 13:
                ((WalletImportFragment) this.b).lambda$onImportPressed$8((BaseFragment) this.c);
                return;
            case 14:
                ((WalletKeysBackupFragment) this.b).lambda$onClick$33((GramWalletStorage) this.c);
                return;
            case 15:
                ((WalletKeysBackupFragment) this.b).lambda$onClick$12((GramWallet) this.c);
                return;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                WalletRecipientView.lambda$new$0((AlertDialog[]) this.b, (Runnable) this.c);
                return;
            case 17:
                ((WalletSendTransition) this.b).lambda$finish$2((ViewGroup) this.c);
                return;
            case 18:
                Weather.lambda$fetch$8((int[]) this.b, (ConnectionsManager) this.c);
                return;
            case 19:
                ((WebActionBar) this.b).lambda$new$0((Integer) this.c);
                return;
            case 20:
                WebActionBar.lambda$new$2((ActionBarMenuSubItem) this.b, (WebInstantView.Loader) this.c);
                return;
            case 21:
                WebBrowserSettings.h((WebBrowserSettings) this.b, (String) this.c);
                return;
            case 22:
                WebInstantView.Loader.e((WebInstantView.Loader) this.b, (TLObject) this.c);
                return;
            case 23:
                WebInstantView.Loader.b((WebInstantView.Loader) this.b, (Runnable) this.c);
                return;
            case 24:
                ((WebProxyTransport) this.b).lambda$onWebMessage$3((String) this.c);
                return;
            case 25:
                ((WebProxyTransport) this.b).lambda$onWebMessage$4((byte[]) this.c);
                return;
            case 26:
                WebviewActivity.e((WebviewActivity) this.b, (TLObject) this.c);
                return;
            case 27:
                ((WidgetAttackRunner) this.b).lambda$line$5((String) this.c);
                return;
            case 28:
                ((WidgetBootRunner) this.b).lambda$line$2((String) this.c);
                return;
            default:
                ((WidgetConformanceActivity) this.b).lambda$start$5((Runnable) this.c);
                return;
        }
    }
}
