package org.telegram.ui.Opexgram;
import java.lang.ref.WeakReference;

public final class cx implements Runnable {
    public final /* synthetic */ byte a;
    public final WeakReference b;

    public cx(px pxVar, byte b) {
        this.a = b;
        switch (b) {
            case 2:
                this.b = new WeakReference(pxVar);
                break;
            default:
                this.b = new WeakReference(pxVar);
                break;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        WeakReference weakReference = this.b;
        switch (b) {
            case 0:
                if (weakReference.get() != null) {
                    ((dx) weakReference.get()).q();
                    break;
                }
                break;
            case 1:
                if (weakReference.get() != null) {
                    ((px) weakReference.get()).n = false;
                    break;
                }
                break;
            default:
                if (weakReference.get() != null) {
                    ((px) weakReference.get()).o = false;
                    break;
                }
                break;
        }
    }

    public cx(dx dxVar) {
        this.a = (byte) 0;
        this.b = new WeakReference(dxVar);
    }
}
