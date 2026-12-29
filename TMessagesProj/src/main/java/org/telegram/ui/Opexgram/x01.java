package org.telegram.ui.Opexgram;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.CancellationSignal;
import android.view.View;
import androidx.car.app.navigation.model.Maneuver;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.Executor;
import org.telegram.messenger.ContactsLoadingObserver;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionIntroActivity;
import org.telegram.ui.Cells.CheckBoxCell;
import org.telegram.ui.Components.AlertsCreator;
import org.telegram.ui.Components.DeleteMessagesBottomSheet;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.EditTextCaption;
import org.telegram.ui.Components.EmojiPacksAlert;
import org.telegram.ui.Components.HashtagHistoryView;
import org.telegram.ui.Components.Premium.boosts.adapters.GiftInfoAdapter;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.DialogOrContactPickerActivity;
import org.telegram.ui.DialogsActivity;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.GroupCallActivity;
import org.telegram.ui.GroupCreateActivity;
import org.telegram.ui.KeepMediaPopupView;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.LoginActivity;
import org.telegram.ui.SelectAnimatedEmojiDialog;
import org.telegram.ui.TopicsFragment;
import org.webrtc.DataChannel;
import org.webrtc.NativeLifecycleLock;

public final /* synthetic */ class x01 implements AlertDialog.OnButtonClickListener, OnFailureListener, NativeLifecycleLock.NativeRunnable, NativeLifecycleLock.NativeCallable, RecyclerListView.OnItemClickListenerExtended, mx2, lx2, at1, Utilities.IndexedConsumer, AlertsCreator.BlockDialogCallback, RecyclerListView.OnItemLongClickListener, OnCompleteListener, DialogsActivity.DialogsActivityDelegate, ActionIntroActivity.ActionIntroQRLoginDelegate, ContactsLoadingObserver.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    @Override
    public final void run(boolean report, boolean delete) {
        DialogsActivity.b0((DialogsActivity) this.b, (ArrayList<Long>) this.c, report, delete);
    }

    public /* synthetic */ x01(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void c(View view, int i, float f, float f2) {
    }

    private final void d(View view, int i, float f, float f2) {
    }

    @Override // mx2
    public final void a(Object obj, ny1 ny1Var) {
        xc xcVar = (xc) obj;
        xcVar.i((xr1) this.c, new ni3(ny1Var, ((xa1) this.b).e));
    }

    public final void accept(Object obj, int i) {
        DeleteMessagesBottomSheet.I0((DeleteMessagesBottomSheet) this.b, (int[]) this.c, (TLObject) obj, i);
    }

    @Override // at1
    public final xs1[] b(Uri uri, Map map) {
        id1 id1Var = (id1) this.b;
        t02 t02Var = (t02) this.c;
        return new xs1[]{id1Var.c.supportsFormat(t02Var) ? new ra6(id1Var.c.e(t02Var), null) : new ny(t02Var)};
    }

    public final Object call() {
        return DataChannel.h((DataChannel) this.b, (DataChannel.Buffer) this.c);
    }

    public final boolean canSelectStories() {
        byte b = this.a;
        return false;
    }

    @Override
    public final void didFindQRCode(String code) {
        if (this.a == 27) {
            LaunchActivity.K((LaunchActivity) this.b, (ActionIntroActivity) this.c, code);
        }
    }

    @Override
    public final void onResult(boolean contactsLoaded) {
        if (this.a == 29) {
            LaunchActivity.Z((LaunchActivity) this.b, (Intent) this.c, contactsLoaded);
        }
    }

    public final boolean didSelectDialogs(DialogsActivity dialogsActivity, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, TopicsFragment topicsFragment) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                return GiftInfoAdapter.f((GiftInfoAdapter) obj2, (String) obj, dialogsActivity, arrayList, charSequence, z, z2, i, i2, topicsFragment);
            default:
                return KeepMediaPopupView.j((KeepMediaPopupView) obj2, (DialogsActivity) obj, dialogsActivity, arrayList, charSequence, z, z2, i, i2, topicsFragment);
        }
    }

    public final boolean didSelectStories(DialogsActivity dialogsActivity) {
        byte b = this.a;
        return false;
    }

    public final boolean hasDoubleTap(View view, int i) {
        byte b = this.a;
        return false;
    }

    public final void invoke(Object obj) {
        ((xc) obj).q((wc) this.b, (de3) this.c);
    }

    public final void onClick(AlertDialog alertDialog, int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ContactsActivity.j((ContactsActivity) obj2, (String) obj, alertDialog, i);
                break;
            case 11:
                DialogOrContactPickerActivity.g((DialogOrContactPickerActivity) obj2, (TLRPC.User) obj, alertDialog, i);
                break;
            case 13:
                DialogsActivity.u0((DialogsActivity) obj2, (TLRPC.User) obj, alertDialog, i);
                break;
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                EditTextCaption.o((EditTextCaption.InputDialogCallback) obj2, (EditTextBoldCursor) obj, alertDialog, i);
                break;
            case 21:
                GroupCallActivity.M0((GroupCallActivity) obj2, (TLObject) obj, alertDialog, i);
                break;
            case 22:
                GroupCreateActivity.u((GroupCreateActivity) obj2, (TLRPC.User) obj, alertDialog, i);
                break;
            case 23:
                GroupCreateActivity.r((GroupCreateActivity) obj2, (CheckBoxCell[]) obj, alertDialog, i);
                break;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                HashtagHistoryView.d((HashtagHistoryView) obj2, (String) obj, alertDialog, i);
                break;
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                LanguageSelectActivity.p((LanguageSelectActivity) obj2, (LocaleController.LocaleInfo) obj, alertDialog, i);
                break;
            default:
                LaunchActivity.v1((LaunchActivity) obj2, (LoginActivity) obj, alertDialog, i);
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        ((pp1) this.b).a((Intent) this.c);
    }

    public final void onDoubleTap(View view, int i, float f, float f2) {
        byte b = this.a;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        f62 c62Var;
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 1:
                j51 j51Var = (j51) obj2;
                CancellationSignal cancellationSignal = (CancellationSignal) obj;
                exc.getClass();
                String str = ((exc instanceof we) && l51.b.contains(Integer.valueOf(((we) exc).getStatusCode()))) ? "GET_INTERRUPTED" : "GET_NO_CREDENTIALS";
                String str2 = "During begin sign in, failure response from one tap: " + exc.getMessage();
                int hashCode = str.hashCode();
                if (hashCode == -1567968963) {
                    if (str.equals("GET_CANCELED_TAG")) {
                        c62Var = new c62(str2);
                    }
                    c62Var = new e62(str2, (byte) 2);
                } else if (hashCode != -154594663) {
                    if (hashCode == 1996705159 && str.equals("GET_NO_CREDENTIALS")) {
                        c62Var = new l14(str2);
                    }
                    c62Var = new e62(str2, (byte) 2);
                } else {
                    if (str.equals("GET_INTERRUPTED")) {
                        c62Var = new g62(str2);
                    }
                    c62Var = new e62(str2, (byte) 2);
                }
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (y51.a(cancellationSignal)) {
                    return;
                }
                j51Var.f().execute(new h51(j51Var, c62Var, b2));
                return;
            default:
                q51 q51Var = (q51) obj2;
                CancellationSignal cancellationSignal2 = (CancellationSignal) obj;
                exc.getClass();
                String str3 = ((exc instanceof we) && l51.b.contains(Integer.valueOf(((we) exc).getStatusCode()))) ? "CREATE_INTERRUPTED" : "CREATE_UNKNOWN";
                String str4 = "During create public key credential, fido registration failure: " + exc.getMessage();
                u31 s31Var = str3.equals("CREATE_CANCELED") ? new s31(str4) : str3.equals("CREATE_INTERRUPTED") ? new w31(str4) : new t31(str4, (byte) 2);
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (y51.a(cancellationSignal2)) {
                    return;
                }
                Executor executor = q51Var.g;
                if (executor != null) {
                    executor.execute(new p51(q51Var, s31Var, b2));
                    return;
                } else {
                    em2.c("executor");
                    throw null;
                }
        }
    }

    public final void onItemClick(View view, int i, float f, float f2) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 6:
                DataSettingsActivity.o((DataSettingsActivity) obj2, (Context) obj, view, i, f, f2);
                break;
            default:
                FiltersSetupActivity.i((FiltersSetupActivity) obj2, (Context) obj, view, i, f, f2);
                break;
        }
    }

    public final void run() {
        DataChannel.f((DataChannel) this.b, (DataChannel.Observer) this.c);
    }

    public final boolean onItemClick(View view, int i) {
        return EmojiPacksAlert.v0((EmojiPacksAlert) this.b, (Context) this.c, view, i);
    }
}
