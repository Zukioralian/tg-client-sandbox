package org.telegram.ui.Opexgram;

import org.telegram.ui.Components.Paint.Views.LPhotoPaintView;

/* loaded from: /home/loth/projects/opexgram-foss/work/scratch/dex/classes2.dex */
public final /* synthetic */ class sq2 implements n01 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ LPhotoPaintView b;

    public /* synthetic */ sq2(LPhotoPaintView lPhotoPaintView, byte b) {
        this.a = b;
        this.b = lPhotoPaintView;
    }

    public final void accept(Object obj) {
        byte b = this.a;
        LPhotoPaintView lPhotoPaintView = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                lPhotoPaintView.lambda$new$9(num);
                break;
            default:
                lPhotoPaintView.lambda$new$10(num);
                break;
        }
    }
}
