package org.telegram.ui.Opexgram;
import org.telegram.tlgen.*;
import org.telegram.ui.Components.ButtonSpan;
import org.telegram.ui.Stars.StarGiftSheet;

public final class j06 implements Runnable {
    public final byte a;
    public final w b;
    public final ButtonSpan.TextViewButtons[] c;
    public final TLGen_payments_UniqueStarGiftValueInfo d;
    public final String e;

    public j06(w wVar, ButtonSpan.TextViewButtons[] textViewButtonsArr, TLGen_payments_UniqueStarGiftValueInfo uniqueStarGiftValueInfo, String str, byte b) {
        this.a = b;
        this.b = wVar;
        this.c = textViewButtonsArr;
        this.d = uniqueStarGiftValueInfo;
        this.e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.e;
        TLGen_payments_UniqueStarGiftValueInfo uniqueStarGiftValueInfo = this.d;
        ButtonSpan.TextViewButtons[] textViewButtonsArr = this.c;
        w wVar = this.b;
        switch (b) {
            case 0:
                StarGiftSheet.i4(wVar, textViewButtonsArr, uniqueStarGiftValueInfo, str);
                break;
            default:
                StarGiftSheet.k4(wVar, textViewButtonsArr, uniqueStarGiftValueInfo, str);
                break;
        }
    }
}
