package org.telegram.ui.Opexgram;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.UserConfig;

public abstract class so4 {
    public static void a() {
        for (int i = 0; i < 5; i++) {
            if (UserConfig.getInstance(i).isClientActivated()) {
                NotificationCenter.getInstance(i).postNotificationName(NotificationCenter.storiesUpdated, new Object[0]);
            }
        }
    }
}
