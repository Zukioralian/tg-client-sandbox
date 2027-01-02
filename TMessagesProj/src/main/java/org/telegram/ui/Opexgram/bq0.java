package org.telegram.ui.Opexgram;
import com.opexgram.core.ChatExportService;

import android.app.Activity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.BottomSheet;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Cells.TextCell;
import org.telegram.ui.Components.AnimatedTextView;
import org.telegram.ui.Components.CubicBezierInterpolator;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Components.StickerImageView;
import org.telegram.ui.Components.TextHelper;
import org.telegram.ui.Stories.recorder.ButtonWithCounterView;

public abstract class bq0 {
    public static void a(BaseFragment baseFragment, zp0 zp0Var, aq0 aq0Var) {
        uo0 uo0Var;
        synchronized (uo0.class) {
            uo0 uo0Var2 = uo0.H;
            byte b = 1;
            if ((uo0Var2 == null || uo0Var2.F) ? false : true) {
                uo0Var = null;
            } else {
                uo0 uo0Var3 = new uo0(zp0Var, aq0Var);
                uo0.H = uo0Var3;
                mt6 mt6Var = uo0Var3.d;
                mt6Var.getClass();
                AndroidUtilities.runOnUIThread(new ho0(mt6Var, b));
                uo0Var3.h(0);
                uo0Var3.c.postRunnable(new oo0(uo0Var3, b));
                uo0Var = uo0Var3;
            }
        }
        if (uo0Var == null) {
            b(baseFragment, uo0.H);
        } else {
            ChatExportService.d();
            b(baseFragment, uo0Var);
        }
    }

    public static void b(BaseFragment baseFragment, uo0 uo0Var) {
        if (uo0Var == null || baseFragment.getParentActivity() == null) {
            return;
        }
        int i = yp0.H;
        if (baseFragment.getParentActivity() != null) {
            yp0 yp0Var = new yp0(baseFragment, uo0Var);
            Activity parentActivity = baseFragment.getParentActivity();
            LinearLayout linearLayout = new LinearLayout(parentActivity);
            linearLayout.setOrientation(1);
            linearLayout.setPadding(AndroidUtilities.dp(12.0f), AndroidUtilities.dp(14.0f), AndroidUtilities.dp(12.0f), AndroidUtilities.dp(8.0f));
            StickerImageView stickerImageView = new StickerImageView(parentActivity, baseFragment.getCurrentAccount());
            stickerImageView.setStickerPackName("UtyaDuckFull");
            stickerImageView.setStickerNum(36);
            linearLayout.addView(stickerImageView, LayoutHelper.createLinear(92, 92, 1, 0, 0, 0, 12));
            int i2 = Theme.key_windowBackgroundWhiteBlackText;
            Theme.ResourcesProvider resourcesProvider = yp0Var.c;
            TextView makeTextView = TextHelper.makeTextView(parentActivity, 20.0f, i2, true, resourcesProvider);
            yp0Var.e = makeTextView;
            makeTextView.setGravity(17);
            yp0Var.e.setText(LocaleController.getString(R.string.OpexgramExportPreparing));
            linearLayout.addView(yp0Var.e, LayoutHelper.createLinear(-1, -2, 8.0f, 0.0f, 8.0f, 4.0f));
            AnimatedTextView animatedTextView = new AnimatedTextView(parentActivity, true, true, true);
            yp0Var.f = animatedTextView;
            animatedTextView.setTextSize(AndroidUtilities.dp(14.0f));
            yp0Var.f.setTextColor(Theme.getColor(Theme.key_windowBackgroundWhiteGrayText, resourcesProvider));
            yp0Var.f.setGravity(17);
            yp0Var.f.setAnimationProperties(0.4f, 0L, 320L, CubicBezierInterpolator.EASE_OUT_QUINT);
            linearLayout.addView(yp0Var.f, LayoutHelper.createLinear(-1, 20));
            dl4 dl4Var = new dl4(parentActivity, resourcesProvider);
            yp0Var.h = dl4Var;
            linearLayout.addView(dl4Var, LayoutHelper.createLinear(-1, 6, 1, 36, 12, 36, 18));
            LinearLayout linearLayout2 = new LinearLayout(parentActivity);
            linearLayout2.setOrientation(1);
            linearLayout2.setBackground(Theme.createRoundRectDrawable(AndroidUtilities.dp(16.0f), Theme.getColor(Theme.key_windowBackgroundWhite, resourcesProvider)));
            yp0Var.l = yp0Var.f(parentActivity, linearLayout2);
            yp0Var.n = yp0Var.f(parentActivity, linearLayout2);
            yp0Var.p = yp0Var.f(parentActivity, linearLayout2);
            yp0Var.r = yp0Var.f(parentActivity, linearLayout2);
            TextCell f = yp0Var.f(parentActivity, linearLayout2);
            yp0Var.s = f;
            TextCell textCell = yp0Var.l;
            TextCell textCell2 = yp0Var.n;
            yp0Var.t = new TextCell[]{textCell, textCell2, yp0Var.p, yp0Var.r, f};
            textCell2.setVisibility(8);
            yp0Var.p.setVisibility(8);
            yp0Var.r.setVisibility(8);
            linearLayout.addView(linearLayout2, LayoutHelper.createLinear(-1, -2));
            TextView makeTextView2 = TextHelper.makeTextView(parentActivity, 13.0f, Theme.key_windowBackgroundWhiteGrayText4, false, resourcesProvider);
            makeTextView2.setText(LocaleController.getString(R.string.OpexgramExportSheetInfo));
            linearLayout.addView(makeTextView2, LayoutHelper.createLinear(-1, -2, 20.0f, 8.0f, 20.0f, 0.0f));
            ButtonWithCounterView buttonWithCounterView = new ButtonWithCounterView(parentActivity, resourcesProvider);
            buttonWithCounterView.setText(LocaleController.getString(R.string.Hide), false);
            buttonWithCounterView.setOnClickListener(new q0(yp0Var, (byte) 29));
            linearLayout.addView(buttonWithCounterView, LayoutHelper.createLinear(-1, 48, 0.0f, 16.0f, 0.0f, 0.0f));
            ButtonWithCounterView buttonWithCounterView2 = new ButtonWithCounterView(parentActivity, false, resourcesProvider);
            buttonWithCounterView2.setText(LocaleController.getString(R.string.OpexgramExportStop), false);
            buttonWithCounterView2.setTextColor(Theme.getColor(Theme.key_text_RedBold, resourcesProvider));
            buttonWithCounterView2.setOnClickListener(new ti0(yp0Var, parentActivity, (byte) 7));
            linearLayout.addView(buttonWithCounterView2, LayoutHelper.createLinear(-1, 48, 0.0f, 4.0f, 0.0f, 0.0f));
            int color = Theme.getColor(Theme.key_windowBackgroundGray, resourcesProvider);
            BottomSheet.Builder builder = new BottomSheet.Builder(baseFragment.getParentActivity(), false, resourcesProvider);
            builder.setCustomView(linearLayout);
            BottomSheet create = builder.create();
            yp0Var.d = create;
            create.useBackgroundTopPadding = false;
            create.setBackgroundColor(color);
            yp0Var.d.fixNavigationBar(color);
            yp0Var.d.setOnDismissListener(new b8(yp0Var, (byte) 9));
            yp0Var.d.show();
            AndroidUtilities.runOnUIThread(new no0(uo0Var, yp0Var, (byte) 1));
            AndroidUtilities.runOnUIThread(yp0Var.G, 1000L);
        }
    }
}
