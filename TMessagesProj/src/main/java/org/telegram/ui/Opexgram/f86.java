package org.telegram.ui.Opexgram;

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ChatObject;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.messenger.voip.broadcast.BroadcastListenerSession;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.Cells.CheckBoxCell;
import org.telegram.ui.Components.ChatThemeBottomSheet;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.ThemeSmallPreviewView;
import org.telegram.ui.Components.voip.VoIpSwitchLayout;
import org.telegram.ui.Stories.recorder.StoryPrivacyBottomSheet;
import org.telegram.ui.VoIPFragment;
import org.telegram.ui.Wallet.GramWallet;
import org.telegram.ui.Wallet.WalletKeysBackupFragment;
import org.telegram.ui.Wallet.WalletSendEnterAmount;

/* loaded from: classes4.dex */
public final /* synthetic */ class f86 implements AlertDialog.OnButtonClickListener, ImageReceiver.ImageReceiverDelegate, VoIpSwitchLayout.VoIpButtonView.OnBtnClickedListener, BroadcastListenerSession.Listener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ NotificationCenter.NotificationCenterDelegate b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ f86(NotificationCenter.NotificationCenterDelegate notificationCenterDelegate, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = notificationCenterDelegate;
        this.c = obj;
        this.d = obj2;
    }

    @Override // org.telegram.messenger.ImageReceiver.ImageReceiverDelegate
    public final void didSetImage(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        ((ThemeSmallPreviewView) this.b).opex_lambda$setItem$1((ChatThemeBottomSheet.ChatThemeItem) this.c, (TLRPC.WallPaper) this.d, imageReceiver, z, z2, z3);
    }

    @Override // org.telegram.messenger.ImageReceiver.ImageReceiverDelegate
    public final void didSetImageBitmap(int i, String str, Drawable drawable) {
    }

    @Override // org.telegram.messenger.ImageReceiver.ImageReceiverDelegate
    public final void onAnimationReady(ImageReceiver imageReceiver) {
    }

    @Override // org.telegram.ui.ActionBar.AlertDialog.OnButtonClickListener
    public final void onClick(AlertDialog alertDialog, int i) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        NotificationCenter.NotificationCenterDelegate notificationCenterDelegate = this.b;
        switch (b) {
            case 0:
                StoryPrivacyBottomSheet.m0((StoryPrivacyBottomSheet) notificationCenterDelegate, (StoryPrivacyBottomSheet.StoryPrivacy) obj2, (Runnable) obj, alertDialog, i);
                break;
            case 4:
                ((WalletKeysBackupFragment) notificationCenterDelegate).opex_lambda$onClick$25((Boolean) obj2, (GramWallet) obj, alertDialog, i);
                break;
            case 5:
                ((WalletKeysBackupFragment) notificationCenterDelegate).opex_lambda$onClick$17((GramWallet) obj2, (GramWallet.PreparedDisableBackup) obj, alertDialog, i);
                break;
            default:
                ((WalletSendEnterAmount) notificationCenterDelegate).opex_lambda$openAddCommentAlert$18((EditTextBoldCursor) obj2, (CheckBoxCell) obj, alertDialog, i);
                break;
        }
    }

    @Override // org.telegram.ui.Components.voip.VoIpSwitchLayout.VoIpButtonView.OnBtnClickedListener
    public final void onClicked(View view) {
        ((VoIPFragment) this.b).opex_lambda$setFrontalCameraAction$39((VoIPService) this.c, (VoIpSwitchLayout) this.d, view);
    }

    @Override // org.telegram.messenger.voip.broadcast.BroadcastListenerSession.Listener
    public final void onRejoinRequested() {
        ((VoIPService) this.b).opex_lambda$onBroadcastStateChanged$18((ChatObject.Call) this.c, (NativeInstance) this.d);
    }
}
