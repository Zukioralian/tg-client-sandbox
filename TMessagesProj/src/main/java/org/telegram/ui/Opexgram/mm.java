package org.telegram.ui.Opexgram;
import org.telegram.tgnet.TLRPC;
import androidx.recyclerview.widget.RecyclerView;
import androidx.car.app.navigation.model.Maneuver;
import java.io.File;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import org.telegram.messenger.ChatObject;
import org.telegram.messenger.ContactsController;
import org.telegram.messenger.DownloadController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.Size;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC.TL_contact;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.CacheControlActivity;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.ChatUsersActivity;
import org.telegram.ui.Components.BackButtonMenu;
import org.telegram.ui.Components.CacheChart;
import org.telegram.ui.DataAutoDownloadActivity;
import org.telegram.ui.Storage.CacheModel;
import org.telegram.ui.recyclerview.ChatListItemAnimator;

public final /* synthetic */ class mm implements Comparator {
    public final /* synthetic */ byte a;

    public /* synthetic */ mm(byte b) {
        this.a = b;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int opex_lambda$getContactsHash$26;
        byte b = 0;
        switch (this.a) {
            case 0:
                return Integer.bitCount(((Integer) obj2).intValue()) - Integer.bitCount(((Integer) obj).intValue());
            case 1:
                return BackButtonMenu.b((BackButtonMenu.PulledDialog) obj, (BackButtonMenu.PulledDialog) obj2);
            case 2:
                return BackButtonMenu.c((BackButtonMenu.PulledDialog) obj, (BackButtonMenu.PulledDialog) obj2);
            case 3:
                return Integer.compare(((t02) obj2).k, ((t02) obj).k);
            case 4:
                fv fvVar = (fv) obj;
                fv fvVar2 = (fv) obj2;
                int compare = Integer.compare(fvVar.c, fvVar2.c);
                return compare == 0 ? fvVar.b.compareTo(fvVar2.b) : compare;
            case 5:
                return ((String) obj).compareTo((String) obj2);
            case 6:
                return CacheChart.a((CacheChart.SegmentSize) obj, (CacheChart.SegmentSize) obj2);
            case 7:
                return CacheControlActivity.u((CacheControlActivity.DialogFileEntities) obj, (CacheControlActivity.DialogFileEntities) obj2);
            case 8:
                return CacheControlActivity.D((CacheControlActivity.ItemInner) obj, (CacheControlActivity.ItemInner) obj2);
            case 9:
                return CacheModel.a((CacheModel.FileInfo) obj, (CacheModel.FileInfo) obj2);
            case 10:
                return CameraController.h((Size) obj, (Size) obj2);
            case 11:
                return Integer.compare(((ab0) obj2).b, ((ab0) obj).b);
            case 12:
                return ChatActivity.P5((Integer) obj, (Integer) obj2);
            case 13:
                return ChatActivity.K2((MessageObject) obj, (MessageObject) obj2);
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                return ChatActivity.w5((MessageObject) obj, (MessageObject) obj2);
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                return ChatActivity.D3((MessageObject) obj, (MessageObject) obj2);
            case 16:
                gp0 gp0Var = (gp0) obj;
                gp0 gp0Var2 = (gp0) obj2;
                int i = gp0Var.b;
                int i2 = gp0Var2.b;
                return i != i2 ? Integer.compare(i, i2) : Integer.compare(gp0Var2.c, gp0Var.c);
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                return ((File) obj).getAbsolutePath().compareTo(((File) obj2).getAbsolutePath());
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                return ChatListItemAnimator.h((RecyclerView.ViewHolder) obj, (RecyclerView.ViewHolder) obj2);
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                return ChatObject.Call.f((TL_update.TL_updateGroupCallParticipants) obj, (TL_update.TL_updateGroupCallParticipants) obj2);
            case 20:
                return ChatUsersActivity.v((TLObject) obj, (TLObject) obj2);
            case 21:
                return ChatUsersActivity.r((TLObject) obj, (TLObject) obj2);
            case 22:
                opex_lambda$getContactsHash$26 = ContactsController.opex_lambda$getContactsHash$26((TLRPC.TL_contact) obj, (TLRPC.TL_contact) obj2);
                return opex_lambda$getContactsHash$26;
            case 23:
                return DataAutoDownloadActivity.e((DownloadController.Preset) obj, (DownloadController.Preset) obj2);
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                Integer num = (Integer) obj;
                Integer num2 = (Integer) obj2;
                if (num.intValue() == -1) {
                    return num2.intValue() != -1 ? -1 : 0;
                }
                if (num2.intValue() == -1) {
                    return 1;
                }
                return num.intValue() - num2.intValue();
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                return Integer.compare(((fe1) ((List) obj).get(0)).f, ((fe1) ((List) obj2).get(0)).f);
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                List list = (List) obj;
                List list2 = (List) obj2;
                byte b2 = 29;
                return lx0.f(ne1.c((ne1) Collections.max(list, new mm(b2)), (ne1) Collections.max(list2, new mm(b2)))).a(list.size(), list2.size()).b((ne1) Collections.max(list, new me1(b)), (ne1) Collections.max(list2, new me1(b)), new me1(b)).e();
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                return ((ee1) Collections.max((List) obj)).c((ee1) Collections.max((List) obj2));
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                return ((je1) ((List) obj).get(0)).compareTo((je1) ((List) obj2).get(0));
            default:
                return ne1.c((ne1) obj, (ne1) obj2);
        }
    }
}
