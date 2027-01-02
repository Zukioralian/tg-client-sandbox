package org.telegram.ui.Opexgram;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import androidx.car.app.navigation.model.Maneuver;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.broadcast.BroadcastController;
import org.telegram.messenger.broadcast.BroadcastNetwork;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.AlertsCreator;
import org.telegram.ui.Components.ChatNotificationsPopupWrapper;
import org.telegram.ui.Components.NumberPicker;
import org.telegram.ui.Components.Premium.boosts.UserSelectorBottomSheet;
import org.telegram.ui.Components.ReactionsContainerLayout;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.Dictation.DictationRecognizer;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.LiteModeSettingsActivity;
import org.telegram.ui.LocationActivity;
import org.telegram.ui.LoginActivity;
import org.telegram.ui.MultiContactsSelectorBottomSheet;
import org.telegram.ui.NewsActivity;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.ProfileActivity;

public final /* synthetic */ class yb implements NumberPicker.Formatter, BroadcastController.Cancellable, AlertsCreator.ScheduleDatePickerDelegate, RecyclerListView.OnItemClickListenerExtended, DictationLid.Result, lx2, LocationActivity.LocationActivityDelegate, AlertDialog.OnButtonClickListener, RecyclerListView.IntReturnCallback, m01, Utilities.Callback5Return, RecyclerListView.OnItemLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ yb(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    private final void b(View view, int i, float f, float f2) {
    }

    private final void c(View view, int i, float f, float f2) {
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [android.app.Dialog, x74, y84] */
    public final void a(t74 t74Var, String str) {
        x74 r0 = (x74) this.c;
        if (this.b == r0.x && r0.isShowing()) {
            r0.z = null;
            if (t74Var != null) {
                r0.u0(t74Var);
                return;
            }
            eh4 eh4Var = ((y84) r0).n;
            if (eh4Var != null) {
                eh4Var.c(true);
                ((y84) r0).n = null;
            }
            r0.w = false;
            r0.v = null;
            y74 y74Var = ((y84) r0).b;
            y74Var.a(LocaleController.getString(R.string.OpexgramAiFactCheckFailedShort), LocaleController.getString(R.string.OpexgramAiFactCheckTitle));
            y74Var.d.setTextColor(Theme.getColor(Theme.key_text_RedRegular, y74Var.a));
            y74Var.c(true);
            j94 j94Var = r0.s;
            j94Var.setTextColor(Theme.getColor(Theme.key_dialogTextGray3, j94Var.a));
            String string = LocaleController.getString(R.string.OpexgramAiFactCheckFailed);
            if (!TextUtils.isEmpty(str)) {
                StringBuilder n = nv1.n(string);
                n.append("\n");
                n.append(str);
                string = n.toString();
            }
            j94Var.c(string);
            r0.p0(true);
        }
    }

    @Override // m01
    public final void accept(Object obj) {
        Exception e = null;
        cu2 cu2Var;
        cu2 cu2Var2;
        rh3 rh3Var = (rh3) this.c;
        int i = this.b;
        try { if (false) OpexgramThrow.declare(RemoteException.class);
            try {
                cu2Var2 = (cu2) ((hx2) obj).get();
                wy8.l(cu2Var2, "LibraryResult must not be null");
            } catch (InterruptedException e$1) {
                e = e$1;
                ak7.g("MediaSessionStub", "Library operation failed", e);
                String str = cu2.d;
                nr5 nr5Var = new nr5("no error message provided", -1, Bundle.EMPTY);
                cu2Var = new cu2(nr5Var.a, SystemClock.elapsedRealtime(), nr5Var);
                cu2Var2 = cu2Var;
                qh3 qh3Var = rh3Var.e;
                qh3Var.getClass();
                qh3Var.d(i, cu2Var2);
            } catch (CancellationException e2) {
                ak7.g("MediaSessionStub", "Library operation cancelled", e2);
                String str2 = cu2.d;
                nr5 nr5Var2 = new nr5("no error message provided", 1, Bundle.EMPTY);
                cu2Var = new cu2(nr5Var2.a, SystemClock.elapsedRealtime(), nr5Var2);
                cu2Var2 = cu2Var;
                qh3 qh3Var2 = rh3Var.e;
                qh3Var2.getClass();
                qh3Var2.d(i, cu2Var2);
            } catch (ExecutionException e3) {
                e = e3;
                ak7.g("MediaSessionStub", "Library operation failed", e);
                String str3 = cu2.d;
                nr5 nr5Var3 = new nr5("no error message provided", -1, Bundle.EMPTY);
                cu2Var = new cu2(nr5Var3.a, SystemClock.elapsedRealtime(), nr5Var3);
                cu2Var2 = cu2Var;
                qh3 qh3Var22 = rh3Var.e;
                qh3Var22.getClass();
                qh3Var22.d(i, cu2Var2);
            }
            qh3 qh3Var222 = rh3Var.e;
            qh3Var222.getClass();
            qh3Var222.d(i, cu2Var2);
        } catch (RemoteException e4) {
            ak7.g("MediaSessionStub", "Failed to send result to browser " + rh3Var, e4);
        }
    }

    @Override // org.telegram.messenger.broadcast.BroadcastController.Cancellable
    public final void cancel() {
        ((BroadcastNetwork) this.c).opex_lambda$loadPart$5(this.b);
    }

    public final void d(p84 p84Var, String str) {
        ChatActivity.g5((ChatActivity) this.c, this.b, p84Var, str);
    }

    public final void didSelectDate(boolean z, int i, int i2) {
        switch (this.a) {
            case 3:
                ChatNotificationsPopupWrapper.s(this.b, (ChatNotificationsPopupWrapper.Callback) this.c, z, i, i2);
                break;
            default:
                ChatNotificationsPopupWrapper.r(this.b, (Utilities.Callback) this.c, z, i, i2);
                break;
        }
    }

    public final void didSelectLocation(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        LaunchActivity.v2((HashMap) this.c, this.b, messageMedia, i, z, i2, j);
    }

    public final void done(float[] fArr, long j, int i) {
        DictationRecognizer.s((DictationRecognizer) this.c, this.b, fArr, j, i);
    }

    public final String format(int i) {
        return AlertsCreator.H((Calendar) this.c, this.b, i);
    }

    public final boolean hasDoubleTap(View view, int i) {
        byte b = this.a;
        return false;
    }

    public final void invoke(Object obj) {
        xx4 xx4Var = (xx4) obj;
        xx4Var.p(this.b, (zd3) this.c);
    }

    public final void onClick(AlertDialog alertDialog, int i) {
        byte b = this.a;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 9:
                LaunchActivity.L0((LaunchActivity) obj, i2, alertDialog, i);
                break;
            case 11:
                LoginActivity.PhoneView.p((LoginActivity.PhoneView) obj, i2, alertDialog, i);
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                hc4 hc4Var = (hc4) obj;
                ArrayList arrayList = hc4Var.a;
                if (i2 < arrayList.size()) {
                    arrayList.remove(i2);
                    hc4Var.i();
                    break;
                }
                break;
            case 21:
                PrivacyControlActivity.A((PrivacyControlActivity) obj, i2, alertDialog, i);
                break;
            default:
                ProfileActivity.z0((ProfileActivity) obj, i2, alertDialog, i);
                break;
        }
    }

    public final void onDoubleTap(View view, int i, float f, float f2) {
        byte b = this.a;
    }

    public final void onItemClick(View view, int i, float f, float f2) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 5:
                ContactsActivity.h((ContactsActivity) obj, this.b, view, i, f, f2);
                break;
            default:
                MultiContactsSelectorBottomSheet.n0((MultiContactsSelectorBottomSheet) obj, this.b, view, i, f, f2);
                break;
        }
    }

    public final void onLongClickRelease() {
    }

    public final void onMove(float f, float f2) {
    }

    public final int run() {
        byte b = this.a;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 10:
                return LiteModeSettingsActivity.g((LiteModeSettingsActivity) obj, i);
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                return ((ve4) obj).c.listView.findPositionByItemId(i);
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                return ((yj4) obj).c.listView.findPositionByItemId(i);
            default:
                return ((sk4) obj).c.listView.findPositionByItemId(i);
        }
    }

    public /* synthetic */ yb(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    public final boolean onItemClick(View view, int i) {
        return ReactionsContainerLayout.c((ReactionsContainerLayout) this.c, this.b, view, i);
    }

    /* renamed from: onItemClick, reason: collision with other method in class */
    public final boolean m74onItemClick(View view, int i, float f, float f2) {
        return UserSelectorBottomSheet.z0((UserSelectorBottomSheet) this.c, this.b, view, i, f, f2);
    }

    @Override // org.telegram.messenger.Utilities.Callback5Return
    public final Object run(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return NewsActivity.g((NewsActivity) this.c, this.b, (UItem) obj, (View) obj2, (Integer) obj3, (Float) obj4, (Float) obj5);
    }
}
