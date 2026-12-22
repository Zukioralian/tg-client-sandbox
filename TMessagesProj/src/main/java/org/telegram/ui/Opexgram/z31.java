package org.telegram.ui.Opexgram;
import android.os.Bundle;

public abstract class z31 {
    public final Bundle a;
    public final Bundle b;
    public final d4 c;

    public z31(Bundle bundle, Bundle bundle2, d4 d4Var) {
        this.a = bundle;
        this.b = bundle2;
        this.c = d4Var;
        bundle.putBoolean("androidx.credentials.BUNDLE_KEY_IS_AUTO_SELECT_ALLOWED", false);
        bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", false);
        bundle2.putBoolean("androidx.credentials.BUNDLE_KEY_IS_AUTO_SELECT_ALLOWED", false);
    }
}
