package android.support.v4.media;

import android.os.Parcel;
import android.os.Parcelable;
import org.telegram.ui.Opexgram.d50;

public class MediaBrowserCompat {

    public static final class MediaItem implements Parcelable {
        public static final Parcelable.Creator<MediaItem> CREATOR = new d50((byte) 25);
        public final int a;
        public final MediaDescriptionCompat b;

        public MediaItem(Parcel parcel) {
            this.a = parcel.readInt();
            this.b = (MediaDescriptionCompat) MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("MediaItem{mFlags=");
            sb.append(this.a);
            sb.append(", mDescription=");
            sb.append(this.b);
            sb.append('}');
            return sb.toString();
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.a);
            this.b.writeToParcel(parcel, i);
        }
    }
}
