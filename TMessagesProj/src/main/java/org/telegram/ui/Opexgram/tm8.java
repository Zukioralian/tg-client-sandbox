package org.telegram.ui.Opexgram;
import android.content.Context;
import android.util.Log;

public abstract class tm8 {
    public static String a(Context context, int i) {
        if (context == null) {
            return "";
        }
        if (i == 1) {
            return context.getString(2131689606);
        }
        if (i != 7) {
            switch (i) {
                case 9:
                    break;
                case 10:
                    return context.getString(2131689610);
                case 11:
                    return context.getString(2131689609);
                case 12:
                    return context.getString(2131689607);
                default:
                    Log.e("BiometricUtils", "Unknown error code: " + i);
                    return context.getString(2131689576);
            }
        }
        return context.getString(2131689608);
    }
}
