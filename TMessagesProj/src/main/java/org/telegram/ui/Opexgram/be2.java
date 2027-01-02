package org.telegram.ui.Opexgram;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.view.View;
import androidx.car.app.navigation.model.Maneuver;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.MediaDataController;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Business.LocationActivity;
import org.telegram.ui.Business.OpeningHoursActivity;
import org.telegram.ui.Business.OpeningHoursDayActivity;
import org.telegram.ui.Components.HashtagHistoryView;
import org.telegram.ui.Components.HashtagsSearchAdapter;
import org.telegram.ui.Components.ItemOptions;
import org.telegram.ui.Components.Paint.Views.MessageEntityView;
import org.telegram.ui.Components.PostsSearchContainer;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.poll.sheets.PollStatisticsBottomSheet;
import org.telegram.ui.Gifts.OnchainGiftConfirmSheet;
import org.telegram.ui.Gifts.ProfileGiftsContainer;
import org.telegram.ui.LinkManager;
import org.telegram.ui.LoginActivity;
import org.telegram.ui.NewsHiddenChannelsActivity;
import org.telegram.ui.PostSuggestionsEditActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.QrShare.QrBackdrops;
import org.telegram.ui.Stories.recorder.PaintView;
import org.telegram.ui.Stories.recorder.StoryRecorder;
import org.telegram.ui.Wallet.NewBottomSheet;
import org.telegram.ui.Wallet.ProfileWalletCardDialog;

public final /* synthetic */ class be2 implements Utilities.Callback2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ be2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a(Object obj, Object obj2) {
        ol4 ol4Var = (ol4) this.b;
        ((Integer) obj).getClass();
        ArrayList arrayList = (ArrayList) obj2;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj3 = arrayList.get(i2);
            i2++;
            Object obj4 = ((UItem) obj3).object;
            if (obj4 instanceof String) {
                arrayList2.add((String) obj4);
            }
        }
        SharedPreferences sharedPreferences = jl4.a;
        synchronized (jl4.class) {
            jl4.d();
            ArrayList arrayList3 = new ArrayList(jl4.b.size());
            int size2 = arrayList2.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj5 = arrayList2.get(i3);
                i3++;
                String str = (String) obj5;
                if (jl4.b.contains(str) && !arrayList3.contains(str)) {
                    arrayList3.add(str);
                }
            }
            ArrayList arrayList4 = jl4.b;
            int size3 = arrayList4.size();
            while (i < size3) {
                Object obj6 = arrayList4.get(i);
                i++;
                String str2 = (String) obj6;
                if (!arrayList3.contains(str2)) {
                    arrayList3.add(str2);
                }
            }
            ArrayList arrayList5 = jl4.b;
            if (!arrayList3.equals(arrayList5)) {
                arrayList5.clear();
                arrayList5.addAll(arrayList3);
                jl4.h();
            }
        }
        ol4Var.l(true);
    }

    private final void b(Object obj, Object obj2) {
        sn4 sn4Var = (sn4) this.b;
        ((Integer) obj).getClass();
        ArrayList arrayList = (ArrayList) obj2;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj3 = arrayList.get(i2);
            i2++;
            String str = (String) sn4Var.a.get(Integer.valueOf(((UItem) obj3).id));
            if (str != null) {
                arrayList2.add(str);
            }
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        String str2 = (String) arrayList2.get(0);
        int i3 = 0;
        loop1: while (true) {
            if (i3 >= 3) {
                i3 = -1;
                break;
            }
            ArrayList c = un4.c(i3);
            int size2 = c.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj4 = c.get(i4);
                i4++;
                if (((tn4) obj4).a.equals(str2)) {
                    break loop1;
                }
            }
            i3++;
        }
        if (i3 >= 0) {
            LinkedHashMap linkedHashMap = un4.a;
            synchronized (un4.class) {
                un4.b();
                if (i3 < 0 || i3 >= 3) {
                    return;
                }
                ArrayList arrayList3 = (ArrayList) un4.d.get(i3);
                ArrayList arrayList4 = new ArrayList(arrayList3.size());
                int size3 = arrayList2.size();
                int i5 = 0;
                while (i5 < size3) {
                    Object obj5 = arrayList2.get(i5);
                    i5++;
                    String str3 = (String) obj5;
                    tn4 tn4Var = (tn4) un4.a.get(str3);
                    if (tn4Var != null && tn4Var.b == i3 && !arrayList4.contains(str3)) {
                        arrayList4.add(str3);
                    }
                }
                int size4 = arrayList3.size();
                while (i < size4) {
                    Object obj6 = arrayList3.get(i);
                    i++;
                    String str4 = (String) obj6;
                    if (!arrayList4.contains(str4)) {
                        arrayList4.add(str4);
                    }
                }
                if (arrayList4.equals(arrayList3)) {
                    return;
                }
                arrayList3.clear();
                arrayList3.addAll(arrayList4);
                un4.i();
            }
        }
    }

    private final void c(Object obj, Object obj2) {
        cp4 cp4Var = (cp4) this.b;
        ((Integer) obj).getClass();
        ArrayList arrayList = (ArrayList) obj2;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj3 = arrayList.get(i2);
            i2++;
            String str = (String) cp4Var.b.get(Integer.valueOf(((UItem) obj3).id));
            if (str != null) {
                arrayList2.add(str);
            }
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        LinkedHashMap linkedHashMap = yo4.a;
        synchronized (yo4.class) {
            yo4.c();
            ArrayList arrayList3 = new ArrayList(yo4.c.size());
            int size2 = arrayList2.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj4 = arrayList2.get(i3);
                i3++;
                String str2 = (String) obj4;
                if (yo4.a.containsKey(str2) && !arrayList3.contains(str2)) {
                    arrayList3.add(str2);
                }
            }
            ArrayList arrayList4 = yo4.c;
            int size3 = arrayList4.size();
            while (i < size3) {
                Object obj5 = arrayList4.get(i);
                i++;
                String str3 = (String) obj5;
                if (!arrayList3.contains(str3)) {
                    arrayList3.add(str3);
                }
            }
            ArrayList arrayList5 = yo4.c;
            if (!arrayList3.equals(arrayList5)) {
                arrayList5.clear();
                arrayList5.addAll(arrayList3);
                yo4.i();
            }
        }
        cp4Var.f();
    }

    @Override // org.telegram.messenger.Utilities.Callback2
    public final void run(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                HashtagHistoryView.b((HashtagHistoryView) this.b, (ArrayList) obj, (UniversalAdapter) obj2);
                return;
            case 1:
                ((HashtagsSearchAdapter) this.b).fillItems((ArrayList) obj, (UniversalAdapter) obj2);
                return;
            case 2:
                ItemOptions.DimView.a((ItemOptions.DimView) this.b, (Bitmap) obj, (Bitmap) obj2);
                return;
            case 3:
                LinkManager.y((LinkManager) this.b, (TL_aicompose.Tones) obj, (TLRPC.TL_error) obj2);
                return;
            case 4:
                LocationActivity.e((LocationActivity) this.b, (ArrayList) obj, (UniversalAdapter) obj2);
                return;
            case 5:
                LoginActivity.LoginActivityRegisterView.h((LoginActivity.LoginActivityRegisterView) this.b, (TLRPC.auth_Authorization) obj, (TLRPC.TL_error) obj2);
                return;
            case 6:
                ((MediaDataController) this.b).opex_lambda$loadHints$148((TLRPC.contacts_TopPeers) obj, (TLRPC.TL_error) obj2);
                return;
            case 7:
                MessageEntityView.Q((MessageEntityView) this.b, (Integer) obj, (Integer) obj2);
                return;
            case 8:
                MessagesController.opex_lambda$getNextReactionMentionInternal$3((n01) this.b, (TLRPC.messages_Messages) obj, (TLRPC.TL_error) obj2);
                return;
            case 9:
                NewBottomSheet.l0((NewBottomSheet) this.b, (ArrayList) obj, (UniversalAdapter) obj2);
                return;
            case 10:
                NewsHiddenChannelsActivity.n((NewsHiddenChannelsActivity) this.b, ((Long) obj).longValue(), (View) obj2);
                return;
            case 11:
                OnchainGiftConfirmSheet.q0((OnchainGiftConfirmSheet) this.b, (TL_wallet.walletTransaction) obj, (String) obj2);
                return;
            case 12:
                OpeningHoursActivity.h((OpeningHoursActivity) this.b, (ArrayList) obj, (UniversalAdapter) obj2);
                return;
            case 13:
                OpeningHoursDayActivity.g((OpeningHoursDayActivity) this.b, (ArrayList) obj, (UniversalAdapter) obj2);
                return;
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                y84 y84Var = (y84) this.b;
                ArrayList arrayList = (ArrayList) obj;
                if (y84Var.l) {
                    y84Var.m0(arrayList);
                    int i = y84Var.h;
                    if (i <= 0) {
                        i = AndroidUtilities.dp(80.0f);
                    }
                    arrayList.add(UItem.asSpace(i));
                    return;
                }
                return;
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                oi4 oi4Var = (oi4) this.b;
                ((Integer) obj).getClass();
                oi4Var.g((ArrayList) obj2);
                return;
            case 16:
                zj4 zj4Var = (zj4) this.b;
                ((Integer) obj).getClass();
                ArrayList arrayList2 = (ArrayList) obj2;
                ArrayList arrayList3 = new ArrayList(arrayList2.size());
                int size = arrayList2.size();
                int i2 = 0;
                int i3 = 0;
                while (i3 < size) {
                    Object obj3 = arrayList2.get(i3);
                    i3++;
                    String str = (String) zj4Var.h.get(Integer.valueOf(((UItem) obj3).id));
                    if (str != null) {
                        arrayList3.add(str);
                    }
                }
                if (arrayList3.isEmpty()) {
                    return;
                }
                LinkedHashMap linkedHashMap = uj4.a;
                synchronized (uj4.class) {
                    uj4.b();
                    ArrayList arrayList4 = new ArrayList(arrayList3.size());
                    int size2 = arrayList3.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        Object obj4 = arrayList3.get(i4);
                        i4++;
                        String str2 = (String) obj4;
                        if (uj4.a.containsKey(str2) && !arrayList4.contains(str2)) {
                            arrayList4.add(str2);
                        }
                    }
                    ArrayList arrayList5 = uj4.c;
                    ArrayList arrayList6 = new ArrayList(arrayList5.size());
                    int size3 = arrayList5.size();
                    int i5 = 0;
                    while (i5 < size3) {
                        Object obj5 = arrayList5.get(i5);
                        i5++;
                        String str3 = (String) obj5;
                        if (arrayList4.contains(str3)) {
                            str3 = (String) arrayList4.get(i2);
                            i2++;
                        }
                        arrayList6.add(str3);
                    }
                    uj4.j(arrayList6);
                }
                zj4Var.a.a(null, true);
                return;
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                a(obj, obj2);
                return;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                b(obj, obj2);
                return;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                c(obj, obj2);
                return;
            case 20:
                PaintView.L((PaintView) this.b, (TLRPC.MessageMedia) obj, (TL_stories.MediaArea) obj2);
                return;
            case 21:
                ((StoryRecorder.WindowView) this.b).drawBlurBitmap((Bitmap) obj, ((Float) obj2).floatValue());
                return;
            case 22:
                PollStatisticsBottomSheet.m0((PollStatisticsBottomSheet) this.b, (ArrayList) obj, (UniversalAdapter) obj2);
                return;
            case 23:
                PostSuggestionsEditActivity.e((PostSuggestionsEditActivity) this.b, (ArrayList) obj, (UniversalAdapter) obj2);
                return;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                PostsSearchContainer.k((PostsSearchContainer) this.b, (ArrayList) obj, (UniversalAdapter) obj2);
                return;
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                PrivacySettingsActivity.m((PrivacySettingsActivity) this.b, (TL_account.Passkeys) obj, (TLRPC.TL_error) obj2);
                return;
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                ProfileActivity.s1((ProfileActivity) this.b, (Bitmap) obj, (Bitmap) obj2);
                return;
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                ((ProfileGiftsContainer.Page) this.b).fillItems((ArrayList) obj, (UniversalAdapter) obj2);
                return;
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                ProfileWalletCardDialog.f((ProfileWalletCardDialog) this.b, (Bitmap) obj, (Bitmap) obj2);
                return;
            default:
                QrBackdrops.a((QrBackdrops) this.b, (TLRPC.ShareThemeBackdrops) obj, (TLRPC.TL_error) obj2);
                return;
        }
    }
}
