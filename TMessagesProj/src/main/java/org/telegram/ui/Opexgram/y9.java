package org.telegram.ui.Opexgram;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import androidx.car.app.navigation.model.Maneuver;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import org.telegram.messenger.FeedTelemetry;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesStorage;
import org.telegram.messenger.RichMessageLayout;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Business.BusinessLinksActivity;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.AlertsCreator;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.NumberPicker;
import org.telegram.ui.Components.SearchTagsList;
import org.telegram.ui.Components.StickersDialogs;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationRecognizer;
import org.telegram.ui.Gifts.OnchainGiftSale;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.LocationActivity;
import org.telegram.ui.MultiLayoutTypingAnimator;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.StickersActivity;

public final /* synthetic */ class y9 implements AlertDialog.OnButtonClickListener, DictationAsr.Session.Listener, FeedTelemetry.Outbox.Done, m01, AlertsCreator.DatePickerDelegate, MultiLayoutTypingAnimator.Renderer, Utilities.Callback3Return, xb6, NativeInstance.PayloadCallback {
    @Override // org.telegram.ui.Components.AlertsCreator.DatePickerDelegate
    public final void didSelectDate(int year, int month, int dayOfMonth) {
        throw new AbstractMethodError();
    }

    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ y9(int i, Context context, TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        this.a = (byte) 17;
        this.b = i;
        this.c = context;
        this.d = tL_messages_stickerSet;
    }

    @Override
    public final void done(int i) {
        FeedTelemetry.Outbox.a((FeedTelemetry.Outbox) this.c, this.b, (ArrayList) this.d, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002c  */
    @Override // m01
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void accept(Object obj) {
        Exception e;
        rr5 rr5Var;
        wi3 wi3Var = (wi3) this.c;
        rh3 rh3Var = (rh3) this.d;
        try {
            rr5Var = (rr5) ((hx2) obj).get();
            wy8.l(rr5Var, "SessionResult must not be null");
        } catch (InterruptedException ex) {
            e = ex;
            ak7.g("MediaSessionStub", "Session operation failed", e);
            rr5Var = new rr5(!(e.getCause() instanceof UnsupportedOperationException) ? -6 : -1);
        } catch (CancellationException ex) {
            ak7.g("MediaSessionStub", "Session operation cancelled", ex);
            rr5Var = new rr5(1);
        } catch (ExecutionException ex) {
            e = ex;
            ak7.g("MediaSessionStub", "Session operation failed", e);
            rr5Var = new rr5(!(e.getCause() instanceof UnsupportedOperationException) ? -6 : -1);
        }
        rk3.u(wi3Var, rh3Var, this.b, rr5Var);
    }

    @Override // xb6
    public final Object b() {
        bp0 bp0Var = (bp0) this.c;
        ((di) bp0Var.d).U((zr) this.d, this.b + 1, false);
        return null;
    }

    @Override // org.telegram.ui.MultiLayoutTypingAnimator.Renderer
    public final void draw(Canvas canvas) {
        ((RichMessageLayout.Text) this.c).opex_lambda$drawFade$1((View) this.d, this.b, canvas);
    }

    public final void onClick(AlertDialog alertDialog, int i) {
        byte b = this.a;
        int i2 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                AlertsCreator.d3((AlertsCreator.ThemedCursorEditText) obj2, i2, (MessagesStorage.StringCallback) obj, alertDialog, i);
                break;
            case 1:
                BusinessLinksActivity.m((EditTextBoldCursor) obj2, i2, (TL_account.TL_businessChatLink) obj, alertDialog, i);
                break;
            case 2:
                ChatActivity.y4((ChatActivity) obj2, i2, (boolean[]) obj, alertDialog, i);
                break;
            case 3:
                ChatActivity.R5((ChatActivity) obj2, i2, (MessageObject) obj, alertDialog, i);
                break;
            case 4:
            case 5:
            case 8:
            case 10:
            case 12:
            case 13:
            default:
                StickersActivity.m((StickersActivity) obj2, (ArrayList) obj, i2, alertDialog, i);
                break;
            case 6:
                LaunchActivity.U0((LaunchActivity) obj2, (HashMap) obj, i2, alertDialog, i);
                break;
            case 7:
                LocationActivity.g((LocationActivity) obj2, (TLRPC.User) obj, i2, alertDialog, i);
                break;
            case 9:
                OnchainGiftSale.o((Context) obj2, i2, (Theme.ResourcesProvider) obj, alertDialog, i);
                break;
            case 11:
                PasscodeActivity.i((PasscodeActivity) obj2, (NumberPicker) obj, i2, alertDialog, i);
                break;
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                SearchTagsList.b((EditTextBoldCursor) obj2, i2, (TLRPC.Reaction) obj, alertDialog, i);
                break;
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                SessionsActivity.A((SessionsActivity) obj2, i2, (boolean[]) obj, alertDialog, i);
                break;
        }
    }

    @Override // org.telegram.ui.Dictation.DictationAsr.Session.Listener
    public final void onText(String committed, String partial, boolean join, int openLen) {
        DictationRecognizer.m((DictationRecognizer) this.c, this.b,
                (DictationAsr.Route) this.d, committed, partial, join, openLen);
    }

    @Override // org.telegram.messenger.Utilities.Callback3Return
    public final Object run(Object obj, Object obj2, Object obj3) {
        return StickersDialogs.k(this.b, (Context) this.c, (TLRPC.TL_messages_stickerSet) this.d, obj, (TLRPC.Document) obj2, (Boolean) obj3);
    }

    public /* synthetic */ y9(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public final void run(int i, String str) {
        VoIPService.w1((VoIPService) this.c, this.b, (boolean[]) this.d, i, str);
    }

    public /* synthetic */ y9(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
