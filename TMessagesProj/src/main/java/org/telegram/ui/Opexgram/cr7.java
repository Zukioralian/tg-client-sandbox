package org.telegram.ui.Opexgram;
import android.os.Bundle;
import android.os.Parcelable;

public abstract class cr7 {
    public static final nt1[] a = {new nt1("name_ulr_private", 1), new nt1("name_sleep_segment_request", 1), new nt1("get_last_activity_feature_id", 1), new nt1("support_context_feature_id", 1), new nt1("get_current_location", 2), new nt1("get_last_location_with_request", 1), new nt1("set_mock_mode_with_callback", 1), new nt1("set_mock_location_with_callback", 1), new nt1("inject_location_with_callback", 1), new nt1("location_updates_with_callback", 1), new nt1("use_safe_parcelable_in_intents", 1)};

    public static Parcelable a(String str, Bundle bundle) {
        ClassLoader classLoader = cr7.class.getClassLoader();
        vy8.h(classLoader);
        bundle.setClassLoader(classLoader);
        Bundle bundle2 = bundle.getBundle("map_state");
        if (bundle2 == null) {
            return null;
        }
        bundle2.setClassLoader(classLoader);
        return bundle2.getParcelable(str);
    }

    public static void b(Bundle bundle, Bundle bundle2) {
        if (bundle == null || bundle2 == null) {
            return;
        }
        Parcelable a2 = a("MapOptions", bundle);
        if (a2 != null) {
            c(bundle2, "MapOptions", a2);
        }
        Parcelable a3 = a("StreetViewPanoramaOptions", bundle);
        if (a3 != null) {
            c(bundle2, "StreetViewPanoramaOptions", a3);
        }
        Parcelable a4 = a("camera", bundle);
        if (a4 != null) {
            c(bundle2, "camera", a4);
        }
        if (bundle.containsKey("position")) {
            bundle2.putString("position", bundle.getString("position"));
        }
        if (bundle.containsKey("com.google.android.wearable.compat.extra.LOWBIT_AMBIENT")) {
            bundle2.putBoolean("com.google.android.wearable.compat.extra.LOWBIT_AMBIENT", bundle.getBoolean("com.google.android.wearable.compat.extra.LOWBIT_AMBIENT", false));
        }
    }

    public static void c(Bundle bundle, String str, Parcelable parcelable) {
        ClassLoader classLoader = cr7.class.getClassLoader();
        vy8.h(classLoader);
        bundle.setClassLoader(classLoader);
        Bundle bundle2 = bundle.getBundle("map_state");
        if (bundle2 == null) {
            bundle2 = new Bundle();
        }
        bundle2.setClassLoader(classLoader);
        bundle2.putParcelable(str, parcelable);
        bundle.putBundle("map_state", bundle2);
    }
}
