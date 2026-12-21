package org.telegram.ui.Opexgram;
import android.content.Context;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.MessagesStorage;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.AlertsCreator;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.StickersDialogs;
import org.telegram.ui.Dictation.DictationAi;
import org.telegram.ui.Dictation.DictationController;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.community.CommunityCreateActivity;
import org.telegram.ui.iv.RichEditorListView;
import org.telegram.ui.iv.RichInlineButtonEditor;

public final /* synthetic */ class ya implements AlertDialog.OnButtonClickListener, MessagesStorage.LongCallback, ke1, DictationAi.Result, MessagesController.ErrorDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ya(EditTextBoldCursor editTextBoldCursor, Utilities.Callback2 callback2, Context context, boolean z) {
        this.a = (byte) 7;
        this.d = editTextBoldCursor;
        this.e = callback2;
        this.c = context;
        this.b = z;
    }

    @Override // ke1
    public final gb5 a(int i, bm6 bm6Var, int[] iArr) {
        oe1 oe1Var = (oe1) this.c;
        ie1 ie1Var = (ie1) this.d;
        int[] iArr2 = (int[]) this.e;
        oe1Var.getClass();
        de1 de1Var = new de1(oe1Var, ie1Var);
        int i2 = iArr2[i];
        pj2 p = sj2.p();
        for (int i3 = 0; i3 < bm6Var.a; i3++) {
            p.c(new ee1(i, bm6Var, i3, ie1Var, iArr[i3], this.b, de1Var, i2));
        }
        return p.f();
    }

    public final void done(String str, TLRPC.TL_error tL_error) {
        DictationController.t((DictationController) this.c, (DictationAi.Style) this.d, this.b, (DictationAi.Style) this.e, str, tL_error);
    }

    public final void onClick(AlertDialog alertDialog, int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                AlertsCreator.p3(this.b, (Context) obj, (AtomicBoolean) obj3, (n01) obj2, alertDialog, i);
                break;
            case 1:
                ChatActivity.V0((ChatActivity) obj, (MessagesController) obj3, (CharSequence) obj2, this.b, alertDialog, i);
                break;
            case 6:
                RichInlineButtonEditor.i(this.b, (u04) obj, (EditTextBoldCursor) obj3, (RichEditorListView.BlockButtonEdit) obj2, alertDialog, i);
                break;
            default:
                StickersDialogs.b((EditTextBoldCursor) obj3, (Utilities.Callback2) obj2, (Context) obj, this.b, alertDialog, i);
                break;
        }
    }

    @Override // org.telegram.messenger.MessagesStorage.LongCallback
    public final void run(long j) {
        CommunityCreateActivity.e((CommunityCreateActivity) this.c, (AlertDialog) this.d, (String) this.e, this.b, j);
    }

    public /* synthetic */ ya(BaseFragment baseFragment, NotificationCenter.NotificationCenterDelegate notificationCenterDelegate, CharSequence charSequence, boolean z, byte b) {
        this.a = b;
        this.c = baseFragment;
        this.d = notificationCenterDelegate;
        this.e = charSequence;
        this.b = z;
    }

    @Override // org.telegram.messenger.MessagesController.ErrorDelegate
    public final boolean run(TLRPC.TL_error tL_error) {
        return ProfileActivity.n((ProfileActivity) this.c, (boolean[]) this.d, this.b, (BaseFragment) this.e, tL_error);
    }

    public /* synthetic */ ya(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public /* synthetic */ ya(boolean z, Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = z;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }
}
