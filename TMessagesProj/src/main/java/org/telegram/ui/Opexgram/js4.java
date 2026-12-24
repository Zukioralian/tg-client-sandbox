package org.telegram.ui.Opexgram;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.simbinding.SimBindController;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.messenger.voip.render.VoIPEglRenderer;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.Components.PasscodeView;
import org.telegram.ui.Components.PostsSearchContainer;
import org.telegram.ui.PassportActivity;
import org.telegram.ui.PhotoPickerActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SearchAdsInfoBottomSheet;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.WallpapersListActivity;
import org.telegram.ui.iv.RichEditorListView;
import org.telegram.ui.iv.RichInlineButtonEditor;
import org.telegram.ui.iv.RichTableCell;
import org.telegram.utils.wallpaper.drawable.MotionBackgroundDrawable;

/* loaded from: classes2.dex */
public final /* synthetic */ class js4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ js4(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((PasscodeView) obj2).lambda$new$4(z, (MotionBackgroundDrawable) obj);
                break;
            case 1:
                ((PassportActivity) obj2).lambda$onPasswordDone$13(z, (String) obj);
                break;
            case 2:
                ((PhotoPickerActivity) obj2).lambda$searchBotUser$10((TLObject) obj, z);
                break;
            case 3:
                ((PhotoViewer) obj2).lambda$setItemVisible$134(z, (View) obj);
                break;
            case 4:
                ((PhotoViewer) obj2).lambda$detectFaces$111((String) obj, z);
                break;
            case 5:
                ((PostsSearchContainer) obj2).lambda$load$0(z, (ArrayList) obj);
                break;
            case 6:
                ((ProfileActivity) obj2).lambda$onJoinClicked$61(z, (boolean[]) obj);
                break;
            case 7:
                ProfileActivity.lambda$sendLogs$127((AlertDialog) obj2, z, (Activity) obj);
                break;
            case 8:
                ((RichEditorListView) obj2).lambda$showTableCellMenu$25((RichTableCell) obj, z);
                break;
            case 9:
                RichInlineButtonEditor.showInlineUserPicker((BaseFragment) obj2, (RichEditorListView.InlineButtonEdit) obj, z);
                break;
            case 10:
                ((SearchAdsInfoBottomSheet) obj2).lambda$new$0(z, (Runnable) obj);
                break;
            case 11:
                ((SimBindController) obj2).lambda$beforeLogout$2(z, (Runnable) obj);
                break;
            case 12:
                ((TwoStepVerificationActivity) obj2).lambda$processDone$29(z, (byte[]) obj);
                break;
            case 13:
                ((VideoCapturerDevice) obj2).lambda$init$4(z, (String) obj);
                break;
            case 14:
                ((VoIPEglRenderer) obj2).lambda$releaseEglSurface$5(z, (Runnable) obj);
                break;
            case 15:
                ((VoIPService) obj2).lambda$startConferenceGroupCall$55((ArrayList) obj, z);
                break;
            default:
                ((WallpapersListActivity) obj2).lambda$loadWallpapers$6((TLObject) obj, z);
                break;
        }
    }

    public /* synthetic */ js4(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }
}
