package org.telegram.ui.Opexgram;

public final class e62 extends f62 {
    public e62(CharSequence charSequence, byte b) {
        this(charSequence, typeFor(b));
    }

    private static String typeFor(byte b) {
        switch (b) {
            case 2:
                return "android.credentials.GetCredentialException.TYPE_UNKNOWN";
            case 3:
                return "androidx.credentials.TYPE_GET_CREDENTIAL_UNSUPPORTED_EXCEPTION";
            default:
                return "androidx.credentials.TYPE_GET_CREDENTIAL_PROVIDER_CONFIGURATION_EXCEPTION";
        }
    }

    public e62(CharSequence charSequence, String str) {
        super(charSequence, str);
        if (str.length() > 0) {
            return;
        }
        bq2.j("type must not be empty");
        throw null;
    }
}
