package org.telegram.ui.Opexgram;

import org.telegram.ui.Dictation.DictationAsr;

/* loaded from: classes4.dex */
public final /* synthetic */ class mi1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float[] b;
    public final /* synthetic */ DictationAsr.Route c;
    public final /* synthetic */ DictationAsr.FileListener d;
    public final /* synthetic */ boolean[] e;

    public /* synthetic */ mi1(float[] fArr, DictationAsr.Route route, DictationAsr.FileListener fileListener, boolean[] zArr) {
        this.a = (byte) 0;
        this.e = zArr;
        this.c = route;
        this.d = fileListener;
        this.b = fArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean[] zArr = this.e;
        DictationAsr.FileListener fileListener = this.d;
        DictationAsr.Route route = this.c;
        float[] fArr = this.b;
        switch (b) {
            case 0:
                DictationAsr.opex_lambda$transcribeFile$14(zArr, route, fileListener, fArr);
                break;
            case 1:
                DictationAsr.opex_lambda$transcribeFile$12(fArr, route, fileListener, zArr);
                break;
            default:
                DictationAsr.opex_lambda$transcribe$18(fArr, route, fileListener, zArr);
                break;
        }
    }

    public /* synthetic */ mi1(float[] fArr, DictationAsr.Route route, DictationAsr.FileListener fileListener, boolean[] zArr, byte b) {
        this.a = b;
        this.b = fArr;
        this.c = route;
        this.d = fileListener;
        this.e = zArr;
    }
}
