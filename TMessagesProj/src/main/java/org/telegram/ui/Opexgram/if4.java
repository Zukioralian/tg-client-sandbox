package org.telegram.ui.Opexgram;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBar;
import org.telegram.ui.ActionBar.ActionBarMenu;
import org.telegram.ui.ActionBar.ActionBarMenuItem;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Cells.DialogCell;
import org.telegram.ui.Components.CubicBezierInterpolator;
import org.telegram.ui.Components.FragmentFloatingButton;
import org.telegram.ui.Components.FragmentSearchField;
import org.telegram.ui.Components.LayoutHelper;

import java.util.ArrayList;
import java.util.HashSet;

public final class if4 extends FrameLayout implements Theme.Colorable {
    public final Theme.ResourcesProvider a;
    public final gf4 b;
    public final ActionBar c;
    public final ActionBarMenuItem d;
    public final ActionBarMenuItem e;
    public final ActionBarMenuItem f;
    public final FragmentSearchField h;
    public final DialogCell l;
    public ValueAnimator n;
    public float p;

    public if4(Context context, int i, Theme.ResourcesProvider resourcesProvider) {
        super(context);
        this.a = resourcesProvider;
        gf4 gf4Var = new gf4(this, context);
        this.b = gf4Var;
        gf4Var.setOutlineProvider(new hf4());
        gf4Var.setClipToOutline(true);
        addView(gf4Var, LayoutHelper.createFrame(-1, -2.0f, Gravity.TOP, 16.0f, 8.0f, 16.0f, 8.0f));
        DialogCell dialogCell = new DialogCell(null, context, false, false, i, resourcesProvider);
        this.l = dialogCell;
        dialogCell.useSeparator = false;
        ArrayList<TLRPC.Dialog> dialogs = MessagesController.getInstance(i).getDialogs(0);
        int size = dialogs.size();
        TLRPC.Dialog dialog = null;
        int i2 = 0;
        while (i2 < size) {
            TLRPC.Dialog dialog2 = dialogs.get(i2);
            i2++;
            if (!(dialog2 instanceof TLRPC.TL_dialogFolder)) {
                dialog = dialog2;
                break;
            }
        }
        if (dialog != null) {
            this.l.setDialog(dialog, 0, 0);
        } else {
            DialogCell.CustomDialog customDialog = new DialogCell.CustomDialog();
            customDialog.id = 1;
            customDialog.name = LocaleController.getString(R.string.AppName);
            customDialog.message = LocaleController.getString(R.string.NewThemePreviewLine1);
            customDialog.date = (int) (System.currentTimeMillis() / 1000);
            this.l.setDialog(customDialog);
        }
        this.b.addView(this.l, LayoutHelper.createFrame(-1, -2, Gravity.TOP));
        FragmentSearchField fragmentSearchField = new FragmentSearchField(context, resourcesProvider);
        this.h = fragmentSearchField;
        fragmentSearchField.editText.setHint(LocaleController.getString(R.string.SearchChats));
        fragmentSearchField.editText.setFocusable(false);
        fragmentSearchField.editText.setEnabled(false);
        fragmentSearchField.setPivotY(0.0f);
        this.b.addView(fragmentSearchField, LayoutHelper.createFrame(-1, 44.0f, Gravity.TOP, 8.0f, 0.0f, 8.0f, 0.0f));
        ActionBar actionBar = new ActionBar(context, resourcesProvider);
        this.c = actionBar;
        actionBar.setOccupyStatusBar(false);
        actionBar.setCastShadows(false);
        actionBar.setSupportsHolidayImage(true);
        ActionBarMenu createMenu = actionBar.createMenu();
        createMenu.setTranslationX(-AndroidUtilities.dp(5.0f));
        this.d = createMenu.addItem(0, R.drawable.outline_header_search);
        this.e = createMenu.addItem(1, R.drawable.msg_download);
        this.f = rh4.a(actionBar, resourcesProvider, new wq2((byte) 29));
        this.b.addView(actionBar, LayoutHelper.createFrame(-1, -2, Gravity.TOP));
        ff4.b();
        this.p = ff4.g ? 1.0f : 0.0f;
        updateColors();
        c(false);
    }

    private void setSearchProgress(float f) {
        this.p = f;
        a();
        this.b.requestLayout();
    }

    public final void a() {
        int measuredHeight = this.c.getMeasuredHeight();
        float f = 1.0f - this.p;
        FragmentSearchField fragmentSearchField = this.h;
        fragmentSearchField.setTranslationY(measuredHeight);
        fragmentSearchField.setAlpha(f);
        fragmentSearchField.setScaleX(AndroidUtilities.lerp(0.94f, 1.0f, f));
        fragmentSearchField.setScaleY(AndroidUtilities.lerp(0.94f, 1.0f, f));
        fragmentSearchField.setVisibility(f > 0.0f ? View.VISIBLE : View.INVISIBLE);
        this.l.setTranslationY(measuredHeight + Math.round(AndroidUtilities.dp(50.0f) * f));
    }

    @Override
    public final void addColorKeys(HashSet<Integer> hashSet) {
    }

    public final /* synthetic */ void b(ValueAnimator valueAnimator) {
        setSearchProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public final void c(boolean z) {
        String e = ff4.e();
        ActionBar actionBar = this.c;
        actionBar.setTitle(e);
        ff4.b();
        actionBar.setTitleCentered(ff4.d);
        to4.a();
        actionBar.setHeightOverride(to4.c ? AndroidUtilities.dp(44.0f) : 0);
        ff4.b();
        boolean z2 = ff4.g;
        ff4.b();
        boolean z3 = ff4.d;
        ActionBarMenuItem actionBarMenuItem = this.f;
        FragmentFloatingButton.setAnimatedVisibility(actionBarMenuItem, 0.0f);
        if (!z3) {
            actionBarMenuItem = null;
        }
        float f = z2 ? 1.0f : 0.0f;
        ActionBarMenuItem actionBarMenuItem2 = this.d;
        if (actionBarMenuItem == null) {
            FragmentFloatingButton.setAnimatedVisibility(actionBarMenuItem2, f);
        } else {
            FragmentFloatingButton.setAnimatedVisibility(actionBarMenuItem2, 0.0f);
            FragmentFloatingButton.setAnimatedVisibility(actionBarMenuItem, f);
            actionBar.invalidate();
        }
        this.e.setVisibility(uf4.i("pinned_downloads", false) ? View.VISIBLE : View.GONE);
        float f2 = z2 ? 1.0f : 0.0f;
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.n = null;
        }
        if (z && this.p != f2) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.p, f2);
            this.n = ofFloat;
            ofFloat.setDuration(240L);
            this.n.setInterpolator(CubicBezierInterpolator.EASE_OUT_QUINT);
            this.n.addUpdateListener(new xm2(this, (byte) 9));
            this.n.start();
        } else {
            setSearchProgress(f2);
        }
        actionBar.invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, Theme.dividerPaint);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.n = null;
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final void updateColors() {
        Theme.ResourcesProvider resourcesProvider = this.a;
        setBackgroundColor(Theme.getColor(Theme.key_windowBackgroundGray, resourcesProvider));
        this.b.setBackgroundColor(Theme.getColor(Theme.key_windowBackgroundWhite, resourcesProvider));
        int color = Theme.getColor(Theme.key_actionBarDefaultTitle, resourcesProvider);
        ActionBar actionBar = this.c;
        actionBar.setTitleColor(color);
        actionBar.setItemsColor(Theme.getColor(Theme.key_actionBarDefaultIcon, resourcesProvider), false);
        this.h.updateColors();
        this.l.invalidate();
    }
}
