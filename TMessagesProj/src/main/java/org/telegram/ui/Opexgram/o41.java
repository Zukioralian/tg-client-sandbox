package org.telegram.ui.Opexgram;
import android.os.Bundle;
import org.json.JSONObject;

public final class o41 extends z31 {
    public final String d;

    public o41(String str) {
        super(buildBundle(str), buildBundle(str), buildUser(str));
        this.d = str;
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

    private static d4 buildUser(String str) {
        str.getClass();
        try {
            JSONObject jSONObject = new JSONObject(str).getJSONObject("user");
            String string = jSONObject.getString("name");
            String string2 = jSONObject.isNull("displayName") ? null : jSONObject.getString("displayName");
            string.getClass();
            return new d4(string, string2, (byte) 1);
        } catch (Exception unused) {
            bq2.j("user.name must be defined in requestJson");
            throw null;
        }
    }

    private static Bundle buildBundle(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("androidx.credentials.BUNDLE_KEY_SUBTYPE", "androidx.credentials.BUNDLE_VALUE_SUBTYPE_CREATE_PUBLIC_KEY_CREDENTIAL_REQUEST");
        bundle.putString("androidx.credentials.BUNDLE_KEY_REQUEST_JSON", str);
        bundle.putByteArray("androidx.credentials.BUNDLE_KEY_CLIENT_DATA_HASH", null);
        return bundle;
    }
}
