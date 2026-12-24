package org.telegram.ui.Opexgram;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.messenger.UserConfig;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.browser.Browser;
import org.telegram.ui.ActionBar.ActionBarMenuItem;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Cells.TextCell;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalFragment;
import org.telegram.ui.SelectAnimatedEmojiDialog;

import java.util.ArrayList;

public final class db4 extends UniversalFragment {
    public jb4 a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public va4 h;
    public za4 l;
    public ActionBarMenuItem n;
    public cb4 p;
    public final ya4 r = new ya4(this, (byte) 1);

    @Override
    public final View createView(Context context) {
        FrameLayout frameLayout = (FrameLayout) super.createView(context);
        va4 va4Var = new va4(context, this.currentAccount, getResourceProvider());
        this.h = va4Var;
        frameLayout.addView(va4Var, LayoutHelper.createFrame(-1, 160, 48));
        za4 za4Var = new za4(this, context, LocaleController.getString(R.string.OpexgramBadgeTextHint), lb4.b.f, getResourceProvider());
        this.l = za4Var;
        za4Var.setShowLimitWhenNear(lb4.b.f / 2);
        this.l.setBackgroundColor(getThemedColor(Theme.key_windowBackgroundWhite));
        this.l.hideKeyboardOnEnter();
        jb4 jb4Var = this.a;
        if (jb4Var != null) {
            this.l.setText(jb4Var.d);
        }
        this.getActionBar().setActionBarMenuOnItemClick(new ab4(this));
        ActionBarMenuItem addItem = this.getActionBar().createMenu().addItem(1, R.drawable.ic_ab_done);
        this.n = addItem;
        addItem.setContentDescription(LocaleController.getString(R.string.Done));
        this.n.setVisibility(8);
        this.listView.setSections();
        this.listView.setClipToPadding(true);
        this.listView.setPadding(0, AndroidUtilities.dp(160.0f), 0, 0);
        return frameLayout;
    }

    public final void f(View view, String str, boolean z) {
        if (view instanceof TextCell) {
            TextCell textCell = (TextCell) view;
            textCell.setPrioritizeTitleOverValue(true);
            textCell.setSubtitle(str);
            if (z) {
                ImageView valueImageView = textCell.getValueImageView();
                valueImageView.setImageResource(R.drawable.account_check);
                valueImageView.setColorFilter(new PorterDuffColorFilter(Theme.getColor(Theme.key_featuredStickers_addButton, getResourceProvider()), PorterDuff.Mode.MULTIPLY));
                valueImageView.setVisibility(0);
            }
        }
    }

    @Override
    public final void fillItems(ArrayList arrayList, UniversalAdapter universalAdapter) {
        int o = lb4.o();
        if (o != 0) {
            if (!lb4.i()) {
                arrayList.add(UItem.asHeader(LocaleController.getString(R.string.OpexgramBadgeYours)));
                arrayList.add(UItem.asButton(2, R.drawable.msg_openprofile, LocaleController.getString(this.b ? R.string.OpexgramBadgeLinking : R.string.OpexgramBadgeLinkAccount))
                        .onBind(new xa4(this, (byte) 4)));
                arrayList.add(UItem.asShadow(LocaleController.getString(R.string.OpexgramBadgeLinkAccountInfo)));
            } else if (this.a == null) {
                arrayList.add(UItem.asHeader(LocaleController.getString(R.string.OpexgramBadgeYours)));
                arrayList.add(UItem.asButton(3, R.drawable.msg_retry, LocaleController.getString(this.d ? R.string.Retry : R.string.Loading))
                        .setEnabled(this.d)
                        .onBind(new xa4(this, (byte) 5)));
                arrayList.add(UItem.asShadow(this.d ? LocaleController.getString(R.string.OpexgramBadgeSelfFailed) : null));
            } else {
                boolean z = o != 1;
                boolean z2 = this.a.c && this.l != null;
                if (z || z2) {
                    arrayList.add(UItem.asHeader(LocaleController.getString(z ? R.string.OpexgramBadgeYours : R.string.OpexgramBadgeText)));
                    if (z) {
                        jb4 jb4Var = this.a;
                        String formatString = (jb4Var != null && !jb4Var.a && jb4Var.b > 0)
                                ? LocaleController.formatString(R.string.OpexgramBadgeNextChange, LocaleController.formatDateTime(jb4Var.b, false))
                                : null;
                        arrayList.add(UItem.asButton(1, R.drawable.msg_emoji_stickers, LocaleController.getString(R.string.OpexgramBadgeChangeEmoji))
                                .setEnabled(this.a.a)
                                .onBind(view -> f(view, formatString, false)));
                    }
                    if (z2) {
                        arrayList.add(UItem.asCustom(this.l));
                    }
                    arrayList.add(UItem.asShadow(z2 ? LocaleController.getString(R.string.OpexgramBadgeTextInfo) : null));
                }
            }
        }
        arrayList.add(UItem.asHeader(LocaleController.getString(R.string.OpexgramBadgeTiers)));
        arrayList.add(j(1, R.string.OpexgramBadgeTier1Name, R.string.OpexgramBadgeTier1Info));
        arrayList.add(j(2, R.string.OpexgramBadgeTier2Name, R.string.OpexgramBadgeTier2Info));
        arrayList.add(j(3, R.string.OpexgramBadgeTier3Name, R.string.OpexgramBadgeTier3Info));
        arrayList.add(UItem.asShadow(-1, AndroidUtilities.replaceSingleTag(
                LocaleController.getString(R.string.OpexgramBadgeTiersInfo),
                new ya4(this, (byte) 0)
        )));
    }

    public final boolean g() {
        jb4 jb4Var = this.a;
        return jb4Var != null && jb4Var.c && this.l != null
                && !this.l.getText().toString().trim().equals(this.a.d);
    }

    @Override
    public final CharSequence getTitle() {
        return LocaleController.getString(R.string.OpexgramBadge);
    }

    public final void h() {
        this.c = true;
        this.d = false;
        if (this.listView != null) {
            this.listView.adapter.update(true);
        }
        xa4 xa4Var = new xa4(this, (byte) 6);
        if (lb4.j() && lb4.i()) {
            long clientUserId = UserConfig.getInstance(UserConfig.selectedAccount).getClientUserId();
            Utilities.externalNetworkQueue.postRunnable(new kj(clientUserId, xa4Var, (byte) 18));
        } else {
            xa4Var.run(null);
        }
    }

    public final void i() {
        eb4.b(getContext(), getResourceProvider(), UserConfig.getInstance(this.currentAccount).getClientUserId());
    }

    public final UItem j(int i, int i2, int i3) {
        boolean z = lb4.o() == i;
        String string = LocaleController.getString(i3);
        return UItem.asButton(i + 10, LocaleController.getString(i2), z ? null : lb4.g(i))
                .onBind(view -> f(view, string, z));
    }

    @Override
    public final void onClick(UItem uItem, View view, int i, float f2, float f3) {
        int i2 = uItem.id;
        if (i2 == 1) {
            jb4 jb4Var = this.a;
            if (jb4Var != null && jb4Var.a && this.p == null) {
                int min = (int) Math.min(AndroidUtilities.dp(324.0f), AndroidUtilities.displaySize.x * 0.95f);
                int[] iArr = new int[2];
                view.getLocationInWindow(iArr);
                int width = (view.getWidth() / 2) + iArr[0];
                int clamp = Utilities.clamp(width - (min / 2), AndroidUtilities.displaySize.x - min, 0);
                SelectAnimatedEmojiDialog.SelectAnimatedEmojiDialogWindow[] selectAnimatedEmojiDialogWindowArr = new SelectAnimatedEmojiDialog.SelectAnimatedEmojiDialogWindow[1];
                bb4 bb4Var = new bb4(this, this, getContext(), Math.max(0, width - clamp), getResourceProvider(), selectAnimatedEmojiDialogWindowArr);
                bb4Var.setSelected(lb4.h(UserConfig.getInstance(UserConfig.selectedAccount).getClientUserId()));
                bb4Var.setSaveState(3);
                cb4 cb4Var = new cb4(this, bb4Var);
                this.p = cb4Var;
                selectAnimatedEmojiDialogWindowArr[0] = cb4Var;
                cb4Var.showAsDropDown(view, clamp - iArr[0], (-view.getHeight()) - AndroidUtilities.dp(16.0f), 51);
                selectAnimatedEmojiDialogWindowArr[0].dimBehind();
            }
        } else if (i2 == 2) {
            if (!this.b) {
                this.b = true;
                this.listView.adapter.update(true);
                xa4 xa4Var = new xa4(this, (byte) 7);
                xa4 xa4Var2 = new xa4(this, (byte) 8);
                if (!lb4.j()) {
                    xa4Var2.run("disabled");
                } else {
                    long clientUserId = UserConfig.getInstance(UserConfig.selectedAccount).getClientUserId();
                    Utilities.externalNetworkQueue.postRunnable(new kj(clientUserId, xa4Var2, (byte) 17));
                }
            }
        } else if (i2 == 3) {
            if (!this.c) {
                h();
            }
        } else if (i2 > 10) {
            int i3 = i2 - 10;
            if (!this.e) {
                if (lb4.o() >= i3) {
                    String str = lb4.b.c;
                    if (!TextUtils.isEmpty(str)) {
                        Browser.openUrl(getContext(), str);
                        return;
                    }
                    return;
                }
                this.e = true;
                lb4.d(i3, new xa4(this, (byte) 0), new xa4(this, (byte) 3));
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        ya4 ya4Var = this.r;
        if (ya4Var != null) {
            if (!lb4.d.contains(ya4Var)) {
                lb4.d.add(ya4Var);
            }
        }
        lb4.n(true);
        h();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        lb4.d.remove(this.r);
        cb4 cb4Var = this.p;
        if (cb4Var != null) {
            try {
                cb4Var.dismiss();
            } catch (Throwable unused) {
            }
            this.p = null;
        }
    }

    @Override
    public final boolean onLongClick(UItem uItem, View view, int i, float f2, float f3) {
        return false;
    }

    public final void updateDoneButton() {
        ActionBarMenuItem actionBarMenuItem = this.n;
        if (actionBarMenuItem != null) {
            actionBarMenuItem.setVisibility((!this.f && g()) ? 0 : 8);
        }
    }
}
