package org.telegram.ui.Opexgram;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MediaDataController;
import org.telegram.messenger.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.TLRPC$TL_availableReaction;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.BulletinFactory;
import org.telegram.ui.Components.Premium.PremiumFeatureBottomSheet;
import org.telegram.ui.SelectAnimatedEmojiDialog;

public final class kl4 extends SelectAnimatedEmojiDialog {
    public boolean a;
    public final /* synthetic */ zd7 b;
    public final /* synthetic */ ll4 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kl4(ll4 ll4Var, ol4 ol4Var, Context context, Theme.ResourcesProvider resourcesProvider, int i, zd7 zd7Var) {
        super(ol4Var, context, false, (Integer) null, 6, false, resourcesProvider, 16, i);
        this.c = ll4Var;
        this.b = zd7Var;
        this.a = true;
        setDrawBackground(false);
    }

    public final void onEmojiSelected(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        String str;
        if (l != null) {
            zd7 zd7Var = this.b;
            int i = this.c.a;
            long longValue = l.longValue();
            int i2 = il4.a;
            Iterator<TLRPC$TL_availableReaction> it = MediaDataController.getInstance(i).getReactionsList().iterator();
            while (true) {
                if (!it.hasNext()) {
                    str = "animated_" + longValue;
                    break;
                } else {
                    TLRPC$TL_availableReaction next = it.next();
                    TLRPC.Document document2 = next.activate_animation;
                    if (document2 != null && document2.id == longValue) {
                        str = next.reaction;
                        break;
                    }
                }
            }
            ol4 ol4Var = (ol4) zd7Var.a;
            if (str != null) {
                if (jl4.b(str)) {
                    ol4Var.j(str);
                    return;
                }
                if (il4.c(str) && !ol4Var.getUserConfig().isPremium()) {
                    ol4Var.showDialog(new PremiumFeatureBottomSheet(ol4Var, 4, true));
                    return;
                }
                if (jl4.b(str)) {
                    return;
                }
                synchronized (jl4.class) {
                    jl4.d();
                    if (!TextUtils.isEmpty(str)) {
                        ArrayList arrayList = jl4.b;
                        if (!arrayList.contains(str) && arrayList.size() < 12) {
                            arrayList.add(str);
                            jl4.h();
                            ol4Var.m();
                            return;
                        }
                    }
                    BulletinFactory.of(ol4Var).createErrorBulletin(LocaleController.formatString(R.string.OpexgramQuickReactionsLimit, 12)).show();
                }
            }
        }
    }

    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.a) {
            this.a = false;
            onShow((Runnable) null);
        }
    }
}
