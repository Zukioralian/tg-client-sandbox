package org.telegram.ui.Opexgram;
import android.os.Bundle;
import android.util.Log;

public final class za5 {
    public final /* synthetic */ ab5 a;

    public za5(ab5 ab5Var) {
        this.a = ab5Var;
    }

    public static void a(String str, Bundle bundle) {
        Log.d("MediaRouteProviderProxy", "Error: " + str + ", data: " + bundle);
    }

    public final void b(Bundle bundle) {
        String string = bundle.getString("groupableTitle");
        ab5 ab5Var = this.a;
        ab5Var.g = string;
        ab5Var.h = bundle.getString("transferableTitle");
    }
}
