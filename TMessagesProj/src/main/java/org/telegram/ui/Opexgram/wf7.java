package org.telegram.ui.Opexgram;
import android.os.IBinder;
import android.os.IInterface;

public final class wf7 extends f82 {
    @Override // uu
    public final /* bridge */ /* synthetic */ IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.appdatasearch.internal.ILightweightAppDataSearch");
        return queryLocalInterface instanceof ye7 ? (ye7) queryLocalInterface : new ye7(iBinder);
    }

    @Override // uu
    public final int i() {
        return 12600000;
    }

    @Override // uu
    public final String l() {
        return "com.google.android.gms.appdatasearch.internal.ILightweightAppDataSearch";
    }

    @Override // uu
    public final String n() {
        return "com.google.android.gms.icing.LIGHTWEIGHT_INDEX_SERVICE";
    }

    @Override // uu
    public final boolean x() {
        return true;
    }
}
