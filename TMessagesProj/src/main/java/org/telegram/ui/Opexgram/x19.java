package org.telegram.ui.Opexgram;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;

public final class x19 {
    public static final y03 j = new y03("ApplicationAnalytics", null);
    public final ag8 a;
    public final dg7 b;
    public final x99 c;
    public final SharedPreferences f;
    public g69 g;
    public sa0 h;
    public boolean i;
    public final ya5 e = new ya5(Looper.getMainLooper(), (byte) 3);
    public final sx7 d = new sx7(this, (byte) (1));

    public x19(SharedPreferences sharedPreferences, ag8 ag8Var, dg7 dg7Var, Bundle bundle, String str) {
        this.f = sharedPreferences;
        this.a = ag8Var;
        this.b = dg7Var;
        this.c = new x99(str, bundle);
    }

    private static String zzl(CastDevice castDevice) {
        try {
            java.lang.reflect.Field f = CastDevice.class.getDeclaredField("zzl");
            f.setAccessible(true);
            return (String) f.get(castDevice);
        } catch (Exception e) {
            return null;
        }
    }

    public static void a(x19 x19Var, int i) {
        j.b("log session ended with error = %d", Integer.valueOf(i));
        x19Var.c();
        x19Var.a.a(x19Var.c.a(x19Var.g, i), 228);
        x19Var.e.removeCallbacks(x19Var.d);
        if (x19Var.i) {
            return;
        }
        x19Var.g = null;
    }

    public static void b(x19 x19Var) {
        g69 g69Var = x19Var.g;
        SharedPreferences sharedPreferences = x19Var.f;
        g69Var.getClass();
        if (sharedPreferences == null) {
            return;
        }
        g69.k.b("Save the ApplicationAnalyticsSession to SharedPreferences %s", sharedPreferences);
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putString("application_id", g69Var.b);
        edit.putString("receiver_metrics_id", g69Var.c);
        edit.putLong("analytics_session_id", g69Var.d);
        edit.putInt("event_sequence_number", g69Var.e);
        edit.putString("receiver_session_id", g69Var.f);
        edit.putInt("device_capabilities", g69Var.g);
        edit.putString("device_model_name", g69Var.h);
        edit.putInt("analytics_session_start_type", g69Var.j);
        edit.putBoolean("is_output_switcher_enabled", g69Var.i);
        edit.apply();
    }

    public final void c() {
        CastDevice castDevice;
        g69 g69Var;
        if (!f()) {
            y03 y03Var = j;
            Log.w(y03Var.a, y03Var.d("The analyticsSession should not be null for logging. Create a dummy one.", new Object[0]));
            d();
            return;
        }
        sa0 sa0Var = this.h;
        if (sa0Var != null) {
            vy8.e("Must be called from the main thread.");
            castDevice = sa0Var.k;
        } else {
            castDevice = null;
        }
        if (castDevice != null) {
            String str = zzl(castDevice);
            if (!TextUtils.equals(this.g.c, str) && (g69Var = this.g) != null) {
                g69Var.c = str;
                g69Var.g = castDevice.zza();
                g69Var.h = castDevice.getModelName();
            }
        }
        vy8.h(this.g);
    }

    public final void d() {
        CastDevice castDevice;
        g69 g69Var;
        j.b("Create a new ApplicationAnalyticsSession based on CastSession", new Object[0]);
        g69 g69Var2 = new g69(this.b);
        g69.l++;
        this.g = g69Var2;
        sa0 sa0Var = this.h;
        g69Var2.i = sa0Var != null && sa0Var.g.f;
        y03 y03Var = pa0.l;
        vy8.e("Must be called from the main thread.");
        pa0 pa0Var = pa0.n;
        vy8.h(pa0Var);
        vy8.e("Must be called from the main thread.");
        g69Var2.b = pa0Var.e.a;
        sa0 sa0Var2 = this.h;
        if (sa0Var2 == null) {
            castDevice = null;
        } else {
            vy8.e("Must be called from the main thread.");
            castDevice = sa0Var2.k;
        }
        if (castDevice != null && (g69Var = this.g) != null) {
            g69Var.c = zzl(castDevice);
            g69Var.g = castDevice.zza();
            g69Var.h = castDevice.getModelName();
        }
        g69 g69Var3 = this.g;
        vy8.h(g69Var3);
        sa0 sa0Var3 = this.h;
        g69Var3.j = sa0Var3 != null ? sa0Var3.e() : 0;
        vy8.h(this.g);
    }

    public final void e() {
        this.e.postDelayed(this.d, 300000L);
    }

    public final boolean f() {
        String str;
        y03 y03Var = j;
        if (this.g == null) {
            y03Var.b("The analytics session is null when matching with application ID.", new Object[0]);
            return false;
        }
        y03 y03Var2 = pa0.l;
        vy8.e("Must be called from the main thread.");
        pa0 pa0Var = pa0.n;
        vy8.h(pa0Var);
        vy8.e("Must be called from the main thread.");
        String str2 = pa0Var.e.a;
        if (str2 == null || (str = this.g.b) == null || !TextUtils.equals(str, str2)) {
            y03Var.b("The analytics session doesn't match the application ID %s", str2);
            return false;
        }
        vy8.h(this.g);
        return true;
    }

    public final boolean g(String str) {
        String str2;
        if (!f()) {
            return false;
        }
        vy8.h(this.g);
        if (str != null && (str2 = this.g.f) != null && TextUtils.equals(str2, str)) {
            return true;
        }
        j.b("The analytics session doesn't match the receiver session ID %s.", str);
        return false;
    }
}
