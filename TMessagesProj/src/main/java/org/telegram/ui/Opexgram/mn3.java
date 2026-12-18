package org.telegram.ui.Opexgram;

import android.os.SystemClock;
import android.widget.FrameLayout;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MediaDataController;
import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Components.StickerImageView;

import java.util.List;

public abstract class mn3 {
    public static final /* synthetic */ int a = 0;

    public static void a(BaseFragment baseFragment, int i, List list) {
        if (baseFragment.getParentActivity() != null && list != null && !list.isEmpty()) {
            if (i == 0) {
                hn3 hn3Var = (hn3.p == null || hn3.p.h) ? null : hn3.p;
                if (hn3Var != null) {
                    ln3 ln3Var = new ln3(baseFragment);
                    hn3Var.c = ln3Var;
                    ln3Var.a(hn3Var);
                    return;
                }
            }
            in3 in3Var = new in3(baseFragment, list, new jn3(baseFragment, list, (byte) 0));
            if (baseFragment.showDialog(in3Var.c) == null) {
                if (i < 10) {
                    AndroidUtilities.runOnUIThread(() -> a(baseFragment, i + 1, list), 200L);
                }
                return;
            }
            h31 h31Var = in3Var.d;
            h31Var.c = 20000L;
            h31Var.b = SystemClock.elapsedRealtime();
            h31Var.setTimer(20, null);
            h31Var.invalidate();
        }
    }

    public static String b(int i, int i2, int i3) {
        if (i2 <= 1) {
            return LocaleController.formatString(R.string.OpexgramDeleteMyMessagesProgress, i3);
        }
        return LocaleController.formatString(R.string.OpexgramDeleteMyMessagesProgressChats, Math.min(i + 1, i2), i2, i3);
    }

    public static FrameLayout c(int i, BaseFragment baseFragment) {
        int currentAccount = baseFragment.getCurrentAccount();
        MediaDataController.getInstance(currentAccount).loadStickersByEmojiOrName("UtyaDuckFull", false, true);
        StickerImageView stickerImageView = new StickerImageView(baseFragment.getParentActivity(), currentAccount);
        stickerImageView.setStickerPackName("UtyaDuckFull");
        stickerImageView.setStickerNum(29);
        FrameLayout frameLayout = new FrameLayout(baseFragment.getParentActivity());
        frameLayout.addView(stickerImageView, LayoutHelper.createFrame(i, i, 17));
        return frameLayout;
    }
}
