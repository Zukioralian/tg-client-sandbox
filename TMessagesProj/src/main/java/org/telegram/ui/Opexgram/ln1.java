package org.telegram.ui.Opexgram;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.Emoji;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

public final class ln1 implements Utilities.Callback {
    public final byte a;
    public final Runnable b;

    public ln1(Runnable runnable, byte b) {
        this.a = b;
        this.b = runnable;
    }

    @Override
    public final void run(Object obj) {
        switch (this.a) {
            case 0:
                Emoji.b(this.b, (TLRPC.TL_messages_stickerSet) obj);
                return;
            case 1:
                org.telegram.ui.Components.EmojiPacksAlert.l0(this.b, (ArrayList) obj);
                return;
            case 2:
                org.telegram.ui.LaunchActivity.y2(this.b, (String) obj);
                return;
            case 3:
                org.telegram.ui.LinkManager.r(this.b, (String) obj);
                return;
            default:
                String str = (String) obj;
                p74.u(str);
                if (!TextUtils.isEmpty(str)) {
                    this.b.run();
                }
                return;
        }
    }
}
