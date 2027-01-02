package org.telegram.ui.Opexgram;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.IBinder;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import androidx.car.app.navigation.model.Maneuver;
import java.util.ArrayList;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MediaDataController;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.MessagesStorage;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.PasskeysController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.TLRPC.TL_messages_getHistory;
import org.telegram.tgnet.TLRPC.TL_messages_getReplies;
import org.telegram.tgnet.TLRPC.TL_messages_getSavedHistory;
import org.telegram.tgnet.TLRPC.TL_messages_requestUrlAuth;
import org.telegram.tgnet.TLRPC.TL_payments_assignPlayMarketTransaction;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_account.registerPasskey;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.Components.BulletinFactory;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UniversalRecyclerView;
import org.telegram.ui.Gifts.OnchainGiftSale;
import org.telegram.ui.NewsSettingsActivity;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.OAuthSheet;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.QrShare.QrShareView;
import org.telegram.ui.Stories.LivePlayer;
import org.telegram.ui.web.BotWebViewContainer;

public final /* synthetic */ class fy2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ fy2(int i, String str, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 19;
        this.d = tLObject;
        this.b = i;
        this.e = tL_error;
        this.c = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x024a  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int parseInt = 0;
        String str;
        qd4 qd4Var;
        int i = 0;
        int i2 = 0;
        switch (this.a) {
            case 0:
                LivePlayer.n((LivePlayer) this.c, this.b, (TLObject) this.d, (TLRPC.TL_error) this.e);
                return;
            case 1:
                ((LocaleController) this.c).applyRemoteLanguageForced((LocaleController.LocaleInfo) this.d, this.b, (Runnable) this.e);
                return;
            case 2:
                MediaDataController.H2(this.b, (MediaDataController) this.c, (TLObject) this.d, (TLRPC.TL_error) this.e);
                return;
            case 3:
                MediaDataController.x((MediaDataController) this.c, (TLRPC.TL_messages_stickerSet) this.d, (String) this.e, this.b);
                return;
            case 4:
                rk3 rk3Var = (rk3) this.c;
                IBinder iBinder = (IBinder) this.d;
                int i3 = this.b;
                rr5 rr5Var = (rr5) this.e;
                di diVar = rk3Var.b;
                diVar.Z();
                rh3 A = diVar.A(iBinder);
                qz0 qz0Var = A != null ? (qz0) ((qi) diVar.c).get(A) : null;
                v30 v30Var = qz0Var != null ? qz0Var.b : null;
                if (v30Var != null) {
                    synchronized (v30Var.c) {
                        br5 br5Var = (br5) ((qi) v30Var.d).remove(Integer.valueOf(i3));
                        if (br5Var != null) {
                            if (br5Var.n.getClass() == rr5.class) {
                                br5Var.l(rr5Var);
                            } else {
                                ak7.f("SequencedFutureManager", "Type mismatch, expected " + br5Var.n.getClass() + ", but was " + rr5.class);
                            }
                        }
                    }
                    return;
                }
                return;
            case 5:
                rk3 rk3Var2 = (rk3) this.c;
                IBinder iBinder2 = (IBinder) this.d;
                nk3 nk3Var = (nk3) this.e;
                int i4 = this.b;
                rh3 A2 = rk3Var2.b.A(iBinder2);
                if (A2 != null) {
                    nk3Var.a(A2, i4);
                    return;
                }
                return;
            case 6:
                ((MessagesController) this.c).opex_lambda$loadFullUser$77((TLRPC.UserFull) this.d, (TLRPC.User) this.e, this.b);
                return;
            case 7:
                ((MessagesController) this.c).opex_lambda$loadMessagesInternal$192(this.b, (TLRPC.TL_messages_getReplies) this.d, (TLRPC.TL_error) this.e);
                return;
            case 8:
                ((MessagesController) this.c).opex_lambda$loadMessagesInternal$197(this.b, (TLRPC.TL_messages_getHistory) this.d, (TLRPC.TL_error) this.e);
                return;
            case 9:
                ((MessagesController) this.c).opex_lambda$loadMessagesInternal$195(this.b, (TLRPC.TL_messages_getPeerDialogs) this.d, (TLRPC.TL_error) this.e);
                return;
            case 10:
                ((MessagesController) this.c).opex_lambda$loadMessagesInternal$190(this.b, (TLRPC.TL_messages_getSavedHistory) this.d, (TLRPC.TL_error) this.e);
                return;
            case 11:
                ((MessagesController) this.c).opex_lambda$processLoadedDeleteTask$99((m33) this.d, (m33) this.e, this.b);
                return;
            case 12:
                ((MessagesStorage) this.c).opex_lambda$getBotCache$147(this.b, (String) this.d, (RequestDelegate) this.e);
                return;
            case 13:
                ((MessagesStorage) this.c).opex_lambda$updateNewsFeedState$53(this.b, (TL_feed.FeedPosition) this.d, (TL_feed.FeedPosition) this.e);
                return;
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                NewsSettingsActivity.m((TLObject) this.d, this.b, (TL_feed.TL_feed_setInterestCategories) this.c, (Utilities.Callback) this.e);
                return;
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                NotificationsCustomSettingsActivity.t((NotificationsCustomSettingsActivity) this.c, (View) this.d, (String) this.e, this.b);
                return;
            case 16:
                OAuthSheet.x((boolean[]) this.c, (BotWebViewContainer) this.d, (TLRPC.TL_messages_requestUrlAuth) this.e, this.b);
                return;
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                OnchainGiftSale.x((Runnable) this.c, (TL_stars.TL_starGiftUnique) this.d, (String) this.e, this.b);
                return;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.c;
                AlertDialog[] alertDialogArr = (AlertDialog[]) this.d;
                Utilities.Callback callback = (Utilities.Callback) this.e;
                int i5 = this.b;
                Editable text = editTextBoldCursor.getText();
                if (!TextUtils.isEmpty(text)) {
                    try {
                        parseInt = Integer.parseInt(text.toString().trim());
                    } catch (Throwable unused) {
                    }
                    if (parseInt > 0) {
                        AndroidUtilities.shakeViewSpring((View) editTextBoldCursor, -6.0f);
                        return;
                    }
                    AndroidUtilities.hideKeyboard(editTextBoldCursor);
                    alertDialogArr[0].dismiss();
                    if (i5 > 0) {
                        parseInt = Math.min(parseInt, i5);
                    }
                    callback.run(Integer.valueOf(parseInt));
                    return;
                }
                parseInt = 0;
                if (parseInt > 0) {
                }
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                TLRPC.Updates updates = (TLRPC.Updates) this.d;
                int i6 = this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                String str2 = (String) this.c;
                if (!(updates instanceof TLRPC.Updates)) {
                    if (tL_error == null || (str = tL_error.text) == null || !str.contains("CONNECTION_ID_INVALID")) {
                        return;
                    }
                    ArrayList arrayList = (ArrayList) ec4.a.get(i6);
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        if (((dc4) arrayList.get(size)).a.equals(str2)) {
                            arrayList.remove(size);
                        }
                    }
                    ec4.e(i6);
                    NotificationCenter.getInstance(i6).postNotificationName(NotificationCenter.botEventsUpdated, new Object[0]);
                    return;
                }
                TLRPC.Updates updates2 = updates;
                MessagesController.getInstance(i6).putUsers(updates2.users, false);
                ArrayList arrayList2 = new ArrayList(updates2.updates);
                TLRPC.Update update = updates2.update;
                if (update != null) {
                    arrayList2.add(update);
                }
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj = arrayList2.get(i);
                    i++;
                    TLRPC.Update update2 = (TLRPC.Update) obj;
                    if ((update2 instanceof ud4) && (qd4Var = ((ud4) update2).a) != null && !TextUtils.isEmpty(qd4Var.c)) {
                        AndroidUtilities.runOnUIThread(new v92(i6, (Object) qd4Var, (byte) 16));
                    }
                }
                return;
            case 20:
                hc4 hc4Var = (hc4) this.c;
                int i7 = this.b;
                Vector vector = (Vector) this.d;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.e;
                ArrayList arrayList3 = hc4Var.a;
                if (i7 == hc4Var.d) {
                    if (!(vector instanceof Vector)) {
                        if (tL_error2 != null) {
                            BulletinFactory.of(hc4Var).showForError(tL_error2);
                            return;
                        }
                        return;
                    }
                    arrayList3.clear();
                    ArrayList arrayList4 = vector.objects;
                    int size3 = arrayList4.size();
                    while (i2 < size3) {
                        Object obj2 = arrayList4.get(i2);
                        i2++;
                        if (obj2 instanceof TLRPC.BotCommand) {
                            arrayList3.add((TLRPC.BotCommand) obj2);
                        }
                    }
                    hc4Var.e = true;
                    UniversalRecyclerView universalRecyclerView = hc4Var.listView;
                    if (universalRecyclerView != null) {
                        universalRecyclerView.adapter.update(true);
                        return;
                    }
                    return;
                }
                return;
            case 21:
                hc4 hc4Var2 = (hc4) this.c;
                int i8 = this.b;
                String str3 = (String) this.d;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.e;
                hc4Var2.f = false;
                if (i8 != hc4Var2.b || !TextUtils.equals(str3, hc4Var2.c)) {
                    hc4Var2.h = false;
                }
                if (tL_error3 != null) {
                    hc4Var2.h = false;
                    BulletinFactory.of(hc4Var2).showForError(tL_error3);
                    hc4Var2.h();
                    return;
                } else {
                    if (hc4Var2.h) {
                        hc4Var2.i();
                        return;
                    }
                    UniversalRecyclerView universalRecyclerView2 = hc4Var2.listView;
                    if (universalRecyclerView2 != null) {
                        universalRecyclerView2.adapter.update(true);
                        return;
                    }
                    return;
                }
            case 22:
                od4 od4Var = (od4) this.c;
                int i9 = this.b;
                TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) this.d;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                if (i9 == od4Var.h) {
                    od4Var.d = false;
                    if (starsStatus instanceof TL_stars.StarsStatus) {
                        TL_stars.StarsStatus starsStatus2 = starsStatus;
                        od4Var.getMessagesController().putUsers(starsStatus2.users, false);
                        od4Var.getMessagesController().putChats(starsStatus2.chats, false);
                        od4Var.b = starsStatus2.balance;
                        od4Var.a.addAll(starsStatus2.history);
                        String str4 = starsStatus2.next_offset;
                        od4Var.c = str4;
                        od4Var.e = str4 == null || str4.isEmpty() || starsStatus2.history.isEmpty();
                    } else {
                        od4Var.e = true;
                        od4Var.f = true;
                        if (tL_error4 != null) {
                            BulletinFactory.of(od4Var).showForError(tL_error4);
                        }
                    }
                    od4Var.j();
                    UniversalRecyclerView universalRecyclerView3 = od4Var.listView;
                    if (universalRecyclerView3 != null) {
                        universalRecyclerView3.adapter.update(true);
                        return;
                    }
                    return;
                }
                return;
            case 23:
                int i10 = this.b;
                String str5 = (String) this.c;
                BaseFragment baseFragment = (BaseFragment) this.d;
                v66 v66Var = (v66) this.e;
                MessagesController.getInstance(i10).openByUserName(str5, baseFragment, 1);
                v66Var.run();
                return;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                PasskeysActivity.e((PasskeysActivity) this.c, (TL_account.Passkey) this.d, (String) this.e, this.b);
                return;
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                PasskeysController.opex_lambda$create$6((Context) this.c, this.b, (TL_account.registerPasskey) this.d, (Utilities.Callback2) this.e);
                return;
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                PhotoViewer.Y1((PhotoViewer) this.c, (ImageReceiver.BitmapHolder) this.d, this.b, (String) this.e);
                return;
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                PremiumPreviewFragment.z(this.b, (TLRPC.TL_error) this.e, (BaseFragment) this.c, (TLRPC.TL_payments_assignPlayMarketTransaction) this.d);
                return;
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                QrShareView.a((QrShareView) this.c, this.b, (String) this.d, (String) this.e);
                return;
            default:
                QrShareView.q((QrShareView) this.c, (Bitmap) this.d, (int[]) this.e, this.b);
                return;
        }
    }

    public /* synthetic */ fy2(int i, String str, BaseFragment baseFragment, v66 v66Var) {
        this.a = (byte) 23;
        this.b = i;
        this.c = str;
        this.d = baseFragment;
        this.e = v66Var;
    }

    public /* synthetic */ fy2(int i, MediaDataController mediaDataController, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 2;
        this.c = mediaDataController;
        this.e = tL_error;
        this.d = tLObject;
        this.b = i;
    }

    public /* synthetic */ fy2(int i, TLRPC.TL_error tL_error, BaseFragment baseFragment, TLRPC.TL_payments_assignPlayMarketTransaction tLRPC$TL_payments_assignPlayMarketTransaction) {
        this.a = (byte) 27;
        this.b = i;
        this.e = tL_error;
        this.c = baseFragment;
        this.d = tLRPC$TL_payments_assignPlayMarketTransaction;
    }

    public /* synthetic */ fy2(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ fy2(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ fy2(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }

    public /* synthetic */ fy2(TLObject tLObject, int i, TL_feed.TL_feed_setInterestCategories tL_feed_setInterestCategories, Utilities.Callback callback) {
        this.a = (byte) 14;
        this.d = tLObject;
        this.b = i;
        this.c = tL_feed_setInterestCategories;
        this.e = callback;
    }
}
