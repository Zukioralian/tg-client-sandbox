package org.telegram.ui.Opexgram;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.MessagesStorage;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.ui.NewsLinks;
import org.telegram.ui.Stories.RtcLivePlayer;
import org.telegram.ui.Wallet.GramWallet;

public final /* synthetic */ class k80 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ k80(NewsLinks newsLinks, boolean z, String str, boolean z2) {
        this.a = (byte) 4;
        this.d = newsLinks;
        this.b = z;
        this.e = str;
        this.c = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        boolean z2 = this.b;
        Object obj = this.e;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                CameraController.c((CameraController) obj2, obj, z2, z);
                break;
            case 1:
                GramWallet.Y((GramWallet) obj2, (Utilities.Callback) obj, z2, z);
                break;
            case 2:
                ((MessagesStorage) obj2).opex_lambda$updateUsers$236((ArrayList) obj, z2, z);
                break;
            case 3:
                ((MessagesStorage) obj2).opex_lambda$saveDialogFilter$91((MessagesController.DialogFilter) obj, z2, z);
                break;
            case 4:
                NewsLinks.c0((NewsLinks) obj2, z2, (String) obj, z);
                break;
            case 5:
                RtcLivePlayer.y((RtcLivePlayer) obj2, (NativeInstance) obj, z2, z);
                break;
            default:
                ((AtomicBoolean) obj).set(false);
                ((by5) ((h07) obj2).c).g(z2, z);
                break;
        }
    }

    public /* synthetic */ k80(Object obj, Object obj2, boolean z, boolean z2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = z2;
    }
}
