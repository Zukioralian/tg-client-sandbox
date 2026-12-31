package org.telegram.ui.Opexgram;

import org.telegram.ui.LocationActivity;

/* loaded from: classes3.dex */
public final /* synthetic */ class pz2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ LocationActivity b;

    public /* synthetic */ pz2(LocationActivity locationActivity, byte b) {
        this.a = b;
        this.b = locationActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        LocationActivity locationActivity = this.b;
        switch (b) {
            case 0:
                LocationActivity.I(locationActivity);
                break;
            case 1:
                LocationActivity.w(locationActivity);
                break;
            case 2:
                LocationActivity.H(locationActivity);
                break;
            case 3:
                LocationActivity.u(locationActivity);
                break;
            case 4:
                LocationActivity.M(locationActivity);
                break;
            case 5:
                LocationActivity.A(locationActivity);
                break;
            case 6:
                LocationActivity.N(locationActivity);
                break;
            case 7:
                LocationActivity.z(locationActivity);
                break;
            default:
                LocationActivity.B(locationActivity);
                break;
        }
    }
}
