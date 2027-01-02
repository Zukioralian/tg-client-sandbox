package org.telegram.ui.Opexgram;
import android.graphics.Canvas;

import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.ChatActivityEnterView;

import org.telegram.messenger.Utilities;
public final /* synthetic */ class wj0 implements Utilities.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;

    public /* synthetic */ wj0(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    @Override // org.telegram.messenger.Utilities.Callback
    public final void run(Object obj) {
        byte b = this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                chatActivityEnterView.opex_lambda$onSendLongClick$49((Canvas) obj);
                break;
            case 1:
                chatActivityEnterView.saveRichDraft((TL_iv.RichMessage) obj);
                break;
            case 2:
                chatActivityEnterView.opex_lambda$openAiEditor$65((CharSequence) obj);
                break;
            default:
                chatActivityEnterView.opex_lambda$askAi$61((String) obj);
                break;
        }
    }
}
