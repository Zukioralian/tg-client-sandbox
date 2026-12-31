package org.telegram.ui.Opexgram;
import org.telegram.messenger.FileLoader;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.ImageLocation;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

public final /* synthetic */ class qp0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sp0 b;
    public final /* synthetic */ rp0 c;

    public /* synthetic */ qp0(sp0 sp0Var, rp0 rp0Var, byte b) {
        this.a = b;
        this.b = sp0Var;
        this.c = rp0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.Photo photo;
        switch (this.a) {
            case 0:
                this.b.e(this.c);
                break;
            case 1:
                this.b.e(this.c);
                break;
            case 2:
                this.b.e(this.c);
                break;
            default:
                sp0 sp0Var = this.b;
                rp0 rp0Var = this.c;
                if (!sp0Var.z) {
                    try {
                        TLObject media = rp0Var.b;
                        byte b = 1;
                        byte b2 = 0;
                        if (media instanceof TLRPC.Document) {
                            FileLoader.getInstance(sp0Var.a).loadFile((TLRPC.Document) rp0Var.b, rp0Var.d, 0, 1);
                        } else if (!(media instanceof TLRPC.PhotoSize) || (photo = rp0Var.c) == null) {
                            sp0Var.h(new qp0(sp0Var, rp0Var, b));
                        } else {
                            ImageLocation forPhoto = ImageLocation.getForPhoto((TLRPC.PhotoSize) media, photo);
                            if (forPhoto == null) {
                                sp0Var.h(new qp0(sp0Var, rp0Var, b2));
                            } else {
                                FileLoader.getInstance(sp0Var.a).loadFile(forPhoto, rp0Var.d, "jpg", 0, 1);
                            }
                        }
                        break;
                    } catch (Throwable th) {
                        FileLog.e("ChatExport: loadFile refused", th);
                        sp0Var.h(new qp0(sp0Var, rp0Var, (byte) 2));
                        return;
                    }
                }
                break;
        }
    }
}
