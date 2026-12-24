package org.telegram.ui.Opexgram;
import org.telegram.messenger.R;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.Components.BulletinFactory;

public final /* synthetic */ class jn4 implements Utilities.Callback {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ jn4(int i, int[] iArr) {
        this.b = (byte) (i);
        this.c = iArr;
    }

    public final void run(Object obj) {
        byte b = this.a;
        byte b2 = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                int[] iArr = (int[]) obj2;
                tk4 tk4Var = new tk4();
                int[] iArr2 = new int[iArr.length + 1];
                iArr2[0] = b2;
                System.arraycopy(iArr, 0, iArr2, 1, iArr.length);
                tk4Var.a = iArr2;
                ((BaseFragment) obj).presentFragment(tk4Var);
                break;
            default:
                BulletinFactory bulletinFactory = (BulletinFactory) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    ro4.f(bulletinFactory);
                    break;
                } else if (bulletinFactory != null) {
                    x93.t(b2 == 1 ? R.string.OpexgramStickerSavedToDownloads : R.string.OpexgramStickerSavedToGallery, bulletinFactory, R.raw.ic_download);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ jn4(BulletinFactory bulletinFactory, int i) {
        this.c = bulletinFactory;
        this.b = (byte) (i);
    }
}
