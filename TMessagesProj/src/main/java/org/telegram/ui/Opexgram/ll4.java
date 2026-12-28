package org.telegram.ui.Opexgram;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.Gravity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.LayoutHelper;

import java.util.ArrayList;
import java.util.HashSet;

public final class ll4 extends LinearLayout implements Theme.Colorable {
    public final int a;
    public final Theme.ResourcesProvider b;
    public final zd7 c;
    public final View d;
    public final TextView e;
    public final TextView f;
    public final ImageView h;
    public final kl4 l;
    public final HashSet<Long> n = new HashSet<>();
    public Runnable p;

    public ll4(ol4 ol4Var, zd7 zd7Var) {
        super(ol4Var.getContext());
        Context context = ol4Var.getContext();
        this.a = ol4Var.getCurrentAccount();
        Theme.ResourcesProvider resourceProvider = ol4Var.getResourceProvider();
        this.b = resourceProvider;
        this.c = zd7Var;
        setOrientation(LinearLayout.VERTICAL);
        setClickable(true);
        View view = new View(context);
        this.d = view;
        addView(view, new LinearLayout.LayoutParams(-1, AndroidUtilities.getShadowHeight()));
        FrameLayout frameLayout = new FrameLayout(context);
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(AndroidUtilities.bold());
        textView.setLines(1);
        textView.setGravity((LocaleController.isRTL ? Gravity.RIGHT : Gravity.LEFT) | Gravity.CENTER_VERTICAL);
        textView.setText(LocaleController.getString(R.string.OpexgramQuickReactionsPick));
        boolean z = LocaleController.isRTL;
        TextView o = of4.o(frameLayout, textView, LayoutHelper.createFrame(-1, -1.0f, 55, z ? 92.0f : 22.0f, 0.0f, z ? 22.0f : 92.0f, 0.0f), context);
        this.f = o;
        o.setTextSize(1, 14.0f);
        o.setGravity(Gravity.CENTER_VERTICAL);
        frameLayout.addView(o, LayoutHelper.createFrame(-2, -1.0f, (LocaleController.isRTL ? Gravity.LEFT : Gravity.RIGHT) | Gravity.CENTER_VERTICAL, 48.0f, 0.0f, 48.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.h = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.msg_close);
        imageView.setContentDescription(LocaleController.getString(R.string.Close));
        imageView.setOnClickListener(new d44(this, (byte) 7));
        frameLayout.addView(imageView, LayoutHelper.createFrame(40, 40.0f, (LocaleController.isRTL ? Gravity.LEFT : Gravity.RIGHT) | Gravity.CENTER_VERTICAL, 6.0f, 0.0f, 6.0f, 0.0f));
        addView(frameLayout, LayoutHelper.createLinear(-1, 44));
        kl4 kl4Var = new kl4(this, ol4Var, context, resourceProvider, Theme.getColor(Theme.key_windowBackgroundWhiteBlackText, resourceProvider), zd7Var);
        this.l = kl4Var;
        kl4Var.setAnimationsEnabled(false);
        kl4Var.setClipChildren(false);
        addView(kl4Var, LayoutHelper.createLinear(-1, -2));
        updateColors();
    }

    public final void a(boolean z) {
        ArrayList<String> g = jl4.g();
        HashSet<Long> hashSet = new HashSet<>();
        int size = g.size();
        for (int i = 0; i < size; i++) {
            String str = g.get(i);
            long j = 0;
            if (il4.c(str)) {
                j = il4.b(str);
            } else {
                TLRPC.TL_availableReaction a = il4.a(this.a, str);
                if (a != null && a.activate_animation != null) {
                    j = a.activate_animation.id;
                }
            }
            if (j != 0) {
                hashSet.add(Long.valueOf(j));
            }
        }
        HashSet<Long> hashSet2 = this.n;
        ArrayList arrayList = new ArrayList(hashSet2);
        int size2 = arrayList.size();
        int i2 = 0;
        kl4 kl4Var;
        while (true) {
            kl4Var = this.l;
            if (i2 >= size2) {
                break;
            }
            Long l = (Long) arrayList.get(i2);
            i2++;
            if (!hashSet.contains(l)) {
                hashSet2.remove(l);
                kl4Var.unselect(l);
            }
        }
        for (Long l2 : hashSet) {
            if (hashSet2.add(l2)) {
                kl4Var.setMultiSelected(l2, z);
            }
        }
        int size3 = g.size();
        String formatString = LocaleController.formatString(R.string.OpexgramQuickReactionsCounter, Integer.valueOf(size3), 12);
        TextView textView = this.f;
        textView.setText(formatString);
        textView.setTextColor(Theme.getColor(size3 >= 12 ? Theme.key_text_RedRegular : Theme.key_windowBackgroundWhiteGrayText, this.b));
    }

    @Override
    public final void addColorKeys(HashSet<Integer> hashSet) {
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z && this.p != null) {
            AndroidUtilities.runOnUIThread(this.p);
        }
    }

    public void setLayoutListener(Runnable runnable) {
        this.p = runnable;
    }

    @Override
    public final void updateColors() {
        int i = Theme.key_windowBackgroundWhite;
        Theme.ResourcesProvider resourcesProvider = this.b;
        setBackgroundColor(Theme.getColor(i, resourcesProvider));
        this.d.setBackgroundColor(Theme.getColor(Theme.key_divider, resourcesProvider));
        this.e.setTextColor(Theme.getColor(Theme.key_windowBackgroundWhiteBlackText, resourcesProvider));
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(Theme.getColor(Theme.key_windowBackgroundWhiteGrayIcon, resourcesProvider), PorterDuff.Mode.MULTIPLY);
        ImageView imageView = this.h;
        imageView.setColorFilter(porterDuffColorFilter);
        imageView.setBackground(Theme.createSelectorDrawable(Theme.getColor(Theme.key_listSelector, resourcesProvider), 1, AndroidUtilities.dp(18.0f)));
        this.l.setBackgroundColor(Theme.getColor(i, resourcesProvider));
        a(false);
    }
}
