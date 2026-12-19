package org.telegram.ui.Opexgram;
import android.app.Activity;
import android.view.animation.AnimationUtils;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.EditTextCaption;
import org.telegram.ui.Components.SizeNotifierFrameLayout;

public final class hp4 extends ChatActivityEnterView {
    public final /* synthetic */ kp4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hp4(kp4 kp4Var, Activity activity, SizeNotifierFrameLayout sizeNotifierFrameLayout, Theme.ResourcesProvider resourcesProvider) {
        super(activity, sizeNotifierFrameLayout, (ChatActivity) null, true, resourcesProvider);
        this.a = kp4Var;
    }

    public final void onChangedIslandTotalHeight(float f) {
        this.a.f.setInputBubbleHeight(f);
    }

    public final boolean sendMessageInternal(boolean z, int i, int i2, long j, boolean z2) {
        kp4 kp4Var = this.a;
        EditTextCaption editTextCaption = kp4Var.l;
        if (editTextCaption.length() != 0) {
            bl2 bl2Var = editTextCaption.getTextAnimation().d;
            if (bl2Var != null) {
                bl2Var.y = AnimationUtils.currentAnimationTimeMillis();
            }
            editTextCaption.setText("");
        }
        e74 e74Var = kp4Var.p;
        if (!kp4Var.s) {
            return false;
        }
        kp4Var.removeCallbacks(e74Var);
        kp4Var.r = 0;
        kp4Var.postDelayed(e74Var, 1600L);
        return false;
    }
}
