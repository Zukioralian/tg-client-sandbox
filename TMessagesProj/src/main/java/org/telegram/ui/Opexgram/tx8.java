package org.telegram.ui.Opexgram;
import org.telegram.messenger.UserConfig;

public abstract class tx8 {
    public static volatile boolean a;
    public static volatile boolean b;

    public static boolean a() {
        for (int i = 0; i < 5; i++) {
            UserConfig userConfig = UserConfig.getInstance(i);
            if (userConfig.isClientActivated()) {
                long clientUserId = userConfig.getClientUserId();
                if (clientUserId == 0) {
                    continue;
                } else {
                    ib4 c = lb4.c(lb4.b, clientUserId);
                    if ((c == null ? 0 : c.a) > 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
