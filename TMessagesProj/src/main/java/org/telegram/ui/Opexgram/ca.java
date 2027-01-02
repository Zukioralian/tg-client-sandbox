package org.telegram.ui.Opexgram;
import android.util.Pair;
import android.widget.EditText;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.TLRPC.TL_error;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tlgen.*;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.Components.AlertsCreator;
import org.telegram.ui.Components.ChatThemeBottomSheet;
import org.telegram.ui.Components.ThemeSmallPreviewView;
import org.telegram.ui.DialogsActivity;
import org.telegram.ui.TopicsFragment;
import org.telegram.ui.bots.BotVerifySheet;
import org.telegram.ui.bots.BotWebViewSheet;

public final /* synthetic */ class ca implements AlertDialog.OnButtonClickListener, DialogsActivity.DialogsActivityDelegate, xf6<Exception>, ResultCallback {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ca(int i, long j, TLGen_AttachMenuBot_attachMenuBot tL_attachMenuBot, Runnable runnable) {
        this.b = i;
        this.c = j;
        this.d = tL_attachMenuBot;
        this.e = runnable;
    }

    public final boolean canSelectStories() {
        return false;
    }

    public final boolean didSelectDialogs(DialogsActivity dialogsActivity, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, TopicsFragment topicsFragment) {
        return BotVerifySheet.d((DialogsActivity) this.d, this.b, this.c, (TL_bots.BotVerifierSettings) this.e, dialogsActivity, arrayList, charSequence, z, z2, i, i2, topicsFragment);
    }

    public final boolean didSelectStories(DialogsActivity dialogsActivity) {
        return false;
    }

    public final void onClick(AlertDialog alertDialog, int i) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                AlertsCreator.o1((EditText) obj2, this.c, this.b, (EditText) obj, alertDialog, i);
                break;
            default:
                BotWebViewSheet.opex_lambda$deleteBot$47(this.b, this.c, (TLGen_AttachMenuBot_attachMenuBot) obj2, (Runnable) obj, alertDialog, i);
                break;
        }
    }

    public final void onComplete(Object obj) {
        ThemeSmallPreviewView.b((ThemeSmallPreviewView) this.d, this.c, (ChatThemeBottomSheet.ChatThemeItem) this.e, this.b, (Pair) obj);
    }

    public final void onError(Throwable th) {
    }

    public final void run() throws uo, xo {
        ((p83) this.d).A(this.c, this.b, (ByteBuffer) this.e);
    }

    public /* synthetic */ ca(p83 p83Var, ByteBuffer byteBuffer, long j, int i) {
        this.d = p83Var;
        this.e = byteBuffer;
        this.c = j;
        this.b = i;
    }

    public final void onError(TLRPC.TL_error tLRPC$TL_error) {
    }

    public /* synthetic */ ca(EditText editText, long j, int i, EditText editText2) {
        this.d = editText;
        this.c = j;
        this.b = i;
        this.e = editText2;
    }

    public /* synthetic */ ca(ThemeSmallPreviewView themeSmallPreviewView, long j, ChatThemeBottomSheet.ChatThemeItem chatThemeItem, int i) {
        this.d = themeSmallPreviewView;
        this.c = j;
        this.e = chatThemeItem;
        this.b = i;
    }

    public /* synthetic */ ca(DialogsActivity dialogsActivity, int i, long j, TL_bots.BotVerifierSettings botVerifierSettings) {
        this.d = dialogsActivity;
        this.b = i;
        this.c = j;
        this.e = botVerifierSettings;
    }
}
