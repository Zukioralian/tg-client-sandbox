package org.telegram.ui.Opexgram;

import org.telegram.messenger.R;
import android.R;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Log;
import androidx.car.app.navigation.model.Maneuver;
import java.util.Locale;

public abstract class cc7 {
    public static final nv5 a = new nv5(0);
    public static Locale b;

    public static String a(Context context, int i) {
        Resources resources = context.getResources();
        switch (i) {
            case 1:
                return resources.getString(2131689562);
            case 2:
                return resources.getString(2131689569);
            case 3:
                return resources.getString(2131689559);
            case 4:
            case 6:
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                return null;
            case 5:
                Log.e("GoogleApiAvailability", "An invalid account was specified when connecting. Please provide a valid account.");
                return f(context, "common_google_play_services_invalid_account_title");
            case 7:
                Log.e("GoogleApiAvailability", "Network error occurred. Please retry request later.");
                return f(context, "common_google_play_services_network_error_title");
            case 8:
                Log.e("GoogleApiAvailability", "Internal error occurred. Please see logs for detailed information");
                return null;
            case 9:
                Log.e("GoogleApiAvailability", "Google Play services is invalid. Cannot recover.");
                return null;
            case 10:
                Log.e("GoogleApiAvailability", "Developer error occurred. Please see logs for detailed information");
                return null;
            case 11:
                Log.e("GoogleApiAvailability", "The application is not licensed to the user.");
                return null;
            case 12:
            case 13:
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
            default:
                StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 22);
                sb.append("Unexpected error code ");
                sb.append(i);
                Log.e("GoogleApiAvailability", sb.toString());
                return null;
            case 16:
                Log.e("GoogleApiAvailability", "One of the API components you attempted to connect to is not available.");
                return null;
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                Log.e("GoogleApiAvailability", "The specified account could not be signed in.");
                return f(context, "common_google_play_services_sign_in_failed_title");
            case 20:
                Log.e("GoogleApiAvailability", "The current user profile is restricted and could not use authenticated features.");
                return f(context, "common_google_play_services_restricted_profile_title");
        }
    }

    public static String b(Context context, int i) {
        Resources resources = context.getResources();
        String d = d(context);
        if (i == 1) {
            return resources.getString(2131689561, d);
        }
        if (i == 2) {
            return aj8.a(context) ? resources.getString(2131689571) : resources.getString(2131689568, d);
        }
        if (i == 3) {
            return resources.getString(2131689558, d);
        }
        if (i == 5) {
            return e(context, "common_google_play_services_invalid_account_text", d);
        }
        if (i == 7) {
            return e(context, "common_google_play_services_network_error_text", d);
        }
        if (i == 9) {
            return resources.getString(2131689566, d);
        }
        if (i == 20) {
            return e(context, "common_google_play_services_restricted_profile_text", d);
        }
        switch (i) {
            case 16:
                return e(context, "common_google_play_services_api_unavailable_text", d);
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                return e(context, "common_google_play_services_sign_in_failed_text", d);
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                return resources.getString(2131689570, d);
            default:
                return resources.getString(2131689565, d);
        }
    }

    public static String c(Context context, int i) {
        Resources resources = context.getResources();
        return i != 1 ? i != 2 ? i != 3 ? resources.getString(R.string.ok) : resources.getString(2131689557) : resources.getString(2131689567) : resources.getString(2131689560);
    }

    public static String d(Context context) {
        String packageName = context.getPackageName();
        try {
            Context context2 = e87.a(context).a;
            return context2.getPackageManager().getApplicationLabel(context2.getPackageManager().getApplicationInfo(packageName, 0)).toString();
        } catch (PackageManager.NameNotFoundException | NullPointerException unused) {
            String str = context.getApplicationInfo().name;
            return TextUtils.isEmpty(str) ? packageName : str;
        }
    }

    public static String e(Context context, String str, String str2) {
        Resources resources = context.getResources();
        String f = f(context, str);
        if (f == null) {
            f = resources.getString(2131689565);
        }
        return String.format(resources.getConfiguration().locale, f, str2);
    }

    public static String f(Context context, String str) {
        Resources resources;
        nv5 nv5Var = a;
        synchronized (nv5Var) {
            Locale locale = o08.a(context.getResources().getConfiguration()).a.get(0);
            if (!locale.equals(b)) {
                nv5Var.clear();
                b = locale;
            }
            String str2 = (String) nv5Var.get(str);
            if (str2 != null) {
                return str2;
            }
            int i = w82.e;
            try {
                resources = context.getPackageManager().getResourcesForApplication("com.google.android.gms");
            } catch (PackageManager.NameNotFoundException unused) {
                resources = null;
            }
            if (resources != null) {
                int identifier = resources.getIdentifier(str, "string", "com.google.android.gms");
                if (identifier == 0) {
                    StringBuilder sb = new StringBuilder(str.length() + 18);
                    sb.append("Missing resource: ");
                    sb.append(str);
                    Log.w("GoogleApiAvailability", sb.toString());
                } else {
                    String string = resources.getString(identifier);
                    if (!TextUtils.isEmpty(string)) {
                        nv5Var.put(str, string);
                        return string;
                    }
                    StringBuilder sb2 = new StringBuilder(str.length() + 20);
                    sb2.append("Got empty resource: ");
                    sb2.append(str);
                    Log.w("GoogleApiAvailability", sb2.toString());
                }
            }
            return null;
        }
    }
}
