package org.telegram.ui.Opexgram;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.BaseController;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MediaDataController;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.MessagesStorage;
import org.telegram.messenger.SendMessagesHelper;

import org.telegram.messenger.voip.Instance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.*;
import org.telegram.ui.Cells.ChatMessageCell;
import org.telegram.ui.Components.ChatAttachAlert;
import org.telegram.ui.Components.DialogsBotsAdapter;
import org.telegram.ui.Components.DialogsChannelsAdapter;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.SlotsDrawable;
import org.telegram.ui.GroupCallActivity;
import org.telegram.ui.PassportActivity;

import org.telegram.messenger.Utilities;
public final /* synthetic */ class rk0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ rk0(SlotsDrawable slotsDrawable, boolean z, int i, ChatMessageCell chatMessageCell) {
        this.a = (byte) 10;
        this.d = slotsDrawable;
        this.c = z;
        this.b = i;
        this.e = chatMessageCell;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        byte b = this.a;
        boolean z2 = this.c;
        int i = this.b;
        Object obj = this.e;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                ((ChatAttachAlert) obj2).opex_lambda$focusWhenShown$62((EditTextBoldCursor) obj, z2, i);
                break;
            case 1:
                ConnectionsManager.s((ConnectionsManager) obj2, (Runnable) obj, i, z2);
                break;
            case 2:
                ((DialogsBotsAdapter) obj2).opex_lambda$searchMessages$5(i, (TLMethod_messages_searchGlobal) obj, z2);
                break;
            case 3:
                ((DialogsChannelsAdapter) obj2).opex_lambda$searchMessages$2(i, (TLMethod_messages_searchGlobal) obj, z2);
                break;
            case 4:
                GroupCallActivity.T0((GroupCallActivity) obj2, (TLObject) obj, i, z2);
                break;
            case 5:
                LocaleController.d((LocaleController) obj2, (Vector) obj, z2, i);
                break;
            case 6:
                MediaDataController.D((MediaDataController) obj2, i, z2, (Utilities.Callback) obj);
                break;
            case Instance.NET_TYPE_ETHERNET /* 7 */:
                MessagesStorage.x1((MessagesStorage) obj2, (TLGen_User) obj, z2, i);
                break;
            case 8:
                PassportActivity.v0((PassportActivity) obj2, (ArrayList) obj, i, z2);
                break;
            case Instance.NET_TYPE_OTHER_LOW_SPEED /* 9 */:
                SendMessagesHelper.N0((SendMessagesHelper) obj2, i, z2, (Runnable) obj);
                break;
            case 10:
                ((SlotsDrawable) obj2).opex_lambda$setDiceNumber$8(z2, i, (ChatMessageCell) obj);
                break;
            case 11:
                x46 x46Var = (x46) obj2;
                TLObject tLObject = (TLObject) obj;
                HashSet hashSet = x46Var.c;
                int i2 = x46Var.a;
                if (i == x46Var.j) {
                    if (!(tLObject instanceof TLGen_payments_StarsStatus)) {
                        x46Var.f = false;
                        x46Var.g = false;
                        x46Var.i = true;
                        x46Var.e = null;
                        x46Var.d();
                        break;
                    } else {
                        TLGen_payments_StarsStatus starsStatus = (TLGen_payments_StarsStatus) tLObject;
                        MessagesController.getInstance(i2).putUsers(starsStatus.users, false);
                        MessagesController.getInstance(i2).putChats(starsStatus.chats, false);
                        ArrayList<TL_stars.StarsTransaction> arrayList = starsStatus.history;
                        int size = arrayList.size();
                        int i3 = 0;
                        while (true) {
                            if (i3 < size) {
                                TL_stars.StarsTransaction starsTransaction = arrayList.get(i3);
                                i3++;
                                TL_stars.StarsTransaction starsTransaction2 = starsTransaction;
                                if (z2 && hashSet.contains(x46.b(starsTransaction2))) {
                                    z = true;
                                    break;
                                } else {
                                    x46Var.e.add(starsTransaction2);
                                }
                            } else {
                                z = false;
                                break;
                            }
                        }
                        boolean z3 = (starsStatus.flags & 1) == 0 || TextUtils.isEmpty(starsStatus.next_offset) || starsStatus.history.isEmpty();
                        if (!z && !z3) {
                            x46Var.d();
                            x46Var.e(i, starsStatus.next_offset, z2);
                            break;
                        } else {
                            ArrayList arrayList2 = x46Var.e;
                            if (!z2) {
                                x46Var.d = arrayList2;
                            } else if (!arrayList2.isEmpty()) {
                                ArrayList arrayList3 = new ArrayList(x46Var.d.size() + x46Var.e.size());
                                arrayList3.addAll(x46Var.e);
                                arrayList3.addAll(x46Var.d);
                                x46Var.d = arrayList3;
                            }
                            x46Var.e = null;
                            hashSet.clear();
                            ArrayList arrayList4 = x46Var.d;
                            int size2 = arrayList4.size();
                            int i4 = 0;
                            while (i4 < size2) {
                                Object obj3 = arrayList4.get(i4);
                                i4++;
                                hashSet.add(x46.b((TL_stars.StarsTransaction) obj3));
                            }
                            x46Var.f = false;
                            x46Var.g = false;
                            x46Var.h = true;
                            x46Var.l++;
                            x46Var.d();
                            break;
                        }
                    }
                }
                break;
            default:
                ((VoIPService) obj2).opex_lambda$startConferenceGroupCall$58((String) obj, i, z2);
                break;
        }
    }

    public /* synthetic */ rk0(Object obj, Object obj2, int i, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = i;
        this.c = z;
    }

    public /* synthetic */ rk0(Object obj, Object obj2, boolean z, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = z;
        this.b = i;
    }

    public /* synthetic */ rk0(BaseController baseController, int i, boolean z, Object obj, byte b) {
        this.a = b;
        this.d = baseController;
        this.b = i;
        this.c = z;
        this.e = obj;
    }

    public /* synthetic */ rk0(Object obj, int i, TLObject tLObject, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.e = tLObject;
        this.c = z;
    }
}
