package org.telegram.ui.Opexgram;
import java.util.ArrayList;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.DispatchQueuePoolBackground;
import org.telegram.messenger.MessagesStorage;
import org.telegram.ui.Components.AlertsCreator;
import org.telegram.ui.Components.Paint.PaintTypeface;

public final /* synthetic */ class o9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;

    public /* synthetic */ o9(ArrayList arrayList, byte b) {
        this.a = b;
        this.b = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                AlertsCreator.w2(arrayList);
                break;
            case 1:
                AndroidUtilities.recycleWeaklyReferencedBitmaps(arrayList);
                break;
            case 2:
                AndroidUtilities.queueBitmapRecycling(arrayList);
                break;
            case 3:
                DispatchQueuePoolBackground.opex_lambda$finishCollectUpdateRunnables$3(arrayList);
                break;
            case 4:
                DispatchQueuePoolBackground.opex_lambda$finishCollectUpdateRunnables$2(arrayList);
                break;
            case 5:
                MessagesStorage.opex_lambda$updateWidgets$186(arrayList);
                break;
            case 6:
                MessagesStorage.opex_lambda$getWallpapers$97(arrayList);
                break;
            default:
                PaintTypeface.f(arrayList);
                break;
        }
    }
}
