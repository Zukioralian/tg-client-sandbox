package org.telegram.ui.Opexgram;
import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import androidx.car.app.navigation.model.Maneuver;
import androidx.core.content.FileProvider;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ContactsController;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.R;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.browser.Browser;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.TLRPC$TL_chatAdminRights;
import org.telegram.tgnet.TLRPC$TL_contact;
import org.telegram.tgnet.TLRPC$TL_users_userFull;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.Business.OpeningHoursActivity;
import org.telegram.ui.Components.BulletinFactory;
import org.telegram.ui.Components.ItemOptions;
import org.telegram.ui.Components.Paint.Painting;
import org.telegram.ui.Components.Paint.Shape;
import org.telegram.ui.Components.ScrimOptions;
import org.telegram.ui.Components.UniversalRecyclerView;
import org.telegram.ui.Gifts.OnchainGiftConfirmSheet;
import org.telegram.ui.Gifts.OnchainGiftOffers;
import org.telegram.ui.NewContactBottomSheet;
import org.telegram.ui.NewsActivity;
import org.telegram.ui.NewsHiddenChannelsActivity;
import org.telegram.ui.NewsLinks;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.PassportActivity;
import org.telegram.ui.PaymentFormActivity;
import org.telegram.ui.PhotoViewer;

public final /* synthetic */ class b04 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ b04(TLObject tLObject, xx3 xx3Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 20;
        this.b = tLObject;
        this.c = xx3Var;
        this.d = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        Object obj = this.d;
        Object obj2 = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                NewContactBottomSheet.C0((NewContactBottomSheet) obj3, (TLObject) obj2, (Utilities.Callback) obj);
                break;
            case 1:
                NewsActivity.F((NewsActivity) obj3, (TLObject) obj2, (TL_feed.TL_feed_setInterestCategories) obj);
                break;
            case 2:
                NewsHiddenChannelsActivity.g((NewsHiddenChannelsActivity) obj3, (BaseFragment) obj2, (SpannableStringBuilder) obj);
                break;
            case 3:
                NewsLinks.P((NewsLinks) obj3, (ScrimOptions) obj2, (TLRPC.User) obj);
                break;
            case 4:
                NewsLinks.U((NewsLinks) obj3, (ItemOptions) obj2, (String) obj);
                break;
            case 5:
                NewsLinks.n((NewsLinks) obj3, (String) obj2, (ContactsController) obj);
                break;
            case 6:
                NewsLinks.L((NewsLinks) obj3, (MessageObject) obj2, (CharacterStyle) obj);
                break;
            case 7:
                NewsLinks.C((NewsLinks) obj3, (TLRPC$TL_contact) obj2, (jb2) obj);
                break;
            case 8:
                NotificationsSettingsActivity.e((NotificationsSettingsActivity) obj3, (ArrayList) obj2, (Runnable) obj);
                break;
            case 9:
                OnchainGiftConfirmSheet.v0((boolean[]) obj3, (Runnable[]) obj2, (Utilities.Callback) obj);
                break;
            case 10:
                OnchainGiftOffers.l((boolean[]) obj3, (Browser.Progress) obj2, (AlertDialog) obj);
                break;
            case 11:
                OpeningHoursActivity.j((TLObject) obj2, (TLRPC.TL_error) obj, (OpeningHoursActivity) obj3);
                break;
            case 12:
                ((m74) obj3).d((String) obj2, (String) obj);
                break;
            case 13:
                ((j74) obj3).a.d((String) obj2, (String) obj);
                break;
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                File file = (File) obj3;
                we4 we4Var = (we4) obj2;
                Activity activity = (Activity) obj;
                if (file == null) {
                    sa4.b(R.string.OpexgramBackupExportFailed, we4Var);
                    break;
                } else {
                    try {
                        Uri c = FileProvider.getUriForFile(activity, org.telegram.messenger.ApplicationLoader.getApplicationId() + ".provider", file);
                        Intent intent = new Intent("android.intent.action.SEND");
                        intent.setType("application/json");
                        intent.putExtra("android.intent.extra.STREAM", c);
                        intent.putExtra("android.intent.extra.SUBJECT", file.getName());
                        intent.addFlags(1);
                        activity.startActivity(Intent.createChooser(intent, LocaleController.getString(R.string.ShareFile)));
                        break;
                    } catch (Throwable th) {
                        FileLog.e("OpexgramBackup: sharing the file failed", th);
                        sa4.b(R.string.OpexgramBackupExportFailed, we4Var);
                        return;
                    }
                }
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                Utilities.Callback callback = (Utilities.Callback) obj2;
                String str = lb4.p()[0];
                AndroidUtilities.runOnUIThread(new b04((Utilities.Callback) obj, str, obj3, (byte) 16));
                if (str != null) {
                    lb4.m(0, str, callback);
                    break;
                }
                break;
            case 16:
                Utilities.Callback callback2 = (Utilities.Callback) obj;
                String str2 = (String) obj3;
                String str3 = (String) obj2;
                if (str2 != null) {
                    str3 = str3 + "_" + str2;
                }
                callback2.run(str3);
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                pb4 pb4Var = (pb4) obj3;
                TLObject tLObject = (TLObject) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (!pb4Var.c) {
                    if (tLObject instanceof TLRPC$TL_users_userFull) {
                        TLRPC$TL_chatAdminRights f = pb4.f(tLObject, pb4Var.a);
                        if (f == null) {
                            f = new TLRPC$TL_chatAdminRights();
                        }
                        pb4Var.b = f;
                        UniversalRecyclerView universalRecyclerView = pb4Var.listView;
                        if (universalRecyclerView != null) {
                            universalRecyclerView.adapter.update(true);
                            break;
                        }
                    } else if (tL_error != null) {
                        BulletinFactory.of(pb4Var).showForError(tL_error);
                        break;
                    }
                }
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                ((oc4) obj3).h((TLRPC.TL_error) obj2, (pc4) obj);
                break;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                int[] iArr = (int[]) obj3;
                HashMap hashMap = (HashMap) obj2;
                qc4 qc4Var = (qc4) obj;
                int i2 = iArr[0] - 1;
                iArr[0] = i2;
                if (i2 <= 0) {
                    qc4Var.d = hashMap.containsKey("") ? (pc4) hashMap.get("") : new pc4();
                    ArrayList arrayList = qc4Var.g;
                    HashSet hashSet = qc4Var.f;
                    HashMap hashMap2 = qc4Var.e;
                    hashMap2.clear();
                    hashSet.clear();
                    for (String str4 : rc4.a) {
                        if (!hashMap.containsKey(str4)) {
                            hashSet.add(str4);
                        }
                        pc4 pc4Var = (pc4) hashMap.get(str4);
                        if (pc4Var != null && (!TextUtils.isEmpty(pc4Var.a) || !TextUtils.isEmpty(pc4Var.b) || !TextUtils.isEmpty(pc4Var.c))) {
                            hashMap2.put(str4, pc4Var);
                        }
                    }
                    qc4Var.b = false;
                    qc4Var.c = true;
                    ArrayList arrayList2 = new ArrayList(arrayList);
                    arrayList.clear();
                    int size = arrayList2.size();
                    while (i < size) {
                        Object obj4 = arrayList2.get(i);
                        i++;
                        ((Runnable) obj4).run();
                    }
                    break;
                }
                break;
            case 20:
                TLRPC.TL_auth_authorization tL_auth_authorization = (TLObject) obj2;
                xx3 xx3Var = (xx3) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj;
                if (tL_auth_authorization instanceof TLRPC.TL_auth_authorization) {
                    xx3Var.i(tL_auth_authorization, null);
                    break;
                } else {
                    xx3Var.i(null, tL_error2);
                    break;
                }
            case 21:
                bd4 bd4Var = (bd4) obj3;
                TL_bots.TL_botMenuButton tL_botMenuButton = (TLObject) obj2;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj;
                if (tL_botMenuButton instanceof TL_bots.TL_botMenuButton) {
                    TL_bots.TL_botMenuButton tL_botMenuButton2 = tL_botMenuButton;
                    bd4Var.b = true;
                    bd4Var.c = true;
                    String str5 = tL_botMenuButton2.text;
                    if (str5 == null) {
                        str5 = "";
                    }
                    bd4Var.d = str5;
                    String str6 = tL_botMenuButton2.url;
                    if (str6 == null) {
                        str6 = "";
                    }
                    bd4Var.e = str6;
                    yc4 yc4Var = bd4Var.h;
                    if (yc4Var != null) {
                        yc4Var.setText(bd4Var.d);
                        bd4Var.l.setText(bd4Var.e);
                    }
                } else if (!(tL_botMenuButton instanceof TL_bots.TL_botMenuButtonCommands) && !(tL_botMenuButton instanceof TL_bots.TL_botMenuButtonDefault)) {
                    if (tL_error3 != null) {
                        BulletinFactory.of(bd4Var).showForError(tL_error3);
                        break;
                    }
                }
                bd4Var.a = true;
                UniversalRecyclerView universalRecyclerView2 = bd4Var.listView;
                if (universalRecyclerView2 != null) {
                    universalRecyclerView2.adapter.update(true);
                }
                bd4Var.g();
                break;
            case 22:
                gi4.e((gf) obj3, (fi4) obj2, (hr2) obj);
                break;
            case 23:
                Painting.f((Painting) obj3, (Shape) obj2, (Runnable) obj);
                break;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                PassportActivity.P((TLObject) obj2, (TLRPC.TL_error) obj, (PassportActivity) obj3);
                break;
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                PassportActivity.PhoneConfirmationView.d((PassportActivity.PhoneConfirmationView) obj3, (TLRPC.TL_error) obj2, (TL_account.verifyPhone) obj);
                break;
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                PaymentFormActivity.q0((PaymentFormActivity) obj3, (TLRPC.TL_payments_validatedRequestedInfo) obj2, (Runnable) obj);
                break;
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                PaymentFormActivity.y0((PaymentFormActivity) obj3, (TL_account.Password) obj2, (byte[]) obj);
                break;
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                PaymentFormActivity.Y((PaymentFormActivity) obj3, (TLRPC.TL_error) obj2, (TLRPC.TL_payments_sendPaymentForm) obj);
                break;
            default:
                PhotoViewer.C2((PhotoViewer) obj3, (Bitmap) obj2, (lv4) obj);
                break;
        }
    }

    public /* synthetic */ b04(Utilities.Callback callback, String str, Object obj, byte b) {
        this.a = b;
        this.d = callback;
        this.c = str;
        this.b = obj;
    }

    public /* synthetic */ b04(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public /* synthetic */ b04(BaseFragment baseFragment, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.c = baseFragment;
        this.d = tL_error;
        this.b = tLObject;
    }
}
