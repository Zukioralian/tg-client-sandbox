package org.telegram.ui.Opexgram;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.car.app.navigation.model.Maneuver;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.TelegramMediaSession;
import org.telegram.messenger.TranslateController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.video.VideoAds;
import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Business.TimezonesController;
import org.telegram.ui.Cells.ThemesHorizontalListCell;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.Bulletin;
import org.telegram.ui.Components.TopicsTabsView;
import org.telegram.ui.Components.VideoPlayer;
import org.telegram.ui.Components.VideoSeekPreviewImage;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Stories.StoriesController;
import org.telegram.ui.Stories.ViewsForPeerStoriesRequester;
import org.telegram.ui.Stories.recorder.StoryCaptions;
import org.telegram.ui.Stories.recorder.StoryEntry;
import org.telegram.ui.Stories.recorder.StoryRecorder;
import org.telegram.ui.ThemeSetUrlActivity;
import org.telegram.ui.TodoItemMenu;
import org.telegram.ui.TooManyCommunitiesActivity;
import org.telegram.ui.TopicsFragment;
import org.telegram.ui.UsersSelectActivity;
import org.webrtc.VideoFileRenderer;
import org.webrtc.VideoFrame;

import org.telegram.tgnet.tl.TL_account;
public final /* synthetic */ class h76 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ h76(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Exception e = null;
        switch (this.a) {
            case 0:
                StoriesController.BotPreviewsList.u((StoriesController.BotPreviewsList) this.b, (TLObject) this.c, (Runnable) this.d);
                break;
            case 1:
                StoriesController.BotPreviewsList.t((StoriesController.BotPreviewsList) this.b, (StoriesController.BotPreview) this.c, (Utilities.Callback) this.d);
                break;
            case 2:
                StoryCaptions.b((StoryCaptions) this.b, (DictationAsr.Model) this.c, (long[]) this.d);
                break;
            case 3:
                StoryEntry.f((String[]) this.b, (int[][]) this.c, (js5) this.d);
                break;
            case 4:
                StoryEntry.e((String) this.b, (int[][]) this.c, (js5) this.d);
                break;
            case 5:
                StoryRecorder.N((StoryRecorder) this.b, (StoryEntry) this.c, (File) this.d);
                break;
            case 6:
                StoryRecorder.U((StoryRecorder) this.b, (Bitmap) this.c, (Runnable) this.d);
                break;
            case 7:
                ((TelegramMediaSession) this.b).lambda$loadBrowseChildren$3((TelegramMediaSession.BrowseChildrenCallback) this.c, (String) this.d);
                break;
            case 8:
                Theme.ThemeInfo.a((Theme.ThemeInfo) this.b, (TLObject) this.c, (Theme.ThemeInfo) this.d);
                break;
            case 9:
                ThemeSetUrlActivity.n((ThemeSetUrlActivity) this.b, (TLRPC.TL_error) this.c, (TL_account.updateTheme) this.d);
                break;
            case 10:
                ThemeSetUrlActivity.f((ThemeSetUrlActivity) this.b, (String) this.c, (TLRPC.TL_error) this.d);
                break;
            case 11:
                ThemesHorizontalListCell.l0((ThemesHorizontalListCell) this.b, (Theme.ThemeInfo) this.c, (File) this.d);
                break;
            case 12:
                TimezonesController.b((TimezonesController) this.b, (TLObject) this.c, (SharedPreferences) this.d);
                break;
            case 13:
                TodoItemMenu.h((TodoItemMenu) this.b, (ChatActivity) this.c, (TLRPC.TodoItem) this.d);
                break;
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                TooManyCommunitiesActivity.f((TooManyCommunitiesActivity) this.b, (ArrayList) this.c, (TLRPC.TL_messages_inactiveChats) this.d);
                break;
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                TopicsFragment.C((TopicsFragment) this.b, (ArrayList) this.c, (Runnable) this.d);
                break;
            case 16:
                TopicsTabsView.C((TopicsTabsView) this.b, (ArrayList) this.c, (Runnable) this.d);
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                ((TranslateController) this.b).lambda$checkDialogMessageSure$10((ArrayList) this.c, (ArrayList) this.d);
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                UsersSelectActivity.GroupCreateAdapter.e((UsersSelectActivity.GroupCreateAdapter) this.b, (ArrayList) this.c, (ArrayList) this.d);
                break;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                hx2 hx2Var = (hx2) this.b;
                gs5 gs5Var = (gs5) this.c;
                try {
                    try {
                        gs5Var.n(((vk) this.d).apply(lo8.a(hx2Var)));
                        break;
                    } catch (Throwable th) {
                        gs5Var.m(th);
                        return;
                    }
                } catch (Error e$1) {{
                    e = e$1;
                    gs5Var.m(e);
                    return;
                } catch (CancellationException unused) {
                    gs5Var.cancel(false);
                    return;
                } catch (RuntimeException e2) {
                    e = e2;
                    gs5Var.m(e);
                    return;
                } catch (ExecutionException e3) {
                    e = e3;
                    Throwable cause = e.getCause();
                    if (cause != null) {
                        e = cause;
                    }
                    gs5Var.m(e);
                    return;
                }
            case 20:
                gs5 gs5Var2 = (gs5) this.b;
                s23 s23Var = (s23) this.c;
                rr5 rr5Var = (rr5) this.d;
                try {
                    if (!(gs5Var2.a instanceof e1)) {
                        s23Var.run();
                        gs5Var2.l(rr5Var);
                        break;
                    }
                } catch (Throwable th2) {
                    gs5Var2.m(th2);
                    return;
                }
                break;
            case 21:
                Utilities.lambda$raceCallbacks$1((int[]) this.b, (Utilities.Callback[]) this.c, (Runnable) this.d);
                break;
            case 22:
                VideoAds.c((VideoAds) this.b, (Bulletin) this.c, (TLRPC.TL_sponsoredMessage) this.d);
                break;
            case 23:
                VideoAds.j((VideoAds) this.b, (Bulletin) this.c, (boolean[]) this.d);
                break;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                VideoFileRenderer.d((VideoFileRenderer) this.b, (VideoFrame.I420Buffer) this.c, (VideoFrame) this.d);
                break;
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                VideoPlayerHolderBase.b((VideoPlayerHolderBase) this.b, (TLRPC.Document) this.c, (Runnable) this.d);
                break;
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                nv6 nv6Var = (nv6) this.b;
                t02 t02Var = (t02) this.c;
                pa1 pa1Var = (pa1) this.d;
                ov6 ov6Var = nv6Var.b;
                String str = et6.a;
                xr1 xr1Var = ((sr1) ov6Var).a;
                xr1Var.S = t02Var;
                xa1 xa1Var = xr1Var.s;
                wc K = xa1Var.K();
                xa1Var.L(K, 1017, new ta1(K, (Object) t02Var, (Object) pa1Var, (byte) 17));
                break;
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                VideoSeekPreviewImage.h((VideoSeekPreviewImage) this.b, (Uri) this.c, (MessageObject) this.d);
                break;
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                VideoSeekPreviewImage.c((VideoSeekPreviewImage) this.b, (VideoPlayer.VideoUri) this.c, (MessageObject) this.d);
                break;
            default:
                ViewsForPeerStoriesRequester.a((ViewsForPeerStoriesRequester) this.b, (TLObject) this.c, (TL_stories.TL_stories_getStoriesViews) this.d);
                break;
        }
    }
}
