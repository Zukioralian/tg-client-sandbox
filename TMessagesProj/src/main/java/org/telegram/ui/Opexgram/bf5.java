package org.telegram.ui.Opexgram;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.view.View;
import androidx.car.app.navigation.model.Maneuver;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.SendMessagesHelper;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.utils.tlutils.AmountUtils.Amount;
import org.telegram.messenger.utils.tlutils.AmountUtils.Currency;
import org.telegram.messenger.voip.VoIPDebugToSend;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.Components.Paint.Views.StoryLinkPreviewDialog;
import org.telegram.ui.Components.ScrimOptions;
import org.telegram.ui.Components.SharedMediaLayout;
import org.telegram.ui.Components.voip.PipEglRenderer;
import org.telegram.ui.Components.voip.RtmpStreamPipContent;
import org.telegram.ui.Gifts.GiftRecipientSheet;
import org.telegram.ui.Gifts.SendGiftSheet;
import org.telegram.ui.SecretVoicePlayer;
import org.telegram.ui.SettingsActivity;
import org.telegram.ui.Stars.SellGiftEnterPriceSheet;
import org.telegram.ui.Stars.StarGiftSheet;
import org.telegram.ui.Stars.StarsIntroActivity;
import org.telegram.ui.Stories.StoriesController;
import org.telegram.ui.Stories.recorder.StoryEntry;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.Wallet.GramWallet;
import org.telegram.ui.Wallet.WalletActivity;
import org.telegram.ui.Wallet.WalletImportFragment;
import org.telegram.ui.Wallet.WalletKeysBackupFragment;
import org.telegram.ui.Wallet.WalletSendSelectSender;
import org.telegram.ui.Wallet.WalletTonConnectSessionsFragment;
import org.telegram.ui.iv.MathSpan;
import org.telegram.ui.iv.RichEditText;
import org.telegram.ui.iv.RichEditor;
import org.telegram.ui.iv.RichEditorListView;
import org.telegram.ui.web.BrowserHistory;
import org.telegram.ui.web.HistoryFragment;
import org.telegram.ui.web.WebBrowserSettings;

/* loaded from: classes4.dex */
public final /* synthetic */ class bf5 implements Utilities.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ bf5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // org.telegram.messenger.Utilities.Callback
    public final void run(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((RichEditText) obj3).lambda$openMathEditor$4((MathSpan) obj2, (String) obj);
                break;
            case 1:
                ((RichEditor) obj3).lambda$createView$29((TL_iv.pageBlockMath) obj2, (String) obj);
                break;
            case 2:
                ((RichEditorListView) obj3).lambda$openMathEditor$19((TL_iv.pageBlockMath) obj2, (String) obj);
                break;
            case 3:
                ((RtmpStreamPipContent) obj3).lambda$closeFloatingForSheet$0((PipEglRenderer) obj2, (SurfaceTexture) obj);
                break;
            case 4:
                ((gk5) obj3).n0((String) obj2, (Integer) obj);
                break;
            case 5:
                ScrimOptions.lambda$makeGlobalBlurBitmaps$8((View) obj3, (Utilities.Callback2) obj2, (Bitmap) obj);
                break;
            case 6:
                ((SecretVoicePlayer) obj3).lambda$prepareBlur$2((View) obj2, (Bitmap) obj);
                break;
            case 7:
                ((SendGiftSheet) obj3).lambda$buyPremiumTier$13((TLRPC.User) obj2, (Void) obj);
                break;
            case 8:
                ((SendMessagesHelper) obj3).lambda$sendMessage$51((SendMessagesHelper.SendMessageParams) obj2, (Long) obj);
                break;
            case 9:
                ((SettingsActivity) obj3).lambda$onClick$15((TLRPC.TL_attachMenuBot) obj2, (Boolean) obj);
                break;
            case 10:
                ((SharedMediaLayout) obj3).lambda$onItemLongClick$52((TL_stories.StoryItem) obj2, (StoriesController.StoryAlbum) obj);
                break;
            case 11:
                SharedMediaLayout.lambda$new$10((MessagesController) obj3, (bn2) obj2, (Boolean) obj);
                break;
            case 12:
                ((StarGiftSheet) obj3).lambda$show$131((AlertDialog) obj2, (TL_stars.SavedStarGift) obj);
                break;
            case 13:
                ((StarGiftSheet) obj3).lambda$openAsLearnMore$112((String) obj2, (TL_stars.starGiftUpgradePreview) obj);
                break;
            case 14:
                ((StarGiftSheet) obj3).lambda$openWalletTransfer$175((GiftRecipientSheet[]) obj2, (Long) obj);
                break;
            case 15:
                ((StarGiftSheet.ResaleBuyTransferAlert) obj3).lambda$onUpdateCurrency$4((AmountUtils.Currency) obj2, (TLRPC.TL_payments_paymentFormStarGift) obj);
                break;
            case 16:
                StarsIntroActivity.lambda$showGiftResellPriceSheet$104((Utilities.Callback2) obj3, (SellGiftEnterPriceSheet[]) obj2, (AmountUtils.Amount) obj);
                break;
            case 17:
                ((StoryEntry) obj3).lambda$setupGradient$8((Runnable) obj2, (int[]) obj);
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                ((StoryLinkPreviewDialog) obj3).lambda$prepareBlur$5((View) obj2, (Bitmap) obj);
                break;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                ((ThemeActivity) obj3).lambda$createView$6((AtomicReference) obj2, (Boolean) obj);
                break;
            case 20:
                ((ThemeActivity) obj3).lambda$createView$9((Runnable) obj2, (Boolean) obj);
                break;
            case 21:
                ((VoIPDebugToSend) obj3).lambda$done$0((TL_phone.saveCallDebug) obj2, (TLRPC.InputFile) obj);
                break;
            case 22:
                ((WalletActivity) obj3).lambda$createView$32((GramWallet) obj2, (String) obj);
                break;
            case 23:
                ((WalletImportFragment) obj3).lambda$onImportPressed$7((GramWallet) obj2, (String) obj);
                break;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                ((WalletKeysBackupFragment) obj3).lambda$onClick$24((BaseFragment) obj2, (String) obj);
                break;
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                ((WalletKeysBackupFragment) obj3).lambda$onClick$30((Utilities.Callback) obj2, (String) obj);
                break;
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                ((WalletKeysBackupFragment) obj3).lambda$onClick$28((tx6) obj2, (String) obj);
                break;
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                ((WalletSendSelectSender) obj3).lambda$selectRecipient$0((Utilities.Callback) obj2, (String) obj);
                break;
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                ((WalletTonConnectSessionsFragment) obj3).lambda$onClick$0((TL_wallet.tonConnectSession) obj2, (Utilities.Callback) obj);
                break;
            default:
                ((WebBrowserSettings) obj3).lambda$onClick$6((HistoryFragment[]) obj2, (BrowserHistory.Entry) obj);
                break;
        }
    }
}
