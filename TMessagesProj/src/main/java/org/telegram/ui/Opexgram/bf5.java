package org.telegram.ui.Opexgram;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.view.View;
import androidx.car.app.navigation.model.Maneuver;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.SendMessagesHelper;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.utils.tlutils.AmountUtils;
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
                RichEditText.C((RichEditText) obj3, (MathSpan) obj2, (String) obj);
                break;
            case 1:
                RichEditor.r((RichEditor) obj3, (TL_iv.pageBlockMath) obj2, (String) obj);
                break;
            case 2:
                RichEditorListView.Y0((RichEditorListView) obj3, (TL_iv.pageBlockMath) obj2, (String) obj);
                break;
            case 3:
                RtmpStreamPipContent.b((RtmpStreamPipContent) obj3, (PipEglRenderer) obj2, (SurfaceTexture) obj);
                break;
            case 4:
                ((gk5) obj3).n0((String) obj2, (Integer) obj);
                break;
            case 5:
                ScrimOptions.c((View) obj3, (Utilities.Callback2) obj2, (Bitmap) obj);
                break;
            case 6:
                SecretVoicePlayer.a((SecretVoicePlayer) obj3, (View) obj2, (Bitmap) obj);
                break;
            case 7:
                SendGiftSheet.H0((SendGiftSheet) obj3, (TLRPC.User) obj2, (Void) obj);
                break;
            case 8:
                SendMessagesHelper.q0((SendMessagesHelper) obj3, (SendMessagesHelper.SendMessageParams) obj2, (Long) obj);
                break;
            case 9:
                SettingsActivity.u((SettingsActivity) obj3, (TLRPC.TL_attachMenuBot) obj2, (Boolean) obj);
                break;
            case 10:
                SharedMediaLayout.p((SharedMediaLayout) obj3, (TL_stories.StoryItem) obj2, (StoriesController.StoryAlbum) obj);
                break;
            case 11:
                SharedMediaLayout.y0((MessagesController) obj3, (bn2) obj2, (Boolean) obj);
                break;
            case 12:
                StarGiftSheet.c1((StarGiftSheet) obj3, (AlertDialog) obj2, (TL_stars.SavedStarGift) obj);
                break;
            case 13:
                StarGiftSheet.j1((StarGiftSheet) obj3, (String) obj2, (TL_stars.starGiftUpgradePreview) obj);
                break;
            case 14:
                StarGiftSheet.n4((Long) obj, (StarGiftSheet) obj3, (GiftRecipientSheet[]) obj2);
                break;
            case 15:
                StarGiftSheet.ResaleBuyTransferAlert.b((StarGiftSheet.ResaleBuyTransferAlert) obj3, (AmountUtils.Currency) obj2, (TLRPC.TL_payments_paymentFormStarGift) obj);
                break;
            case 16:
                StarsIntroActivity.T0((Utilities.Callback2) obj3, (SellGiftEnterPriceSheet[]) obj2, (AmountUtils.Amount) obj);
                break;
            case 17:
                StoryEntry.m((StoryEntry) obj3, (Runnable) obj2, (int[]) obj);
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                StoryLinkPreviewDialog.a((StoryLinkPreviewDialog) obj3, (View) obj2, (Bitmap) obj);
                break;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                ThemeActivity.g((ThemeActivity) obj3, (AtomicReference) obj2, (Boolean) obj);
                break;
            case 20:
                ThemeActivity.s((ThemeActivity) obj3, (Runnable) obj2, (Boolean) obj);
                break;
            case 21:
                VoIPDebugToSend.a((VoIPDebugToSend) obj3, (TL_phone.saveCallDebug) obj2, (TLRPC.InputFile) obj);
                break;
            case 22:
                WalletActivity.I0((WalletActivity) obj3, (GramWallet) obj2, (String) obj);
                break;
            case 23:
                WalletImportFragment.g((WalletImportFragment) obj3, (GramWallet) obj2, (String) obj);
                break;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                WalletKeysBackupFragment.r((WalletKeysBackupFragment) obj3, (BaseFragment) obj2, (String) obj);
                break;
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                WalletKeysBackupFragment.B((WalletKeysBackupFragment) obj3, (Utilities.Callback) obj2, (String) obj);
                break;
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                WalletKeysBackupFragment.I((WalletKeysBackupFragment) obj3, (tx6) obj2, (String) obj);
                break;
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                WalletSendSelectSender.u((WalletSendSelectSender) obj3, (Utilities.Callback) obj2, (String) obj);
                break;
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                WalletTonConnectSessionsFragment.g((WalletTonConnectSessionsFragment) obj3, (TL_wallet.tonConnectSession) obj2, (Utilities.Callback) obj);
                break;
            default:
                WebBrowserSettings.g((WebBrowserSettings) obj3, (HistoryFragment[]) obj2, (BrowserHistory.Entry) obj);
                break;
        }
    }
}
