package org.telegram.ui.Opexgram;
import android.graphics.Bitmap;
import android.view.View;
import androidx.car.app.navigation.model.Maneuver;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.FileLoader;
import org.telegram.messenger.ImageLoader;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaDataController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.MessagesStorage;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.camera.CameraController;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.*;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.Business.BusinessLinksController;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.AnimatedPhoneNumberEditText;
import org.telegram.ui.Components.ChatAttachAlert;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.FolderBottomSheet;
import org.telegram.ui.Components.MediaActivity;
import org.telegram.ui.Components.voip.GroupCallMiniTextureView;
import org.telegram.ui.FilterChatlistActivity;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Stories.recorder.DraftsController;
import org.telegram.ui.community.sheet.CommunityAddOptionsSheet;
import org.telegram.ui.iv.ChatAttachAlertRichLayout;
import org.telegram.ui.web.AddressBarList;
import org.telegram.ui.web.BotWebViewContainer;

public final /* synthetic */ class d7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ d7(ChatActivity chatActivity, ArrayList arrayList, int i) {
        this.a = (byte) 6;
        this.c = chatActivity;
        this.d = arrayList;
        this.b = i != 0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                AddressBarList.f((String) this.d, (AddressBarList) this.c, this.b);
                return;
            case 1:
                AlertDialog.o((AlertDialog) this.c, (View) this.d, this.b);
                return;
            case 2:
                AnimatedPhoneNumberEditText.o((AnimatedPhoneNumberEditText) this.c, this.b, (String) this.d);
                return;
            case 3:
                BotWebViewContainer.j((BotWebViewContainer) this.c, this.b, (String) this.d);
                return;
            case 4:
                BusinessLinksController.b((BusinessLinksController) this.c, (MessagesStorage) this.d, this.b);
                return;
            case 5:
                CameraController.j((CameraController) this.c, this.b, (Runnable) this.d);
                return;
            case 6:
                ChatActivity.W7((ChatActivity) this.c, (ArrayList) this.d, this.b ? 1 : 0);
                return;
            case 7:
                ChatActivity.Q6((ChatActivity) this.c, (MessageObject) this.d, this.b);
                return;
            case 8:
                ChatAttachAlert.f0((ChatAttachAlert) this.c, (EditTextBoldCursor) this.d, this.b);
                return;
            case 9:
                ChatAttachAlertRichLayout.j((Utilities.Callback2) this.c, (Bitmap) this.d, this.b);
                return;
            case 10:
                CommunityAddOptionsSheet.l0((CommunityAddOptionsSheet) this.c, (Utilities.Callback) this.d, this.b);
                return;
            case 11:
                DraftsController.a((MessagesStorage) this.c, this.b, (Utilities.Callback) this.d);
                return;
            case 12:
                ((FileLoader) this.c).opex_lambda$cancelFileUpload$2(this.b, (String) this.d);
                return;
            case 13:
                FilterChatlistActivity.h((FilterChatlistActivity) this.c, (FolderBottomSheet.HeaderCell) this.d, this.b);
                return;
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                FolderBottomSheet.v0((FolderBottomSheet) this.c, (FolderBottomSheet.HeaderCell) this.d, this.b);
                return;
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                GroupCallMiniTextureView.f((GroupCallMiniTextureView) this.c, (GroupCallMiniTextureView) this.d, this.b);
                return;
            case 16:
                ((ImageLoader) this.c).opex_lambda$cancelLoadingForImageReceiver$4(this.b, (ImageReceiver) this.d);
                return;
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                LanguageSelectActivity.n((LanguageSelectActivity) this.c, (AlertDialog) this.d, this.b);
                return;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                LaunchActivity.k2((LaunchActivity) this.c, (BaseFragment) this.d, this.b);
                return;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                MediaActivity.i((MediaActivity) this.c, (ArrayList) this.d, this.b);
                return;
            case 20:
                ((MediaDataController) this.c).opex_lambda$loadBotKeyboard$198((MessagesStorage.TopicKey) this.d, this.b);
                return;
            case 21:
                MediaDataController.p0((MediaDataController) this.c, this.b, (ArrayList) this.d);
                return;
            case 22:
                ((MessagesController) this.c).opex_lambda$processDialogsUpdate$243(this.b, (TLGen_messages_Dialogs) this.d);
                return;
            case 23:
                ((MessagesController) this.c).opex_lambda$updateEmojiStatus$36(this.b, (Runnable) this.d);
                return;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                ((MessagesStorage) this.c).opex_lambda$updateUserInfo$151((TLGen_UserFull) this.d, this.b);
                return;
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                ((MessagesStorage) this.c).opex_lambda$updateChatInfo$155((TLGen_ChatFull) this.d, this.b);
                return;
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                ((MessagesStorage) this.c).opex_lambda$putCachedPhoneBook$170((HashMap) this.d, this.b);
                return;
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                ((MessagesStorage) this.c).opex_lambda$updateEncryptedChatSeq$192((TLRPC.EncryptedChat) this.d, this.b);
                return;
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                ((MessagesStorage) this.c).opex_lambda$deleteEphemeralMessages$227((m33) this.d, this.b);
                return;
            default:
                we4 we4Var = (we4) this.c;
                boolean z = this.b;
                String str = ((ag4) this.d).a;
                int[] iArr = bg4.a;
                synchronized (bg4.class) {
                    bg4.c();
                    String f = bg4.f(str, z);
                    if (z) {
                        if (!bg4.d.equals(f)) {
                            bg4.d = f;
                            bg4.g();
                        }
                    } else if (!bg4.e.equals(f)) {
                        bg4.e = f;
                        bg4.g();
                    }
                }
                we4Var.listView.adapter.update(true);
                return;
        }
    }

    public /* synthetic */ d7(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }

    public /* synthetic */ d7(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }
}
