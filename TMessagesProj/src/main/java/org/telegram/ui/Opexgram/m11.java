package org.telegram.ui.Opexgram;
import android.app.Activity;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.SystemClock;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ContactsController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.SendMessagesHelper;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Cells.ChatMessageCell;
import org.telegram.ui.Components.SlotsDrawable;
import org.telegram.ui.Components.voip.VoIPHelper;
import org.telegram.ui.PhotoPickerActivity;
import org.telegram.ui.Wallet.GramWallet;
import org.telegram.ui.iv.BlockRow;
import org.telegram.ui.iv.RichEditorListView;

public final /* synthetic */ class m11 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ m11(Activity activity, int i, TLRPC.InputGroupCall inputGroupCall, boolean z, TLRPC.GroupCall groupCall, HashSet hashSet) {
        this.a = (byte) 7;
        this.d = activity;
        this.c = i;
        this.e = inputGroupCall;
        this.b = z;
        this.f = groupCall;
        this.h = hashSet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        switch (b) {
            case 0:
                ((ContactsController) obj4).opex_lambda$processLoadedContacts$37(this.c, (ArrayList) obj3, (ArrayList) obj2, (m33) obj, this.b);
                break;
            case 1:
                GramWallet.X((GramWallet) obj4, this.b, (GramWallet.SecretPhrase) obj3, (TL_wallet.proofChallenge) obj2, this.c, (Utilities.Callback2) obj);
                break;
            case 2:
                ej4 ej4Var = (ej4) obj4;
                dj4 dj4Var = ej4Var.a;
                String str = (String) obj3;
                Bitmap bitmap = (Bitmap) obj2;
                aj4 aj4Var = (aj4) obj;
                Bitmap bitmap2 = aj4Var.a;
                zi4 zi4Var = ej4Var.R;
                boolean z = ej4Var.H;
                int i = this.c;
                if (z && i == ej4Var.I) {
                    ej4Var.H = false;
                }
                if (!ej4Var.L) {
                    if (bitmap2 != bitmap) {
                        ej4Var.g.Z(bitmap);
                    }
                    boolean z2 = i != ej4Var.C;
                    if (!this.b || z2 || !ej4Var.n()) {
                        ej4Var.v(bitmap2);
                        boolean z3 = ej4Var.M;
                        if (z3 && !z2) {
                            if (!dj4Var.isActive()) {
                                int i2 = ej4Var.G;
                                if (i2 > 0) {
                                    ej4Var.G = i2 - 1;
                                    ej4Var.y(200L);
                                    break;
                                }
                            } else {
                                ej4Var.y(200L);
                                break;
                            }
                        } else if (z2 && !z3) {
                            AndroidUtilities.cancelRunOnUIThread(zi4Var);
                            AndroidUtilities.runOnUIThread(zi4Var);
                            break;
                        }
                    } else {
                        if (str != null) {
                            ej4Var.N = str;
                        } else {
                            ej4Var.F = true;
                        }
                        ej4Var.E = true;
                        if (ej4Var.M) {
                            if (dj4Var.isActive()) {
                                ej4Var.y(200L);
                            } else {
                                int i3 = ej4Var.G;
                                if (i3 > 0) {
                                    ej4Var.G = i3 - 1;
                                    ej4Var.y(200L);
                                }
                            }
                        }
                        if (ej4Var.k == null || ej4Var.s >= 1.0f) {
                            ej4Var.z(aj4Var, SystemClock.uptimeMillis());
                        } else {
                            ej4Var.w(ej4Var.m);
                            ej4Var.m = aj4Var;
                        }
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
            case 3:
                PhotoPickerActivity.i((PhotoPickerActivity) obj4, (String) obj3, this.c, (TLObject) obj2, this.b, (TLRPC.User) obj);
                break;
            case 4:
                RichEditorListView.Z0((RichEditorListView) obj4, (Uri) obj3, this.b, (String) obj2, this.c, (BlockRow) obj);
                break;
            case 5:
                ((SendMessagesHelper) obj4).opex_lambda$performSendMessageRequestMulti$69((TLObject) obj2, this.c, (SendMessagesHelper.DelayedMessage) obj, (ArrayList) obj3, this.b);
                break;
            case 6:
                SlotsDrawable.x((SlotsDrawable) obj4, (TLRPC.TL_messages_stickerSet) obj3, this.c, (MessageObject) obj2, (ChatMessageCell) obj, this.b);
                break;
            default:
                VoIPHelper.n((Activity) obj4, this.c, (TLRPC.InputGroupCall) obj3, this.b, (TLRPC.GroupCall) obj2, (HashSet) obj);
                break;
        }
    }

    public /* synthetic */ m11(Object obj, int i, Serializable serializable, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.e = serializable;
        this.f = obj2;
        this.h = obj3;
        this.b = z;
    }

    public /* synthetic */ m11(SendMessagesHelper sendMessagesHelper, TLObject tLObject, int i, SendMessagesHelper.DelayedMessage delayedMessage, ArrayList arrayList, boolean z) {
        this.a = (byte) 5;
        this.d = sendMessagesHelper;
        this.f = tLObject;
        this.c = i;
        this.h = delayedMessage;
        this.e = arrayList;
        this.b = z;
    }

    public /* synthetic */ m11(SlotsDrawable slotsDrawable, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, int i, MessageObject messageObject, ChatMessageCell chatMessageCell, boolean z) {
        this.a = (byte) 6;
        this.d = slotsDrawable;
        this.e = tL_messages_stickerSet;
        this.c = i;
        this.f = messageObject;
        this.h = chatMessageCell;
        this.b = z;
    }

    public /* synthetic */ m11(PhotoPickerActivity photoPickerActivity, String str, int i, TLObject tLObject, boolean z, TLRPC.User user) {
        this.a = (byte) 3;
        this.d = photoPickerActivity;
        this.e = str;
        this.c = i;
        this.f = tLObject;
        this.b = z;
        this.h = user;
    }

    public /* synthetic */ m11(GramWallet gramWallet, boolean z, GramWallet.SecretPhrase secretPhrase, TL_wallet.proofChallenge proofchallenge, int i, Utilities.Callback2 callback2) {
        this.a = (byte) 1;
        this.d = gramWallet;
        this.b = z;
        this.e = secretPhrase;
        this.f = proofchallenge;
        this.c = i;
        this.h = callback2;
    }

    public /* synthetic */ m11(RichEditorListView richEditorListView, Uri uri, boolean z, String str, int i, BlockRow blockRow) {
        this.a = (byte) 4;
        this.d = richEditorListView;
        this.e = uri;
        this.b = z;
        this.f = str;
        this.c = i;
        this.h = blockRow;
    }
}
