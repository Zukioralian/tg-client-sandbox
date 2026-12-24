package org.telegram.ui.Opexgram;
import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.MediaDataController;

public final /* synthetic */ class gc3 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Serializable d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ gc3(int i, String str, String str2, no4 no4Var, jn4 jn4Var) {
        this.b = (byte) (i);
        this.c = str;
        this.d = str2;
        this.e = no4Var;
        this.f = jn4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        byte b2 = this.b;
        switch (b) {
            case 0:
                ((MediaDataController) obj4).lambda$removeMultipleStickerSets$110((boolean[]) obj3, (ArrayList) obj2, b2, (int[]) obj);
                break;
            default:
                AndroidUtilities.runOnUIThread(new n((byte) 26, (jn4) obj, ro4.l(b2, null, (String) obj4, (String) obj3, (no4) obj2)));
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ gc3(MediaDataController mediaDataController, boolean[] zArr, ArrayList arrayList, int i, int[] iArr) {
        this.c = mediaDataController;
        this.d = zArr;
        this.e = arrayList;
        this.b = (byte) (i);
        this.f = iArr;
    }
}
