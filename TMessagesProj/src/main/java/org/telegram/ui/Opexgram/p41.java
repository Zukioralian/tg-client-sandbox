package org.telegram.ui.Opexgram;
import android.os.Bundle;
import org.json.JSONObject;

public final class p41 extends b41 {
    public p41(String str, Bundle bundle) {
        super("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", bundle);
        if (str.length() != 0) {
            try {
                new JSONObject(str);
                return;
            } catch (Exception unused) {
            }
        }
        bq2.j("registrationResponseJson must not be empty, and must be a valid JSON");
        throw null;
    }
}
