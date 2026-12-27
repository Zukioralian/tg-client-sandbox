package org.telegram.ui.Opexgram;
import android.os.Bundle;
import org.json.JSONObject;

public class x61 extends x41 {
    public x61(String str, Bundle bundle, byte b) {
        super(switch (b) {
            case 2 -> "android.credentials.TYPE_PASSWORD_CREDENTIAL";
            case 3 -> "androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL";
            default -> {
                bundle.getClass();
                yield str;
            }
        }, bundle);
        switch (b) {
            case 2:
                if (str.length() > 0) {
                    return;
                }
                bq2.j("password should not be empty");
                throw null;
            case 3:
                if (str.length() != 0) {
                    try {
                        new JSONObject(str);
                        return;
                    } catch (Exception unused) {
                    }
                }
                bq2.j("authenticationResponseJson must not be empty, and must be a valid JSON");
                throw null;
            default:
                if (str.length() > 0) {
                    return;
                }
                bq2.j("type should not be empty");
                throw null;
        }
    }
}
