package org.telegram.ui.Opexgram;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import androidx.car.app.navigation.model.Maneuver;
import java.io.OutputStream;
import java.util.ArrayList;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesStorage;
import org.telegram.messenger.MusicPlayerService;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.R;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.*;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.Business.OpeningHoursActivity;
import org.telegram.ui.Business.OpeningHoursDayActivity;
import org.telegram.ui.Components.BulletinFactory;
import org.telegram.ui.Components.PasscodeView;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.Components.TranscribeButton;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalRecyclerView;
import org.telegram.ui.DialogsActivity;
import org.telegram.ui.NotificationsSoundActivity;
import org.telegram.ui.TopicsFragment;

public final /* synthetic */ class xx3 implements ImageReceiver.ImageReceiverDelegate, RecyclerListView.OnItemLongClickListener, Utilities.Callback5, AlertDialog.OnButtonClickListener, l74, m74, DialogsActivity.DialogsActivityDelegate, PasscodeView.PasscodeViewDelegate, al4, qo4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xx3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void e(int i, String str, Drawable drawable) {
    }

    private final void f(int i, String str, Drawable drawable) {
    }

    private final void g(ImageReceiver imageReceiver) {
    }

    private final void h(ImageReceiver imageReceiver) {
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [android.app.Dialog, f84, y84] */
    @Override // l74
    public final void a(lj3 lj3Var, String str) {
        y9 y9Var = (y9) this.b;
        String str2 = lj3Var == null ? null : (String) lj3Var.c;
        f84 r1 = (f84) y9Var.c;
        int i = y9Var.b;
        String str3 = (String) y9Var.d;
        ArrayList arrayList = r1.r;
        ArrayList arrayList2 = r1.s;
        if (i == r1.G && r1.isShowing()) {
            r1.H = null;
            if (TextUtils.isEmpty(str2)) {
                eh4 eh4Var = ((y84) r1).n;
                if (eh4Var != null) {
                    eh4Var.c(true);
                    ((y84) r1).n = null;
                }
            } else {
                r1.r0(0, r1.v);
            }
            r1.F = false;
            r1.u0(false);
            if (TextUtils.isEmpty(str2)) {
                String string = LocaleController.getString(R.string.OpexgramAiImageFailed);
                if (!TextUtils.isEmpty(str)) {
                    StringBuilder n = nv1.n(string);
                    n.append("\n");
                    n.append(str);
                    string = n.toString();
                }
                arrayList2.add(r1.t0(string, true));
            } else {
                arrayList.add(str3);
                arrayList.add(str2);
                arrayList2.add(r1.t0(j94.b(str2), false));
            }
            r1.p0(true);
            r1.q0();
        }
    }

    public final void b(float f) {
        ((vm4) this.b).A = f;
    }

    @Override // qo4
    public final void c(OutputStream outputStream) {
        ((Bitmap) this.b).compress(Bitmap.CompressFormat.PNG, 100, outputStream);
    }

    public final boolean canSelectStories() {
        return false;
    }

    @Override // m74
    public final void d(String str, String str2) {
        byte b = this.a;
        String str3 = null;
        Object obj = this.b;
        switch (b) {
            case 9:
                n94 n94Var = (n94) obj;
                try {
                    n94Var.g = o94.a(str);
                } catch (Throwable th) {
                    n94Var.g = null;
                    FileLog.e(th, false);
                }
                if (!TextUtils.isEmpty(n94Var.g)) {
                    o94.b(n94Var);
                    break;
                } else {
                    o94.a.remove(n94Var);
                    break;
                }
            default:
                p94 p94Var = (p94) obj;
                ArrayList arrayList = q94.a;
                if (arrayList.contains(p94Var)) {
                    try {
                        str3 = o94.a(str);
                    } catch (Throwable th2) {
                        FileLog.e(th2, false);
                    }
                    String str4 = str3;
                    if (!TextUtils.isEmpty(str4)) {
                        arrayList.remove(p94Var);
                        MessageObject messageObject = p94Var.d;
                        int i = p94Var.a;
                        if (messageObject.messageOwner != null) {
                            long nextLong = Utilities.random.nextLong();
                            if (nextLong == 0) {
                                nextLong = p94Var.f;
                            }
                            long j = nextLong;
                            TLRPC.Message message = messageObject.messageOwner;
                            message.voiceTranscription = str4;
                            message.voiceTranscriptionId = j;
                            message.voiceTranscriptionOpen = true;
                            message.voiceTranscriptionFinal = true;
                            TranscribeButton.openVideoTranscription(messageObject);
                            try {
                                MessagesStorage.getInstance(i).updateMessageVoiceTranscription(p94Var.b, p94Var.c, str4, messageObject.messageOwner);
                            } catch (Throwable th3) {
                                FileLog.e(th3, false);
                            }
                            NotificationCenter notificationCenter = NotificationCenter.getInstance(i);
                            int i2 = NotificationCenter.voiceTranscriptionUpdate;
                            Long valueOf = Long.valueOf(j);
                            Boolean bool = Boolean.TRUE;
                            notificationCenter.postNotificationName(i2, new Object[]{messageObject, valueOf, str4, bool, bool});
                            break;
                        }
                    } else {
                        q94.b(p94Var, str2);
                        break;
                    }
                }
                break;
        }
    }

    public final void didAcceptedPassword(PasscodeView passcodeView) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                ((ei4) obj).b(false);
                break;
            default:
                ((kk4) obj).d = true;
                break;
        }
    }

    public final boolean didSelectDialogs(DialogsActivity dialogsActivity, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, TopicsFragment topicsFragment) {
        ld4 ld4Var = (ld4) this.b;
        if (arrayList == null || arrayList.isEmpty() || ((MessagesStorage.TopicKey) arrayList.get(0)).dialogId <= 0) {
            return false;
        }
        ld4Var.h = ((MessagesStorage.TopicKey) arrayList.get(0)).dialogId;
        dialogsActivity.finishFragment();
        return true;
    }

    public final boolean didSelectStories(DialogsActivity dialogsActivity) {
        return false;
    }

    public final void didSetImage(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((MusicPlayerService) obj).opex_lambda$onCreate$0(imageReceiver, z, z2, z3);
                break;
            default:
                ((e74) obj).run();
                break;
        }
    }

    public final void didSetImageBitmap(int i, String str, Drawable drawable) {
        byte b = this.a;
    }

    public final void i(TLGen_auth_Authorization_authorization tL_auth_authorization, TLRPC.TL_error tL_error) {
        String str;
        String str2;
        wc4 wc4Var = (wc4) this.b;
        wc4Var.n = false;
        vc4 vc4Var = wc4Var.a;
        vc4Var.hideProgress(false);
        if (tL_auth_authorization != null) {
            vc4Var.onAuthorized(tL_auth_authorization);
            return;
        }
        if (tL_error != null && (str2 = tL_error.text) != null && (str2.contains("ACCESS_TOKEN_INVALID") || tL_error.text.contains("AUTH_TOKEN_INVALID"))) {
            vc4Var.showFieldError(wc4Var.f);
        } else if (tL_error == null || tL_error.code != -1000) {
            vc4Var.showAlert(LocaleController.getString(R.string.RestorePasswordNoEmailTitle), (tL_error == null || (str = tL_error.text) == null) ? LocaleController.getString(R.string.ErrorOccurred) : str.contains("ACCESS_TOKEN_EXPIRED") ? LocaleController.getString(R.string.OpexgramBotTokenExpired) : tL_error.text.startsWith("FLOOD_WAIT") ? LocaleController.getString(R.string.FloodWait) : (tL_error.text.contains("API_ID_INVALID") || tL_error.text.contains("API_ID_PUBLISHED_FLOOD")) ? LocaleController.getString(R.string.OpexgramBotLoginFailed) : tL_error.text);
        }
    }

    public final void onAnimationReady(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    public final void onClick(AlertDialog alertDialog, int i) {
        byte b = this.a;
        byte b2 = 8;
        Object obj = this.b;
        switch (b) {
            case 4:
                ((fy2) obj).run();
                break;
            case 5:
                w74 w74Var = (w74) obj;
                u74.i();
                u74.d.clear();
                try {
                    u74.m().edit().remove("items").apply();
                } catch (Throwable unused) {
                }
                UniversalRecyclerView universalRecyclerView = w74Var.listView;
                if (universalRecyclerView != null) {
                    universalRecyclerView.adapter.update(true);
                    break;
                }
                break;
            case 6:
            case 9:
            case 10:
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
            case 23:
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
            default:
                fp4.g();
                ((mp4) obj).listView.adapter.update(true);
                break;
            case 7:
                j84 j84Var = (j84) obj;
                String y = p74.y(p74.o());
                try {
                    p74.n().edit().remove("endpoint".concat(y)).remove("api_key".concat(y)).remove("model".concat(y)).remove("transcribe_endpoint".concat(y)).remove("transcribe_key".concat(y)).remove("test_ok".concat(y)).remove("test_ms".concat(y)).remove("test_error".concat(y)).apply();
                } catch (Throwable unused2) {
                }
                j84Var.g();
                break;
            case 8:
                g94 g94Var = (g94) obj;
                try {
                    p74.n().edit().remove("summary_prompt").apply();
                } catch (Throwable unused3) {
                }
                UniversalRecyclerView universalRecyclerView2 = g94Var.listView;
                if (universalRecyclerView2 != null) {
                    universalRecyclerView2.adapter.update(true);
                    break;
                }
                break;
            case 11:
                hc4 hc4Var = (hc4) obj;
                hc4Var.h = false;
                vb4 vb4Var = new vb4();
                vb4Var.a = new rb4((byte) 2);
                vb4Var.b = "";
                vb4Var.a = cc4.a(hc4Var.b);
                vb4Var.b = hc4Var.c;
                hc4Var.getConnectionsManager().sendRequest(vb4Var, new gn3(hc4Var, (byte) 8));
                break;
            case 12:
                ((lc4) obj).g();
                break;
            case 13:
                ((oc4) obj).i(true);
                break;
            case 16:
                qh4 qh4Var = (qh4) obj;
                nh4.h();
                UniversalRecyclerView universalRecyclerView3 = qh4Var.listView;
                if (universalRecyclerView3 != null) {
                    universalRecyclerView3.adapter.update(true);
                }
                x93.t(R.string.OpexgramHapticsResetDone, BulletinFactory.of(qh4Var), R.raw.done);
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                zj4 zj4Var = (zj4) obj;
                uj4.h();
                rj4.e();
                zj4Var.a.a(null, true);
                zj4Var.listView.adapter.update(true);
                break;
            case 20:
                Utilities.externalNetworkQueue.postRunnable(new tf4(b2));
                x93.t(R.string.OpexgramLyricsCacheCleared, BulletinFactory.of((tk4) obj), R.raw.done);
                break;
            case 21:
                jl4.a();
                ((ol4) obj).m();
                break;
            case 22:
                lm4 lm4Var = (lm4) obj;
                xl4.o();
                lm4Var.i();
                lm4Var.h();
                break;
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                un4.h();
                vh4.c();
                ((sn4) obj).h();
                break;
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                eo4 eo4Var = (eo4) obj;
                uf4.w();
                eo4Var.f();
                x93.t(R.string.OpexgramSlidersResetDone, BulletinFactory.of(eo4Var), R.raw.done);
                break;
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                cp4 cp4Var = (cp4) obj;
                yo4.h();
                cp4Var.listView.adapter.update(true);
                cp4Var.f();
                break;
        }
    }

    public final boolean onItemClick(View view, int i) {
        return NotificationsSoundActivity.f((NotificationsSoundActivity) this.b, view, i);
    }

    @Override // org.telegram.messenger.Utilities.Callback5
    /* renamed from: run */
    public final void run(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        byte b = this.a;
        Object obj6 = this.b;
        switch (b) {
            case 2:
                OpeningHoursActivity.e((OpeningHoursActivity) obj6, (UItem) obj, (View) obj2, ((Integer) obj3).intValue(), ((Float) obj4).floatValue(), ((Float) obj5).floatValue());
                break;
            default:
                OpeningHoursDayActivity.f((OpeningHoursDayActivity) obj6, (UItem) obj, (View) obj2, ((Integer) obj3).intValue(), ((Float) obj4).floatValue(), ((Float) obj5).floatValue());
                break;
        }
    }
}
