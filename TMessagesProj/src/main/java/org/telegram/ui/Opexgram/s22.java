package org.telegram.ui.Opexgram;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import org.telegram.tgnet.ConnectionsManager;

public final class s22 implements Parcelable {
    public static final Parcelable.Creator<s22> CREATOR = new d50((byte) 20);
    public final String a;
    public final String b;
    public final boolean c;
    public final int d;
    public final int e;
    public final String f;
    public final boolean h;
    public final boolean l;
    public final boolean n;
    public final Bundle p;
    public final boolean r;
    public final int s;
    public Bundle t;

    public s22(Parcel parcel) {
        this.a = parcel.readString();
        this.b = parcel.readString();
        this.c = parcel.readInt() != 0;
        this.d = parcel.readInt();
        this.e = parcel.readInt();
        this.f = parcel.readString();
        this.h = parcel.readInt() != 0;
        this.l = parcel.readInt() != 0;
        this.n = parcel.readInt() != 0;
        this.p = parcel.readBundle();
        this.r = parcel.readInt() != 0;
        this.t = parcel.readBundle();
        this.s = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(ConnectionsManager.RequestFlagNeedQuickAck);
        sb.append("FragmentState{");
        sb.append(this.a);
        sb.append(" (");
        sb.append(this.b);
        sb.append(")}:");
        if (this.c) {
            sb.append(" fromLayout");
        }
        int i = this.e;
        if (i != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(i));
        }
        String str = this.f;
        if (str != null && !str.isEmpty()) {
            sb.append(" tag=");
            sb.append(str);
        }
        if (this.h) {
            sb.append(" retainInstance");
        }
        if (this.l) {
            sb.append(" removing");
        }
        if (this.n) {
            sb.append(" detached");
        }
        if (this.r) {
            sb.append(" hidden");
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeInt(this.c ? 1 : 0);
        parcel.writeInt(this.d);
        parcel.writeInt(this.e);
        parcel.writeString(this.f);
        parcel.writeInt(this.h ? 1 : 0);
        parcel.writeInt(this.l ? 1 : 0);
        parcel.writeInt(this.n ? 1 : 0);
        parcel.writeBundle(this.p);
        parcel.writeInt(this.r ? 1 : 0);
        parcel.writeBundle(this.t);
        parcel.writeInt(this.s);
    }

    public s22(m12 m12Var) {
        this.a = m12Var.getClass().getName();
        this.b = m12Var.mWho;
        this.c = m12Var.mFromLayout;
        this.d = m12Var.mFragmentId;
        this.e = m12Var.mContainerId;
        this.f = m12Var.mTag;
        this.h = m12Var.mRetainInstance;
        this.l = m12Var.mRemoving;
        this.n = m12Var.mDetached;
        this.p = m12Var.mArguments;
        this.r = m12Var.mHidden;
        this.s = m12Var.mMaxState.ordinal();
    }
}
