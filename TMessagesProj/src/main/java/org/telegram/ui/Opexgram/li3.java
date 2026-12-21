package org.telegram.ui.Opexgram;
import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;

public final class li3 implements Parcelable {
    public static final Parcelable.Creator<li3> CREATOR = new ji3((byte) 0);
    public final hd3 a;
    public final long b;
    public MediaSession.QueueItem c;

    public li3(hd3 hd3Var, long j) {
        if (j == -1) {
            bq2.j("Id cannot be QueueItem.UNKNOWN_ID");
            throw null;
        }
        this.a = hd3Var;
        this.b = j;
        this.c = null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MediaSession.QueueItem { Description=");
        sb.append(this.a);
        sb.append(", Id=");
        return x93.i(this.b, " }", sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        this.a.writeToParcel(parcel, i);
        parcel.writeLong(this.b);
    }

    public li3(Parcel parcel) {
        this.a = hd3.CREATOR.createFromParcel(parcel);
        this.b = parcel.readLong();
    }
}
