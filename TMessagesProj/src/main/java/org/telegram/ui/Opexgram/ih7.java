package org.telegram.ui.Opexgram;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

public final class ih7 extends p87 implements uh7 {
    public ih7(android.os.IBinder binder, String descriptor, byte discriminator) {
        super(binder, descriptor, discriminator);
    }

    public final Bundle A(String str, String str2, String str3) {
        Parcel v = v();
        v.writeInt(3);
        v.writeString(str);
        v.writeString(str2);
        v.writeString(str3);
        Parcel w = w(v, 4);
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle = (Bundle) qi7.a(w);
        w.recycle();
        return bundle;
    }

    public final Bundle B(int i, String str, String str2, String str3, Bundle bundle) {
        Parcel v = v();
        v.writeInt(i);
        v.writeString(str);
        v.writeString(str2);
        v.writeString(str3);
        int i2 = qi7.a;
        v.writeInt(1);
        bundle.writeToParcel(v, 0);
        Parcel w = w(v, 11);
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle2 = (Bundle) qi7.a(w);
        w.recycle();
        return bundle2;
    }

    public final Bundle C(int i, String str, String str2, Bundle bundle, Bundle bundle2) {
        Parcel v = v();
        v.writeInt(i);
        v.writeString(str);
        v.writeString(str2);
        int i2 = qi7.a;
        v.writeInt(1);
        bundle.writeToParcel(v, 0);
        v.writeInt(1);
        bundle2.writeToParcel(v, 0);
        Parcel w = w(v, 901);
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle3 = (Bundle) qi7.a(w);
        w.recycle();
        return bundle3;
    }

    public final Bundle x(String str, String str2, Bundle bundle) {
        Parcel v = v();
        v.writeInt(9);
        v.writeString(str);
        v.writeString(str2);
        int i = qi7.a;
        v.writeInt(1);
        bundle.writeToParcel(v, 0);
        Parcel w = w(v, 12);
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle2 = (Bundle) qi7.a(w);
        w.recycle();
        return bundle2;
    }

    public final Bundle y(String str, String str2, String str3) {
        Parcel v = v();
        v.writeInt(3);
        v.writeString(str);
        v.writeString(str2);
        v.writeString(str3);
        v.writeString(null);
        Parcel w = w(v, 3);
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle = (Bundle) qi7.a(w);
        w.recycle();
        return bundle;
    }

    public final Bundle z(int i, String str, String str2, String str3, Bundle bundle) {
        Parcel v = v();
        v.writeInt(i);
        v.writeString(str);
        v.writeString(str2);
        v.writeString(str3);
        v.writeString(null);
        int i2 = qi7.a;
        v.writeInt(1);
        bundle.writeToParcel(v, 0);
        Parcel w = w(v, 8);
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle2 = (Bundle) qi7.a(w);
        w.recycle();
        return bundle2;
    }
}
