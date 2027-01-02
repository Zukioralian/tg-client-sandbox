package org.telegram.ui.Opexgram;
import org.telegram.messenger.MediaDataController;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.*;

public final class mj4 implements Runnable {
    public final /* synthetic */ oj4 a;

    public mj4(oj4 oj4Var) {
        this.a = oj4Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x00c2, code lost:

        if (r3 != (r9.t != null)) goto L30;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        oj4 oj4Var = this.a;
        boolean z = oj4Var.v != null;
        boolean z2 = oj4Var.t != null;
        oj4Var.g();
        oj4Var.h();
        if (oj4Var.G >= 8) {
            TLRPC.Document document = oj4Var.t;
            if (document == null && document == null && !oj4Var.J) {
                oj4Var.J = true;
                String a = "UtyaDuck";
                TLGen_InputStickerSet tL_inputStickerSetShortName = new TLGen_InputStickerSet_inputStickerSetShortName();
                tL_inputStickerSetShortName.short_name = a;
                oj4Var.b(-1, MediaDataController.getInstance(oj4Var.a).getStickerSet(tL_inputStickerSetShortName, null, false, new w00(oj4Var, -1, (byte) 4)));
            }
            if (oj4Var.v == null) {
                oj4Var.H = true;
                TLRPC.TL_document tL_document = new TLRPC.TL_document();
                ((TLRPC.Document) tL_document).id = -1L;
                ((TLRPC.Document) tL_document).dc_id = 0;
                ((TLRPC.Document) tL_document).date = (int) (System.currentTimeMillis() / 1000);
                ((TLRPC.Document) tL_document).mime_type = "video/mp4";
                ((TLRPC.Document) tL_document).size = 0L;
                ((TLRPC.Document) tL_document).file_reference = new byte[0];
                TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo = new TLRPC.TL_documentAttributeVideo();
                ((TLRPC.DocumentAttribute) tL_documentAttributeVideo).w = 480;
                ((TLRPC.DocumentAttribute) tL_documentAttributeVideo).h = 360;
                ((TLRPC.DocumentAttribute) tL_documentAttributeVideo).duration = 0.0d;
                ((TLRPC.Document) tL_document).attributes.add(tL_documentAttributeVideo);
                ((TLRPC.Document) tL_document).attributes.add(new TLRPC.TL_documentAttributeAnimated());
                TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
                ((TLRPC.DocumentAttribute) tL_documentAttributeFilename).file_name = "preview.mp4";
                ((TLRPC.Document) tL_document).attributes.add(tL_documentAttributeFilename);
                oj4Var.v = tL_document;
            }
        }
        if (z == (oj4Var.v != null)) {
        }
        oj4Var.d();
        oj4Var.i();
    }
}
