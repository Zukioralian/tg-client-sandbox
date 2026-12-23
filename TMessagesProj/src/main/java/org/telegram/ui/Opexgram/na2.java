package org.telegram.ui.Opexgram;

import android.media.session.MediaSessionManager;

public abstract class na2 {
    public static void b(int pid, int uid, String packageName) {
        new MediaSessionManager.RemoteUserInfo(packageName, pid, uid);
    }
}
