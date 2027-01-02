package org.telegram.ui.Opexgram;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;

public abstract class qo8 {
    public static void a(String str, boolean z) {
        try {
        if (z) {
            return;
        }
        qj2 qj2Var = sj2.b;
        throw new q72(str, gb5.e);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public static boolean b(String str) {
        try {
        EGLDisplay eglGetDisplay = EGL14.eglGetDisplay(0);
        a("No EGL display.", !eglGetDisplay.equals(EGL14.EGL_NO_DISPLAY));
        a("Error in eglInitialize.", EGL14.eglInitialize(eglGetDisplay, new int[1], 0, new int[1], 0));
        int eglGetError = EGL14.eglGetError();
        if (eglGetError == 12288) {
            String eglQueryString = EGL14.eglQueryString(eglGetDisplay, 12373);
            return eglQueryString != null && eglQueryString.contains(str);
        }
        throw new q72("Error in getDefaultEglDisplay, error code: 0x" + Integer.toHexString(eglGetError), sj2.u(Integer.valueOf(eglGetError)));

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}
}
