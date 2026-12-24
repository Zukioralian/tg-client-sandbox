package org.telegram.ui.Opexgram;

import java.util.ArrayList;
import org.telegram.messenger.FileLoader;
import org.telegram.ui.Stories.recorder.StoryPrivacySelector;

/* loaded from: classes4.dex */
public final /* synthetic */ class pu1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ pu1(int i, ArrayList arrayList) {
        this.b = i;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        int i = this.b;
        switch (b) {
            case 0:
                FileLoader.lambda$deleteFiles$18(arrayList, i);
                break;
            default:
                StoryPrivacySelector.lambda$getSaved$4(i, arrayList);
                break;
        }
    }

    public /* synthetic */ pu1(ArrayList arrayList, int i) {
        this.c = arrayList;
        this.b = i;
    }
}
