package org.telegram.ui.Opexgram;

public final class t31 extends u31 {
    public t31(CharSequence charSequence, byte b) {
        super(charSequence, switch (b) {
            case 2 -> "android.credentials.CreateCredentialException.TYPE_UNKNOWN";
            case 3 -> "androidx.credentials.TYPE_CREATE_CREDENTIAL_UNSUPPORTED_EXCEPTION";
            default -> "androidx.credentials.TYPE_CREATE_CREDENTIAL_PROVIDER_CONFIGURATION_EXCEPTION";
        });
    }

    public t31(CharSequence charSequence, String str) {
        super(charSequence, str);
        if (str.length() > 0) {
            return;
        }
        bq2.j("type must not be empty");
        throw null;
    }
}
