package org.telegram.ui.Opexgram;
import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.versionedparcelable.VersionedParcelable;

public final class mi3 implements Parcelable {
    public static final Parcelable.Creator<mi3> CREATOR = new ji3((byte) 2);
    public final MediaSession.Token b;
    public sh2 c;
    public final Object a = new Object();
    public VersionedParcelable d = null;

    public mi3(MediaSession.Token token, ci3 ci3Var) {
        this.b = token;
        this.c = ci3Var;
    }

    public final sh2 a() {
        sh2 sh2Var;
        synchronized (this.a) {
            sh2Var = this.c;
        }
        return sh2Var;
    }

    public final void b(sh2 sh2Var) {
        synchronized (this.a) {
            this.c = sh2Var;
        }
    }

    public final void c(VersionedParcelable token2) {
        synchronized (this.a) {
            this.d = token2;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof mi3) {
            return this.b.equals(((mi3) obj).b);
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.b, i);
    }
}
