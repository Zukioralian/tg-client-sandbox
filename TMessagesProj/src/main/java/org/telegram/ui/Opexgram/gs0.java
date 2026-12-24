package org.telegram.ui.Opexgram;

import java.util.Comparator;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ChatUsersActivity;
import org.telegram.ui.Components.GroupVoipInviteAlert;

/* loaded from: classes3.dex */
public final /* synthetic */ class gs0 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ gs0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int lambda$sortUsers$34;
        int lambda$loadChatParticipants$2;
        byte b = this.a;
        int i = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                lambda$sortUsers$34 = ((ChatUsersActivity) obj3).lambda$sortUsers$34(i, (TLObject) obj, (TLObject) obj2);
                return lambda$sortUsers$34;
            default:
                lambda$loadChatParticipants$2 = ((GroupVoipInviteAlert) obj3).lambda$loadChatParticipants$2(i, (TLObject) obj, (TLObject) obj2);
                return lambda$loadChatParticipants$2;
        }
    }
}
