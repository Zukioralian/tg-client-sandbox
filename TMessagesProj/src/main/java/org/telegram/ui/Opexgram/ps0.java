package org.telegram.ui.Opexgram;

import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.SendMessagesHelper;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.Business.ChatbotsActivity;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.StickersAlert;
import org.telegram.ui.Delegates.MemberRequestsDelegate;
import org.telegram.ui.TwoStepVerificationSetupActivity;

/* loaded from: classes3.dex */
public final /* synthetic */ class ps0 implements Runnable {
    public final /* synthetic */ byte a = 3;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ TLObject e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object l;

    public /* synthetic */ ps0(File file, ArrayList arrayList, BaseFragment baseFragment, ChatActivity chatActivity, TLRPC.Document document, boolean z, TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        this.f = file;
        this.l = arrayList;
        this.b = baseFragment;
        this.c = chatActivity;
        this.h = document;
        this.d = z;
        this.e = tL_messages_stickerSet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.e;
        Object obj = this.l;
        Object obj2 = this.h;
        Object obj3 = this.c;
        Object obj4 = this.b;
        Object obj5 = this.f;
        switch (b) {
            case 0:
                ((ChatbotsActivity) obj5).opex_lambda$processDone$19((TLRPC.TL_error) obj4, (TLObject) obj3, (int[]) obj2, (ArrayList) obj, this.d, (TLRPC.User) tLObject);
                break;
            case 1:
                ((MemberRequestsDelegate) obj5).opex_lambda$hideChatJoinRequest$6((TLRPC.TL_error) obj4, (TLObject) obj3, (TLRPC.TL_chatInviteImporter) obj2, this.d, (TLRPC.User) tLObject, (TLRPC.TL_messages_hideChatJoinRequest) obj);
                break;
            case 2:
                TLObject tLObject2 = this.e;
                ((SendMessagesHelper) obj5).opex_lambda$performSendMessageRequestMulti$77((TLRPC.TL_error) obj4, (TLObject) obj3, this.d, (ArrayList) obj, (ArrayList) obj2, tLObject2);
                break;
            case 3:
                StickersAlert.opex_lambda$editSticker$0((File) obj5, (ArrayList) obj, (BaseFragment) obj4, (ChatActivity) obj3, (TLRPC.Document) obj2, this.d, (TLRPC.TL_messages_stickerSet) tLObject);
                break;
            default:
                ((TwoStepVerificationSetupActivity) obj5).opex_lambda$setNewPassword$48((TLRPC.TL_error) obj4, this.d, (TLObject) obj3, (byte[]) obj2, (String) obj, (TL_account.passwordInputSettings) tLObject);
                break;
        }
    }

    public /* synthetic */ ps0(String str, TLObject tLObject, TLRPC.TL_error tL_error, TL_account.passwordInputSettings passwordinputsettings, TwoStepVerificationSetupActivity twoStepVerificationSetupActivity, boolean z, byte[] bArr) {
        this.f = twoStepVerificationSetupActivity;
        this.b = tL_error;
        this.d = z;
        this.c = tLObject;
        this.h = bArr;
        this.l = str;
        this.e = passwordinputsettings;
    }

    public /* synthetic */ ps0(ArrayList arrayList, TLObject tLObject, TLRPC.TL_error tL_error, TLRPC.User user, ChatbotsActivity chatbotsActivity, boolean z, int[] iArr) {
        this.f = chatbotsActivity;
        this.b = tL_error;
        this.c = tLObject;
        this.h = iArr;
        this.l = arrayList;
        this.d = z;
        this.e = user;
    }

    public /* synthetic */ ps0(SendMessagesHelper sendMessagesHelper, TLRPC.TL_error tL_error, TLObject tLObject, boolean z, ArrayList arrayList, ArrayList arrayList2, TLObject tLObject2) {
        this.f = sendMessagesHelper;
        this.b = tL_error;
        this.c = tLObject;
        this.d = z;
        this.l = arrayList;
        this.h = arrayList2;
        this.e = tLObject2;
    }

    public /* synthetic */ ps0(TLObject tLObject, TLRPC.TL_chatInviteImporter tL_chatInviteImporter, TLRPC.TL_error tL_error, TLRPC.TL_messages_hideChatJoinRequest tL_messages_hideChatJoinRequest, TLRPC.User user, MemberRequestsDelegate memberRequestsDelegate, boolean z) {
        this.f = memberRequestsDelegate;
        this.b = tL_error;
        this.c = tLObject;
        this.h = tL_chatInviteImporter;
        this.d = z;
        this.e = user;
        this.l = tL_messages_hideChatJoinRequest;
    }
}
