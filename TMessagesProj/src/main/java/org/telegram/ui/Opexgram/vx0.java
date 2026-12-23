package org.telegram.ui.Opexgram;
import android.os.Parcel;

public class vx0 extends RuntimeException {
    public vx0(String str, Parcel parcel) {
        super(messageWithParcelPosition(str, parcel));
    }

    private static String messageWithParcelPosition(String str, Parcel parcel) {
        int dataPosition = parcel.dataPosition();
        int dataSize = parcel.dataSize();
        StringBuilder sb = new StringBuilder(str.length() + 13
                + String.valueOf(dataPosition).length() + 6
                + String.valueOf(dataSize).length());
        sb.append(str);
        sb.append(" Parcel: pos=");
        sb.append(dataPosition);
        sb.append(" size=");
        sb.append(dataSize);
        return sb.toString();
    }

    public vx0(String message) {
        super(message);
    }

    public vx0(Throwable cause) {
        super(cause);
    }

    public vx0(String message, Throwable cause) {
        super(message, cause);
    }
    public vx0() {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}
