package org.telegram.ui.Opexgram;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.*;
import org.telegram.ui.Delegates.MemberRequestsDelegate;
import org.telegram.ui.Stars.StarGiftSheet;

/* loaded from: classes4.dex */
public final /* synthetic */ class rl3 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ rl3(MemberRequestsDelegate memberRequestsDelegate, boolean z, ql3 ql3Var, String str, boolean z2) {
        this.d = memberRequestsDelegate;
        this.b = z;
        this.e = ql3Var;
        this.f = str;
        this.c = z2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                boolean z = this.c;
                ((MemberRequestsDelegate) obj3).opex_lambda$loadMembers$4(this.b, (ql3) obj2, (String) obj, z, tLObject, tL_error);
                break;
            default:
                ((StarGiftSheet) obj3).opex_lambda$toggleShow$124(this.b, (TLRPC.Document) obj2, this.c, (TLMethod_payments_saveStarGift) obj, tLObject, tL_error);
                break;
        }
    }

    public /* synthetic */ rl3(StarGiftSheet starGiftSheet, boolean z, TLRPC.Document document, boolean z2, TLMethod_payments_saveStarGift savestargift) {
        this.d = starGiftSheet;
        this.b = z;
        this.e = document;
        this.c = z2;
        this.f = savestargift;
    }
}
