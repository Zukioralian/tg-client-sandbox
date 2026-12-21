package org.telegram.ui.Opexgram;
import android.os.Build;
import org.telegram.tgnet.ConnectionsManager;

public abstract class qc7 {
    public static final int a;

    static {
        a = Build.VERSION.SDK_INT >= 31 ? ConnectionsManager.FileTypeVideo : 0;
    }
}
