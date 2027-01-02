package org.telegram.ui.Opexgram;
import android.content.Context;
import android.graphics.Bitmap;
import android.widget.TextView;
import androidx.car.app.navigation.model.Maneuver;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.BaseController;
import org.telegram.messenger.FactCheckController;
import org.telegram.messenger.MediaDataController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.MessagesStorage;
import org.telegram.messenger.SendMessagesHelper;
import org.telegram.messenger.UnconfirmedAuthController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.browser.Browser;
import org.telegram.messenger.camera.CameraController;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.*;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Business.BusinessLinksController;
import org.telegram.ui.ChannelMonetizationLayout;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.BlurringShader;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.EditTextCaption;
import org.telegram.ui.Components.StickersAlert;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.PaymentFormActivity;
import org.telegram.ui.Stories.recorder.StoryEntry;
import org.telegram.ui.Stories.recorder.StoryRecorder;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.TwoStepVerificationSetupActivity;
import org.telegram.ui.iv.RichEditorListView;
import org.telegram.ui.iv.RichInlineButtonEditor;

public final /* synthetic */ class my implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ my(String str, MediaDataController mediaDataController, TLObject tLObject, TLRPC.TL_error tL_error, boolean z) {
        this.a = (byte) 8;
        this.c = mediaDataController;
        this.e = tL_error;
        this.f = tLObject;
        this.d = str;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.f;
        boolean z = this.b;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                BlurringShader.ThumbBlurer.a((BlurringShader.ThumbBlurer) obj4, (String) obj3, (Bitmap) obj2, z, (Bitmap) obj);
                break;
            case 1:
                BusinessLinksController.j((BusinessLinksController) obj4, (ArrayList) obj3, (ArrayList) obj2, (ArrayList) obj, z);
                break;
            case 2:
                CameraController.q((CameraController) obj4, (CameraController.ICameraView) obj3, (File) obj2, z, (Runnable) obj);
                break;
            case 3:
                TLObject tLObject = (TLObject) obj2;
                ChannelMonetizationLayout.n0(tLObject, (TLRPC.TL_error) obj3, (ChannelMonetizationLayout) obj4, (TwoStepVerificationActivity) obj, z);
                break;
            case 4:
                ChatActivity.m1((ChatActivity) obj4, (Browser.Progress) obj3, (TLObject) obj2, (Utilities.Callback2) obj, z);
                break;
            case 5:
                DictationAsr.w((boolean[]) obj4, (DictationAsr.FileListener) obj2, (String) obj3, (int[]) obj, z);
                break;
            case 6:
                EditTextCaption.x((EditTextCaption) obj4, z, (EditTextBoldCursor) obj2, (String) obj3, (TextView) obj);
                break;
            case 7:
                ((FactCheckController) obj4).opex_lambda$applyFactCheck$15((TLObject) obj3, (TLRPC.TL_textWithEntities) obj2, z, (AlertDialog) obj);
                break;
            case 8:
                MediaDataController.I((String) obj3, (MediaDataController) obj4, (TLObject) obj, (TLRPC.TL_error) obj2, z);
                break;
            case 9:
                ((MessagesController) obj4).opex_lambda$setParticipantBannedRole$102((TLRPC.TL_error) obj3, (BaseFragment) obj2, (TLMethod_channels_editBanned) obj, z);
                break;
            case 10:
                ((MessagesStorage) obj4).opex_lambda$replaceMessageIfExists$255((TLRPC.Message) obj3, z, (ArrayList) obj2, (ArrayList) obj);
                break;
            case 11:
                ((MessagesStorage) obj4).opex_lambda$putChannelViews$212((m33) obj3, (m33) obj2, (m33) obj, z);
                break;
            case 12:
                PaymentFormActivity.z0((PaymentFormActivity) obj4, z, (String) obj3, (String) obj2, (TLMethod_account_updatePasswordSettings) obj);
                break;
            case 13:
                TLObject tLObject2 = (TLObject) obj;
                String str = (String) obj3;
                PaymentFormActivity.G(str, tLObject2, (TLRPC.TL_error) obj2, (PaymentFormActivity) obj4, z);
                break;
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                RichInlineButtonEditor.t((BaseFragment) obj4, (Context) obj3, (Theme.ResourcesProvider) obj2, (RichEditorListView.BlockButtonEdit) obj, z);
                break;
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                ((SendMessagesHelper) obj4).opex_lambda$performSendMessageRequest$85((TLRPC.Message) obj3, z, (TLObject) obj2, (SendMessagesHelper.DelayedMessage) obj);
                break;
            case 16:
                ((SendMessagesHelper) obj4).opex_lambda$sendEditRichMessageRequest$26((TLMethod_messages_editMessage) obj3, (MessageObject) obj2, (BaseFragment) obj, z);
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                StickersAlert.q0((BaseFragment) obj4, (TLRPC.TL_messages_stickerSet) obj3, (TLRPC.Document) obj2, (ChatActivity) obj, z);
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                StoryRecorder.e0((StoryRecorder) obj4, (Bitmap) obj2, z, (File) obj3, (StoryEntry) obj);
                break;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                TwoStepVerificationSetupActivity.Y((TwoStepVerificationSetupActivity) obj4, (TLObject) obj2, z, (String) obj3, (TLGen_account_PasswordInputSettings) obj);
                break;
            default:
                ((UnconfirmedAuthController) obj4).opex_lambda$updateList$7((boolean[]) obj3, (ArrayList) obj2, z, (Utilities.Callback) obj);
                break;
        }
    }

    public /* synthetic */ my(Object obj, Object obj2, Object obj3, boolean z, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
        this.f = obj4;
    }

    public /* synthetic */ my(Object obj, Object obj2, boolean z, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.e = obj2;
        this.b = z;
        this.d = obj3;
        this.f = obj4;
    }

    public /* synthetic */ my(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = z;
    }

    public /* synthetic */ my(String str, TLObject tLObject, TLRPC.TL_error tL_error, PaymentFormActivity paymentFormActivity, boolean z) {
        this.a = (byte) 13;
        this.c = paymentFormActivity;
        this.e = tL_error;
        this.b = z;
        this.f = tLObject;
        this.d = str;
    }

    public /* synthetic */ my(BaseController baseController, TLRPC.Message message, boolean z, Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = baseController;
        this.d = message;
        this.b = z;
        this.e = obj;
        this.f = obj2;
    }

    public /* synthetic */ my(EditTextCaption editTextCaption, boolean z, EditTextBoldCursor editTextBoldCursor, String str, TextView textView) {
        this.a = (byte) 6;
        this.c = editTextCaption;
        this.b = z;
        this.e = editTextBoldCursor;
        this.d = str;
        this.f = textView;
    }

    public /* synthetic */ my(PaymentFormActivity paymentFormActivity, boolean z, String str, String str2, TLMethod_account_updatePasswordSettings updatepasswordsettings) {
        this.a = (byte) 12;
        this.c = paymentFormActivity;
        this.b = z;
        this.d = str;
        this.e = str2;
        this.f = updatepasswordsettings;
    }

    public /* synthetic */ my(boolean[] zArr, DictationAsr.FileListener fileListener, String str, int[] iArr, boolean z) {
        this.a = (byte) 5;
        this.c = zArr;
        this.e = fileListener;
        this.d = str;
        this.f = iArr;
        this.b = z;
    }
}
