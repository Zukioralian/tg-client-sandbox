package org.telegram.ui.Opexgram;

import android.view.View;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.Utilities$Callback;
import org.telegram.messenger.utils.PhotoUtilities;
import org.telegram.messenger.voip.ConferenceCall;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Stories.StoriesUtilities;

/* loaded from: /home/loth/projects/opexgram-foss/work/scratch/dex/classes2.dex */
public final /* synthetic */ class dz0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ dz0(ConferenceCall conferenceCall, TL_phone.getGroupCallChainBlocks getgroupcallchainblocks, long j, AtomicBoolean atomicBoolean, AtomicInteger atomicInteger) {
        this.a = (byte) 0;
        this.c = conferenceCall;
        this.d = getgroupcallchainblocks;
        this.b = j;
        this.e = atomicBoolean;
        this.f = atomicInteger;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                ((ConferenceCall) obj4).lambda$poll$8((TL_phone.getGroupCallChainBlocks) obj3, this.b, (AtomicBoolean) obj2, (AtomicInteger) obj, tLObject, tL_error);
                break;
            case 1:
                MessagesController.e((MessagesController) obj4, this.b, (TLRPC.TL_messages_setChatAvailableReactions) obj3, (Runnable) obj2, (Utilities$Callback) obj, tLObject, tL_error);
                break;
            case 2:
                PhotoUtilities.lambda$showAvatartConstructorForUpdateUserPhoto$7((ChatActivity) obj4, (TLRPC.FileLocation[]) obj3, (String) obj2, (TLRPC.FileLocation[]) obj, this.b, tLObject, tL_error);
                break;
            default:
                StoriesUtilities.UserStoriesLoadOperation.d((StoriesUtilities.UserStoriesLoadOperation) obj4, this.b, (View) obj3, (StoriesUtilities.AvatarStoryParams) obj2, (MessagesController) obj, tLObject, tL_error);
                break;
        }
    }

    public /* synthetic */ dz0(Object obj, Object obj2, long j, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ dz0(ChatActivity chatActivity, TLRPC.FileLocation[] fileLocationArr, String str, TLRPC.FileLocation[] fileLocationArr2, long j) {
        this.a = (byte) 2;
        this.c = chatActivity;
        this.d = fileLocationArr;
        this.e = str;
        this.f = fileLocationArr2;
        this.b = j;
    }
}
