package org.telegram.ui.Opexgram;
import android.app.Activity;
import android.content.Intent;
import android.graphics.Canvas;
import android.net.Uri;
import android.os.SystemClock;
import android.widget.FrameLayout;
import androidx.car.app.navigation.model.Maneuver;
import java.util.ArrayList;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ChatMessagesMetadataController;
import org.telegram.messenger.ChatThemeController;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.R;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.*;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Cells.ChatMessageCell;
import org.telegram.ui.ChatEditActivity;
import org.telegram.ui.ChatEditTypeActivity;
import org.telegram.ui.ChatLinkActivity;
import org.telegram.ui.ChatUsersActivity;
import org.telegram.ui.Components.AnimatedEmojiSpan;
import org.telegram.ui.Components.BulletinFactory;
import org.telegram.ui.Components.ChatAttachAlert;
import org.telegram.ui.Components.ChatAttachAlertAudioLayout;
import org.telegram.ui.Components.ChatAttachAlertContactsLayout;
import org.telegram.ui.Components.ChatAttachAlertDocumentLayout;
import org.telegram.ui.Components.ChatAttachAlertGramLayout;
import org.telegram.ui.Components.ChatAttachAlertLocationLayout;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.Reactions.ChatCustomReactionsEditActivity;
import org.telegram.ui.bots.ChatAttachAlertBotWebViewLayout;

public final /* synthetic */ class tk0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ tk0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ChatAttachAlert.J((ChatAttachAlert) this.b, (TLGen_AttachMenuBot_attachMenuBot) this.c);
                break;
            case 1:
                ChatAttachAlertAudioLayout.i((ChatAttachAlertAudioLayout) this.b, (ArrayList) this.c);
                break;
            case 2:
                ChatAttachAlertBotWebViewLayout.o((ChatAttachAlertBotWebViewLayout) this.b, (TLRPC.TL_error) this.c);
                break;
            case 3:
                ChatAttachAlertBotWebViewLayout.f((ChatAttachAlertBotWebViewLayout) this.b, (String) this.c);
                break;
            case 4:
                ChatAttachAlertContactsLayout.UserCell.c((ChatAttachAlertContactsLayout.UserCell) this.b, (ChatAttachAlertContactsLayout.UserCell.CharSequenceCallback) this.c);
                break;
            case 5:
                ChatAttachAlertContactsLayout.UserCell.b((ChatAttachAlertContactsLayout.UserCell) this.b, (CharSequence) this.c);
                break;
            case 6:
                ChatAttachAlertDocumentLayout.SearchAdapter.g((ChatAttachAlertDocumentLayout.SearchAdapter) this.b, (String) this.c);
                break;
            case 7:
                ChatAttachAlertDocumentLayout.SearchAdapter.e((ChatAttachAlertDocumentLayout.SearchAdapter) this.b, (ArrayList) this.c);
                break;
            case 8:
                ChatAttachAlertGramLayout.A((ChatAttachAlertGramLayout) this.b, (TLGen_User) this.c);
                break;
            case 9:
                ChatAttachAlertGramLayout.h((ChatAttachAlertGramLayout) this.b, (Theme.ResourcesProvider) this.c);
                break;
            case 10:
                ChatAttachAlertLocationLayout.o((ChatAttachAlertLocationLayout) this.b, (float[]) this.c);
                break;
            case 11:
                ChatAttachAlertPhotoLayout.A((ChatAttachAlertPhotoLayout) this.b, (ChatAttachAlertPhotoLayout.CameraViewInternal) this.c);
                break;
            case 12:
                ChatAttachAlertPhotoLayout.v((ChatAttachAlertPhotoLayout) this.b, (FrameLayout.LayoutParams) this.c);
                break;
            case 13:
                ChatCustomReactionsEditActivity.p((ChatCustomReactionsEditActivity) this.b, (AnimatedEmojiSpan) this.c);
                break;
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                ChatCustomReactionsEditActivity.i((ChatCustomReactionsEditActivity) this.b, (TLRPC.TL_error) this.c);
                break;
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                ChatEditActivity.G((ChatEditActivity) this.b, (TLGen_Chat) this.c);
                break;
            case 16:
                ChatEditTypeActivity.o((ChatEditTypeActivity) this.b, (TLRPC.TL_error) this.c);
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                ChatEditTypeActivity.C((ChatEditTypeActivity) this.b, (String) this.c);
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                uo0 uo0Var = (uo0) this.b;
                to0 to0Var = (to0) this.c;
                ArrayList arrayList = new ArrayList(uo0Var.j);
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((so0) obj).a(to0Var);
                }
                break;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                sp0 sp0Var = (sp0) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                sp0Var.e.addAll(arrayList2);
                sp0Var.n = arrayList2.size() + sp0Var.n;
                sp0Var.y = SystemClock.elapsedRealtime();
                if (!sp0Var.w) {
                    sp0Var.w = true;
                    AndroidUtilities.runOnUIThread(new op0(sp0Var, (byte) 1));
                }
                sp0Var.i();
                j53 j53Var = sp0Var.d;
                int i2 = sp0Var.p;
                int i3 = sp0Var.n;
                sp0Var.f.size();
                sp0Var.e.size();
                long j = sp0Var.s;
                ((uo0) j53Var.b).v = i2;
                ((uo0) j53Var.b).w = i3;
                ((uo0) j53Var.b).y = j;
                uo0 uo0Var2 = (uo0) j53Var.b;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (uo0Var2.v >= uo0Var2.w || elapsedRealtime - uo0Var2.z >= 120) {
                    uo0Var2.z = elapsedRealtime;
                    uo0Var2.h(uo0Var2.C ? (byte) 8 : (byte) 1);
                    break;
                }
                break;
            case 20:
                BaseFragment baseFragment = (BaseFragment) this.b;
                Uri uri = ((to0) this.c).m;
                Activity parentActivity = baseFragment.getParentActivity();
                if (parentActivity != null) {
                    try {
                        Intent intent = new Intent("android.intent.action.VIEW");
                        intent.setDataAndType(uri, "application/zip");
                        intent.addFlags(1);
                        parentActivity.startActivity(intent);
                        break;
                    } catch (Throwable th) {
                        FileLog.e("ChatExport: opening the archive failed", th);
                        w80.w(BulletinFactory.of(baseFragment), R.string.OpexgramExportNoViewer);
                        return;
                    }
                }
                break;
            case 21:
                ChatLinkActivity.f((ChatLinkActivity) this.b, (AlertDialog[]) this.c);
                break;
            case 22:
                ChatLinkActivity.w((ChatLinkActivity) this.b, (TLObject) this.c);
                break;
            case 23:
                ChatMessageCell.x((ChatMessageCell) this.b, (MessageObject) this.c);
                break;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                ChatMessageCell.n((Canvas) this.c, (ChatMessageCell) this.b);
                break;
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                ChatMessageCell.y((ChatMessageCell) this.b, (ChatMessageCell) this.c);
                break;
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                ((ChatMessagesMetadataController) this.b).opex_lambda$loadStoriesForMessages$0((ArrayList) this.c);
                break;
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                ChatThemeController.g((ChatThemeController) this.b, (ResultCallback) this.c);
                break;
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                ChatThemeController.l((ChatThemeController) this.b, (TLGen_ChatFull) this.c);
                break;
            default:
                ChatUsersActivity.B((ChatUsersActivity) this.b, (TLGen_Updates) this.c);
                break;
        }
    }
}
