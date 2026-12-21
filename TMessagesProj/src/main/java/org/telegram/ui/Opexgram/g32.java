package org.telegram.ui.Opexgram;
import android.graphics.Bitmap;
import org.telegram.tgnet.ConnectionsManager;

public final /* synthetic */ class g32 implements f42 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g32(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // f42
    public final Object apply(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                k32 k32Var = (k32) obj2;
                xl6 xl6Var = (xl6) obj;
                if (xl6Var == null) {
                    return null;
                }
                if ((k32Var.b & ConnectionsManager.RequestFlagListenAfterCancel) == 0 || !dv0.e(xl6Var.g)) {
                    return xl6Var;
                }
                return null;
            case 1:
                fx3 fx3Var = (fx3) obj2;
                xl6 xl6Var2 = (xl6) obj;
                if (xl6Var2 == null) {
                    return null;
                }
                if ((fx3Var.b & ConnectionsManager.RequestFlagDoNotWaitFloodWait) == 0 || !dv0.e(xl6Var2.g)) {
                    return xl6Var2;
                }
                return null;
            case 2:
                Bitmap bitmap = (Bitmap) obj;
                int height = bitmap.getHeight();
                int width = bitmap.getWidth();
                oj2 oj2Var = (oj2) ((pr1) obj2).c;
                if (!oj2Var.a(Math.max(height, width))) {
                    return bitmap;
                }
                if (oj2Var.a(height)) {
                    height--;
                }
                if (oj2Var.a(width)) {
                    width--;
                }
                return om.d(Bitmap.createScaledBitmap(bitmap, width, height, true));
            default:
                Bitmap bitmap2 = (Bitmap) obj;
                int width2 = bitmap2.getWidth();
                int i = ((i8) obj2).b;
                if (width2 > i || bitmap2.getHeight() > i) {
                    float f = i;
                    float width3 = bitmap2.getWidth();
                    float height2 = bitmap2.getHeight();
                    float min = Math.min(f / width3, f / height2);
                    bitmap2 = Bitmap.createScaledBitmap(bitmap2, (int) (width3 * min), (int) (height2 * min), true);
                }
                return om.d(bitmap2);
        }
    }
}
