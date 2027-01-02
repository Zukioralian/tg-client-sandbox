package org.telegram.ui.Opexgram;

import org.telegram.ui.iv.BlockRow;
import org.telegram.ui.iv.RichEditor;

/* loaded from: /home/loth/projects/opexgram-foss/work/scratch/dex/classes4.dex */
public final /* synthetic */ class cf5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ RichEditor b;
    public final /* synthetic */ BlockRow c;

    public /* synthetic */ cf5(RichEditor richEditor, BlockRow blockRow, byte b) {
        this.a = b;
        this.b = richEditor;
        this.c = blockRow;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        BlockRow blockRow = this.c;
        RichEditor richEditor = this.b;
        switch (b) {
            case 0:
                richEditor.lambda$openLocationPicker$47(blockRow);
                break;
            case 1:
                richEditor.lambda$createView$17(blockRow);
                break;
            case 2:
                richEditor.lambda$createView$18(blockRow);
                break;
            case 3:
                richEditor.lambda$createView$19(blockRow);
                break;
            case 4:
                richEditor.lambda$createView$15(blockRow);
                break;
            case 5:
                richEditor.lambda$createView$16(blockRow);
                break;
            case 6:
                richEditor.lambda$createView$21(blockRow);
                break;
            case 7:
                richEditor.lambda$createView$22(blockRow);
                break;
            case 8:
                richEditor.lambda$createView$23(blockRow);
                break;
            default:
                richEditor.lambda$createView$24(blockRow);
                break;
        }
    }
}
