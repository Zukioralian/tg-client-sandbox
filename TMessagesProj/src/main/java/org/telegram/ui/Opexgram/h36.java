package org.telegram.ui.Opexgram;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.BottomSheet;
import org.telegram.ui.Stars.StarsIntroActivity;

public final /* synthetic */ class h36 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ BottomSheet[] b;
    public final /* synthetic */ TL_stars.StarsTransaction c;
    public final /* synthetic */ long d;

    public /* synthetic */ h36(BottomSheet[] bottomSheetArr, long j, TL_stars.StarsTransaction starsTransaction) {
        this.a = (byte) 3;
        this.b = bottomSheetArr;
        this.d = j;
        this.c = starsTransaction;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        TL_stars.StarsTransaction starsTransaction = this.c;
        BottomSheet[] bottomSheetArr = this.b;
        switch (b) {
            case 0:
                StarsIntroActivity.opex_lambda$showTransactionSheet$48(bottomSheetArr, starsTransaction, j);
                break;
            case 1:
                StarsIntroActivity.opex_lambda$showTransactionSheet$57(bottomSheetArr, starsTransaction, j);
                break;
            case 2:
                StarsIntroActivity.opex_lambda$showTransactionSheet$59(bottomSheetArr, starsTransaction, j);
                break;
            case 3:
                StarsIntroActivity.opex_lambda$showTransactionSheet$63(bottomSheetArr, j, starsTransaction);
                break;
            default:
                StarsIntroActivity.opex_lambda$showTransactionSheet$44(bottomSheetArr, starsTransaction, j);
                break;
        }
    }

    public /* synthetic */ h36(BottomSheet[] bottomSheetArr, TL_stars.StarsTransaction starsTransaction, long j, byte b) {
        this.a = b;
        this.b = bottomSheetArr;
        this.c = starsTransaction;
        this.d = j;
    }
}
