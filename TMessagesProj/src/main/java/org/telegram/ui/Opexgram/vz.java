package org.telegram.ui.Opexgram;

import android.content.SharedPreferences;
import java.util.ArrayList;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ChatObject;
import org.telegram.messenger.MediaDataController;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.UserObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.*;
import org.telegram.ui.Adapters.SearchAdapterHelper;
import org.telegram.ui.ChannelMonetizationLayout;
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
                if (tLObject instanceof TLGen_contacts_Found) {
                    TLGen_contacts_Found found = (TLGen_contacts_Found) tLObject;
                    ((MessagesController) obj2).putUsers(found.users, false);
                    ArrayList<TLGen_User> result = new ArrayList<>();
                    for (TLGen_User user : found.users) {
                        if (!user.self && !UserObject.isDeleted(user) && (z || !user.bot) && !UserObject.isService(user.id)) {
                            result.add(user);
                        }
                    }
                    AndroidUtilities.runOnUIThread(new rz((Utilities.Callback) obj, result, (byte) 1));
                }
                break;
            case 1:
                ((ChannelMonetizationLayout) obj2).opex_lambda$initWithdraw$24((TwoStepVerificationActivity) obj, z, tLObject, tL_error);
                break;
            case 2:
                AndroidUtilities.runOnUIThread(new b9((ChatObject.Call) obj2, z, tLObject, (TLMethod_phone_getGroupParticipants) obj, (byte) 10));
                break;
            case 3:
                AndroidUtilities.runOnUIThread(new b9((GroupCallActivity) obj2, tLObject, (TLGen_ChatFull) obj, z, (byte) 16));
                break;
            case 4:
                ManageLinksActivity.p(tLObject, (TLGen_ExportedChatInvite_chatInviteExported) obj, tL_error, (ManageLinksActivity) obj2, z);
                break;
            case 5:
                AndroidUtilities.runOnUIThread(new my((String) obj, (MediaDataController) obj2, tLObject, tL_error, z));
                break;
            case 6:
                AndroidUtilities.runOnUIThread(new b9((MediaDataController) obj2, tLObject, (SharedPreferences) obj, z, (byte) 24));
                break;
            case 7:
                AndroidUtilities.runOnUIThread(new b9((MessagesController) obj2, tLObject, z, (TLMethod_contacts_getBlocked) obj, (byte) 25));
                break;
            case 8:
                AndroidUtilities.runOnUIThread(new d7((MessagesController) obj2, z, (Runnable) obj, (byte) 23));
                break;
            case 9:
                AndroidUtilities.runOnUIThread(new b9((MessagesController.CommonChatsList) obj2, (int[]) obj, tLObject, z, (byte) 27));
                break;
            case 10:
                AndroidUtilities.runOnUIThread(new b9((NewsHiddenChannelsActivity) obj2, (String) obj, tLObject, z, (byte) 29));
                break;
            case 11:
                AndroidUtilities.runOnUIThread(new u04((NewsLinks) obj2, tLObject, (Utilities.Callback2) obj, z, (byte) 1));
                break;
            case 12:
                ((PaymentFormActivity) obj2).opex_lambda$sendSavePassword$47(z, (String) obj, tLObject, tL_error);
                break;
            default:
                SearchAdapterHelper.d((SearchAdapterHelper) obj2, (String) obj, z, tLObject, tL_error);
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
