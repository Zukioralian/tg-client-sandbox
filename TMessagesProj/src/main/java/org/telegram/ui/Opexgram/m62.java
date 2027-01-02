package org.telegram.ui.Opexgram;
import android.os.Bundle;
import org.json.JSONObject;

public final class m62 extends d51 {
    public final String e;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static Bundle makeOptionBundle(String str) {
        str.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("androidx.credentials.BUNDLE_KEY_SUBTYPE", "androidx.credentials.BUNDLE_VALUE_SUBTYPE_GET_PUBLIC_KEY_CREDENTIAL_OPTION");
        bundle.putString("androidx.credentials.BUNDLE_KEY_REQUEST_JSON", str);
        bundle.putByteArray("androidx.credentials.BUNDLE_KEY_CLIENT_DATA_HASH", null);
        return bundle;
    }

    public m62(String str) {
        super("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", makeOptionBundle(str), makeOptionBundle(str), true, fp1.a);
        this.e = str;
        if (str.length() != 0) {
            try {
                new JSONObject(str);
                return;
            } catch (Exception unused) {
            }
        }
        bq2.j("requestJson must not be empty, and must be a valid JSON");
        throw null;
    }
}
