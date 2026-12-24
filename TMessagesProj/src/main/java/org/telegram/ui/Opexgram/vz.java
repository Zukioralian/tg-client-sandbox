package org.telegram.ui.Opexgram;

import android.content.SharedPreferences;
import org.telegram.messenger.ChatObject;
import org.telegram.messenger.MediaDataController;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.Adapters.SearchAdapterHelper;
import org.telegram.ui.ChannelMonetizationLayout;
import org.telegram.ui.Components.Premium.boosts.BoostRepository;
import org.telegram.ui.GroupCallActivity;
import org.telegram.ui.ManageLinksActivity;
import org.telegram.ui.NewsHiddenChannelsActivity;
import org.telegram.ui.NewsLinks;
import org.telegram.ui.PaymentFormActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* loaded from: classes.dex */
public final /* synthetic */ class vz implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ vz(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                BoostRepository.lambda$searchContacts$37((MessagesController) obj2, z, (Utilities.Callback) obj, tLObject, tL_error);
                break;
            case 1:
                ((ChannelMonetizationLayout) obj2).lambda$initWithdraw$24((TwoStepVerificationActivity) obj, z, tLObject, tL_error);
                break;
            case 2:
                ((ChatObject.Call) obj2).lambda$loadMembers$3(z, (TL_phone.getGroupParticipants) obj, tLObject, tL_error);
                break;
            case 3:
                ((GroupCallActivity) obj2).lambda$getLink$57((TLRPC.ChatFull) obj, z, tLObject, tL_error);
                break;
            case 4:
                ((ManageLinksActivity) obj2).lambda$loadLinks$5((TLRPC.TL_chatInviteExported) obj, z, tLObject, tL_error);
                break;
            case 5:
                ((MediaDataController) obj2).lambda$loadStickersByEmojiOrName$85((String) obj, z, tLObject, tL_error);
                break;
            case 6:
                ((MediaDataController) obj2).lambda$loadAvatarConstructor$244((SharedPreferences) obj, z, tLObject, tL_error);
                break;
            case 7:
                ((MessagesController) obj2).lambda$getBlockedPeers$124(z, (TLRPC.TL_contacts_getBlocked) obj, tLObject, tL_error);
                break;
            case 8:
                ((MessagesController) obj2).lambda$updateEmojiStatus$37(z, (Runnable) obj, tLObject, tL_error);
                break;
            case 9:
                ((MessagesController.CommonChatsList) obj2).lambda$load$1((int[]) obj, z, tLObject, tL_error);
                break;
            case 10:
                ((NewsHiddenChannelsActivity) obj2).lambda$load$1((String) obj, z, tLObject, tL_error);
                break;
            case 11:
                ((NewsLinks) obj2).lambda$showUsernameMenu$14((Utilities.Callback2) obj, z, tLObject, tL_error);
                break;
            case 12:
                ((PaymentFormActivity) obj2).lambda$sendSavePassword$47(z, (String) obj, tLObject, tL_error);
                break;
            default:
                ((SearchAdapterHelper) obj2).lambda$queryServerSearch$0((String) obj, z, tLObject, tL_error);
                break;
        }
    }

    public /* synthetic */ vz(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }
}
