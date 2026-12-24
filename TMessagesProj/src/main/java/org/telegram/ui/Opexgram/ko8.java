package org.telegram.ui.Opexgram;

import org.telegram.messenger.R;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;

public abstract class ko8 {
    public static int a(Context context, int i) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(R.style.Animation_Activity, new int[]{i});
        int resourceId = obtainStyledAttributes.getResourceId(0, -1);
        obtainStyledAttributes.recycle();
        return resourceId;
    }
}
