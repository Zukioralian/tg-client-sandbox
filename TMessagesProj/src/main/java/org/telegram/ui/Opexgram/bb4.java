package org.telegram.ui.Opexgram;
import android.content.Context;
import android.view.View;
import org.telegram.messenger.UserConfig;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.SelectAnimatedEmojiDialog;

public final class bb4 extends SelectAnimatedEmojiDialog {
    public final /* synthetic */ SelectAnimatedEmojiDialog.SelectAnimatedEmojiDialogWindow[] a;
    public final /* synthetic */ db4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bb4(db4 db4Var, db4 db4Var2, Context context, Integer num, Theme.ResourcesProvider resourcesProvider, SelectAnimatedEmojiDialog.SelectAnimatedEmojiDialogWindow[] selectAnimatedEmojiDialogWindowArr) {
        super(db4Var2, context, false, num, 0, true, resourcesProvider, 16);
        this.b = db4Var;
        this.a = selectAnimatedEmojiDialogWindowArr;
    }

    public final void onEmojiSelected(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        long j;
        if (l != null) {
            db4 db4Var = this.b;
            long longValue = l.longValue();
            xa4 xa4Var = new xa4(db4Var, (byte) 1);
            if (lb4.j() && lb4.i()) {
                long clientUserId = UserConfig.getInstance(UserConfig.selectedAccount).getClientUserId();
                ib4 ib4Var = (ib4) lb4.b.a.f(clientUserId);
                if (ib4Var != null) {
                    j = longValue;
                    lb4.b(clientUserId, new ib4(ib4Var.a, ib4Var.c, j, ib4Var.d));
                } else {
                    j = longValue;
                }
                Utilities.externalNetworkQueue.postRunnable(new oo(j, xa4Var, ib4Var, clientUserId));
            } else {
                xa4Var.run("not linked");
            }
        }
        SelectAnimatedEmojiDialog.SelectAnimatedEmojiDialogWindow selectAnimatedEmojiDialogWindow = this.a[0];
        if (selectAnimatedEmojiDialogWindow != null) {
            selectAnimatedEmojiDialogWindow.dismiss();
        }
    }

    public final boolean willApplyEmoji(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        return tL_starGiftUnique == null;
    }
}
