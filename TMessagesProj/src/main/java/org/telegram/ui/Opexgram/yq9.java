package org.telegram.ui.Opexgram;

import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.util.ArrayList;

public abstract class yq9 {
    public static final y03 a = new y03("MediaSessionUtils", null);

    public static ArrayList a(x28 provider) {
        try {
            Parcel reply = CastSdkAdapter.query(provider, provider.p(), 3);
            ArrayList actions = reply.createTypedArrayList(t14.CREATOR);
            reply.recycle();
            return actions;
        } catch (RemoteException failure) {
            Log.e(a.a, a.d("Unable to call %s on %s.", "getNotificationActions", x28.class.getSimpleName()), failure);
            return null;
        }
    }

    public static int[] b(x28 provider) {
        try {
            Parcel reply = CastSdkAdapter.query(provider, provider.p(), 4);
            int[] indices = reply.createIntArray();
            reply.recycle();
            return indices;
        } catch (RemoteException failure) {
            Log.e(a.a, a.d("Unable to call %s on %s.", "getCompactViewActionIndices", x28.class.getSimpleName()), failure);
            return null;
        }
    }
}
