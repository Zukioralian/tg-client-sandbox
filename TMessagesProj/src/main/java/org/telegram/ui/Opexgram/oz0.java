package org.telegram.ui.Opexgram;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.text.style.ClickableSpan;
import androidx.car.app.navigation.model.Maneuver;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.logging.Logger;
import org.telegram.messenger.ContactsController;
import org.telegram.messenger.DispatchQueue;
import org.telegram.messenger.DispatchQueuePoolBackground;
import org.telegram.messenger.DownloadController;
import org.telegram.messenger.FactCheckController;
import org.telegram.messenger.FileLoadOperation;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesStorage;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tlgen.*;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Adapters.DialogsSearchAdapter;
import org.telegram.ui.Cells.TextInfoPrivacyCell;
import org.telegram.ui.ChannelCreateActivity;
import org.telegram.ui.Components.CreateBotAlert;
import org.telegram.ui.Components.DialogsBotsAdapter;
import org.telegram.ui.Components.EffectsTextView;
import org.telegram.ui.Components.LinkSpanDrawable;
import org.telegram.ui.DialogsActivity;
import org.telegram.ui.Dictation.DictationAi;
import org.telegram.ui.Dictation.DictationController;
import org.telegram.ui.EmojiAnimationsOverlay;
import org.telegram.ui.ExternalActionActivity;
import org.webrtc.EglRenderer;

public final /* synthetic */ class oz0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ oz0(qd1 qd1Var, zr zrVar, le6 le6Var, hr hrVar) {
        this.a = (byte) 6;
        this.b = qd1Var;
        this.c = zrVar;
        this.d = hrVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                et6.X(((wi3) this.c).l, new js0((di) this.b, (qz0) this.d, (byte) 9));
                return;
            case 1:
                ((Utilities.Callback2) this.b).run((TLGen_Updates) this.c, (TLRPC.TL_error) this.d);
                return;
            case 2:
                ((ContactsController) this.b).opex_lambda$reloadContactsStatuses$59((SharedPreferences.Editor) this.c, (Vector) this.d);
                return;
            case 3:
                ((ContactsController) this.b).opex_lambda$applyContactsUpdates$49((ArrayList) this.c, (ArrayList) this.d);
                return;
            case 4:
                ((ContactsController) this.b).opex_lambda$addContact$52((TLGen_Updates) this.c, (TLGen_User) this.d);
                return;
            case 5:
                CreateBotAlert.a((TextInfoPrivacyCell) this.b, (CharSequence) this.c, (Theme.ResourcesProvider) this.d);
                return;
            case 6:
                qd1 qd1Var = (qd1) this.b;
                zr zrVar = (zr) this.c;
                String str = zrVar.a;
                hr hrVar = (hr) this.d;
                qd1Var.getClass();
                Logger logger = qd1.f;
                try {
                    ln6 a = qd1Var.c.a(str);
                    if (a == null) {
                        String str2 = "Transport backend '" + str + "' is not registered";
                        logger.warning(str2);
                        new IllegalArgumentException(str2);
                    } else {
                        qd1Var.e.f(new d9((Object) qd1Var, (Object) zrVar, (Object) ((wa0) a).a(hrVar), (byte) 27));
                    }
                    return;
                } catch (Exception e) {
                    logger.warning("Error scheduling event " + e.getMessage());
                    return;
                }
            case 7:
                DialogsActivity.M1((DialogsActivity) this.b, (ChannelCreateActivity) this.c, (BaseFragment) this.d);
                return;
            case 8:
                DialogsActivity.e1((DialogsActivity) this.b, (DialogsActivity.ViewPage) this.c, (Object[]) this.d);
                return;
            case 9:
                DialogsBotsAdapter.m((DialogsBotsAdapter) this.b, (Theme.ResourcesProvider) this.c, (Context) this.d);
                return;
            case 10:
                DialogsBotsAdapter.PopularBots.g((DialogsBotsAdapter.PopularBots) this.b, (MessagesStorage) this.c, (Runnable) this.d);
                return;
            case 11:
                DialogsSearchAdapter.u((DialogsSearchAdapter.OnRecentSearchLoaded) this.b, (ArrayList) this.c, (m33) this.d);
                return;
            case 12:
                DialogsSearchAdapter.G((DialogsSearchAdapter) this.b, (HashSet) this.c, (fi1) this.d);
                return;
            case 13:
                DictationAi.b((DictationAi) this.b, (boolean[]) this.c, (DictationAi.Result) this.d);
                return;
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                DictationController.A((DictationController) this.b, (String) this.c, (String) this.d);
                return;
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                DictationController.j((DictationController) this.b, (String) this.c, (DictationAi.Style) this.d);
                return;
            case 16:
                ((DispatchQueuePoolBackground) this.b).opex_lambda$execute$1((Runnable) this.c, (DispatchQueue) this.d);
                return;
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                ((DownloadController) this.b).opex_lambda$loadDownloadingFiles$10((ArrayList) this.c, (ArrayList) this.d);
                return;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                gl1 gl1Var = (gl1) this.b;
                ((hl1) this.c).g(gl1Var.a, gl1Var.b, (Exception) this.d);
                return;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                gl1 gl1Var2 = (gl1) this.b;
                ((hl1) this.c).m(gl1Var2.a, gl1Var2.b, (ke2) this.d);
                return;
            case 20:
                EffectsTextView.e((EffectsTextView) this.b, (LinkSpanDrawable) this.c, (ClickableSpan) this.d);
                return;
            case 21:
                EglRenderer.f((EglRenderer) this.b, (CountDownLatch) this.c, (EglRenderer.FrameListener) this.d);
                return;
            case 22:
                EglRenderer.b((EglRenderer) this.b, (CountDownLatch) this.c, (EglRenderer.RenderListener) this.d);
                return;
            case 23:
                EmojiAnimationsOverlay.a((EmojiAnimationsOverlay) this.b, (TLObject) this.c, (MessageObject) this.d);
                return;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                gx gxVar = (gx) this.b;
                ol8 ol8Var = (ol8) this.c;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.d;
                try {
                    h02 a2 = pi8.a(gxVar.a);
                    if (a2 == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    g02 g02Var = (g02) a2.a;
                    synchronized (g02Var.c) {
                        try {
                            g02Var.e = threadPoolExecutor;
                        } finally {
                        }
                    }
                    a2.a.a(new un1(ol8Var, threadPoolExecutor));
                    return;
                } catch (Throwable th) {
                    ol8Var.a(th);
                    threadPoolExecutor.shutdown();
                    return;
                }
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                pp1 pp1Var = (pp1) this.b;
                Intent intent = (Intent) this.c;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.d;
                try {
                    pp1Var.handleIntent(intent);
                    return;
                } finally {
                    taskCompletionSource.setResult(null);
                }
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                ExternalActionActivity.a((ExternalActionActivity) this.b, (AlertDialog) this.c, (TLRPC.TL_error) this.d);
                return;
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                FactCheckController.opex_lambda$getFromDatabase$5((MessagesStorage) this.b, (ArrayList) this.c, (Utilities.Callback) this.d);
                return;
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                FileLoadOperation.opex_lambda$cancelRequests$16((FileLoadOperation.RequestInfo) this.b, (int[]) this.c, (Runnable) this.d);
                return;
            default:
                ((FileLoadOperation) this.b).opex_lambda$getCurrentFile$4((File[]) this.c, (CountDownLatch) this.d);
                return;
        }
    }

    public /* synthetic */ oz0(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
