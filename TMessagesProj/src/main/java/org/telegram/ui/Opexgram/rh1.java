package org.telegram.ui.Opexgram;
import android.graphics.Bitmap;
import android.os.RemoteException;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.SendMessagesHelper;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.DialogsBotsAdapter;
import org.telegram.ui.Components.DialogsChannelsAdapter;
import org.telegram.ui.Components.Paint.Painting;
import org.telegram.ui.Components.Paint.Path;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Stars.StarsController;
import org.telegram.ui.Stars.StarsIntroActivity;
import org.telegram.utils.wallpaper.WallpaperMaskLoader;

public final /* synthetic */ class rh1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ rh1(int i, String str, boolean z, TLRPC.WallPaper wallPaper, Utilities.Callback callback) {
        this.a = (byte) 9;
        this.b = i;
        this.f = str;
        this.d = z;
        this.c = wallPaper;
        this.e = callback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.c;
        final boolean z = this.d;
        Object obj3 = this.f;
        final int i = this.b;
        switch (b) {
            case 0:
                DialogsBotsAdapter.j((DialogsBotsAdapter) obj3, i, (TLRPC.TL_messages_searchGlobal) obj2, z, (TLObject) obj);
                break;
            case 1:
                DialogsChannelsAdapter.i((DialogsChannelsAdapter) obj3, i, (TLRPC.TL_messages_searchGlobal) obj2, z, (TLObject) obj);
                break;
            case 2:
                final pj3 pj3Var = (pj3) obj3;
                final oj3 oj3Var = (oj3) obj;
                pj3Var.I((qj3) obj2, new oj3() { // from class: gj3
                    @Override // oj3
                    public final void a(rh3 rh3Var) {
                        oj3 oj3Var2 = oj3Var;
                        pj3 pj3Var2 = pj3Var;
                        wi3 wi3Var = pj3Var2.i;
                        di diVar = pj3Var2.f;
                        int i2 = i;
                        if (!diVar.M(rh3Var, i2)) {
                            if (i2 == 1) {
                                wi3Var.t();
                                if (wi3Var.t.k()) {
                                    return;
                                }
                                ak7.f("MediaSessionLegacyStub", "Calling play() omitted due to COMMAND_PLAY_PAUSE not being available. If this play command has started the service for instance for playback resumption, this may prevent the service from being started into the foreground.");
                                return;
                            }
                            return;
                        }
                        do9 do9Var = wi3Var.e;
                        wi3Var.q(rh3Var);
                        do9Var.getClass();
                        try {
                            oj3Var2.a(rh3Var);
                        } catch (RemoteException e) {
                            ak7.g("MediaSessionLegacyStub", "Exception in " + rh3Var, e);
                        }
                        if (z) {
                            ux4 ux4Var = new ux4();
                            ux4Var.a.b(i2);
                            ux4Var.b();
                            wi3Var.n(rh3Var);
                        }
                    }
                });
                break;
            case 3:
                ((MessagesController) obj3).opex_lambda$startShortPoll$351((TLRPC.Chat) obj2, z, i, (n01) obj);
                break;
            case 4:
                ej4 ej4Var = (ej4) obj3;
                Bitmap bitmap = (Bitmap) obj2;
                aj4 aj4Var = (aj4) obj;
                Bitmap bitmap2 = aj4Var.a;
                ej4Var.K = false;
                if (!ej4Var.L) {
                    if (bitmap2 != bitmap) {
                        ej4Var.g.Z(bitmap);
                    }
                    if (!z || i != ej4Var.J || !ej4Var.A()) {
                        ej4Var.v(bitmap2);
                        break;
                    } else {
                        ej4Var.w(ej4Var.o);
                        ej4Var.o = aj4Var;
                        ej4Var.o();
                        break;
                    }
                } else {
                    if (!bitmap.isRecycled()) {
                        bitmap.recycle();
                    }
                    if (!bitmap2.isRecycled()) {
                        bitmap2.recycle();
                        break;
                    }
                }
                break;
            case 5:
                Painting.m((Painting) obj3, (Path) obj2, i, z, (Runnable) obj);
                break;
            case 6:
                ((SendMessagesHelper) obj3).opex_lambda$performSendDelayedMessage$52((TLObject) obj, (SendMessagesHelper.DelayedMessage) obj2, z, i);
                break;
            case 7:
                StarsController.GiftsList.e((StarsController.GiftsList) obj3, (int[]) obj2, (TLObject) obj, i, z);
                break;
            case 8:
                StarsIntroActivity.m1(z, i, (String) obj3, (ImageReceiver) obj2, (boolean[]) obj);
                break;
            default:
                WallpaperMaskLoader.b(i, (String) obj3, z, (TLRPC.WallPaper) obj2, (Utilities.Callback) obj);
                break;
        }
    }

    public /* synthetic */ rh1(pj3 pj3Var, qj3 qj3Var, int i, oj3 oj3Var, boolean z) {
        this.a = (byte) 2;
        this.f = pj3Var;
        this.c = qj3Var;
        this.b = i;
        this.e = oj3Var;
        this.d = z;
    }

    public /* synthetic */ rh1(ej4 ej4Var, int i, Bitmap bitmap, aj4 aj4Var, boolean z) {
        this.a = (byte) 4;
        this.f = ej4Var;
        this.b = i;
        this.c = bitmap;
        this.e = aj4Var;
        this.d = z;
    }

    public /* synthetic */ rh1(MessagesController messagesController, TLRPC.Chat chat, boolean z, int i, n01 n01Var) {
        this.a = (byte) 3;
        this.f = messagesController;
        this.c = chat;
        this.d = z;
        this.b = i;
        this.e = n01Var;
    }

    public /* synthetic */ rh1(SendMessagesHelper sendMessagesHelper, TLObject tLObject, SendMessagesHelper.DelayedMessage delayedMessage, boolean z, int i) {
        this.a = (byte) 6;
        this.f = sendMessagesHelper;
        this.e = tLObject;
        this.c = delayedMessage;
        this.d = z;
        this.b = i;
    }

    public /* synthetic */ rh1(Painting painting, Path path, int i, boolean z, Runnable runnable) {
        this.a = (byte) 5;
        this.f = painting;
        this.c = path;
        this.b = i;
        this.d = z;
        this.e = runnable;
    }

    public /* synthetic */ rh1(UniversalAdapter universalAdapter, int i, TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal, boolean z, TLObject tLObject, byte b) {
        this.a = b;
        this.f = universalAdapter;
        this.b = i;
        this.c = tL_messages_searchGlobal;
        this.d = z;
        this.e = tLObject;
    }

    public /* synthetic */ rh1(StarsController.GiftsList giftsList, int[] iArr, TLObject tLObject, int i, boolean z) {
        this.a = (byte) 7;
        this.f = giftsList;
        this.c = iArr;
        this.e = tLObject;
        this.b = i;
        this.d = z;
    }

    public /* synthetic */ rh1(boolean z, int i, String str, ImageReceiver imageReceiver, boolean[] zArr) {
        this.a = (byte) 8;
        this.d = z;
        this.b = i;
        this.f = str;
        this.c = imageReceiver;
        this.e = zArr;
    }
}
