package org.telegram.ui.Opexgram;
import android.os.Bundle;
import android.os.ResultReceiver;
import org.telegram.tgnet.ConnectionsManager;

public final class f51 {
    public static u31 a(String str, String str2) {
        return em2.a(str, "CREATE_CANCELED") ? new s31(str2) : em2.a(str, "CREATE_INTERRUPTED") ? new w31(str2) : new t31(str2, (byte) 2);
    }

    public static f62 b(String str, String str2) {
        if (str != null) {
            int hashCode = str.hashCode();
            if (hashCode != -1567968963) {
                if (hashCode != -154594663) {
                    if (hashCode == 1996705159 && str.equals("GET_NO_CREDENTIALS")) {
                        return new l14(str2);
                    }
                } else if (str.equals("GET_INTERRUPTED")) {
                    return new g62(str2);
                }
            } else if (str.equals("GET_CANCELED_TAG")) {
                return new c62(str2);
            }
        }
        return new e62(str2, (byte) 2);
    }

    public static void c(ResultReceiver resultReceiver, String str, String str2) {
        resultReceiver.getClass();
        Bundle bundle = new Bundle();
        bundle.putBoolean("FAILURE_RESPONSE", true);
        bundle.putString("EXCEPTION_TYPE", str);
        bundle.putString("EXCEPTION_MESSAGE", str2);
        resultReceiver.send(ConnectionsManager.DEFAULT_DATACENTER_ID, bundle);
    }
}
