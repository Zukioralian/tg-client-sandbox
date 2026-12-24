package org.telegram.ui.Opexgram;

import java.util.ArrayList;
import org.telegram.messenger.MediaDataController;

/* loaded from: classes.dex */
public final /* synthetic */ class kc3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ MediaDataController.KeywordResultCallback b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ String d;

    public /* synthetic */ kc3(MediaDataController.KeywordResultCallback keywordResultCallback, ArrayList arrayList, String str, byte b) {
        this.a = b;
        this.b = keywordResultCallback;
        this.c = arrayList;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        ArrayList arrayList = this.c;
        MediaDataController.KeywordResultCallback keywordResultCallback = this.b;
        switch (b) {
            case 0:
                keywordResultCallback.run(arrayList, str);
                break;
            default:
                keywordResultCallback.run(arrayList, str);
                break;
        }
    }
}
