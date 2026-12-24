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
                locationActivity.lambda$createView$7();
                break;
            case 1:
                locationActivity.lambda$getRecentLocations$42();
                break;
            case 2:
                locationActivity.lambda$createView$18();
                break;
            case 3:
                locationActivity.lambda$setupGlass$25();
                break;
            case 4:
                locationActivity.lambda$createView$3();
                break;
            case 5:
                locationActivity.lambda$openProximityAlert$30();
                break;
            case 6:
                locationActivity.lambda$onMapInit$36();
                break;
            case 7:
                locationActivity.lambda$onMapInit$36();
                break;
            default:
                locationActivity.lambda$createView$19();
                break;
        }
    }
}
