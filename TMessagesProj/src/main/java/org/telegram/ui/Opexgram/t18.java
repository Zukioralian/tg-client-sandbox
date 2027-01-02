package org.telegram.ui.Opexgram;
import android.os.Bundle;
import org.json.JSONObject;

public abstract class t18 {
    public static x41 a(String str, Bundle bundle) {
        try {
        bundle.getClass();
        try {
            switch (str.hashCode()) {
                case -1678407252:
                    if (str.equals("androidx.credentials.TYPE_DIGITAL_CREDENTIAL")) {
                        try {
                            String string = bundle.getString("androidx.credentials.BUNDLE_KEY_REQUEST_JSON");
                            string.getClass();
                            x61 x61Var = new x61("androidx.credentials.TYPE_DIGITAL_CREDENTIAL", bundle, (byte) 3);
                            if (string.length() != 0) {
                                try {
                                    new JSONObject(string);
                                    return x61Var;
                                } catch (Exception unused) {
                                }
                            }
                            throw new IllegalArgumentException("credentialJson must not be empty, and must be a valid JSON");
                        } catch (Exception unused2) {
                            throw new o32();
                        }
                    }
                    throw new o32();
                case -1072734346:
                    if (str.equals("androidx.credentials.TYPE_RESTORE_CREDENTIAL")) {
                        String string2 = bundle.getString("androidx.credentials.BUNDLE_KEY_GET_RESTORE_CREDENTIAL_RESPONSE");
                        if (string2 == null) {
                            throw new l14("The device does not contain a restore credential.");
                        }
                        x61 x61Var2 = new x61("androidx.credentials.TYPE_RESTORE_CREDENTIAL", bundle, (byte) 2);
                        if (string2.length() != 0) {
                            try {
                                new JSONObject(string2);
                                return x61Var2;
                            } catch (Exception unused3) {
                            }
                        }
                        throw new IllegalArgumentException("authenticationResponseJson must not be empty, and must be a valid JSON");
                    }
                    throw new o32();
                case -543568185:
                    if (str.equals("android.credentials.TYPE_PASSWORD_CREDENTIAL")) {
                        try {
                            String string3 = bundle.getString("androidx.credentials.BUNDLE_KEY_ID");
                            String string4 = bundle.getString("androidx.credentials.BUNDLE_KEY_PASSWORD");
                            string3.getClass();
                            string4.getClass();
                            return new x61(string4, bundle, (byte) 2);
                        } catch (Exception unused4) {
                            throw new o32();
                        }
                    }
                    throw new o32();
                case -95037569:
                    if (str.equals("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL")) {
                        try {
                            String string5 = bundle.getString("androidx.credentials.BUNDLE_KEY_AUTHENTICATION_RESPONSE_JSON");
                            string5.getClass();
                            return new x61(string5, bundle, (byte) 3);
                        } catch (Exception unused5) {
                            throw new o32();
                        }
                    }
                    throw new o32();
                default:
                    throw new o32();
            }
        } catch (o32 unused6) {
            return new x61(str, bundle, (byte) 0);
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}
}
