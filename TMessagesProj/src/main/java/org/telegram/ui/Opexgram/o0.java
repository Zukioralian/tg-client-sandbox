package org.telegram.ui.Opexgram;

public final class o0 {
    public final String a;

    public o0(byte b) {
        this(typeFor(b));
    }

    private static String typeFor(byte b) {
        switch (b) {
            case 1:
                return "androidx.credentials.TYPE_CONSTRAINT_ERROR";
            case 2:
                return "androidx.credentials.TYPE_DATA_CLONE_ERROR";
            case 3:
                return "androidx.credentials.TYPE_DATA_ERROR";
            case 4:
                return "androidx.credentials.TYPE_ENCODING_ERROR";
            case 5:
                return "androidx.credentials.TYPE_HIERARCHY_REQUEST_ERROR";
            case 6:
                return "androidx.credentials.TYPE_IN_USE_ATTRIBUTE_ERROR";
            case 7:
                return "androidx.credentials.TYPE_INVALID_CHARACTER_ERROR";
            case 8:
                return "androidx.credentials.TYPE_INVALID_MODIFICATION_ERROR";
            case 9:
                return "androidx.credentials.TYPE_INVALID_NODE_TYPE_ERROR";
            case 10:
                return "androidx.credentials.TYPE_INVALID_STATE_ERROR";
            case 11:
                return "androidx.credentials.TYPE_NAMESPACE_ERROR";
            case 12:
                return "androidx.credentials.TYPE_NETWORK_ERROR";
            case 13:
                return "androidx.credentials.TYPE_NO_MODIFICATION_ALLOWED_ERROR";
            case 14:
                return "androidx.credentials.TYPE_NOT_ALLOWED_ERROR";
            case 15:
                return "androidx.credentials.TYPE_NOT_FOUND_ERROR";
            case 16:
                return "androidx.credentials.TYPE_NOT_READABLE_ERROR";
            case 17:
                return "androidx.credentials.TYPE_NOT_SUPPORTED_ERROR";
            case 18:
                return "androidx.credentials.TYPE_OPERATION_ERROR";
            case 19:
                return "androidx.credentials.TYPE_OPT_OUT_ERROR";
            case 20:
                return "androidx.credentials.TYPE_QUOTA_EXCEEDED_ERROR";
            case 21:
                return "androidx.credentials.TYPE_READ_ONLY_ERROR";
            case 22:
                return "androidx.credentials.TYPE_SECURITY_ERROR";
            case 23:
                return "androidx.credentials.TYPE_SYNTAX_ERROR";
            case 24:
                return "androidx.credentials.TYPE_TIMEOUT_ERROR";
            case 25:
                return "androidx.credentials.TYPE_TRANSACTION_INACTIVE_ERROR";
            case 26:
                return "androidx.credentials.TYPE_UNKNOWN_ERROR";
            case 27:
                return "androidx.credentials.TYPE_VERSION_ERROR";
            case 28:
                return "androidx.credentials.TYPE_WRONG_DOCUMENT_ERROR";
            default:
                return "androidx.credentials.TYPE_ABORT_ERROR";
        }
    }

    public o0(String str) {
        this.a = str;
    }
}
