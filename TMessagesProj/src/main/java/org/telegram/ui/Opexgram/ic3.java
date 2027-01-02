package org.telegram.ui.Opexgram;
import java.util.ArrayList;
import org.telegram.messenger.MediaDataController;
import org.telegram.messenger.MessagesController;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.*;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.Delegates.MemberRequestsDelegate;
import org.telegram.ui.Stars.StarGiftSheet;

public final /* synthetic */ class ic3 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object l;

    public /* synthetic */ ic3(MediaDataController mediaDataController, Integer num, ArrayList arrayList, boolean z, boolean z2, ArrayList[] arrayListArr, Runnable runnable) {
        this.e = mediaDataController;
        this.f = num;
        this.h = arrayList;
        this.b = z;
        this.d = z2;
        this.l = arrayListArr;
        this.c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.l;
        Object obj3 = this.h;
        Object obj4 = this.f;
        Object obj5 = this.e;
        switch (b) {
            case 0:
                ((MediaDataController) obj5).opex_lambda$fillWithAnimatedEmoji$227((Integer) obj4, (ArrayList) obj3, this.b, this.d, (ArrayList[]) obj2, (Runnable) obj);
                break;
            case 1:
                boolean z = this.d;
                MemberRequestsDelegate.h((MemberRequestsDelegate) obj5, this.b, (Runnable) obj, (String) obj4, (TLRPC.TL_error) obj3, (TLObject) obj2, z);
                break;
            case 2:
                ((MessagesController) obj5).opex_lambda$addUserToChat$317((MessagesController.ErrorDelegate) obj4, (TLRPC.TL_error) obj3, (BaseFragment) obj2, (TLObject) obj, this.b, this.d);
                break;
            default:
                StarGiftSheet.t4((TLObject) obj4, (TLRPC.Document) obj3, (TLRPC.TL_error) obj2, (TLMethod_payments_saveStarGift) obj, (StarGiftSheet) obj5, this.b, this.d);
                break;
        }
    }

    public /* synthetic */ ic3(MessagesController messagesController, MessagesController.ErrorDelegate errorDelegate, TLRPC.TL_error tL_error, BaseFragment baseFragment, TLObject tLObject, boolean z, boolean z2) {
        this.e = messagesController;
        this.f = errorDelegate;
        this.h = tL_error;
        this.l = baseFragment;
        this.c = tLObject;
        this.b = z;
        this.d = z2;
    }

    public /* synthetic */ ic3(TLObject tLObject, TLRPC.Document document, TLRPC.TL_error tL_error, TLMethod_payments_saveStarGift savestargift, StarGiftSheet starGiftSheet, boolean z, boolean z2) {
        this.e = starGiftSheet;
        this.f = tLObject;
        this.b = z;
        this.h = document;
        this.d = z2;
        this.l = tL_error;
        this.c = savestargift;
    }

    public /* synthetic */ ic3(MemberRequestsDelegate memberRequestsDelegate, boolean z, Runnable runnable, String str, TLRPC.TL_error tL_error, TLObject tLObject, boolean z2) {
        this.e = memberRequestsDelegate;
        this.b = z;
        this.c = runnable;
        this.f = str;
        this.h = tL_error;
        this.l = tLObject;
        this.d = z2;
    }
}
