package org.telegram.ui.Opexgram;
import android.content.Context;
import android.content.IntentFilter;
import android.location.Location;
import android.location.LocationManager;
import android.os.PowerManager;
import android.util.Log;
import java.util.Calendar;

public final class uf extends vd1 {
    public final /* synthetic */ byte c = 0;
    public final /* synthetic */ xf d;
    public final Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uf(xf xfVar, Context context) {
        super(xfVar);
        this.d = xfVar;
        this.e = (PowerManager) context.getApplicationContext().getSystemService("power");
    }

    @Override // vd1
    public final IntentFilter e() {
        switch (this.c) {
            case 0:
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
                return intentFilter;
            default:
                IntentFilter intentFilter2 = new IntentFilter();
                intentFilter2.addAction("android.intent.action.TIME_SET");
                intentFilter2.addAction("android.intent.action.TIMEZONE_CHANGED");
                intentFilter2.addAction("android.intent.action.TIME_TICK");
                return intentFilter2;
        }
    }

    @Override // vd1
    public final int f() {
        Location location;
        boolean z = false;
        long j;
        Location location2;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                if (!((PowerManager) obj).isPowerSaveMode()) {
                    break;
                }
                break;
            default:
                pw3 pw3Var = (pw3) obj;
                va6 va6Var = (va6) pw3Var.d;
                LocationManager locationManager = (LocationManager) pw3Var.c;
                if (va6Var.b > System.currentTimeMillis()) {
                    z = va6Var.a;
                } else {
                    Context context = (Context) pw3Var.b;
                    Location location3 = null;
                    if (qy8.b(context, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
                        try {
                        } catch (Exception e) {
                            Log.d("TwilightManager", "Failed to get last known location", e);
                        }
                        if (locationManager.isProviderEnabled("network")) {
                            location2 = locationManager.getLastKnownLocation("network");
                            location = location2;
                        }
                        location2 = null;
                        location = location2;
                    } else {
                        location = null;
                    }
                    if (qy8.b(context, "android.permission.ACCESS_FINE_LOCATION") == 0) {
                        try {
                            if (locationManager.isProviderEnabled("gps")) {
                                location3 = locationManager.getLastKnownLocation("gps");
                            }
                        } catch (Exception e2) {
                            Log.d("TwilightManager", "Failed to get last known location", e2);
                        }
                    }
                    if (location3 != null && (location == null || location3.getTime() > location.getTime())) {
                        location = location3;
                    }
                    if (location != null) {
                        long currentTimeMillis = System.currentTimeMillis();
                        io6 io6Var = io6.d;
                        if (io6Var == null) {
                            io6Var = new io6();
                            io6.d = io6Var;
                        }
                        io6 io6Var2 = io6Var;
                        io6Var2.a(location.getLatitude(), location.getLongitude(), currentTimeMillis - 86400000);
                        io6Var2.a(location.getLatitude(), location.getLongitude(), currentTimeMillis);
                        z = io6Var2.c;
                        long j2 = io6Var2.b;
                        long j3 = io6Var2.a;
                        io6Var2.a(location.getLatitude(), location.getLongitude(), currentTimeMillis + 86400000);
                        long j4 = io6Var2.b;
                        if (j2 == -1 || j3 == -1) {
                            j = currentTimeMillis + 43200000;
                        } else {
                            if (currentTimeMillis > j3) {
                                j2 = j4;
                            } else if (currentTimeMillis > j2) {
                                j2 = j3;
                            }
                            j = j2 + 60000;
                        }
                        va6Var.a = z;
                        va6Var.b = j;
                    } else {
                        Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
                        int i = Calendar.getInstance().get(11);
                        if (i < 6 || i >= 22) {
                            z = true;
                        }
                    }
                }
                if (!z) {
                    break;
                }
                break;
        }
        return 1;
    }

    @Override // vd1
    public final void i() {
        byte b = this.c;
        xf xfVar = this.d;
        switch (b) {
            case 0:
                xfVar.e(true);
                break;
            default:
                xfVar.e(true);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uf(xf xfVar, pw3 pw3Var) {
        super(xfVar);
        this.d = xfVar;
        this.e = pw3Var;
    }
}
