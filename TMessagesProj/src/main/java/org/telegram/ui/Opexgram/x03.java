package org.telegram.ui.Opexgram;
import java.util.logging.Logger;

public abstract class x03 {
    public static x03 a(Class cls) {
        if (System.getProperty("java.vm.name").equalsIgnoreCase("Dalvik")) {
            String simpleName = cls.getSimpleName();
            fd fdVar = new fd((byte) 0);
            fdVar.b = simpleName;
            return fdVar;
        }
        String simpleName2 = cls.getSimpleName();
        fd fdVar2 = new fd((byte) 1);
        fdVar2.b = Logger.getLogger(simpleName2);
        return fdVar2;
    }

    public abstract void b(String str);
}
