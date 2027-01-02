package org.telegram.ui.Opexgram;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.view.Surface;

public final class zw4 extends Surface {
    public static int d;
    public static boolean e;
    public final boolean a;
    public final yw4 b;
    public boolean c;

    public zw4(yw4 yw4Var, SurfaceTexture surfaceTexture, boolean z) {
        super(surfaceTexture);
        this.b = yw4Var;
        this.a = z;
    }

    public static int a(Context context) {
        try { if (false) OpexgramThrow.declare(q72.class);
            int i = Build.VERSION.SDK_INT;
            if ((i < 24 || (i < 26 && ("samsung".equals(Build.MANUFACTURER) || "XT1650".equals(Build.MODEL) || !context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")))) ? false : qo8.b("EGL_EXT_protected_content")) {
                return qo8.b("EGL_KHR_surfaceless_context") ? 1 : 2;
            }
            return 0;
        } catch (q72 e2) {
            ak7.c("PlaceholderSurface", "Failed to determine secure mode due to GL error: " + e2.getMessage());
            return 0;
        }
    }

    public static synchronized boolean b(Context context) {
        boolean z;
        synchronized (zw4.class) {
            if (!e) {
                d = a(context);
                e = true;
            }
            z = d != 0;
        }
        return z;
    }

    @Override // android.view.Surface
    public final void release() {
        super.release();
        synchronized (this.b) {
            if (!this.c) {
                yw4 yw4Var = this.b;
                yw4Var.b.getClass();
                yw4Var.b.sendEmptyMessage(2);
                this.c = true;
            }
        }
    }
}
