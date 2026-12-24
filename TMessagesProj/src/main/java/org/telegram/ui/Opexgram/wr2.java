package org.telegram.ui.Opexgram;

import android.graphics.Bitmap;
import android.opengl.GLSurfaceView;
import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.ViewGroup;
import androidx.car.app.navigation.model.Maneuver;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.LocationController;
import org.telegram.messenger.MediaDataController;
import org.telegram.messenger.MessagesStorage;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.LinkSpanDrawable;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.LinkManager;
import org.telegram.ui.LocationActivity;
import org.telegram.ui.LoginActivity;
import org.telegram.ui.ManageLinksActivity;
import org.telegram.ui.Stories.LivePlayer;

/* loaded from: classes3.dex */
public final /* synthetic */ class wr2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ wr2(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((LaunchActivity) obj3).lambda$runLinkRequest$101((Runnable) obj, (TLObject) obj2);
                break;
            case 1:
                ((LaunchActivity) obj3).lambda$didReceivedNotification$163((TLObject) obj2, (Theme.ThemeInfo) obj);
                break;
            case 2:
                ((LaunchActivity) obj3).lambda$runLinkRequest$99((Runnable) obj, (TLRPC.TL_error) obj2);
                break;
            case 3:
                ((LaunchActivity) obj3).lambda$openStories$187((int[]) obj, (long[]) obj2);
                break;
            case 4:
                ((LaunchActivity) obj3).lambda$didReceivedNotification$166((Theme.ThemeInfo) obj, (File) obj2);
                break;
            case 5:
                ((LaunchActivity) obj3).lambda$processAttachedMenuBotFromShortcut$127((TLRPC.User) obj, (Utilities.Callback) obj2);
                break;
            case 6:
                ((LinkManager) obj3).lambda$handleSettings$10((TLObject) obj2, (String) obj);
                break;
            case 7:
                ((LinkSpanDrawable.LinksTextView) obj3).lambda$onTouchEvent$0((LinkSpanDrawable) obj, (ClickableSpan) obj2);
                break;
            case 8:
                ((LivePlayer) obj3).lambda$poll2$9((TLObject) obj2, (TLRPC.TL_error) obj);
                break;
            case 9:
                LocaleController.lambda$applyRemoteLanguage$14((int[]) obj3, (int[]) obj2, (Runnable) obj);
                break;
            case 10:
                ((LocationActivity) obj3).lambda$onCheckGlScreenshot$46((Bitmap) obj, (GLSurfaceView) obj2);
                break;
            case 11:
                ((LocationActivity) obj3).lambda$onCheckGlScreenshot$45((ViewGroup) obj, (GLSurfaceView) obj2);
                break;
            case 12:
                ((LocationActivity) obj3).lambda$createView$10((AlertDialog[]) obj, (TLRPC.TL_messageMediaVenue) obj2);
                break;
            case 13:
                ((LocationController) obj3).lambda$addSharingLocation$11((LocationController.SharingLocationInfo) obj, (LocationController.SharingLocationInfo) obj2);
                break;
            case 14:
                ((LoginActivity) obj3).lambda$open$22((String) obj, (TLRPC.auth_SentCode) obj2);
                break;
            case 15:
                ((LoginActivity) obj3).lambda$resendCodeFromSafetyNet$18((Bundle) obj, (TLObject) obj2);
                break;
            case 16:
                ((LoginActivity.LoginActivityEmailCodeView) obj3).lambda$onNextPressed$18((TLObject) obj2, (Bundle) obj);
                break;
            case 17:
                ((LoginActivity.LoginActivityRegisterView) obj3).lambda$didUploadPhoto$13((TLRPC.PhotoSize) obj, (TLRPC.PhotoSize) obj2);
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                ((LoginActivity.LoginActivitySmsView) obj3).lambda$onNextPressed$28((TLRPC.TL_error) obj, (TL_account.confirmPhone) obj2);
                break;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                ((LoginActivity.LoginActivitySmsView) obj3).lambda$onNextPressed$24((TLRPC.TL_error) obj, (TLObject) obj2);
                break;
            case 20:
                ((LoginActivity.LoginActivitySmsView) obj3).lambda$new$2((Bundle) obj, (TLObject) obj2);
                break;
            case 21:
                ((LoginActivity.LoginPayView) obj3).lambda$poll$31((TLObject) obj2, (TLRPC.TL_error) obj);
                break;
            case 22:
                ((LoginActivity.LoginPayView) obj3).lambda$setParams$19((TLRPC.TL_inputStorePaymentAuthCode) obj, (TL_update.TL_updateSentPhoneCode) obj2);
                break;
            case 23:
                ((LoginActivity.PhoneView) obj3).lambda$new$13((TLObject) obj2, (HashMap) obj);
                break;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                ((ManageLinksActivity) obj3).lambda$deleteLink$13((TLRPC.TL_error) obj, (TLRPC.TL_chatInviteExported) obj2);
                break;
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                ((MediaDataController) obj3).lambda$processLoadedDiceStickers$88((String) obj, (TLRPC.TL_messages_stickerSet) obj2);
                break;
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                ((MediaDataController) obj3).lambda$verifyAnimatedStickerMessage$68((TLRPC.Message) obj, (String) obj2);
                break;
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                ((MediaDataController) obj3).lambda$processLoadedMedia$135((ArrayList) obj, (pb3) obj2);
                break;
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                ((MediaDataController) obj3).lambda$clearBotKeyboard$195((ArrayList) obj, (MessagesStorage.TopicKey) obj2);
                break;
            default:
                ((MediaDataController) obj3).lambda$saveToRingtones$205((TLObject) obj2, (TLRPC.Document) obj);
                break;
        }
    }

    public /* synthetic */ wr2(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
