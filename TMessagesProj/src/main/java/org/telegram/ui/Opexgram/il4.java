package org.telegram.ui.Opexgram;
import android.text.TextUtils;
import org.telegram.messenger.MediaDataController;
import org.telegram.tgnet.TLRPC.TL_availableReaction;

public abstract class il4 {
    public static final /* synthetic */ int a = 0;

    static {
    }

    public static TLRPC.TL_availableReaction a(int i, String str) {
        if (TextUtils.isEmpty(str) || c(str)) {
            return null;
        }
        return MediaDataController.getInstance(i).getReactionsMap().get(str);
    }

    public static long b(String str) {
        if (!c(str)) {
            return 0L;
        }
        try {
            return Long.parseLong(str.substring("animated_".length()));
        } catch (Exception unused) {
            return 0L;
        }
    }

    public static boolean c(String str) {
        return str != null && str.startsWith("animated_");
    }
}
