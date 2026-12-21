package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;

public final class gm7 extends x2 {
    public static final Parcelable.Creator<gm7> CREATOR = new yi7((byte) 24);
    public final ao7 a;
    public final int b;
    public final int c;
    public final int d;

    public gm7(ao7 ao7Var, int i, int i2, int i3) {
        this.a = ao7Var;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final void b(hc0 hc0Var) {
        ao7 ao7Var = this.a;
        int i = this.b;
        if (i == 1) {
            hc0Var.onChannelOpened(ao7Var);
            return;
        }
        int i2 = this.d;
        int i3 = this.c;
        if (i == 2) {
            hc0Var.onChannelClosed(ao7Var, i3, i2);
            return;
        }
        if (i == 3) {
            hc0Var.onInputClosed(ao7Var, i3, i2);
        } else {
            if (i == 4) {
                hc0Var.onOutputClosed(ao7Var, i3, i2);
                return;
            }
            Log.w("ChannelEventParcelable", "Unknown type: " + i);
        }
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        int i = this.b;
        String num = i != 1 ? i != 2 ? i != 3 ? i != 4 ? Integer.toString(i) : "OUTPUT_CLOSED" : "INPUT_CLOSED" : "CHANNEL_CLOSED" : "CHANNEL_OPENED";
        int i2 = this.c;
        String num2 = i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 3 ? Integer.toString(i2) : "CLOSE_REASON_LOCAL_CLOSE" : "CLOSE_REASON_REMOTE_CLOSE" : "CLOSE_REASON_DISCONNECTED" : "CLOSE_REASON_NORMAL";
        StringBuilder s = rq5.s("ChannelEventParcelable[, channel=", valueOf, ", type=", num, ", closeReason=");
        s.append(num2);
        s.append(", appErrorCode=");
        s.append(this.d);
        s.append("]");
        return s.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.k(parcel, 2, this.a, i);
        d09.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        d09.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        d09.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        d09.s(parcel, r);
    }
}
