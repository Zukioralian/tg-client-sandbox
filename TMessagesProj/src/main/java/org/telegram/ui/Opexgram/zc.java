package org.telegram.ui.Opexgram;
import android.net.Uri;

public final /* synthetic */ class zc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bd b;

    public /* synthetic */ zc(bd bdVar, byte b) {
        this.a = b;
        this.b = bdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bd bdVar = this.b;
        switch (b) {
            case 0:
                bdVar.a.unregisterReceiver(bdVar.d);
                break;
            case 1:
                bdVar.a();
                break;
            default:
                Uri uri = bd.g;
                bdVar.b();
                break;
        }
    }
}
