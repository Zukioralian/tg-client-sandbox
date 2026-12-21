package org.telegram.ui.Opexgram;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;

public abstract class jx7 {
    public static Object a(Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 34) {
            return l3.d(bundle);
        }
        Parcelable parcelable = bundle.getParcelable("RESULT_DATA");
        if (Intent.class.isInstance(parcelable)) {
            return parcelable;
        }
        return null;
    }
}
