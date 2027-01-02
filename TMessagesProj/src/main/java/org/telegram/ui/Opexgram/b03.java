package org.telegram.ui.Opexgram;

import org.telegram.messenger.LocationController;

/* loaded from: classes.dex */
public final /* synthetic */ class b03 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ LocationController b;
    public final /* synthetic */ LocationController.SharingLocationInfo c;

    public /* synthetic */ b03(LocationController locationController, LocationController.SharingLocationInfo sharingLocationInfo, byte b) {
        this.a = b;
        this.b = locationController;
        this.c = sharingLocationInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        LocationController.SharingLocationInfo sharingLocationInfo = this.c;
        LocationController locationController = this.b;
        switch (b) {
            case 0:
                locationController.opex_lambda$removeSharingLocation$20(sharingLocationInfo);
                break;
            case 1:
                locationController.opex_lambda$broadcastLastKnownLocation$6(sharingLocationInfo);
                break;
            default:
                locationController.opex_lambda$update$8(sharingLocationInfo);
                break;
        }
    }
}
