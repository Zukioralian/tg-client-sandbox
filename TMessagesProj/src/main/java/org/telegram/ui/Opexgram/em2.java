package org.telegram.ui.Opexgram;
import java.util.Arrays;

public abstract class em2 {
    public static final td0 a = new td0();

    public static boolean a(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    public static void b(RuntimeException runtimeException, String str) {
        StackTraceElement[] stackTrace = runtimeException.getStackTrace();
        int length = stackTrace.length;
        int i = -1;
        for (int i2 = 0; i2 < length; i2++) {
            if (str.equals(stackTrace[i2].getClassName())) {
                i = i2;
            }
        }
        runtimeException.setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTrace, i + 1, length));
    }

    public static void c(String str) {
        vx0 vx0Var = new vx0(x93.j("lateinit property ", str, " has not been initialized"));
        b(vx0Var, em2.class.getName());
        throw vx0Var;
    }
}
