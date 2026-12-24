package org.telegram.ui.Opexgram;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.ArrayMap;
import android.util.Log;
import java.util.ArrayDeque;

public final class e50 implements Parcelable {
    public static final Parcelable.Creator<e50> CREATOR = new d50((byte) (0));
    public final Bundle a;

    public e50(Object obj) {
        ArrayMap arrayMap = s50.a;
        String i = s50.i(obj.getClass());
        if (Log.isLoggable("CarApp.Bun", 3)) {
            Log.d("CarApp.Bun", "Bundling ".concat(i));
        }
        this.a = s50.o(obj, i, new q50(null, "", new ArrayDeque()));
    }

    public final Object a() {
        ArrayMap arrayMap = s50.a;
        boolean isLoggable = Log.isLoggable("CarApp.Bun", 3);
        Bundle bundle = this.a;
        if (isLoggable) {
            String str = (String) s50.b.get(Integer.valueOf(bundle.getInt("tag_class_type")));
            if (str == null) {
                str = "unknown";
            }
            Log.d("CarApp.Bun", "Unbundling ".concat(str));
        }
        return s50.f(bundle, new q50(null, "", new ArrayDeque()));
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeBundle(this.a);
    }

    public e50(Bundle bundle) {
        this.a = bundle;
    }
}
