package org.telegram.ui.Opexgram;
import com.google.android.gms.common.api.Status;

public class we extends Exception {

    @Deprecated
    protected final Status mStatus;

    public we(Status status) {
        super(message(status));
        this.mStatus = status;
    }

    private static String message(Status status) {
        int code = status.getStatusCode();
        String text = status.getStatusMessage();
        text = text == null ? "" : text;
        StringBuilder builder = new StringBuilder(String.valueOf(code).length() + 2 + String.valueOf(text).length());
        builder.append(code);
        builder.append(": ");
        builder.append(text);
        return builder.toString();
    }

    public Status getStatus() {
        return this.mStatus;
    }

    public int getStatusCode() {
        return this.mStatus.getStatusCode();
    }

    @Deprecated
    public String getStatusMessage() {
        return this.mStatus.getStatusMessage();
    }
}
