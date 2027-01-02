package org.telegram.ui.Opexgram;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.SendMessagesHelper;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.*;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SelectAnimatedEmojiDialog;

public final /* synthetic */ class t15 implements Utilities.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ NotificationCenter.NotificationCenterDelegate d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ t15(SendMessagesHelper sendMessagesHelper, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, SendMessagesHelper.DelayedMessage delayedMessage, boolean z) {
        this.a = 2;
        this.d = sendMessagesHelper;
        this.e = arrayList;
        this.f = arrayList2;
        this.g = arrayList3;
        this.c = delayedMessage;
        this.b = z;
    }

    public final void run(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        Object obj3 = this.g;
        Object obj4 = this.f;
        Object obj5 = this.e;
        NotificationCenter.NotificationCenterDelegate owner = this.d;
        switch (b) {
            case 0:
                ProfileActivity.k0((ProfileActivity) owner, (TLRPC.ChannelParticipant) obj5, (TLGen_User) obj4, (TLRPC.ChatParticipant) obj3, this.b, (String) obj2, (Integer) obj);
                break;
            case 1:
                SelectAnimatedEmojiDialog.E((SelectAnimatedEmojiDialog) owner, this.b, (LinkedHashSet) obj5, (String) obj2, (HashMap) obj4, (ArrayList) obj3, (Runnable) obj);
                break;
            default:
                SendMessagesHelper.j((ArrayList) obj5, (ArrayList) obj4, (ArrayList) obj3, (SendMessagesHelper.DelayedMessage) obj2, (SendMessagesHelper) owner, (TLObject) obj, this.b);
                break;
        }
    }

    public /* synthetic */ t15(ProfileActivity profileActivity, TLRPC.ChannelParticipant channelParticipant, TLGen_User user, TLRPC.ChatParticipant chatParticipant, boolean z, String str) {
        this.a = 0;
        this.d = profileActivity;
        this.e = channelParticipant;
        this.f = user;
        this.g = chatParticipant;
        this.b = z;
        this.c = str;
    }

    public /* synthetic */ t15(SelectAnimatedEmojiDialog selectAnimatedEmojiDialog, boolean z, LinkedHashSet linkedHashSet, String str, HashMap hashMap, ArrayList arrayList) {
        this.a = 1;
        this.d = selectAnimatedEmojiDialog;
        this.b = z;
        this.e = linkedHashSet;
        this.c = str;
        this.f = hashMap;
        this.g = arrayList;
    }
}
