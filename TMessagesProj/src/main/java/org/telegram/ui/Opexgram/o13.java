package org.telegram.ui.Opexgram;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.text.TextUtils;
import java.io.File;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.Collection;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MediaDataController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.MessagesStorage;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.NotificationsController;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.*;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Charts.data.ChartData;
import org.telegram.ui.Components.Bulletin;
import org.telegram.ui.Components.ShareAlert;
import org.telegram.ui.LoginActivity;
import org.telegram.ui.MessageStatisticActivity;
import org.telegram.ui.NewContactBottomSheet;
import org.telegram.ui.PassportActivity;
import org.telegram.ui.PaymentFormActivity;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.DialogStoriesCell;
import org.telegram.ui.Stories.PeerStoriesView;
import org.telegram.ui.Stories.recorder.StoryPrivacyBottomSheet;
import org.telegram.ui.Stories.recorder.StoryRecorder;

public final /* synthetic */ class o13 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ o13(om4 om4Var, String str, TLObject tLObject, TLRPC.TL_error tL_error, TLGen_InputInvoice_inputInvoiceStarGift tL_inputInvoiceStarGift) {
        this.a = (byte) 18;
        this.e = om4Var;
        this.c = str;
        this.b = tLObject;
        this.d = tL_error;
        this.f = tL_inputInvoiceStarGift;
    }

    /* JADX WARN: Code restructure failed: missing block: B:65:0x01d0, code lost:

        if (r8 == false) goto L54;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        String str;
        Bitmap bitmap = null;
        int i2 = 0;
        switch (this.a) {
            case 0:
                ((LoginActivity.LoginActivityEmailCodeView) this.e).opex_lambda$new$9((TLObject) this.b, (Bundle) this.c, (TLRPC.TL_error) this.d, (TLMethod_auth_resendCode) this.f);
                break;
            case 1:
                ((LoginActivity.LoginActivitySetupEmail) this.e).opex_lambda$onNextPressed$7((TLObject) this.b, (Bundle) this.c, (TLRPC.TL_error) this.d, (TLMethod_account_sendVerifyEmailCode) this.f);
                break;
            case 2:
                ((LoginActivity.LoginActivitySetupEmail) this.e).opex_lambda$onNextPressed$5((TLObject) this.b, (Bundle) this.c, (TLRPC.TL_error) this.d, (TLMethod_account_verifyEmail) this.f);
                break;
            case 3:
                ((LoginActivity.LoginPayView) this.e).opex_lambda$setParams$10((TLObject) this.b, (TLGen_InputInvoice_inputInvoicePremiumAuthCode) this.c, (TLGen_InputStorePaymentPurpose_inputStorePaymentAuthCode) this.f, (TLRPC.TL_error) this.d);
                break;
            case 4:
                MediaController.H((MediaController) this.e, (File) this.b, (TLRPC.TL_document) this.c, (byte[]) this.d, (MediaDataController.DraftVoice) this.f);
                break;
            case 5:
                ((MessageStatisticActivity) this.e).opex_lambda$loadStat$9((TLRPC.TL_error) this.d, (ChartData) this.b, (String) this.c, (TLMethod_stats_loadAsyncGraph) this.f);
                break;
            case 6:
                MessagesController.m8((MessagesController) this.e, (String) this.b, (String) this.c, (Theme.ThemeAccent) this.d, (Theme.ThemeInfo) this.f);
                break;
            case 7:
                MessagesController.g6((Long) this.c, (MessagesController) this.e, (Utilities.Callback) this.f, (TLObject) this.b, (TLRPC.TL_error) this.d);
                break;
            case 8:
                MessagesController.l1((MessagesController) this.e, (TLRPC.TL_error) this.d, (BaseFragment) this.b, (TLMethod_channels_updateUsername) this.c, (Runnable) this.f);
                break;
            case 9:
                MessagesController.F7((MessagesController) this.e, (TLGen_User) this.b, (TLGen_Chat) this.c, (MessagesController.ErrorDelegate) this.f, (TLRPC.TL_error) this.d);
                break;
            case 10:
                MessagesController.d3((MessagesController) this.e, (TLGen_updates_Difference) this.b, (ArrayList) this.c, (m33) this.d, (m33) this.f);
                break;
            case 11:
                MessagesController.e1((MessagesController) this.e, (TLGen_messages_MessageViews) this.b, (m33) this.c, (m33) this.d, (m33) this.f);
                break;
            case 12:
                MessagesStorage.s0((Utilities.Callback4) this.e, (ArrayList) this.b, (ArrayList) this.c, (ArrayList) this.d, (ArrayList) this.f);
                break;
            case PushListenerController.PUSH_TYPE_HUAWEI /* 13 */:
                MessagesStorage.A3((MessagesStorage) this.e, (ArrayList) this.b, (ArrayList) this.c, (ArrayList) this.d, (m33) this.f);
                break;
            case 14:
                MessagesStorage.H3((MessagesStorage) this.e, (LongSparseIntArray) this.b, (LongSparseIntArray) this.c, (m33) this.d, (LongSparseIntArray) this.f);
                break;
            case 15:
                ((NewContactBottomSheet) this.e).opex_lambda$done$22((TLGen_contacts_ImportedContacts) this.b, (TLGen_InputContact) this.c, (TLRPC.TL_error) this.d, (TLMethod_contacts_importContacts) this.f);
                break;
            case 16:
                NotificationsController.C((NotificationsController) this.e, (ArrayList) this.b, (m33) this.c, (ArrayList) this.d, (Collection) this.f);
                break;
            case 17:
                Bulletin[] bulletinArr = (Bulletin[]) this.e;
                eh4 eh4Var = (eh4) this.b;
                n74[] n74VarArr = (n74[]) this.c;
                String str2 = (String) this.d;
                wj0 wj0Var = (wj0) this.f;
                bulletinArr[0] = null;
                eh4Var.c(false);
                n74 n74Var = n74VarArr[0];
                if (n74Var != null) {
                    n74Var.a = true;
                    HttpURLConnection httpURLConnection = n74Var.b;
                    if (httpURLConnection != null) {
                        n74Var.b = null;
                        try {
                            httpURLConnection.disconnect();
                        } catch (Throwable unused) {
                        }
                    }
                }
                try {
                    wj0Var.run(str2);
                    break;
                } catch (Throwable th) {
                    FileLog.e(th, false);
                    return;
                }
            case 18:
                om4 om4Var = (om4) this.e;
                String str3 = (String) this.c;
                TLObject tL_payments_paymentFormStarGift = (TLObject) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLGen_InputInvoice_inputInvoiceStarGift tL_inputInvoiceStarGift = (TLGen_InputInvoice_inputInvoiceStarGift) this.f;
                mm4 e = om4Var.e(str3);
                if (e != null) {
                    if (!(tL_payments_paymentFormStarGift instanceof TLGen_payments_PaymentForm_paymentFormStarGift)) {
                        String a = "NO_PAYMENT_FORM";
                        if (tL_error != null && !TextUtils.isEmpty(tL_error.text)) {
                            a = tL_error.text;
                        }
                        om4Var.b(e, a, false);
                        break;
                    } else {
                        TLGen_payments_PaymentForm_paymentFormStarGift tL_payments_paymentFormStarGift2 = (TLGen_payments_PaymentForm_paymentFormStarGift) tL_payments_paymentFormStarGift;
                        ArrayList arrayList = ((TLGen_payments_PaymentForm) tL_payments_paymentFormStarGift2).invoice.prices;
                        int size = arrayList.size();
                        long j = 0;
                        while (i2 < size) {
                            Object obj = arrayList.get(i2);
                            i2++;
                            j += ((TLGen_LabeledPrice) obj).amount;
                        }
                        long j2 = e.f;
                        if (j2 > 0 && j > j2) {
                            e.o = j;
                            om4Var.b(e, "PRICE_INCREASED", true);
                            break;
                        } else {
                            long j3 = ((TLGen_payments_PaymentForm) tL_payments_paymentFormStarGift2).form_id;
                            TLMethod_payments_sendStarsForm tL_payments_sendStarsForm = new TLMethod_payments_sendStarsForm();
                            tL_payments_sendStarsForm.form_id = j3;
                            tL_payments_sendStarsForm.invoice = tL_inputInvoiceStarGift;
                            String str4 = e.a;
                            e.m = true;
                            if (!om4Var.k(true)) {
                                om4Var.b(e, "FAILED_SEND_STARS", true);
                                break;
                            } else {
                                ConnectionsManager.getInstance(om4Var.a).sendRequest(tL_payments_sendStarsForm, new a02(om4Var, str4, (byte) 22));
                                break;
                            }
                        }
                    }
                } else {
                    om4Var.f = false;
                    om4Var.j();
                    break;
                }
            case 19:
                File file = (File) this.e;
                TLRPC.Document document = (TLRPC.Document) this.b;
                String str5 = (String) this.c;
                String str6 = (String) this.d;
                Utilities.Callback callback = (Utilities.Callback) this.f;
                String a2 = (document == null || (str = document.mime_type) == null) ? "" : str.toLowerCase();
                if (!"application/x-tgsticker".equals(a2) && !"video/webm".equals(a2) && !"image/webp".equals(a2)) {
                    a2 = MessageObject.isAnimatedStickerDocument(document, true) ? "application/x-tgsticker" : (MessageObject.isVideoStickerDocument(document) || a2.startsWith("video/")) ? "video/webm" : "image/webp";
                }
                if ("image/webp".equals(a2)) {
                    try {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                        bitmap = BitmapFactory.decodeFile(file.getAbsolutePath(), options);
                    } catch (Throwable unused2) {
                    }
                    if (bitmap != null) {
                        i = str5 == null ? 0 : 1;
                        boolean l = ro4.l(i, str5, str6.concat(".png"), "image/png", new xx3(bitmap, (byte) 27));
                        bitmap.recycle();
                        break;
                    }
                }
                StringBuilder sb = new StringBuilder(str6);
                sb.append(".");
                sb.append("application/x-tgsticker".equals(a2) ? "tgs" : "video/webm".equals(a2) ? "webm" : "webp");
                i = ro4.l(1, str5, sb.toString(), a2, new no4(file, (byte) 0)) ? 1 : -1;
                AndroidUtilities.runOnUIThread(new ar0((byte) 4, i, callback));
                break;
            case 20:
                ((PassportActivity.PhoneConfirmationView) this.e).opex_lambda$resendCode$2((TLRPC.TL_error) this.d, (Bundle) this.c, (TLObject) this.b, (TLMethod_auth_resendCode) this.f);
                break;
            case 21:
                ((PaymentFormActivity) this.e).opex_lambda$checkPassword$73((TLRPC.TL_error) this.d, (TLObject) this.b, (String) this.c, (TLMethod_account_getPassword) this.f);
                break;
            case 22:
                PeerStoriesView.m0((PeerStoriesView) this.e, (Runnable) this.b, (TLRPC.TL_error) this.d, (TL_stories.StoryItem) this.c, (StoryPrivacyBottomSheet.StoryPrivacy) this.f);
                break;
            case 23:
                PeerStoriesView.I0((DialogStoriesCell.StoryCell) this.e, (DialogStoriesCell) this.b, (Long) this.c, (StoryRecorder) this.d, (Runnable) this.f);
                break;
            case 24:
                ((PrivacyControlActivity) this.e).opex_lambda$applyCurrentPrivacySettings$16((TLRPC.TL_error) this.d, (boolean[]) this.b, (TLGen_GlobalPrivacySettings) this.c, (TLMethod_account_setGlobalPrivacySettings) this.f);
                break;
            case 25:
                ((ProfileActivity) this.e).opex_lambda$onMemberClick$70((TLRPC.ChannelParticipant) this.b, (TLRPC.ChatParticipant) this.c, (TLGen_User) this.d, (t15) this.f);
                break;
            case 26:
                ((ProfileActivity) this.e).opex_lambda$processOnClickOrPress$78((TLObject) this.b, (String) this.c, (TLGen_User) this.f, (TLRPC.TL_error) this.d);
                break;
            case 27:
                ((ProfileActivity) this.e).opex_lambda$processOnClickOrPress$74((TLObject) this.b, (TLGen_Username) this.c, (ShareAlert) this.f, (TLRPC.TL_error) this.d);
                break;
            case 28:
                ((ProfileActivity) this.e).opex_lambda$editRow$153((TLObject) this.b, (TLGen_UserFull) this.c, (TLGen_Birthday) this.f, (TLRPC.TL_error) this.d);
                break;
            default:
                ((ProfileActivity.SearchAdapter) this.e).opex_lambda$search$153((String) this.b, (ArrayList) this.c, (ArrayList) this.d, (ArrayList) this.f);
                break;
        }
    }

    public /* synthetic */ o13(Bundle bundle, TLObject tLObject, TLMethod_auth_resendCode tL_auth_resendCode, TLRPC.TL_error tL_error, PassportActivity.PhoneConfirmationView phoneConfirmationView) {
        this.a = (byte) 20;
        this.e = phoneConfirmationView;
        this.d = tL_error;
        this.c = bundle;
        this.b = tLObject;
        this.f = tL_auth_resendCode;
    }

    public /* synthetic */ o13(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
        this.f = obj5;
    }

    public /* synthetic */ o13(Object obj, TLObject tLObject, Object obj2, Object obj3, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.e = obj;
        this.b = tLObject;
        this.c = obj2;
        this.f = obj3;
        this.d = tL_error;
    }

    public /* synthetic */ o13(NotificationCenter.NotificationCenterDelegate notificationCenterDelegate, TLRPC.TL_error tL_error, Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.e = notificationCenterDelegate;
        this.d = tL_error;
        this.b = obj;
        this.c = obj2;
        this.f = obj3;
    }

    public /* synthetic */ o13(PeerStoriesView peerStoriesView, Runnable runnable, TLRPC.TL_error tL_error, TL_stories.StoryItem storyItem, StoryPrivacyBottomSheet.StoryPrivacy storyPrivacy) {
        this.a = (byte) 22;
        this.e = peerStoriesView;
        this.b = runnable;
        this.d = tL_error;
        this.c = storyItem;
        this.f = storyPrivacy;
    }
}
