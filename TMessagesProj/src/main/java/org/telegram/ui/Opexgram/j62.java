package org.telegram.ui.Opexgram;
import android.os.Bundle;
import org.json.JSONObject;

public final class j62 extends d51 {
    public final String e;

    private static Bundle requestData(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("androidx.credentials.BUNDLE_KEY_REQUEST_JSON", str);
        return bundle;
    }

    public j62(String str) {
        super("androidx.credentials.TYPE_DIGITAL_CREDENTIAL", requestData(str), new Bundle(), false, fp1.a);
        this.e = str;
        if (str.length() != 0) {
            try {
                new JSONObject(str);
                return;
            } catch (Exception unused) {
            }
        }
        bq2.j("credentialJson must not be empty, and must be a valid JSON");
        throw null;
    }
}
