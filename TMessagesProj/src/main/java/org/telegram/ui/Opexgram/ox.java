package org.telegram.ui.Opexgram;
import android.content.DialogInterface;
import java.lang.ref.WeakReference;

public final class ox implements DialogInterface.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final Object b;

    public ox(px pxVar) {
        this.b = new WeakReference(pxVar);
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                WeakReference weakReference = (WeakReference) obj;
                if (weakReference.get() != null) {
                    ((px) weakReference.get()).e(true);
                    break;
                }
                break;
            default:
                ((dx1) obj).c.e(true);
                break;
        }
    }

    public ox(dx1 dx1Var) {
        this.b = dx1Var;
    }
}
