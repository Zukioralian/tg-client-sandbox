package org.telegram.ui.Opexgram;

import java.util.ArrayList;
import org.telegram.messenger.MediaDataController;
import org.telegram.messenger.Utilities;

/* loaded from: classes.dex */
public final /* synthetic */ class rz implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Utilities.Callback b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ rz(Utilities.Callback callback, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = callback;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        Utilities.Callback callback = this.b;
        switch (b) {
            case 0:
                callback.run(arrayList);
                break;
            case 1:
                callback.run(arrayList);
                break;
            case 2:
                callback.run(arrayList);
                break;
            case 3:
                callback.run(arrayList);
                break;
            case 4:
                MediaDataController.lambda$loadStickers$92(callback, arrayList);
                break;
            default:
                callback.run(arrayList);
                break;
        }
    }
}
