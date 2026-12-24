package org.telegram.ui.Opexgram;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.SelectAnimatedEmojiDialog;

/* loaded from: classes3.dex */
public final /* synthetic */ class in5 implements Utilities.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ LinkedHashSet b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ in5(LinkedHashSet linkedHashSet, Runnable runnable, byte b) {
        this.a = b;
        this.b = linkedHashSet;
        this.c = runnable;
    }

    @Override // org.telegram.messenger.Utilities.Callback
    public final void run(Object obj) {
        switch (this.a) {
            case 0:
                SelectAnimatedEmojiDialog.lambda$search$22(this.b, this.c, (ArrayList) obj);
                break;
            default:
                SelectAnimatedEmojiDialog.lambda$search$20(this.b, this.c, (TLRPC.TL_emojiList) obj);
                break;
        }
    }
}
