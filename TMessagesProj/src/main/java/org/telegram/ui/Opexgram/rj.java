package org.telegram.ui.Opexgram;
import android.app.Activity;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.net.Uri;
import android.os.CancellationSignal;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.car.app.navigation.model.Maneuver;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.ProductDetails;
import com.google.android.gms.tasks.OnFailureListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Matcher;
import org.telegram.messenger.AccountInstance;
import org.telegram.messenger.BillingController;
import org.telegram.messenger.MediaDataController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesStorage;
import org.telegram.messenger.SendMessagesHelper;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.browser.Browser;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ArticleViewer;
import org.telegram.ui.Cells.ChatMessageCell;
import org.telegram.ui.Cells.CheckBoxCell;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.AlertsCreator;
import org.telegram.ui.Components.AudioPlayerAlert;
import org.telegram.ui.Components.ChatAttachAlertPollLayout;
import org.telegram.ui.Components.NumberPicker;
import org.telegram.ui.Components.voip.VoIPHelper;
import org.telegram.ui.DialogsActivity;
import org.telegram.ui.GroupCallActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.LoginActivity;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.SelectAnimatedEmojiDialog;
import org.telegram.ui.SelectChatUserSheet;
import org.telegram.ui.Stars.StarsController;
import org.telegram.ui.TopicsFragment;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.GramWallet;
import org.telegram.ui.Wallet.WalletKeysBackupFragment;
import org.webrtc.MediaConstraints;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnection;
import org.webrtc.PeerConnectionFactory;
import org.webrtc.SSLCertificateVerifier;

public final /* synthetic */ class rj implements AlertDialog.OnButtonClickListener, DialogsActivity.DialogsActivityDelegate, AlertsCreator.ScheduleDatePickerDelegate, OnFailureListener, ke1, NumberPicker.OnValueChangeListener, m74, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativePointerCallable, MediaDataController.KeywordResultCallback, MessagesStorage.LongCallback, BillingController.ProductDetailsResponseListenerLegacy, MessagesStorage.BooleanCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ rj(LaunchActivity launchActivity, BaseFragment baseFragment, String str, String str2) {
        this.a = (byte) 9;
        this.b = launchActivity;
        this.e = baseFragment;
        this.c = str;
        this.d = str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0061  */
    @Override // ke1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final gb5 a(int i, bm6 bm6Var, int[] iArr) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        Point point;
        int i8;
        int i9;
        bm6 bm6Var2 = bm6Var;
        ie1 ie1Var = (ie1) this.b;
        String str = (String) this.c;
        int[] iArr2 = (int[]) this.d;
        Point point2 = (Point) this.e;
        int i10 = iArr2[i];
        if (point2 != null) {
            i2 = point2.x;
            i3 = point2.y;
        } else {
            i2 = ie1Var.i;
            i3 = ie1Var.j;
        }
        boolean z = ie1Var.l;
        if (i2 == Integer.MAX_VALUE || i3 == Integer.MAX_VALUE) {
            i4 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        } else {
            int i11 = Integer.MAX_VALUE;
            for (int i12 = 0; i12 < bm6Var2.a; i12++) {
                t02 t02Var = bm6Var2.d[i12];
                int i13 = t02Var.A;
                int i14 = t02Var.B;
                if (i13 > 0 && i14 > 0) {
                    if (z) {
                        if ((i13 > i14) != (i2 > i3)) {
                            i7 = i3;
                            i6 = i2;
                            int i15 = i13 * i6;
                            int i16 = i14 * i7;
                            point = i15 < i16 ? new Point(i7, et6.g(i16, i13)) : new Point(et6.g(i15, i14), i6);
                            i8 = t02Var.A;
                            i9 = i8 * i14;
                            if (i8 >= ((int) (point.x * 0.98f)) && i14 >= ((int) (point.y * 0.98f)) && i9 < i11) {
                                i11 = i9;
                            }
                        }
                    }
                    i6 = i3;
                    i7 = i2;
                    int i152 = i13 * i6;
                    int i162 = i14 * i7;
                    if (i152 < i162) {
                    }
                    i8 = t02Var.A;
                    i9 = i8 * i14;
                    if (i8 >= ((int) (point.x * 0.98f))) {
                        i11 = i9;
                    }
                }
            }
            i4 = i11;
        }
        pj2 p = sj2.p();
        int i17 = 0;
        while (i17 < bm6Var2.a) {
            t02 t02Var2 = bm6Var2.d[i17];
            int i18 = t02Var2.A;
            int i19 = (i18 == -1 || (i5 = t02Var2.B) == -1) ? -1 : i18 * i5;
            p.c(new ne1(i, bm6Var2, i17, ie1Var, iArr[i17], str, i10, i4 == Integer.MAX_VALUE || (i19 != -1 && i19 <= i4)));
            i17++;
            bm6Var2 = bm6Var;
        }
        return p.f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.view.View] */
    public final void b(p84 p84Var, String str) {
        o84 o84Var = (o84) this.b;
        View frameLayout = (View) this.c;
        View r2 = (View) this.d;
        yb ybVar = (yb) this.e;
        if (frameLayout == null) {
            frameLayout = r2;
        }
        eh4 eh4Var = (eh4) o84Var.d;
        o84Var.d = null;
        if (eh4Var != null) {
            if (p84Var == null || (TextUtils.isEmpty(p84Var.a) && p84Var.b.isEmpty())) {
                eh4Var.c(true);
            } else {
                eh4Var.b(0, frameLayout);
            }
        }
        ybVar.d(p84Var, str);
    }

    public final Object call(long j) {
        return PeerConnectionFactory.m((PeerConnection.Observer) this.b, (PeerConnection.RTCConfiguration) this.c, (MediaConstraints) this.d, (SSLCertificateVerifier) this.e, j);
    }

    public final boolean canSelectStories() {
        return false;
    }

    @Override // m74
    public final void d(String str, String str2) {
        MessageObject messageObject;
        o84 o84Var = (o84) this.b;
        rj rjVar = (rj) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        if (o84Var.a) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            rjVar.b(null, str2);
            return;
        }
        int size = arrayList2.size();
        String trim = str.replace("**", "").trim();
        ArrayList arrayList3 = new ArrayList();
        Matcher matcher = q84.b.matcher(trim);
        String str3 = null;
        String str4 = null;
        while (matcher.find()) {
            str3 = matcher.group();
            str4 = matcher.group(1);
        }
        if (str3 != null) {
            trim = trim.replace(str3, "").trim();
        }
        if (!TextUtils.isEmpty(str4)) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Matcher matcher2 = q84.c.matcher(str4);
            while (matcher2.find() && linkedHashSet.size() < 5) {
                try {
                    linkedHashSet.add(Integer.valueOf(Integer.parseInt(matcher2.group())));
                } catch (Throwable unused) {
                }
            }
            Iterator it = linkedHashSet.iterator();
            while (it.hasNext()) {
                int intValue = ((Integer) it.next()).intValue();
                int i = 0;
                while (true) {
                    if (i >= arrayList.size()) {
                        messageObject = null;
                        break;
                    } else {
                        if (((MessageObject) arrayList.get(i)).getId() == intValue) {
                            messageObject = (MessageObject) arrayList.get(i);
                            break;
                        }
                        i++;
                    }
                }
                if (messageObject != null) {
                    arrayList3.add(messageObject);
                }
            }
        }
        rjVar.b(new p84(size, trim, arrayList3), null);
    }

    public final void didSelectDate(boolean z, int i, int i2) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 2:
                ChatActivity.v5((ChatActivity) obj3, (TLRPC.TL_document) obj, (String) obj2, this.e, z, i, i2);
                break;
            default:
                ChatAttachAlertPollLayout.h((ChatAttachAlertPollLayout) obj3, (TLRPC.TL_messageMediaPoll) obj2, (ArrayList) obj, (Long) this.e, z, i, i2);
                break;
        }
    }

    public final boolean didSelectDialogs(DialogsActivity dialogsActivity, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, TopicsFragment topicsFragment) {
        return AudioPlayerAlert.r0((AudioPlayerAlert) this.b, (ArrayList) this.c, (TLRPC.TL_document) this.d, (MessageObject) this.e, dialogsActivity, arrayList, charSequence, z, z2, i, i2, topicsFragment);
    }

    public final boolean didSelectStories(DialogsActivity dialogsActivity) {
        return false;
    }

    public final void onClick(AlertDialog alertDialog, int i) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                ArticleViewer.w((ArticleViewer) obj4, (String) obj3, (String) obj2, (Browser.Progress) obj, alertDialog, i);
                break;
            case 3:
                ChatActivity.f1((ChatActivity) obj4, (TLRPC.User) obj3, (AtomicBoolean) obj2, (TLRPC.TL_attachMenuBot) obj, alertDialog, i);
                break;
            case 9:
                LaunchActivity.W0((LaunchActivity) obj4, (BaseFragment) obj, (String) obj3, (String) obj2, alertDialog, i);
                break;
            case 10:
                LoginActivity.i((LoginActivity) obj4, (String) obj3, (String) obj2, (String) obj, alertDialog, i);
                break;
            case 11:
                NotificationsCustomSettingsActivity.o((NotificationsCustomSettingsActivity) obj4, (SharedPreferences) obj2, (String) obj3, (boolean[]) obj, alertDialog, i);
                break;
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                AtomicLong atomicLong = uf4.a;
                uf4.y("poll_peek_warned", true);
                uf4.e();
                xk4.e((BaseFragment) obj4, (ChatMessageCell) obj3, (MessageObject) obj2, (TLRPC.TL_messageMediaPoll) obj);
                break;
            case 23:
                TopicsFragment.n((TopicsFragment) obj4, (HashSet) obj3, (ArrayList) obj2, (Runnable) obj, alertDialog, i);
                break;
            default:
                WalletKeysBackupFragment.i((WalletKeysBackupFragment) obj4, (CheckBoxCell) obj3, (GramWallet) obj2, (Long) obj, alertDialog, i);
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(final Exception exc) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 5:
                final m41 m41Var = (m41) obj3;
                final Executor executor = (Executor) obj2;
                final a51 a51Var = (a51) obj;
                exc.getClass();
                t32 t32Var = new t32(m41Var, exc, executor, a51Var) { // from class: j41
                    public final /* synthetic */ Exception a;
                    public final /* synthetic */ Executor b;
                    public final /* synthetic */ a51 c;

                    {
                        this.a = exc;
                        this.b = executor;
                        this.c = a51Var;
                    }

                    @Override // t32
                    public final Object invoke() {
                        Object t31Var;
                        Exception exc2 = this.a;
                        if (exc2 instanceof we) {
                            int statusCode = ((we) exc2).getStatusCode();
                            if (statusCode == 16) {
                                t31Var = new s31(exc2.getMessage());
                            } else if (statusCode == 17) {
                                t31Var = new t31("API is not supported: " + exc2.getMessage(), (byte) 3);
                            } else if (statusCode == 8) {
                                t31Var = new x31(exc2.getMessage());
                            } else if (l51.b.contains(Integer.valueOf(statusCode))) {
                                t31Var = new w31(exc2.getMessage());
                            } else {
                                t31Var = new t31("Conditional create failed, failure: " + exc2.getMessage(), (byte) 2);
                            }
                        } else if (exc2 instanceof gs6) {
                            t31Var = new t31("API is unsupported", (byte) 3);
                        } else {
                            t31Var = new t31("Conditional create failed, failure: " + exc2, (byte) 2);
                        }
                        this.b.execute(new js0(this.c, t31Var, (byte) 25));
                        return kr6.a;
                    }
                };
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!y51.a((CancellationSignal) obj4)) {
                    t32Var.invoke();
                    break;
                }
                break;
            default:
                CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$27((CredentialProviderPlayServicesImpl) obj4, (CancellationSignal) obj3, (Executor) obj2, (a51) obj, exc);
                break;
        }
    }

    @Override // org.telegram.messenger.BillingController.ProductDetailsResponseListenerLegacy
    public final void onProductDetailsResponse(BillingResult billingResult, List<ProductDetails> productDetails) {
        kw legacyBillingResult = new kw();
        legacyBillingResult.a = billingResult.getResponseCode();
        legacyBillingResult.b = billingResult.getOnPurchasesUpdatedSubResponseCode();
        legacyBillingResult.c = billingResult.getDebugMessage();
        onProductDetailsResponse(legacyBillingResult, productDetails);
    }

    public final void onProductDetailsResponse(kw kwVar, List list) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 21:
                Activity activity = (Activity) obj;
                StarsController.o0(kwVar, activity, list, (Utilities.Callback2) obj3, (TLRPC.TL_inputStorePaymentStarsGiveaway) obj2, (StarsController) obj4);
                break;
            default:
                StarsController.E1((Utilities.Callback2) obj4, (TLRPC.TL_inputStorePaymentStarsTopup) obj3, (TL_stars.TL_starsTopupOption) obj2, (Activity) obj, kwVar, list);
                break;
        }
    }

    public final void onValueChange(NumberPicker numberPicker, int i, int i2) {
        GroupCallActivity.Y0((GroupCallActivity) this.b, (NumberPicker) this.c, (NumberPicker) this.d, (NumberPicker) this.e, numberPicker, i, i2);
    }

    @Override // org.telegram.messenger.MediaDataController.KeywordResultCallback
    public final void run(ArrayList arrayList, String str) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                SelectAnimatedEmojiDialog.x((SelectAnimatedEmojiDialog) obj4, (ArrayList) obj3, (ArrayList) obj2, (Runnable) obj, arrayList, str);
                break;
            default:
                SelectAnimatedEmojiDialog.w((HashMap) obj4, (HashMap) obj3, (ArrayList) obj2, (Runnable) obj, arrayList, str);
                break;
        }
    }

    public /* synthetic */ rj(BaseFragment baseFragment, Object obj, String str, Object obj2, byte b) {
        this.a = b;
        this.b = baseFragment;
        this.d = obj;
        this.c = str;
        this.e = obj2;
    }

    public final Object call() {
        return PeerConnection.a((PeerConnection) this.b, (Integer) this.c, (Integer) this.d, (Integer) this.e);
    }

    @Override // org.telegram.messenger.MessagesStorage.LongCallback
    public final void run(long j) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                SelectChatUserSheet.A0((SelectChatUserSheet) obj4, (TLRPC.User) obj3, (TLRPC.InputCheckPasswordSRP) obj2, (TwoStepVerificationActivity) obj, j);
                break;
            default:
                ((SendMessagesHelper) obj4).lambda$prepareImportHistory$110((Uri) obj3, (ArrayList) obj2, (MessagesStorage.LongCallback) obj, j);
                break;
        }
    }

    public /* synthetic */ rj(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    @Override // org.telegram.messenger.MessagesStorage.BooleanCallback
    public final void run(boolean z) {
        VoIPHelper.p((TLRPC.Chat) this.b, (TLRPC.InputPeer) this.c, (BaseFragment) this.d, (AccountInstance) this.e, z);
    }
}
