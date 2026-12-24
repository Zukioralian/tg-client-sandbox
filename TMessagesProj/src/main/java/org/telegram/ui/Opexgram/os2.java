package org.telegram.ui.Opexgram;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.Surface;
import android.view.View;
import androidx.car.app.navigation.model.Maneuver;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseCommonRegistrar;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.LocationController;
import org.telegram.messenger.MessagesController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.Adapters.MentionsAdapter;
import org.telegram.ui.Components.AlertsCreator;
import org.telegram.ui.Components.Premium.LimitReachedBottomSheet;
import org.telegram.ui.Components.ProximitySheet;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.Components.SharingLocationsAlert;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.LocationActivity;
import org.telegram.ui.LoginActivity;
import org.telegram.ui.NotificationsCustomSettingsActivity;

public final /* synthetic */ class os2 implements AlertDialog.OnButtonClickListener, SharingLocationsAlert.SharingLocationsAlertDelegate, jy0, RecyclerListView.OnItemLongClickListener, ImageReceiver.ImageReceiverDelegate, AlertsCreator.ScheduleDatePickerDelegate, ProximitySheet.onRadiusPickerChange, LocationActivity.LocationActivityDelegate, OnCompleteListener, xf6<RuntimeException>, a93, vk, m01, ok3, MessagesController.ErrorDelegate, RecyclerListView.OnItemClickListenerExtended {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ os2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public final int a(Object obj) {
        Context context = (Context) this.b;
        t02 t02Var = (t02) this.c;
        s83 s83Var = (s83) obj;
        String str = s83Var.b;
        return ((str.equals(t02Var.t) || str.equals(b93.c(t02Var))) && s83Var.c(context, t02Var, false) && s83Var.d(t02Var)) ? 1 : 0;
    }

    @Override // m01
    public final void accept(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 20:
                rk3 rk3Var = (rk3) obj3;
                km6 km6Var = (km6) obj2;
                ky4 ky4Var = (ky4) obj;
                wj2 wj2Var = km6Var.H;
                if (!wj2Var.isEmpty()) {
                    jm6 c = km6Var.a().c();
                    java.util.Iterator it = wj2Var.values().iterator();
                    while (it.hasNext()) {
                        hm6 hm6Var = (hm6) it.next();
                        bm6 bm6Var = (bm6) rk3Var.d.l.get(hm6Var.a.b);
                        if (bm6Var == null || hm6Var.a.a != bm6Var.a) {
                            c.a(hm6Var);
                        } else {
                            c.a(new hm6(bm6Var, hm6Var.b));
                        }
                    }
                    km6Var = c.b();
                }
                ky4Var.F(km6Var);
                break;
            case 21:
                rk3 rk3Var2 = (rk3) obj3;
                Surface surface = (Surface) obj2;
                ky4 ky4Var2 = (ky4) obj;
                ((wi3) rk3Var2.a.get()).getClass();
                if (surface != null) {
                    pk3 pk3Var = new pk3(surface);
                    rk3Var2.n = pk3Var;
                    ky4Var2.K(pk3Var);
                    break;
                } else {
                    ky4Var2.K(null);
                    rk3Var2.n = null;
                    break;
                }
            case 22:
            case 23:
            default:
                gg ggVar = (gg) obj3;
                ((zk3) obj).h(ggVar.b, (uk3) ggVar.c, (de3) obj2);
                break;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                rh3 rh3Var = (rh3) obj2;
                wi3 wi3Var = (wi3) ((rk3) obj3).a.get();
                if (wi3Var != null && !wi3Var.i()) {
                    hj2 c2 = lo8.c(Boolean.TRUE);
                    ri3 ri3Var = new ri3(wi3Var, rh3Var, false);
                    c2.a(new z42(c2, ri3Var, (byte) 0), new zr0(wi3Var, (byte) 3));
                    break;
                }
                break;
        }
    }

    public final hx2 apply(Object obj) {
        ph3 ph3Var = (ph3) obj;
        ((wi3) this.b).s((rh3) this.c, ph3Var);
        return lo8.c(ph3Var);
    }

    @Override // jy0
    public final Object b(ir5 ir5Var) {
        String str = (String) this.b;
        cn1 cn1Var = (cn1) this.c;
        Context context = (Context) ir5Var.a(Context.class);
        String str2 = "";
        switch (cn1Var.a) {
            case 21:
                ApplicationInfo applicationInfo = context.getApplicationInfo();
                if (applicationInfo != null) {
                    str2 = String.valueOf(applicationInfo.targetSdkVersion);
                    break;
                }
                break;
            case 22:
                str2 = FirebaseCommonRegistrar.a(context);
                break;
            case 23:
                if (!context.getPackageManager().hasSystemFeature("android.hardware.type.television")) {
                    if (!context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
                        if (!context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
                            if (Build.VERSION.SDK_INT >= 26 && context.getPackageManager().hasSystemFeature("android.hardware.type.embedded")) {
                                str2 = "embedded";
                                break;
                            }
                        } else {
                            str2 = "auto";
                            break;
                        }
                    } else {
                        str2 = "watch";
                        break;
                    }
                } else {
                    str2 = "tv";
                    break;
                }
                break;
            default:
                String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                if (installerPackageName != null) {
                    str2 = FirebaseCommonRegistrar.b(installerPackageName);
                    break;
                }
                break;
        }
        return new mr(str, str2);
    }

    public final void didSelectDate(boolean z, int i, int i2) {
        byte b = this.a;
        Object obj = this.c;
        LocationActivity locationActivity = (LocationActivity) this.b;
        switch (b) {
            case 6:
                LocationActivity.o(locationActivity, (TLRPC.TL_messageMediaGeo) obj, z, i, i2);
                break;
            default:
                LocationActivity.p(locationActivity, (TLRPC.TL_messageMediaVenue) obj, z, i, i2);
                break;
        }
    }

    public final void didSelectLocation(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        org.telegram.ui.Business.LocationActivity.h((org.telegram.ui.Business.LocationActivity) this.b, (LocationActivity) this.c, messageMedia, i, z, i2, j);
    }

    public final void didSetImage(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        LocationActivity.e((LocationActivity) this.b, (LocationActivity.LiveLocation) this.c, imageReceiver, z, z2, z3);
    }

    public final void didSetImageBitmap(int i, String str, Drawable drawable) {
    }

    @Override // ok3
    public final Object e(wi3 wi3Var, rh3 rh3Var, int i) {
        byte b = this.a;
        Object obj = this.c;
        ok3 ok3Var = (ok3) this.b;
        switch (b) {
            case 22:
                return wi3Var.i() ? lo8.c(new rr5(-100)) : et6.h0((hx2) ok3Var.e(wi3Var, rh3Var, i), pi1.asVk(new pi1((Object) wi3Var, (Object) rh3Var, obj, (byte) 4)));
            default:
                return wi3Var.i() ? lo8.c(new rr5(-100)) : et6.h0((hx2) ok3Var.e(wi3Var, rh3Var, i), pi1.asVk(new pi1((Object) wi3Var, (Object) rh3Var, obj, (byte) 5)));
        }
    }

    public final boolean hasDoubleTap(View view, int i) {
        return false;
    }

    public final void onAnimationReady(ImageReceiver imageReceiver) {
    }

    public final void onClick(AlertDialog alertDialog, int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                LaunchActivity.N1((LaunchActivity) obj2, (LocaleController.LocaleInfo[]) obj, alertDialog, i);
                break;
            case 3:
                LimitReachedBottomSheet.s0((LimitReachedBottomSheet) obj2, (ArrayList) obj, alertDialog, i);
                break;
            case 11:
                LoginActivity.LoginActivityNewPasswordView.g((LoginActivity.LoginActivityNewPasswordView) obj2, (TLRPC.auth_Authorization) obj, alertDialog, i);
                break;
            case 12:
                LoginActivity.LoginActivityPasswordView.a((LoginActivity.LoginActivityPasswordView) obj2, (TLRPC.TL_auth_passwordRecovery) obj, alertDialog, i);
                break;
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                LoginActivity.LoginActivitySmsView.g((LoginActivity.LoginActivitySmsView) obj2, (Context) obj, alertDialog, i);
                break;
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                LoginActivity.PhoneView.y((LoginActivity.PhoneView) obj2, (boolean[]) obj, alertDialog, i);
                break;
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                MentionsAdapter.g((MentionsAdapter) obj2, (boolean[]) obj, alertDialog, i);
                break;
            default:
                ln3 ln3Var = (ln3) obj2;
                hn3 hn3Var = (hn3) obj;
                AlertDialog alertDialog2 = ln3Var.b;
                ln3Var.b = null;
                if (alertDialog2 != null) {
                    try {
                        alertDialog2.dismiss();
                    } catch (Throwable unused) {
                    }
                }
                if (!hn3Var.h && !hn3Var.g) {
                    hn3Var.g = true;
                    if (hn3Var.i != 0) {
                        ConnectionsManager.getInstance(hn3Var.a).cancelRequest(hn3Var.i, true);
                        hn3Var.i = 0;
                    }
                    hn3Var.a();
                    break;
                }
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 10:
                LoginActivity.LoginActivityEmailCodeView.c((LoginActivity.LoginActivityEmailCodeView) obj2, (x82) obj, task);
                break;
            case 13:
                LoginActivity.LoginActivitySetupEmail.h((LoginActivity.LoginActivitySetupEmail) obj2, (x82) obj, task);
                break;
            default:
                LoginActivity.PhoneView.M((LoginActivity.PhoneView) obj2, (CancellationTokenSource) obj, task);
                break;
        }
    }

    public final void onDoubleTap(View view, int i, float f, float f2) {
    }

    public final void onItemClick(View view, int i, float f, float f2) {
        NotificationsCustomSettingsActivity.v((NotificationsCustomSettingsActivity) this.b, (Context) this.c, view, i, f, f2);
    }

    @Override // org.telegram.messenger.MessagesController.ErrorDelegate
    public final boolean run(TLRPC.TL_error tL_error) {
        boolean lambda$addUsersToChat$310;
        lambda$addUsersToChat$310 = MessagesController.lambda$addUsersToChat$310((n01) this.b, (TLRPC.User) this.c, tL_error);
        return lambda$addUsersToChat$310;
    }

    public final void didSelectLocation(LocationController.SharingLocationInfo sharingLocationInfo) {
        LaunchActivity.c0((LaunchActivity) this.b, (int[]) this.c, sharingLocationInfo);
    }

    public final boolean onItemClick(View view, int i) {
        return LocationActivity.S((LocationActivity) this.b, (Context) this.c, view, i);
    }

    @Override // xf6
    public final void run() {
        ((v83) this.b).n((v02) this.c);
    }

    public final boolean run(boolean z, int i) {
        return LocationActivity.l(i, (TLRPC.User) this.c, (LocationActivity) this.b, z);
    }
}
