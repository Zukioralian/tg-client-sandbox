package org.telegram.ui.Wallet;

import java.util.function.ToLongFunction;

/* loaded from: classes4.dex */
public final /* synthetic */ class a1 implements ToLongFunction {
    public final /* synthetic */ byte a;

    public /* synthetic */ a1(byte b) {
        this.a = b;
    }

    @Override // java.util.function.ToLongFunction
    public final long applyAsLong(Object obj) {
        long j;
        long j2;
        WalletGiftStickers.Sticker sticker = (WalletGiftStickers.Sticker) obj;
        switch (this.a) {
            case 0:
                j = sticker.z;
                return j;
            default:
                j2 = sticker.added;
                return j2;
        }
    }
}
