package org.telegram.ui.Opexgram;
import org.telegram.messenger.UserConfig;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.*;

public abstract class nb4 {
    public static boolean a(int i) {
        TLGen_User currentUser;
        return i >= 0 && i < 5 && (currentUser = UserConfig.getInstance(i).getCurrentUser()) != null && currentUser.bot;
    }

    public static boolean b(TLRPC.TL_error tL_error) {
        String str;
        return tL_error != null && (str = tL_error.text) != null && str.contains("BOT_METHOD_INVALID") && a(UserConfig.selectedAccount);
    }
}
