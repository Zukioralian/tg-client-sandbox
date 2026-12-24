package org.telegram.ui.Opexgram;
import android.app.Activity;
import android.os.CancellationSignal;
import android.util.Log;
import android.view.View;
import androidx.car.app.navigation.model.Maneuver;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import com.android.billingclient.api.Purchase;
import com.google.android.gms.tasks.OnFailureListener;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.BillingController;
import org.telegram.messenger.LanguageDetector;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesStorage;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.TLRPC.SuggestedPost;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.ActionBarMenuItem;
import org.telegram.ui.ActionBar.ActionBarPopupWindow;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.BottomSheet;
import org.telegram.ui.ActionBar.BottomSheetTabs;
import org.telegram.ui.Cells.BotHelpCell;
import org.telegram.ui.Cells.CheckBoxCell;
import org.telegram.ui.Cells.PollEditTextCell;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.ChatLinkActivity;
import org.telegram.ui.ChatRightsEditActivity;
import org.telegram.ui.Components.AlertsCreator;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlert;
import org.telegram.ui.Components.ChatAttachAlertGramLayout;
import org.telegram.ui.Components.ChatAttachAlertLocationLayout;
import org.telegram.ui.Components.ChatAttachAlertPollLayout;
import org.telegram.ui.Components.DeleteMessagesBottomSheet;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.ReactedUsersListView;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.Components.SenderSelectPopup;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.DialogsActivity;
import org.telegram.ui.TopicsFragment;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.bots.BotLocation;
import org.telegram.ui.iv.BlockRow;
import org.telegram.ui.iv.ChatAttachAlertRichLayout;

public final /* synthetic */ class d9 implements ActionBarMenuItem.ActionBarMenuItemDelegate, RecyclerListView.IntReturnCallback, l01, AlertDialog.OnButtonClickListener, LanguageDetector.StringCallback, AlertsCreator.ScheduleDatePickerDelegate, ReactedUsersListView.OnHeightChangedListener, DialogsActivity.DialogsActivityDelegate, SenderSelectPopup.OnSelectCallback, ChatAttachAlertLocationLayout.LocationActivityDelegate, MessagesStorage.LongCallback, OnFailureListener, xb6, ke1, Utilities.IndexedConsumer {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ d9(v51 v51Var, CancellationSignal cancellationSignal, Executor executor, a51 a51Var) {
        this.a = (byte) 25;
        this.b = cancellationSignal;
        this.c = executor;
        this.d = a51Var;
    }

    @Override // ke1
    public final gb5 a(int i, bm6 bm6Var, int[] iArr) {
        ie1 ie1Var = (ie1) this.b;
        String str = (String) this.c;
        String str2 = (String) this.d;
        pj2 p = sj2.p();
        for (int i2 = 0; i2 < bm6Var.a; i2++) {
            p.c(new je1(i, bm6Var, i2, ie1Var, iArr[i2], str, str2));
        }
        return p.f();
    }

    public final void accept(Object obj, int i) {
        DeleteMessagesBottomSheet.M0((DeleteMessagesBottomSheet) this.b, (ArrayList) this.c, (ArrayList) this.d, (TLObject) obj, i);
    }

    @Override // xb6
    public final Object b() {
        qd1 qd1Var = (qd1) this.b;
        zr zrVar = (zr) this.c;
        hr hrVar = (hr) this.d;
        ni5 ni5Var = qd1Var.d;
        ni5Var.getClass();
        o05 o05Var = zrVar.c;
        String str = hrVar.a;
        String str2 = zrVar.a;
        String c = yt8.c("SQLiteEventStore");
        if (Log.isLoggable(c, 3)) {
            Log.d(c, "Storing event with priority=" + o05Var + ", name=" + str + " for destination " + str2);
        }
        ((Long) ni5Var.c(new pi1((Object) ni5Var, (Object) hrVar, (Object) zrVar, (byte) 23))).getClass();
        qd1Var.a.U(zrVar, 1, false);
        return null;
    }

    @Override // l01
    public final void c(kw kwVar, String str) {
        BillingController.lambda$consumeGiftPurchase$12((TLRPC.InputStorePaymentPurpose) this.b, (Purchase) this.c, (Runnable) this.d, kwVar, str);
    }

    public final boolean canSelectStories() {
        return false;
    }

    public final void didSelectDate(boolean z, int i, int i2) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 6:
                ChatActivity.B((ChatActivity) obj3, (MessageObject.GroupedMessages) obj2, (MessageObject) obj, z, i, i2);
                break;
            case 7:
                ChatActivity.b2((ChatActivity) obj3, (TLRPC.SuggestedPost) obj2, (MessageObject) obj, z, i, i2);
                break;
            case 8:
                ChatActivity.o9((ChatActivity) obj3, (TLRPC.BotInlineResult) obj2, (Long) obj, z, i, i2);
                break;
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                ChatAttachAlertLocationLayout.n((ChatAttachAlertLocationLayout) obj3, (TLRPC.TL_messageMediaGeo) obj2, (Long) obj, z, i, i2);
                break;
            default:
                ChatAttachAlertPollLayout.A((ChatAttachAlertPollLayout) obj3, (TLRPC.TL_messageMediaToDo) obj2, (Long) obj, z, i, i2);
                break;
        }
    }

    public final boolean didSelectDialogs(DialogsActivity dialogsActivity, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, TopicsFragment topicsFragment) {
        return ChatActivityEnterView.a((ChatActivityEnterView) this.b, (MessageObject) this.c, (TL_keyboard.TL_inlineButtonTypeSwitchInline) this.d, dialogsActivity, arrayList, charSequence, z, z2, i, i2, topicsFragment);
    }

    public final void didSelectLocation(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        ChatAttachAlertRichLayout.I((ChatAttachAlertRichLayout) this.b, (BlockRow) this.c, (ChatAttachAlert) this.d, messageMedia, i, z, i2, j);
    }

    public final boolean didSelectStories(DialogsActivity dialogsActivity) {
        return false;
    }

    public final void onClick(AlertDialog alertDialog, int i) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 3:
                BotLocation.d((Activity) obj3, (boolean[]) obj2, (Utilities.Callback2) obj, alertDialog, i);
                break;
            case 4:
                BottomSheetTabs.f((boolean[]) obj2, (Utilities.Callback) obj3, (AlertDialog[]) obj, alertDialog, i);
                break;
            case 10:
                ChatActivityEnterView.U0((ChatActivityEnterView) obj3, (MessageObject) obj2, (TL_keyboard.KeyboardButtonProto) obj, alertDialog, i);
                break;
            case 13:
                ChatAttachAlert.I0((ChatAttachAlert) obj3, (TLRPC.TL_attachMenuBot) obj2, (TLRPC.User) obj, alertDialog, i);
                break;
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                ChatAttachAlertGramLayout.p((ChatAttachAlertGramLayout) obj3, (EditTextBoldCursor) obj2, (CheckBoxCell) obj, alertDialog, i);
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                ChatAttachAlertPollLayout.o((ChatAttachAlertPollLayout) obj3, (View) obj2, (PollEditTextCell) obj, alertDialog, i);
                break;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                bq0.a((BaseFragment) obj3, (zp0) obj2, (aq0) obj);
                break;
            case 20:
                boolean[] zArr = (boolean[]) obj2;
                uo0 uo0Var = (uo0) obj3;
                BaseFragment baseFragment = (BaseFragment) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    uo0Var.c.postRunnable(new oo0(uo0Var, (byte) 2));
                    bq0.b(baseFragment, uo0Var);
                    break;
                }
                break;
            case 21:
                ChatLinkActivity.l((ChatLinkActivity) obj3, (TLRPC.ChatFull) obj2, (TLRPC.Chat) obj, alertDialog, i);
                break;
            case 23:
                ContactsActivity.m((ContactsActivity) obj3, (TLRPC.User) obj2, (String) obj, alertDialog, i);
                break;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                ContactsActivity.l((ContactsActivity) obj3, (TLRPC.User) obj2, (EditTextBoldCursor) obj, alertDialog, i);
                break;
            default:
                DataSettingsActivity.m((DataSettingsActivity) obj3, (String) obj2, (AlertDialog.Builder) obj, alertDialog, i);
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        f62 e62Var;
        CancellationSignal cancellationSignal = (CancellationSignal) this.b;
        Executor executor = (Executor) this.c;
        a51 a51Var = (a51) this.d;
        exc.getClass();
        if (exc instanceof we) {
            int statusCode = ((we) exc).getStatusCode();
            if (statusCode == 16) {
                e62Var = new c62(exc.getMessage());
            } else if (l51.b.contains(Integer.valueOf(statusCode))) {
                e62Var = new g62(exc.getMessage());
            } else {
                e62Var = new e62("Get digital credential failed, failure: " + exc, (byte) 2);
            }
        } else {
            e62Var = new e62("Get digital credential failed, failure: " + exc, (byte) 2);
        }
        CredentialProviderPlayServicesImpl.Companion.getClass();
        if (y51.a(cancellationSignal)) {
            return;
        }
        executor.execute(new u51(a51Var, e62Var, (byte) 0));
    }

    public final void onHeightChanged(ReactedUsersListView reactedUsersListView, int i) {
        ChatActivity.n0((View) this.b, (ActionBarPopupWindow.ActionBarPopupWindowLayout) this.c, (int[]) this.d, reactedUsersListView, i);
    }

    public final void onItemClick(int i) {
        AlertsCreator.K((AlertsCreator.ScheduleDatePickerDelegate) this.b, (boolean[]) this.c, (BottomSheet.Builder) this.d, i);
    }

    public final int run() {
        int lambda$scrollToFragmentRow$24;
        lambda$scrollToFragmentRow$24 = AndroidUtilities.lambda$scrollToFragmentRow$24((BaseFragment) this.b, (String) this.c, (RecyclerListView) this.d);
        return lambda$scrollToFragmentRow$24;
    }

    public /* synthetic */ d9(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // org.telegram.messenger.MessagesStorage.LongCallback
    public final void run(long j) {
        ChatRightsEditActivity.t((ChatRightsEditActivity) this.b, (TLRPC.InputCheckPasswordSRP) this.c, (TwoStepVerificationActivity) this.d, j);
    }

    public /* synthetic */ d9(boolean[] zArr, Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = zArr;
        this.b = obj;
        this.d = obj2;
    }

    @Override // org.telegram.messenger.LanguageDetector.StringCallback
    public final void run(String str) {
        ChatActivity.Q((ChatActivity) this.b, (BotHelpCell) this.c, (CharSequence) this.d, str);
    }

    @Override
    public final void onPeerSelected(RecyclerView recyclerView, SenderSelectPopup.SenderView senderView, TLRPC.Peer peer) {
        throw new UnsupportedOperationException();
    }
}
