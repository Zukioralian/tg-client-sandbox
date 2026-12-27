package org.telegram.ui.Opexgram;

public final class wt0 extends Exception {
    public wt0(String message) {
        this("android.credentials.ClearCredentialStateException.TYPE_UNKNOWN", message);
    }

    public wt0(String type, String message) {
        super(message);
    }
}
