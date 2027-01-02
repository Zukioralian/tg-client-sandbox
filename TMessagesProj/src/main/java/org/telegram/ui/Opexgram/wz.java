package org.telegram.ui.Opexgram;

import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.Paint.PersistColorPalette;
import org.telegram.ui.Components.Premium.boosts.BoostRepository;
import org.telegram.ui.Stories.recorder.PaintView;

/* loaded from: classes2.dex */
public final /* synthetic */ class wz implements n01 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ wz(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // org.telegram.ui.Opexgram.n01
    public final void accept(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                BoostRepository.opex_lambda$payGiftCodeByGoogle$6((kw) obj3, (Utilities.Callback) obj2, (kw) obj);
                break;
            case 1:
                BoostRepository.opex_lambda$payGiveAwayByGoogle$19((kw) obj3, (Utilities.Callback) obj2, (kw) obj);
                break;
            default:
                ((PaintView) obj3).opex_lambda$new$11((PersistColorPalette) obj2, (Integer) obj);
                break;
        }
    }
}
