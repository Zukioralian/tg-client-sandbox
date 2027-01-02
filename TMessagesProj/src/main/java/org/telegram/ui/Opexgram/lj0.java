package org.telegram.ui.Opexgram;

import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Stories.recorder.HintView2;

/* loaded from: classes2.dex */
public final /* synthetic */ class lj0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;
    public final /* synthetic */ HintView2 c;

    public /* synthetic */ lj0(ChatActivityEnterView chatActivityEnterView, HintView2 hintView2, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
        this.c = hintView2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        HintView2 hintView2 = this.c;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                chatActivityEnterView.opex_lambda$showAutoRewriteHint$73(hintView2);
                break;
            default:
                chatActivityEnterView.opex_lambda$showAiButton$71(hintView2);
                break;
        }
    }
}
