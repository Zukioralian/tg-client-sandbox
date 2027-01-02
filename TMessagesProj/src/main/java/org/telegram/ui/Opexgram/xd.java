package org.telegram.ui.Opexgram;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.AnimatedEmojiDrawable;

public final /* synthetic */ class xd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ AnimatedEmojiDrawable.EmojiDocumentFetcher b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ TLObject d;

    public /* synthetic */ xd(AnimatedEmojiDrawable.EmojiDocumentFetcher emojiDocumentFetcher, ArrayList arrayList, TLObject tLObject, byte b) {
        this.a = b;
        this.b = emojiDocumentFetcher;
        this.c = arrayList;
        this.d = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.d;
        ArrayList arrayList = this.c;
        AnimatedEmojiDrawable.EmojiDocumentFetcher emojiDocumentFetcher = this.b;
        switch (b) {
            case 0:
                emojiDocumentFetcher.opex_lambda$loadFromServer$5(arrayList, tLObject);
                break;
            default:
                emojiDocumentFetcher.opex_lambda$loadFromServer$4(arrayList, tLObject);
                break;
        }
    }
}
