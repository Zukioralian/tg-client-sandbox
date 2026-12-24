package org.telegram.ui.Opexgram;

import org.telegram.messenger.R;
import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.FragmentManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.util.Log;
import android.util.TypedValue;
import com.google.android.gms.common.api.GoogleApiActivity;

public final class j82 extends k82 {
    public static final Object d = new Object();
    public static final j82 e = new j82();
    public wt1 c;

    public static AlertDialog e(Activity activity, int i, gc7 gc7Var, DialogInterface.OnCancelListener onCancelListener) {
        if (i == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        activity.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        AlertDialog.Builder builder = "Theme.Dialog.Alert".equals(activity.getResources().getResourceEntryName(typedValue.resourceId)) ? new AlertDialog.Builder(activity, 5) : null;
        if (builder == null) {
            builder = new AlertDialog.Builder(activity);
        }
        builder.setMessage(cc7.b(activity, i));
        builder.setOnCancelListener(onCancelListener);
        String c = cc7.c(activity, i);
        if (c != null) {
            builder.setPositiveButton(c, gc7Var);
        }
        String a = cc7.a(activity, i);
        if (a != null) {
            builder.setTitle(a);
        }
        Log.w("GoogleApiAvailability", rq5.o(i, "Creating dialog for Google Play services availability issue. ConnectionResult="), new IllegalArgumentException());
        return builder.create();
    }

    public static void h(Activity activity, AlertDialog alertDialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof r12) {
                l22 supportFragmentManager = ((r12) activity).getSupportFragmentManager();
                ib6 ib6Var = new ib6();
                vy8.i(alertDialog, "Cannot display null dialog");
                alertDialog.setOnCancelListener(null);
                alertDialog.setOnDismissListener(null);
                ib6Var.a = alertDialog;
                ib6Var.b = onCancelListener;
                ib6Var.show(supportFragmentManager, str);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        yp1 yp1Var = new yp1();
        vy8.i(alertDialog, "Cannot display null dialog");
        alertDialog.setOnCancelListener(null);
        alertDialog.setOnDismissListener(null);
        yp1Var.a = alertDialog;
        yp1Var.b = onCancelListener;
        yp1Var.show(fragmentManager, str);
    }

    @Override // k82
    public final Intent a(Context context, int i, String str) {
        return super.a(context, i, str);
    }

    @Override // k82
    public final int b(Context context) {
        return super.c(context, k82.a);
    }

    public final void d(GoogleApiActivity googleApiActivity, int i, GoogleApiActivity googleApiActivity2) {
        AlertDialog e2 = e(googleApiActivity, i, new gc7(super.a(googleApiActivity, i, "d"), googleApiActivity, (byte) 0), googleApiActivity2);
        if (e2 == null) {
            return;
        }
        h(googleApiActivity, e2, "GooglePlayServicesErrorDialog", googleApiActivity2);
    }

    public final void f(Activity activity, ou2 ou2Var, int i, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog e2 = e(activity, i, new gc7(super.a(activity, i, "d"), ou2Var, (byte) 1), onCancelListener);
        if (e2 == null) {
            return;
        }
        h(activity, e2, "GooglePlayServicesErrorDialog", onCancelListener);
    }

    public final void g(Context context, int i, PendingIntent pendingIntent) {
        int i2;
        Log.w("GoogleApiAvailability", nv1.j(i, "GMS core API Availability. ConnectionResult=", ", tag=null"), new IllegalArgumentException());
        if (i == 18) {
            new yb7(this, context).sendEmptyMessageDelayed(1, 120000L);
            return;
        }
        if (pendingIntent == null) {
            if (i == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
                return;
            }
            return;
        }
        String f = i == 6 ? cc7.f(context, "common_google_play_services_resolution_required_title") : cc7.a(context, i);
        if (f == null) {
            f = context.getResources().getString(2131689564);
        }
        String e2 = (i == 6 || i == 19) ? cc7.e(context, "common_google_play_services_resolution_required_text", cc7.d(context)) : cc7.b(context, i);
        Resources resources = context.getResources();
        Object systemService = context.getSystemService("notification");
        vy8.h(systemService);
        NotificationManager notificationManager = (NotificationManager) systemService;
        j24 j24Var = new j24(context, null);
        j24Var.t = true;
        j24Var.f(16, true);
        j24Var.e = j24.c(f);
        e24 e24Var = new e24((byte) 0);
        e24Var.f = j24.c(e2);
        j24Var.j(e24Var);
        PackageManager packageManager = context.getPackageManager();
        Boolean bool = aj8.a;
        if (bool == null) {
            bool = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
            aj8.a = bool;
        }
        boolean booleanValue = bool.booleanValue();
        int i3 = R.drawable.stat_sys_warning;
        if (booleanValue) {
            int i4 = context.getApplicationInfo().icon;
            if (i4 != 0) {
                i3 = i4;
            }
            j24Var.F.icon = i3;
            j24Var.j = 2;
            if (aj8.a(context)) {
                j24Var.a(2131231017, pendingIntent, resources.getString(2131689572));
            } else {
                j24Var.g = pendingIntent;
            }
        } else {
            j24Var.F.icon = R.drawable.stat_sys_warning;
            j24Var.l(resources.getString(2131689564));
            j24Var.F.when = System.currentTimeMillis();
            j24Var.g = pendingIntent;
            j24Var.d(e2);
        }
        if (sy8.a()) {
            vy8.k(sy8.a());
            synchronized (d) {
            }
            NotificationChannel notificationChannel = notificationManager.getNotificationChannel("com.google.android.gms.availability");
            String string = context.getResources().getString(2131689563);
            if (notificationChannel == null) {
                notificationManager.createNotificationChannel(new NotificationChannel("com.google.android.gms.availability", string, 4));
            } else if (!string.contentEquals(notificationChannel.getName())) {
                notificationChannel.setName(string);
                notificationManager.createNotificationChannel(notificationChannel);
            }
            j24Var.y = "com.google.android.gms.availability";
        }
        Notification b = j24Var.b();
        if (i == 1 || i == 2 || i == 3) {
            w82.a.set(false);
            i2 = 10436;
        } else {
            i2 = 39789;
        }
        notificationManager.notify(i2, b);
    }
}
