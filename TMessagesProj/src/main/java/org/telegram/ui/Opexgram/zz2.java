package org.telegram.ui.Opexgram;

import android.location.Location;
import org.telegram.messenger.LocationController;

/* loaded from: classes.dex */
public final /* synthetic */ class zz2 implements n01 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ LocationController b;

    public /* synthetic */ zz2(LocationController locationController, byte b) {
        this.a = b;
        this.b = locationController;
    }

    @Override // org.telegram.ui.Opexgram.n01
    public final void accept(Object obj) {
        byte b = this.a;
        LocationController locationController = this.b;
        switch (b) {
            case 0:
                locationController.setLastKnownLocation((Location) obj);
                break;
            default:
                locationController.opex_lambda$onConnected$4((Integer) obj);
                break;
        }
    }
}
