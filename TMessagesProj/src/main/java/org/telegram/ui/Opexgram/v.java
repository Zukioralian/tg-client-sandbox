package org.telegram.ui.Opexgram;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.RectF;
import android.os.RemoteException;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import androidx.car.app.CarAppPermissionActivity;
import androidx.car.app.IOnRequestPermissionsListener;
import androidx.car.app.IStartCarApp;
import androidx.car.app.navigation.model.Maneuver;
import androidx.car.app.notification.CarAppNotificationBroadcastReceiver;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.MessagesStorage;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.broadcast.BroadcastController;
import org.telegram.messenger.broadcast.BroadcastNetwork;
import org.telegram.messenger.voip.broadcast.BroadcastListenerSession;
import org.telegram.tgnet.RequestDelegateTimestamp;
import org.telegram.tgnet.RequestTimeDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ArticleViewer;
import org.telegram.ui.AutoDeleteMessagesActivity;
import org.telegram.ui.BotProfileWidgetActivity;
import org.telegram.ui.Business.BusinessIntroActivity;
import org.telegram.ui.Business.BusinessLinksActivity;
import org.telegram.ui.CacheChatsExceptionsFragment;
import org.telegram.ui.Components.AIEditorAlert;
import org.telegram.ui.Components.AlertsCreator;
import org.telegram.ui.Components.ButtonSpan;
import org.telegram.ui.Components.EditTextCaption;
import org.telegram.ui.Components.NumberPicker;
import org.telegram.ui.Components.Premium.boosts.BoostDialogs;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.Components.blur3.BlurredBackgroundDrawableViewFactory;
import org.telegram.ui.Components.blur3.drawable.BlurredBackgroundDrawable;
import org.telegram.ui.Components.chat.ViewPositionWatcher;
import org.telegram.ui.DialogsActivity;
import org.telegram.ui.Gifts.AuctionBidSheet;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Stars.BotStarsActivity;
import org.telegram.ui.TopicsFragment;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.web.BookmarksFragment;
import org.telegram.ui.web.BotWebViewContainer;

public final /* synthetic */ class v implements AlertDialog.OnButtonClickListener, RequestTimeDelegate, RecyclerListView.OnItemClickListenerExtended, ViewPositionWatcher.OnChangedListener, MessagesStorage.BooleanCallback, TwoStepVerificationActivity.TwoStepVerificationActivityDelegate, BroadcastController.Cancellable, BroadcastController.PartCallback, RequestDelegateTimestamp, Utilities.Callback3Return, DialogsActivity.DialogsActivityDelegate, xb5, e6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ v(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // xb5
    /* renamed from: call */
    public final void mo71call() {
        IStartCarApp iStartCarApp = (IStartCarApp) this.b;
        Intent intent = (Intent) this.c;
        try {
            iStartCarApp.startCarApp(intent);
        } catch (Throwable _opexEx) {
            throw OpexgramThrow.sneaky(_opexEx);
        }
    }

    public final boolean canSelectStories() {
        return false;
    }

    @Override // org.telegram.messenger.broadcast.BroadcastController.Cancellable
    public final void cancel() {
        ((BroadcastListenerSession) this.b).opex_lambda$schedule$3((v20) this.c);
    }

    public final void didEnterPassword(TLRPC.InputCheckPasswordSRP inputCheckPasswordSRP) {
        BotStarsActivity.o(inputCheckPasswordSRP, (BotStarsActivity) this.b, (TwoStepVerificationActivity) this.c);
    }

    public final boolean didSelectDialogs(DialogsActivity dialogsActivity, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, TopicsFragment topicsFragment) {
        return CacheChatsExceptionsFragment.j((CacheChatsExceptionsFragment) this.b, (DialogsActivity) this.c, dialogsActivity, arrayList, charSequence, z, z2, i, i2, topicsFragment);
    }

    public final boolean didSelectStories(DialogsActivity dialogsActivity) {
        return false;
    }

    @Override // e6
    public final void e(Object obj) {
        CarAppPermissionActivity carAppPermissionActivity = (CarAppPermissionActivity) this.b;
        IOnRequestPermissionsListener iOnRequestPermissionsListener = (IOnRequestPermissionsListener) this.c;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry entry : ((Map<?, ?>) ((Map) obj)).entrySet()) {
            Boolean bool = (Boolean) entry.getValue();
            if (bool == null || !bool.booleanValue()) {
                arrayList2.add((String) entry.getKey());
            } else {
                arrayList.add((String) entry.getKey());
            }
        }
        try {
            iOnRequestPermissionsListener.onRequestPermissionsResult((String[]) arrayList.toArray(new String[0]), (String[]) arrayList2.toArray(new String[0]));
        } catch (RemoteException e) {
            Log.e("CarApp", "CarAppService dead when accepting/rejecting permissions", e);
        }
        carAppPermissionActivity.finish();
    }

    public final boolean hasDoubleTap(View view, int i) {
        return false;
    }

    @Override // org.telegram.messenger.broadcast.BroadcastController.PartCallback
    public final void onAnswer(BroadcastController.PartAnswer partAnswer) {
        BroadcastListenerSession.opex_lambda$loadPart$4((BroadcastController.PartRequest) this.b, (BroadcastController.PartCallback) this.c, partAnswer);
    }

    public final void onClick(AlertDialog alertDialog, int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                AIEditorAlert.A0((AIEditorAlert) obj2, (TL_aicompose.TL_aiComposeTone) obj, alertDialog, i);
                break;
            case 1:
                AlertsCreator.B((TLRPC.TL_langPackLanguage) obj2, (LaunchActivity) obj, alertDialog, i);
                break;
            case 2:
                AlertsCreator.N0((AlertsCreator.BlockDialogCallback) obj2, (boolean[]) obj, alertDialog, i);
                break;
            case 3:
                AlertsCreator.c0((Utilities.Callback) obj2, (EditText) obj, alertDialog, i);
                break;
            case 4:
                AlertsCreator.r3((String) obj2, (Runnable) obj, alertDialog, i);
                break;
            case 5:
                AlertsCreator.m0((AtomicBoolean) obj2, (n01) obj, alertDialog, i);
                break;
            case 6:
                AlertsCreator.r2((int[]) obj2, (MessagesStorage.IntCallback) obj, alertDialog, i);
                break;
            case 7:
                AlertsCreator.u3((TLRPC.EncryptedChat) obj2, (NumberPicker) obj, alertDialog, i);
                break;
            case 8:
                AlertsCreator.E1((AlertsCreator.ThemedCursorEditText) obj2, (Utilities.Callback) obj, alertDialog, i);
                break;
            case 9:
                AndroidUtilities.onProxyCheckConfirmed((SharedPreferences) obj2, (o) obj, alertDialog, i);
                break;
            case 10:
            case 11:
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
            default:
                BusinessLinksActivity.i((BusinessLinksActivity) obj2, (TL_account.TL_businessChatLink) obj, alertDialog, i);
                break;
            case 12:
                AuctionBidSheet.C0((AuctionBidSheet) obj2, (EditTextCaption) obj, alertDialog, i);
                break;
            case 13:
                AutoDeleteMessagesActivity.e((AutoDeleteMessagesActivity) obj2, (View) obj, alertDialog, i);
                break;
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                BookmarksFragment.h((BookmarksFragment) obj2, (HashSet) obj, alertDialog, i);
                break;
            case 16:
                BoostDialogs.r((AtomicBoolean) obj2, (Runnable) obj, alertDialog, i);
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                BoostDialogs.k((Utilities.Callback) obj2, (TLRPC.TL_premiumGiftCodeOption) obj, alertDialog, i);
                break;
            case 20:
                BotWebViewContainer.W((BotWebViewContainer) obj2, (String[]) obj, alertDialog, i);
                break;
        }
    }

    public final void onDoubleTap(View view, int i, float f, float f2) {
    }

    public final void onItemClick(View view, int i, float f, float f2) {
        ArticleViewer.r((ArticleViewer) this.b, (ArticleViewer.PageLayout) this.c, view, i, f, f2);
    }

    public final void onPositionChanged(View view, RectF rectF) {
        BlurredBackgroundDrawableViewFactory.a((BlurredBackgroundDrawable) this.b, (WeakReference) this.c, view, rectF);
    }

    @Override // org.telegram.tgnet.RequestDelegateTimestamp
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error, long j) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 23:
                ((BroadcastNetwork) obj2).opex_lambda$requestLiveEdge$2((BroadcastController.LiveEdgeCallback) obj, tLObject, tL_error, j);
                break;
            default:
                ((BroadcastNetwork) obj2).opex_lambda$loadPart$4((BroadcastController.PartCallback) obj, tLObject, tL_error, j);
                break;
        }
    }

    public final void run(long j) {
        AndroidUtilities.postProxyCheckResult((boolean[]) this.b, (ButtonSpan.TextViewButtons[]) this.c, j);
    }

    @Override // org.telegram.messenger.Utilities.Callback3Return
    public final Object run(Object obj, Object obj2, Object obj3) {
        return BusinessIntroActivity.f((BusinessIntroActivity) this.b, (View) this.c, obj, (TLRPC.Document) obj2, (Boolean) obj3);
    }

    @Override // org.telegram.messenger.MessagesStorage.BooleanCallback
    public final void run(boolean z) {
        BotProfileWidgetActivity.e((BotProfileWidgetActivity) this.b, (TLRPC.User) this.c, z);
    }
}
