package org.telegram.ui.Opexgram;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import androidx.car.app.IOnDoneCallback;
import java.io.File;
import java.util.ArrayList;
import java.util.Calendar;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.BirthdayController;
import org.telegram.messenger.DialogObject;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.MessagesStorage;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.R;

import org.telegram.messenger.SavedMessagesController;
import org.telegram.messenger.SendMessagesHelper;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.VideoEditedInfo;
import org.telegram.messenger.voip.OpusDred;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.*;
import org.telegram.ui.ActionBar.ActionBarMenuSubItem;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.INavigationLayout;
import org.telegram.ui.Business.QuickRepliesController;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.AlertsCreator;
import org.telegram.ui.Components.BulletinFactory;
import org.telegram.ui.Components.ChatAttachAlert;
import org.telegram.ui.Components.CheckBox2;
import org.telegram.ui.Components.ItemOptions;
import org.telegram.ui.Components.UniversalFragment;
import org.telegram.ui.Gifts.GiftSheet;
import org.telegram.ui.Gifts.ProfileGiftsContainer;
import org.telegram.ui.Gifts.ResaleGiftsFragment;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PaymentFormActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PostSuggestionsEditActivity;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.QrShare.QrScanOverlay;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.Stars.StarsController;
import org.telegram.ui.Stories.recorder.PreviewView;
import org.telegram.ui.Stories.recorder.StoryEntry;

public final /* synthetic */ class oh4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ oh4(im4 im4Var, View view, Drawable drawable, Drawable drawable2) {
        this.a = (byte) 24;
        this.b = im4Var;
        this.e = view;
        this.c = drawable;
        this.d = drawable2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        TLGen_ChatFull chatFull;
        switch (this.a) {
            case 0:
                qh4 qh4Var = (qh4) this.b;
                String str = (String) this.c;
                wd2 wd2Var = (wd2) this.d;
                View view = (View) this.e;
                lh4 lh4Var = (lh4) nh4.b.get(str);
                if (lh4Var != null) {
                    nh4.d();
                    wd2[] wd2VarArr = nh4.k;
                    int i2 = lh4Var.f;
                    if (wd2VarArr[i2] != wd2Var) {
                        wd2VarArr[i2] = wd2Var;
                        nh4.b().putString("fx_".concat(str), wd2Var.name());
                        nh4.a();
                    }
                }
                nh4.j(str, !wd2Var.a());
                kh4.e(view, wd2Var);
                ((UniversalFragment) qh4Var).listView.adapter.update(true);
                break;
            case 1:
                ChatAttachAlert chatAttachAlert = (ChatAttachAlert) this.b;
                ChatActivity chatActivity = (ChatActivity) this.c;
                MediaController.PhotoEntry photoEntry = (MediaController.PhotoEntry) this.d;
                lk0 lk0Var = (lk0) this.e;
                VideoEditedInfo videoEditedInfo = photoEntry.editedInfo;
                SpannableStringBuilder a = wl4.a(chatAttachAlert, photoEntry);
                long longValue = ChatAttachAlert.Y0(lk0Var.b).longValue();
                String str2 = photoEntry.path;
                int i3 = photoEntry.ttl;
                int currentAccount = chatActivity.getCurrentAccount();
                photoEntry.reset();
                chatAttachAlert.dismiss(true);
                AlertsCreator.ensurePaidMessageConfirmation(currentAccount, chatActivity.getDialogId(), 1, new ul4(currentAccount, str2, videoEditedInfo, chatActivity, i3, longValue, a));
                break;
            case 2:
                om4 om4Var = (om4) this.b;
                String str3 = (String) this.c;
                TLObject tL_payments_paymentResult = (TLObject) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                mm4 e = om4Var.e(str3);
                boolean z = false;
                if (e != null) {
                    if (!(tL_payments_paymentResult instanceof TLGen_payments_PaymentResult_paymentResult)) {
                        if (tL_error != null && !TextUtils.isEmpty(tL_error.text)) {
                            String upperCase = tL_error.text.toUpperCase();
                            if (upperCase.startsWith("FLOOD_WAIT_") || upperCase.startsWith("FLOOD_PREMIUM_WAIT_") || "FORM_EXPIRED".equals(upperCase)) {
                                om4Var.b(e, tL_error.text, false);
                                break;
                            }
                        }
                        if (tL_error != null && !TextUtils.isEmpty(tL_error.text) && (i = tL_error.code) >= 400 && i < 500) {
                            z = om4.g(tL_error.text);
                        }
                        if (!z) {
                            if (tL_error != null) {
                                FileLog.e("scheduled gift payment unverified: " + tL_error.code + " " + tL_error.text);
                            }
                            om4Var.b(e, "PAYMENT_UNVERIFIED", true);
                            break;
                        } else {
                            om4Var.b(e, tL_error.text, true);
                            break;
                        }
                    } else {
                        Utilities.stageQueue.postRunnable(new ra4(om4Var, tL_payments_paymentResult, (byte) 24));
                        StarsController starsController = StarsController.getInstance(om4Var.a);
                        starsController.invalidateStarGifts();
                        starsController.invalidateProfileGifts(e.b);
                        starsController.invalidateTransactions(true);
                        of4.i(om4Var.a).putBoolean("show_gift_for_" + e.b, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + e.b, true).apply();
                        if (e.b < 0 && (chatFull = MessagesController.getInstance(om4Var.a).getChatFull(-e.b)) != null) {
                            chatFull.stargifts_count++;
                            chatFull.flags2 |= 262144;
                            MessagesController.getInstance(om4Var.a).putChatFull(chatFull);
                        }
                        if (BirthdayController.getInstance(om4Var.a).contains(e.b)) {
                            of4.i(om4Var.a).putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + e.b, false).apply();
                        }
                        TL_stars.StarGift starGift = e.p;
                        TLRPC.Document document = starGift != null ? starGift.getDocument() : null;
                        String shortName = DialogObject.getShortName(om4Var.a, e.b);
                        om4Var.c.remove(e);
                        om4Var.k(false);
                        om4Var.h();
                        if (LaunchActivity.isActive) {
                            String string = LocaleController.getString(R.string.OpexgramScheduledGiftSent);
                            SpannableStringBuilder replaceTags = AndroidUtilities.replaceTags(LocaleController.formatString(R.string.OpexgramScheduledGiftSentInfo, new Object[]{shortName}));
                            if (document != null) {
                                BulletinFactory.global().createEmojiBulletin(document, string, replaceTags).show();
                            } else {
                                BulletinFactory.global().createSimpleBulletin(R.raw.stars_send, string, replaceTags).show();
                            }
                        }
                        om4Var.f = false;
                        om4Var.j();
                        break;
                    }
                } else {
                    om4Var.f = false;
                    om4Var.j();
                    break;
                }
            case 3:
                OpusDred.h((boolean[]) this.b, (Runnable[]) this.c, (Runnable[]) this.d, (Runnable) this.e);
                break;
            case 4:
                ((PaymentFormActivity) this.b).opex_lambda$sendData$65((INavigationLayout) this.c, (Activity) this.d, (TLRPC.Message) this.e);
                break;
            case 5:
                ((PaymentFormActivity) this.b).opex_lambda$checkPassword$70((TLObject) this.c, (TLRPC.TL_error) this.d, (TLMethod_account_getTmpPassword) this.e);
                break;
            case 6:
                ((PhotoViewer) this.b).opex_lambda$setParentActivity$33((MediaController.PhotoEntry) this.d, (String) this.c, (Bitmap) this.e);
                break;
            case 7:
                ((PhotoViewer) this.b).opex_lambda$setParentActivity$34((MediaController.PhotoEntry) this.d, (MediaController.PhotoEntry) this.e, (String) this.c);
                break;
            case 8:
                ((PhotoViewer) this.b).opex_lambda$switchToPip$99((Bitmap) this.c, (boolean[]) this.d, (gw4) this.e);
                break;
            case 9:
                ((PostSuggestionsEditActivity) this.b).opex_lambda$processDone$2((TLRPC.TL_error) this.c, (TLObject) this.d, (TLMethod_channels_updatePaidMessagesPrice) this.e);
                break;
            case 10:
                PreviewView.f((PreviewView) this.b, (Bitmap[]) this.c, (StoryEntry) this.d, (boolean[]) this.e);
                break;
            case 11:
                ((PrivacyControlActivity) this.b).opex_lambda$applyCurrentPrivacySettings$14((TLRPC.TL_error) this.c, (TLObject) this.d, (boolean[]) this.e);
                break;
            case 12:
                ((PrivacySettingsActivity) this.b).opex_lambda$createView$4((AlertDialog) this.c, (TLObject) this.d, (TLMethod_account_setAccountTTL) this.e);
                break;
            case PushListenerController.PUSH_TYPE_HUAWEI /* 13 */:
                ((ProfileActivity) this.b).opex_lambda$didUploadPhoto$123((TLRPC.TL_error) this.d, (TLObject) this.e, (String) this.c);
                break;
            case 14:
                ((ProfileActivity) this.b).opex_lambda$processOnClickOrPress$87((String[]) this.d, (String) this.c, (String) this.e);
                break;
            case 15:
                ((ProfileActivity) this.b).opex_lambda$processOnClickOrPress$76((TLObject) this.c, (TLGen_Username) this.d, (TLRPC.TL_error) this.e);
                break;
            case 16:
                ((ProfileActivity) this.b).opex_lambda$createView$30((TLObject) this.c, (TLRPC.TL_error) this.d, (int[]) this.e);
                break;
            case 17:
                ProfileActivity.opex_lambda$sendLogs$126((AlertDialog) this.b, (boolean[]) this.c, (Activity) this.d, (File) this.e);
                break;
            case 18:
                ProfileGiftsContainer.Page.n((ProfileGiftsContainer.Page) this.b, (TLGen_SavedStarGift) this.c, (GiftSheet.GiftCell) this.d, (GiftSheet.GiftCell) this.e);
                break;
            case 19:
                QrScanOverlay.b((BaseFragment) this.b, (QrScanOverlay) this.c, (Utilities.CallbackReturn) this.d, (Utilities.Callback) this.e);
                break;
            case 20:
                ((QuickRepliesController) this.b).opex_lambda$sendQuickReplyTo$27((MessagesStorage) this.c, (QuickRepliesController.QuickReply) this.d, (TLMethod_messages_sendQuickReplyMessages) this.e);
                break;
            case 21:
                ((QuickRepliesController) this.b).opex_lambda$sendQuickReplyTo$26((ArrayList) this.c, (QuickRepliesController.QuickReply) this.d, (TLMethod_messages_sendQuickReplyMessages) this.e);
                break;
            case 22:
                iu2 iu2Var = (iu2) this.b;
                IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.d;
                String str4 = (String) this.c;
                wb5 wb5Var = (wb5) this.e;
                if (iu2Var != null && ((su2) iu2Var).b.compareTo(hu2.c) >= 0) {
                    try { if (false) OpexgramThrow.declare(r50.class);
                        new pi1(iOnDoneCallback, wb5Var.a(), str4, (byte) 20).mo71call();
                    } catch (RuntimeException e1) {
                        new pi1(iOnDoneCallback, e1, str4, (byte) 21).mo71call();
                    } catch (r50 e2) {
                        new pi1(iOnDoneCallback, e2, str4, (byte) 21).mo71call();
                    }
                    break;
                } else {
                    new pi1(iOnDoneCallback, new IllegalStateException("Lifecycle is not at least created when dispatching " + wb5Var), str4, (byte) 21).mo71call();
                    break;
                }
            case 23:
                ResaleGiftsFragment.F((ResaleGiftsFragment) this.b, (ItemOptions) this.c, (CheckBox2) this.d, (ActionBarMenuSubItem[]) this.e);
                break;
            case 24:
                im4 im4Var = (im4) this.b;
                View view2 = (View) this.e;
                Drawable drawable = (Drawable) this.c;
                Drawable drawable2 = (Drawable) this.d;
                if (im4Var != null) {
                    im4Var.run();
                }
                AndroidUtilities.runOnUIThread(new wv4((Object) view2, (Object) drawable, (Object) drawable2, (byte) 25), 250L);
                break;
            case 25:
                SavedMessagesController.g((ArrayList) this.d, (SavedMessagesController) this.b, (TLObject) this.c, (TLRPC.TL_error) this.e);
                break;
            case 26:
                SendMessagesHelper.x1((SendMessagesHelper) this.b, (TLObject) this.d, (SendMessagesHelper.DelayedMessage) this.e, (String) this.c);
                break;
            case 27:
                SendMessagesHelper.e0((SendMessagesHelper) this.b, (SendMessagesHelper.DelayedMessage) this.c, (File) this.d, (MessageObject) this.e);
                break;
            case 28:
                ((SessionsActivity) this.b).opex_lambda$createView$17((AlertDialog) this.c, (TLRPC.TL_error) this.d, (TLGen_WebAuthorization) this.e);
                break;
            default:
                ((SessionsActivity) this.b).opex_lambda$createView$15((AlertDialog) this.c, (TLRPC.TL_error) this.d, (TLGen_Authorization) this.e);
                break;
        }
    }

    public /* synthetic */ oh4(byte b, Object obj, Object obj2, String str, NotificationCenter.NotificationCenterDelegate notificationCenterDelegate) {
        this.a = b;
        this.b = notificationCenterDelegate;
        this.d = obj;
        this.e = obj2;
        this.c = str;
    }

    public /* synthetic */ oh4(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ oh4(Object obj, Object obj2, String str, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = str;
        this.e = obj3;
    }
}
