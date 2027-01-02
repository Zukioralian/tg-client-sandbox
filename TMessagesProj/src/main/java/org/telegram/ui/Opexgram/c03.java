package org.telegram.ui.Opexgram;

import java.util.ArrayList;
import org.telegram.messenger.LocationController;

/* loaded from: classes.dex */
public final /* synthetic */ class c03 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ LocationController b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ c03(LocationController locationController, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = locationController;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        LocationController locationController = this.b;
        switch (b) {
            case 0:
                locationController.opex_lambda$loadSharingLocations$15(arrayList);
                break;
            default:
                locationController.opex_lambda$loadSharingLocations$14(arrayList);
                break;
        }
    }
}
