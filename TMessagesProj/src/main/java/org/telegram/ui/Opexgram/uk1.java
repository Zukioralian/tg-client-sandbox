package org.telegram.ui.Opexgram;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.SurfaceTexture;
import android.view.View;
import androidx.car.app.navigation.model.Maneuver;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.messaging.FirebaseMessaging;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.DownloadController;
import org.telegram.messenger.FactCheckController;
import org.telegram.messenger.FileLoadOperation;
import org.telegram.messenger.FileLoader;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.FilePathDatabase;
import org.telegram.messenger.FileRefController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesStorage;
import org.telegram.messenger.NotificationCenter;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.TLRPC$TL_factCheck;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.Cells.FeedPromptCell;
import org.telegram.ui.Components.EditCoverButton;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.FilterGLThread;
import org.telegram.ui.Components.FilterShaders;
import org.telegram.ui.Components.voip.EndCloseLayout;
import org.telegram.ui.EmojiAnimationsOverlay;
import org.telegram.ui.FilterCreateActivity;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.Stories.recorder.StoryEntry;
import org.webrtc.EglRenderer;

public final /* synthetic */ class uk1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ uk1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        long j;
        boolean z;
        int i2 = 0;
        switch (this.a) {
            case 0:
                ((DownloadController) this.b).lambda$deleteRecentFiles$13((ArrayList) this.c);
                break;
            case 1:
                EditCoverButton.b((EditCoverButton) this.b, (String) this.c);
                break;
            case 2:
                EditCoverButton.a((EditCoverButton) this.b, (Bitmap) this.c);
                break;
            case 3:
                EditTextBoldCursor.i((EditTextBoldCursor) this.b, (Canvas) this.c);
                break;
            case 4:
                EglRenderer.a((EglRenderer) this.b, (Runnable) this.c);
                break;
            case 5:
                EglRenderer.d((EglRenderer) this.b, (CountDownLatch) this.c);
                break;
            case 6:
                EmojiAnimationsOverlay.b((EmojiAnimationsOverlay) this.b, (MessageObject) this.c);
                break;
            case 7:
                EndCloseLayout.a((EndCloseLayout) this.b, (View.OnClickListener) this.c);
                break;
            case 8:
                xr1 xr1Var = (xr1) this.b;
                ds1 ds1Var = (ds1) this.c;
                int i3 = xr1Var.J - ds1Var.c;
                xr1Var.J = i3;
                boolean z2 = true;
                if (ds1Var.d) {
                    xr1Var.K = ds1Var.e;
                    xr1Var.L = true;
                }
                if (i3 == 0) {
                    kg6 kg6Var = ds1Var.b.a;
                    int i4 = -1;
                    if (!xr1Var.p0.a.p() && kg6Var.p()) {
                        xr1Var.q0 = -1;
                        xr1Var.r0 = 0L;
                    }
                    if (!kg6Var.p()) {
                        List asList = Arrays.asList(((my4) kg6Var).k);
                        wy8.p(asList.size() == xr1Var.p.size());
                        for (int i5 = 0; i5 < asList.size(); i5++) {
                            ((ur1) xr1Var.p.get(i5)).c = (kg6) asList.get(i5);
                        }
                    }
                    long j2 = -9223372036854775807L;
                    if (xr1Var.L) {
                        boolean z3 = ds1Var.b.a.p() && xr1Var.p0.a.p();
                        boolean b = ds1Var.b.b.b(xr1Var.p0.b);
                        boolean z4 = ds1Var.b.d == xr1Var.p0.s;
                        if (z3 || (b && z4)) {
                            z2 = false;
                        }
                        if (z2) {
                            i4 = xr1Var.e0();
                            if (kg6Var.p() || ds1Var.b.b.c()) {
                                j2 = ds1Var.b.d;
                            } else {
                                ix4 ix4Var = ds1Var.b;
                                uk3 uk3Var = ix4Var.b;
                                long j3 = ix4Var.d;
                                Object obj = uk3Var.a;
                                hg6 hg6Var = xr1Var.o;
                                kg6Var.g(obj, hg6Var);
                                j2 = j3 + hg6Var.e;
                            }
                        }
                        i = i4;
                        j = j2;
                        z = z2;
                    } else {
                        i = -1;
                        j = -9223372036854775807L;
                        z = false;
                    }
                    xr1Var.L = false;
                    xr1Var.o1(ds1Var.b, 1, z, xr1Var.K, j, i, false);
                    break;
                }
                break;
            case 9:
                sr1 sr1Var = (sr1) this.b;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.c;
                ArrayList arrayList = sr1Var.a.t0;
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    ((dv6) obj2).onSurfaceTextureUpdated(surfaceTexture);
                }
                break;
            case 10:
                ((FactCheckController) this.b).lambda$applyFactCheck$14((TLRPC.Updates) this.c);
                break;
            case 11:
                FactCheckController.lambda$saveToDatabase$6((MessagesStorage) this.b, (TLRPC$TL_factCheck) this.c);
                break;
            case 12:
                ((mt1) this.b).a((Intent) this.c);
                break;
            case 13:
                FeedPromptCell.d((FeedPromptCell) this.b, (CharSequence) this.c);
                break;
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                ((FileLoadOperation) this.b).lambda$addPart$3((ArrayList) this.c);
                break;
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                ((FileLoadOperation) this.b).lambda$start$12((boolean[]) this.c);
                break;
            case 16:
                ((FileLoader) this.b).lambda$uploadFile$21((NotificationCenter.NotificationCenterDelegate[]) this.c);
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                ((FileLoader) this.b).lambda$checkCurrentDownloadsFiles$19((ArrayList) this.c);
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                FileLog.lambda$e$3((String) this.b, (Throwable) this.c);
                break;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                ((FilePathDatabase) this.b).lambda$removeFiles$6((List) this.c);
                break;
            case 20:
                ((FileRefController) this.b).lambda$onRequestComplete$48((TLRPC.User) this.c);
                break;
            case 21:
                ((FileRefController) this.b).lambda$onRequestComplete$51((TLRPC.TL_messages_stickerSet) this.c);
                break;
            case 22:
                FilterCreateActivity.u((FilterCreateActivity) this.b, (Runnable) this.c);
                break;
            case 23:
                FilterCreateActivity.p((FilterCreateActivity) this.b, (TLObject) this.c);
                break;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                FilterCreateActivity.E((FilterCreateActivity) this.b, (AlertDialog) this.c);
                break;
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                FilterCreateActivity.i((FilterCreateActivity) this.b, (TL_chatlists.TL_chatlists_exportedChatlistInvite) this.c);
                break;
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                FilterGLThread.e((FilterGLThread) this.b, (StoryEntry.HDRInfo) this.c);
                break;
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                FilterGLThread.k((FilterGLThread) this.b, (FilterShaders.FilterShadersDelegate) this.c);
                break;
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                FiltersSetupActivity.h((FiltersSetupActivity) this.b, (TLRPC.TL_messages_toggleDialogFilterTags) this.c);
                break;
            default:
                FirebaseMessaging firebaseMessaging = (FirebaseMessaging) this.b;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.c;
                try {
                    taskCompletionSource.setResult(firebaseMessaging.a());
                    break;
                } catch (Exception e) {
                    taskCompletionSource.setException(e);
                }
        }
    }
}
