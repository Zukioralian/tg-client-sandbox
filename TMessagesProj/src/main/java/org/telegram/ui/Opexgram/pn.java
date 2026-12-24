package org.telegram.ui.Opexgram;

import org.telegram.ui.Components.ItemOptions;

/* loaded from: classes2.dex */
public final /* synthetic */ class pn implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ItemOptions b;
    public final /* synthetic */ ItemOptions c;

    public /* synthetic */ pn(ItemOptions itemOptions, ItemOptions itemOptions2, byte b) {
        this.a = b;
        this.b = itemOptions;
        this.c = itemOptions2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ItemOptions itemOptions = this.c;
        ItemOptions itemOptions2 = this.b;
        switch (b) {
            case 0:
                itemOptions2.openSwipeback(itemOptions);
                break;
            case 1:
                itemOptions2.openSwipeback(itemOptions);
                break;
            case 2:
                itemOptions2.openSwipeback(itemOptions);
                break;
            case 3:
                itemOptions2.openSwipeback(itemOptions);
                break;
            case 4:
                itemOptions2.openSwipeback(itemOptions);
                break;
            case 5:
                itemOptions2.openSwipeback(itemOptions);
                break;
            case 6:
                itemOptions2.openSwipeback(itemOptions);
                break;
            case 7:
                itemOptions2.openSwipeback(itemOptions);
                break;
            case 8:
                itemOptions2.openSwipeback(itemOptions);
                break;
            case 9:
                itemOptions2.openSwipeback(itemOptions);
                break;
            case 10:
                itemOptions2.openSwipeback(itemOptions);
                break;
            case 11:
                itemOptions2.openSwipeback(itemOptions);
                break;
            default:
                itemOptions2.openSwipeback(itemOptions);
                break;
        }
    }
}
