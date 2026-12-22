package org.telegram.ui.Opexgram;
import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.car.app.navigation.model.Maneuver;
import java.util.Arrays;

public final class sz0 extends x2 {
    public final int a;
    public final int b;
    public final PendingIntent c;
    public final String d;
    public final Integer e;
    public static final sz0 f = new sz0(0, null, null);
    public static final Parcelable.Creator<sz0> CREATOR = new ke7((byte) 2);

    public sz0(int i, int i2, PendingIntent pendingIntent, String str, Integer num) {
        this.a = i;
        this.b = i2;
        this.c = pendingIntent;
        this.d = str;
        this.e = num;
    }

    public static String d(int i) {
        if (i == 99) {
            return "UNFINISHED";
        }
        if (i == 1500) {
            return "DRIVE_EXTERNAL_STORAGE_REQUIRED";
        }
        switch (i) {
            case -1:
                return "UNKNOWN";
            case 0:
                return "SUCCESS";
            case 1:
                return "SERVICE_MISSING";
            case 2:
                return "SERVICE_VERSION_UPDATE_REQUIRED";
            case 3:
                return "SERVICE_DISABLED";
            case 4:
                return "SIGN_IN_REQUIRED";
            case 5:
                return "INVALID_ACCOUNT";
            case 6:
                return "RESOLUTION_REQUIRED";
            case 7:
                return "NETWORK_ERROR";
            case 8:
                return "INTERNAL_ERROR";
            case 9:
                return "SERVICE_INVALID";
            case 10:
                return "DEVELOPER_ERROR";
            case 11:
                return "LICENSE_CHECK_FAILED";
            default:
                switch (i) {
                    case 13:
                        return "CANCELED";
                    case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                        return "TIMEOUT";
                    case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                        return "INTERRUPTED";
                    case 16:
                        return "API_UNAVAILABLE";
                    case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                        return "SIGN_IN_FAILED";
                    case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                        return "SERVICE_UPDATING";
                    case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                        return "SERVICE_MISSING_PERMISSION";
                    case 20:
                        return "RESTRICTED_PROFILE";
                    case 21:
                        return "API_VERSION_UPDATE_REQUIRED";
                    case 22:
                        return "RESOLUTION_ACTIVITY_NOT_FOUND";
                    case 23:
                        return "API_DISABLED";
                    case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                        return "API_DISABLED_FOR_CONNECTION";
                    case Maneuver.TYPE_FORK_LEFT /* 25 */:
                        return "API_INSTALL_REQUIRED";
                    default:
                        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 20);
                        sb.append("UNKNOWN_ERROR_CODE(");
                        sb.append(i);
                        sb.append(")");
                        return sb.toString();
                }
        }
    }

    public final boolean b() {
        return (this.b == 0 || this.c == null) ? false : true;
    }

    public final boolean c() {
        return this.b == 0;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof sz0)) {
            return false;
        }
        sz0 sz0Var = (sz0) obj;
        return this.b == sz0Var.b && rx8.a(this.c, sz0Var.c) && rx8.a(this.d, sz0Var.d) && rx8.a(this.e, sz0Var.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.b), this.c, this.d, this.e});
    }

    public final String toString() {
        pr1 pr1Var = new pr1(this);
        pr1Var.o(d(this.b), "statusCode");
        pr1Var.o(this.c, "resolution");
        pr1Var.o(this.d, "message");
        pr1Var.o(this.e, "clientMethodKey");
        return pr1Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        d09.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        d09.k(parcel, 3, this.c, i);
        d09.l(parcel, 4, this.d);
        d09.i(parcel, 5, this.e);
        d09.s(parcel, r);
    }

    public sz0(int i, PendingIntent pendingIntent, String str) {
        this(1, i, pendingIntent, str, null);
    }
}
