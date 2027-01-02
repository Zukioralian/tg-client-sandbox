package org.telegram.ui.Opexgram;

import java.util.ArrayList;
import org.telegram.messenger.ContactsController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.SendMessagesHelper;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.Business.ChatbotsActivity;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Delegates.MemberRequestsDelegate;
import org.telegram.ui.TwoStepVerificationSetupActivity;

/* loaded from: classes3.dex */
public final /* synthetic */ class ms0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ms0(ContactsController contactsController, ArrayList arrayList, ArrayList arrayList2, boolean z, String str) {
        this.a = (byte) 1;
        this.d = contactsController;
        this.b = arrayList;
        this.e = arrayList2;
        this.c = z;
        this.f = str;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.b;
        Object obj3 = this.e;
        Object obj4 = this.d;
        switch (b) {
            case 0:
                ((ChatbotsActivity) obj4).opex_lambda$processDone$20((int[]) obj3, (ArrayList) obj2, this.c, (TLRPC.User) obj, tLObject, tL_error);
                break;
            case 1:
                ((ContactsController) obj4).opex_lambda$deleteContact$58((ArrayList) obj2, (ArrayList) obj3, this.c, (String) obj, tLObject, tL_error);
                break;
            case 2:
                ((MemberRequestsDelegate) obj4).opex_lambda$hideChatJoinRequest$7((TLRPC.TL_chatInviteImporter) obj3, this.c, (TLRPC.User) obj, (TLRPC.TL_messages_hideChatJoinRequest) obj2, tLObject, tL_error);
                break;
            case 3:
                ((SendMessagesHelper) obj4).opex_lambda$requestUrlAuth$40((TLRPC.TL_messages_requestUrlAuth) obj3, (ChatActivity) obj2, (String) obj, this.c, tLObject, tL_error);
                break;
            case 4:
                ((SendMessagesHelper) obj4).opex_lambda$sendEditRichMessageRequest$29(this.c, (MessageObject) obj3, (TLRPC.TL_messages_editMessage) obj2, (BaseFragment) obj, tLObject, tL_error);
                break;
            default:
                ((TwoStepVerificationSetupActivity) obj4).opex_lambda$setNewPassword$49(this.c, (byte[]) obj3, (String) obj2, (TL_account.passwordInputSettings) obj, tLObject, tL_error);
                break;
        }
    }

    public /* synthetic */ ms0(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.c = z;
        this.e = obj2;
        this.b = obj3;
        this.f = obj4;
    }

    public /* synthetic */ ms0(SendMessagesHelper sendMessagesHelper, TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth, ChatActivity chatActivity, String str, boolean z) {
        this.a = (byte) 3;
        this.d = sendMessagesHelper;
        this.e = tL_messages_requestUrlAuth;
        this.b = chatActivity;
        this.f = str;
        this.c = z;
    }

    public /* synthetic */ ms0(ChatbotsActivity chatbotsActivity, int[] iArr, ArrayList arrayList, boolean z, TLRPC.User user) {
        this.a = (byte) 0;
        this.d = chatbotsActivity;
        this.e = iArr;
        this.b = arrayList;
        this.c = z;
        this.f = user;
    }

    public /* synthetic */ ms0(MemberRequestsDelegate memberRequestsDelegate, TLRPC.TL_chatInviteImporter tL_chatInviteImporter, boolean z, TLRPC.User user, TLRPC.TL_messages_hideChatJoinRequest tL_messages_hideChatJoinRequest) {
        this.a = (byte) 2;
        this.d = memberRequestsDelegate;
        this.e = tL_chatInviteImporter;
        this.c = z;
        this.f = user;
        this.b = tL_messages_hideChatJoinRequest;
    }
}
