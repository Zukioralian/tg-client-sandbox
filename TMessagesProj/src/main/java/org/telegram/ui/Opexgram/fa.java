package org.telegram.ui.Opexgram;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.IBinder;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.ChatObject;
import org.telegram.messenger.ChatObject.Call.OnParticipantsLoad;
import org.telegram.messenger.MessagesStorage;
import org.telegram.messenger.utils.PhotoUtilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.*;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.BottomSheet;
import org.telegram.ui.ActionBar.INavigationLayout;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.ArticleViewer;
import org.telegram.ui.CallLogActivity;
import org.telegram.ui.Components.AlertsCreator;
import org.telegram.ui.Components.BackgroundGradientDrawable;
import org.telegram.ui.Components.IntSize;
import org.telegram.ui.Components.PollVotesAlert;
import org.telegram.ui.ContactAddActivity;
import org.telegram.ui.IArticleViewer;
import org.telegram.ui.OAuthSheet;
import org.telegram.ui.Stars.StarsIntroActivity;
import org.telegram.ui.Stories.StoryContainsEmojiButton;
import org.telegram.ui.Stories.recorder.ButtonWithCounterView;

public final /* synthetic */ class fa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ fa(PollVotesAlert pollVotesAlert, Integer[] numArr, int i, TLObject tLObject, ArrayList arrayList, TLGen_PollAnswerVoters pollAnswerVoters) {
        this.a = (byte) 9;
        this.c = pollVotesAlert;
        this.d = numArr;
        this.b = i;
        this.e = tLObject;
        this.f = arrayList;
        this.h = pollAnswerVoters;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0106  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z = false;
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.h;
        Object obj3 = this.f;
        Object obj4 = this.d;
        Object obj5 = this.c;
        switch (b) {
            case 0:
                AlertsCreator.f2((Context) obj5, (TLGen_Chat) obj4, (TLGen_User) obj, this.b, (MessagesStorage.BooleanCallback) obj3, (Theme.ResourcesProvider) obj2);
                break;
            case 1:
                ArticleViewer.h((IArticleViewer) obj5, (ArticleViewer.WebpageAdapter) obj4, this.b, (ArticleViewer.BlockChannelCell) obj2, (TLObject) obj3, (TLRPC.TL_error) obj);
                break;
            case 2:
                BackgroundGradientDrawable.a((BackgroundGradientDrawable) obj5, (Runnable[]) obj4, (Bitmap) obj, (IntSize) obj3, this.b, (BackgroundGradientDrawable.Listener[]) obj2);
                break;
            case 3:
                CallLogActivity.A((TLObject) obj4, this.b, (AlertDialog) obj, (Context) obj5, (Theme.ResourcesProvider) obj2, (Runnable) obj3);
                break;
            case 4:
                ChatObject.Call.d((ChatObject.Call) obj5, this.b, (TLObject) obj4, (ChatObject.Call.OnParticipantsLoad) obj, (ArrayList) obj3, (HashSet) obj2);
                break;
            case 5:
                ContactAddActivity.r((ContactAddActivity) obj5, (TLRPC.FileLocation) obj4, (TLGen_InputFile) obj, (TLObject) obj3, (TLRPC.FileLocation) obj2, this.b);
                break;
            case 6:
                rk3 rk3Var = (rk3) obj5;
                lr5 lr5Var = (lr5) obj;
                String str = lr5Var.b;
                wi3 wi3Var = (wi3) obj3;
                int i = this.b;
                lh2 lh2Var = (lh2) obj2;
                di diVar = rk3Var.b;
                rh3 A = diVar.A((IBinder) obj4);
                if (A != null && diVar.K(A)) {
                    try {
                        gw0 c = gw0.c(lr5Var);
                        Object obj6 = c.g;
                        int i2 = c.b;
                        if (!c.a()) {
                            ak7.f("MediaSessionStub", "Can't execute predefined custom command: ".concat(str));
                            rk3.u(wi3Var, A, i, new rr5(-6));
                            break;
                        } else {
                            lr5 lr5Var2 = c.a;
                            if (lr5Var2 != null) {
                                wy8.p(lr5Var2.a == 40010);
                                rk3Var.d(lh2Var, i, null, 40010, new fk3(new jk3(c), (byte) 1));
                                break;
                            } else {
                                wi3Var.t();
                                ky4 ky4Var = wi3Var.t;
                                if (i2 == 1) {
                                    if (obj6 != null) {
                                        z = ((Boolean) obj6).booleanValue();
                                    } else if (!ky4Var.k()) {
                                        z = true;
                                    }
                                    if (!z) {
                                        rk3Var.o(A, i);
                                    } else if (i2 == 31) {
                                        obj6.getClass();
                                        rk3Var.q(A, i, 31, new fk3(new os2(new hr2((zd3) obj6, (byte) 19), new gk3((byte) 0), (byte) 22), (byte) 1));
                                    } else {
                                        rk3Var.q(A, i, i2, rk3.v(new jk3(c)));
                                    }
                                    diVar.w(A);
                                    break;
                                }
                                z = false;
                                if (!z) {
                                }
                                diVar.w(A);
                            }
                        }
                    } catch (RuntimeException e) {
                        ak7.g("MediaSessionStub", "Failed to convert predefined custom command: ".concat(str), e);
                        rk3.u(wi3Var, A, i, new rr5(-3));
                        return;
                    }
                }
                break;
            case 7:
                OAuthSheet.r((TLGen_UrlAuthResult_urlAuthResultRequest) obj4, (String[]) obj, (Context) obj5, this.b, (f44) obj3, (BaseFragment) obj2);
                break;
            case 8:
                PhotoUtilities.i((TLObject) obj5, this.b, (TLRPC.PhotoSize) obj4, (TLRPC.PhotoSize) obj, (Runnable) obj3, (INavigationLayout) obj2);
                break;
            case 9:
                PollVotesAlert.q0((PollVotesAlert) obj5, (Integer[]) obj4, this.b, (TLObject) obj, (ArrayList) obj3, (TLGen_PollAnswerVoters) obj2);
                break;
            case 10:
                StarsIntroActivity.R0((ButtonWithCounterView) obj5, (TLObject) obj4, (BottomSheet[]) obj, (Theme.ResourcesProvider) obj2, this.b, (TLMethod_messages_checkChatInvite) obj3);
                break;
            default:
                StoryContainsEmojiButton.b((StoryContainsEmojiButton) obj5, (TLObject) obj4, this.e, (ArrayList) obj3, (boolean[]) obj2, this.b);
                break;
        }
    }

    public /* synthetic */ fa(Context context, TLGen_Chat chat, TLGen_User user, int i, MessagesStorage.BooleanCallback booleanCallback, Theme.ResourcesProvider resourcesProvider) {
        this.a = (byte) 0;
        this.c = context;
        this.d = chat;
        this.e = user;
        this.b = i;
        this.f = booleanCallback;
        this.h = resourcesProvider;
    }

    public /* synthetic */ fa(Object obj, int i, TLObject tLObject, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = tLObject;
        this.e = obj2;
        this.f = obj3;
        this.h = obj4;
    }

    public /* synthetic */ fa(Object obj, TLObject tLObject, Object obj2, Object obj3, Object obj4, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = tLObject;
        this.e = obj2;
        this.f = obj3;
        this.h = obj4;
        this.b = i;
    }

    public /* synthetic */ fa(TLObject tLObject, int i, AlertDialog alertDialog, Context context, Theme.ResourcesProvider resourcesProvider, Runnable runnable) {
        this.a = (byte) 3;
        this.d = tLObject;
        this.b = i;
        this.e = alertDialog;
        this.c = context;
        this.h = resourcesProvider;
        this.f = runnable;
    }

    public /* synthetic */ fa(TLGen_UrlAuthResult_urlAuthResultRequest tL_urlAuthResultRequest, String[] strArr, Context context, int i, f44 f44Var, BaseFragment baseFragment) {
        this.a = (byte) 7;
        this.d = tL_urlAuthResultRequest;
        this.e = strArr;
        this.c = context;
        this.b = i;
        this.f = f44Var;
        this.h = baseFragment;
    }

    public /* synthetic */ fa(byte b, int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = i;
        this.h = obj5;
    }

    public /* synthetic */ fa(ButtonWithCounterView buttonWithCounterView, TLObject tLObject, BottomSheet[] bottomSheetArr, Theme.ResourcesProvider resourcesProvider, int i, TLMethod_messages_checkChatInvite tL_messages_checkChatInvite) {
        this.a = (byte) 10;
        this.c = buttonWithCounterView;
        this.d = tLObject;
        this.e = bottomSheetArr;
        this.h = resourcesProvider;
        this.b = i;
        this.f = tL_messages_checkChatInvite;
    }
}
