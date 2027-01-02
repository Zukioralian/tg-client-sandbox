package org.telegram.ui.Opexgram;
import android.content.Context;
import android.content.SharedPreferences;
import android.media.metrics.LogSessionId;
import android.util.Pair;
import androidx.car.app.navigation.model.Maneuver;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.AccountInstance;
import org.telegram.messenger.BetaUpdate;
import org.telegram.messenger.CacheFetcher;
import org.telegram.messenger.ChatObject;
import org.telegram.messenger.ChatThemeController;
import org.telegram.messenger.ContactsController;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MediaDataController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.MessagesStorage;
import org.telegram.messenger.browser.Browser;
import org.telegram.messenger.camera.CameraController;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BottomSheet;
import org.telegram.ui.ActionBar.EmojiThemes;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Adapters.DialogsSearchAdapter;
import org.telegram.ui.Cells.GraySectionCell;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.ChatEditTypeActivity;
import org.telegram.ui.Components.AlertsCreator;
import org.telegram.ui.Components.BulletinFactory;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertDocumentLayout;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.JoinGroupAlert;
import org.telegram.ui.Components.Premium.boosts.BoostDialogs;
import org.telegram.ui.GroupCallActivity;
import org.telegram.ui.GroupInviteActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.NewsHiddenChannelsActivity;

public final /* synthetic */ class b9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ b9(BulletinFactory bulletinFactory, boolean z, TLRPC.Chat chat, Theme.ResourcesProvider resourcesProvider) {
        this.a = (byte) 1;
        this.d = bulletinFactory;
        this.b = z;
        this.c = chat;
        this.e = resourcesProvider;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                AlertsCreator.W0(this.b, (TLRPC.Chat) this.c, (AlertDialog.Builder) this.d, (boolean[]) this.e);
                return;
            case 1:
                BoostDialogs.f((BulletinFactory) this.d, this.b, (TLRPC.Chat) this.c, (Theme.ResourcesProvider) this.e);
                return;
            case 2:
                CacheFetcher.a((CacheFetcher) this.c, (Pair) this.d, this.e, this.b);
                return;
            case 3:
                CameraController.p((CameraController) this.c, this.b, (Exception) this.d, (Runnable) this.e);
                return;
            case 4:
                ChatActivity.V((ChatActivity) this.c, (Theme.ThemeAccent) this.d, (Theme.ThemeInfo) this.e, this.b);
                return;
            case 5:
                ChatActivity.l1((ChatActivity) this.c, (String) this.d, (MessageObject) this.e, this.b);
                return;
            case 6:
                ChatActivity.ThemeDelegate.c((ChatActivity.ThemeDelegate) this.c, (EmojiThemes) this.d, (TLRPC.WallPaper) this.e, this.b);
                return;
            case 7:
                ChatActivityEnterView.D0((ChatActivityEnterView) this.c, (String) this.d, (Runnable) this.e, this.b);
                return;
            case 8:
                ChatAttachAlertDocumentLayout.SearchAdapter.d((ChatAttachAlertDocumentLayout.SearchAdapter) this.c, (String) this.d, this.b, (ArrayList) this.e);
                return;
            case 9:
                ChatEditTypeActivity chatEditTypeActivity = (ChatEditTypeActivity) this.c;
                ChatEditTypeActivity.k((TLObject) this.e, (TLRPC.TL_error) this.d, chatEditTypeActivity, this.b);
                return;
            case 10:
                ChatObject.Call.h((ChatObject.Call) this.c, this.b, (TLObject) this.d, (TL_phone.getGroupParticipants) this.e);
                return;
            case 11:
                ChatThemeController.j((ChatThemeController) this.c, (List) this.d, (ResultCallback) this.e, this.b);
                return;
            case 12:
                ((ContactsController) this.c).opex_lambda$deleteContact$57((ArrayList) this.d, this.b, (String) this.e);
                return;
            case 13:
                DialogsSearchAdapter.e((DialogsSearchAdapter) this.c, this.b, (GraySectionCell) this.d, (DialogsSearchAdapter.Filter) this.e);
                return;
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                Context context = (Context) this.c;
                boolean z = this.b;
                xr1 xr1Var = (xr1) this.d;
                ey4 ey4Var = (ey4) this.e;
                pe3 b = pe3.b(context);
                if (b == null) {
                    ak7.f("ExoPlayerImpl", "MediaMetricsService unavailable.");
                    return;
                }
                if (z) {
                    xa1 xa1Var = xr1Var.s;
                    xa1Var.getClass();
                    xa1Var.f.a(b);
                }
                LogSessionId d = b.d();
                synchronized (ey4Var) {
                    dy4 dy4Var = ey4Var.b;
                    dy4Var.getClass();
                    dy4Var.a(d);
                }
                return;
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                GroupCallActivity.L0((BottomSheet) this.c, (EditTextBoldCursor) this.d, this.b, (AlertDialog) this.e);
                return;
            case 16:
                GroupCallActivity.Q0((GroupCallActivity) this.c, (TLObject) this.d, (TLRPC.ChatFull) this.e, this.b);
                return;
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                GroupInviteActivity groupInviteActivity = (GroupInviteActivity) this.c;
                GroupInviteActivity.e((TLObject) this.e, (TLRPC.TL_error) this.d, groupInviteActivity, this.b);
                return;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                JoinGroupAlert.l0((JoinGroupAlert) this.c, (TLRPC.TL_error) this.d, this.b, (TLRPC.TL_messages_importChatInvite) this.e);
                return;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                LaunchActivity.g0((LaunchActivity) this.c, (Browser.Progress) this.d, this.b, (BetaUpdate) this.e);
                return;
            case 20:
                ((MediaController) this.c).opex_lambda$playEmojiSound$16((MessagesController.EmojiSound) this.d, (AccountInstance) this.e, this.b);
                return;
            case 21:
                ((MediaController) this.c).opex_lambda$toggleRecordingPause$25((File) this.d, this.b, (TLRPC.TL_document) this.e);
                return;
            case 22:
                ((MediaDataController) this.c).opex_lambda$broadcastPinnedMessage$167((ArrayList) this.d, this.b, (ArrayList) this.e);
                return;
            case 23:
                ((MediaDataController) this.c).opex_lambda$saveReplyMessages$178(this.b, (ArrayList) this.d, (m33) this.e);
                return;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                ((MediaDataController) this.c).opex_lambda$loadAvatarConstructor$243((TLObject) this.d, (SharedPreferences) this.e, this.b);
                return;
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                ((MessagesController) this.c).opex_lambda$getBlockedPeers$123((TLObject) this.d, this.b, (TLRPC.TL_contacts_getBlocked) this.e);
                return;
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                ((MessagesController) this.c).opex_lambda$processUpdates$399(this.b, (TLRPC.Updates) this.d, (ArrayList) this.e);
                return;
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                MessagesController.CommonChatsList.a((MessagesController.CommonChatsList) this.c, (int[]) this.d, (TLObject) this.e, this.b);
                return;
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                ((MessagesStorage) this.c).opex_lambda$putUsersAndChats$202((List) this.d, (List) this.e, this.b);
                return;
            default:
                NewsHiddenChannelsActivity.m((NewsHiddenChannelsActivity) this.c, (String) this.d, (TLObject) this.e, this.b);
                return;
        }
    }

    public /* synthetic */ b9(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public /* synthetic */ b9(Object obj, boolean z, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ b9(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public /* synthetic */ b9(boolean z, TLRPC.Chat chat, AlertDialog.Builder builder, boolean[] zArr) {
        this.a = (byte) 0;
        this.b = z;
        this.c = chat;
        this.d = builder;
        this.e = zArr;
    }
}
