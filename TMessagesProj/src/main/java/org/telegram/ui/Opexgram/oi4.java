package org.telegram.ui.Opexgram;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.INavigationLayout;
import org.telegram.ui.Cells.TextCheckCell;
import org.telegram.ui.Components.BulletinFactory;
import org.telegram.ui.Components.CubicBezierInterpolator;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalFragment;

import java.util.ArrayList;
import java.util.Arrays;

public final class oi4 extends UniversalFragment implements NotificationCenter.NotificationCenterDelegate {
    public mi4 a;

    @Override
    public final View createView(Context context) {
        FrameLayout frameLayout = (FrameLayout) super.createView(context);
        this.listView.setSections();
        mi4 preview = new mi4(context, this.currentAccount, getResourceProvider());
        this.a = preview;
        frameLayout.addView(preview, LayoutHelper.createFrame(LayoutHelper.MATCH_PARENT, 104, 48));
        this.listView.setClipToPadding(true);
        this.listView.setPadding(0, AndroidUtilities.dp(104.0f), 0, 0);
        this.listView.listenReorder(new be2(this, (byte) 15));
        this.listView.allowReorder(true);
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int id, int account, Object... args) {
        if (this.listView != null) {
            this.listView.adapter.update(true);
        }
        if (this.a != null) {
            this.a.e(false);
        }
    }

    public final void f() {
        mi4 preview = this.a;
        if (preview != null) {
            int width = preview.getMeasuredWidth();
            int height = preview.getMeasuredHeight();
            if (preview.r != null) {
                preview.r.cancel();
            }
            if (width > 0 && height > 0) {
                if (preview.p == null) {
                    try {
                        preview.p = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                    } catch (Throwable ignored) {
                    }
                }
                if (preview.p != null) {
                    Canvas canvas = new Canvas(preview.p);
                    canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                    preview.t = true;
                    try {
                        preview.draw(canvas);
                    } catch (Throwable th) {
                        if (preview.p != null) {
                            preview.p.recycle();
                            preview.p = null;
                        }
                    } finally {
                        preview.t = false;
                    }
                }
            } else if (preview.p != null) {
                preview.p.recycle();
                preview.p = null;
            }
            preview.a();
            preview.e(true);
            if (preview.p != null) {
                preview.s = 1.0f;
                preview.c();
                preview.r = ValueAnimator.ofFloat(1.0f, 0.0f);
                preview.r.setDuration(260L);
                preview.r.setInterpolator(CubicBezierInterpolator.DEFAULT);
                preview.r.addUpdateListener(new xm2(preview, (byte) 11));
                preview.r.addListener(new c5(preview, (byte) 2));
                preview.r.start();
            }
        }
        if (this.listView != null) {
            this.listView.adapter.update(true);
        }
        NotificationCenter.getGlobalInstance().postNotificationName(NotificationCenter.mainTabsAppearanceChanged);
        INavigationLayout parentLayout = getParentLayout();
        if (parentLayout != null) {
            parentLayout.rebuildAllFragmentViews(false, false);
        }
    }

    @Override
    public final void fillItems(ArrayList<UItem> items, UniversalAdapter adapter) {
        items.add(ii4.a(
                2,
                LocaleController.getString(R.string.OpexgramMainTabsStyle),
                new String[]{
                        LocaleController.getString(R.string.OpexgramMainTabsStyleGlass),
                        LocaleController.getString(R.string.OpexgramMainTabsStyleBar),
                        LocaleController.getString(R.string.OpexgramMainTabsStyleFloating)
                },
                g73.g(),
                new ni4(this, (byte) 0)
        ));
        if (!g73.c()) {
            int radius = of4.h(28, 0, 28, -0x7f4878721628L);
            items.add(bo4.a(
                    1,
                    LocaleController.getString(R.string.OpexgramMainTabsRadius),
                    0,
                    28,
                    1,
                    radius,
                    radius != 28,
                    new m7((byte) 19),
                    new ni4(this, (byte) 1),
                    new e74(this, (byte) 14)
            ));
        }
        x93.r(R.string.OpexgramMainTabsStyleInfo, -1, items);
        items.add(UItem.asHeader(LocaleController.getString(R.string.OpexgramMainTabsHeader)));
        adapter.reorderSectionStart();
        int[] tabs = li4.c();
        for (int tab : tabs) {
            if (li4.a(this.currentAccount, tab)) {
                int itemId = tab + 100;
                int titleRes;
                if (tab == 1) {
                    titleRes = R.string.MainTabsContacts;
                } else if (tab == 2) {
                    titleRes = R.string.MainTabsCalls;
                } else if (tab == 3) {
                    titleRes = R.string.Settings;
                } else if (tab == 4) {
                    titleRes = R.string.MainTabsProfile;
                } else if (tab == 5) {
                    titleRes = R.string.NewsTitle;
                } else {
                    titleRes = R.string.MainTabsChats;
                }
                String title = LocaleController.getString(titleRes);
                int iconRes;
                if (tab == 1) {
                    iconRes = R.drawable.msg_contacts;
                } else if (tab == 2) {
                    iconRes = R.drawable.msg_calls;
                } else if (tab == 3) {
                    iconRes = R.drawable.msg_settings;
                } else if (tab == 4) {
                    iconRes = R.drawable.msg_openprofile;
                } else if (tab == 5) {
                    iconRes = R.drawable.tabs_news_24;
                } else {
                    iconRes = R.drawable.msg_msgbubble3;
                }
                items.add(pj4.a(itemId, title, iconRes, 0, 0, li4.b(this.currentAccount, tab)));
            }
        }
        adapter.reorderSectionEnd();
        items.add(UItem.asShadow(LocaleController.getString(R.string.OpexgramMainTabsInfo)));
        if (g73.e()) {
            x93.s(R.string.OpexgramMainTabsFab, items);
            items.add(UItem.asCheck(3, LocaleController.getString(R.string.OpexgramMainTabsFabInline))
                    .setChecked(uf4.i(li7.a(-142311467128360L), true)));
            items.add(UItem.asCheck(4, LocaleController.getString(R.string.OpexgramMainTabsFabShaped))
                    .setChecked(uf4.i(li7.a(-142491855754792L), true)));
            if (uf4.i(li7.a(-142491855754792L), true)) {
                int p = uf4.p();
                UItem fabItem = UItem.ofFactory(da4.class);
                fabItem.id = 5;
                fabItem.intValue = p;
                fabItem.intCallback = new ni4(this, (byte) 2);
                items.add(fabItem);
            }
            x93.r(R.string.OpexgramMainTabsFabInfo, -2, items);
        }
    }

    public final void g(ArrayList<UItem> items) {
        ArrayList<Integer> order = new ArrayList<>(items.size());
        for (int i = 0; i < items.size(); i++) {
            int tab = items.get(i).id - 100;
            if (tab >= 0 && tab < 6) {
                order.add(tab);
            }
        }
        if (order.isEmpty()) {
            return;
        }
        synchronized (li4.class) {
            int[] current = li4.c();
            int[] next = current.clone();
            int idx = 0;
            for (int i = 0; i < current.length; i++) {
                if (order.contains(current[i])) {
                    next[i] = order.get(idx++);
                }
            }
            int[] updated = (idx == order.size()) ? next : current;
            if (!Arrays.equals(updated, li4.c())) {
                li4.c = updated;
                try {
                    StringBuilder sb = new StringBuilder();
                    for (int val : updated) {
                        if (sb.length() > 0) {
                            sb.append(li7.a(-167638889272872L));
                        }
                        sb.append(val);
                    }
                    li4.e().edit().putString(li7.a(-167647479207464L), sb.toString()).apply();
                } catch (Throwable ignored) {
                }
            }
        }
        if (this.a != null) {
            this.a.e(true);
        }
        NotificationCenter.getInstance(this.currentAccount).postNotificationName(NotificationCenter.callTabsVisibleToggled);
    }

    @Override
    public final CharSequence getTitle() {
        return LocaleController.getString(R.string.OpexgramMainTabs);
    }

    @Override
    public final void onClick(UItem item, View view, int position, float x, float y) {
        int id = item.id;
        if (id == 3) {
            uf4.y(li7.a(-142401661441576L), !uf4.i(li7.a(-142311467128360L), true));
            uf4.e();
            if (view instanceof TextCheckCell) {
                ((TextCheckCell) view).setChecked(uf4.i(li7.a(-142311467128360L), true));
            }
            f();
            return;
        }
        if (id == 4) {
            uf4.y(li7.a(-142582050068008L), !uf4.i(li7.a(-142491855754792L), true));
            uf4.e();
            if (view instanceof TextCheckCell) {
                ((TextCheckCell) view).setChecked(uf4.i(li7.a(-142491855754792L), true));
            }
            f();
            return;
        }
        int tab = id - 100;
        if (tab >= 0 && tab < 6 && li4.a(this.currentAccount, tab)) {
            boolean wasShown = li4.b(this.currentAccount, tab);
            boolean nextShown = !wasShown;
            if (wasShown) {
                boolean canHide;
                if (tab == 0) {
                    canHide = false;
                } else if (tab == 3) {
                    canHide = li4.b(this.currentAccount, 4);
                } else if (tab == 4) {
                    canHide = li4.b(this.currentAccount, 3);
                } else {
                    canHide = true;
                }
                if (!canHide) {
                    BulletinFactory factory = BulletinFactory.of(this);
                    int msgRes = (tab == 0) ? R.string.OpexgramMainTabsRequired : R.string.OpexgramMainTabsLastEntry;
                    x93.t(msgRes, factory, R.raw.chats_infotip);
                    return;
                }
            }
            li4.g(this.currentAccount, tab, nextShown);
            item.checked = nextShown;
            if (view instanceof qj4) {
                ((qj4) view).setChecked(nextShown);
            }
            if (this.a != null) {
                this.a.e(true);
            }
            BulletinFactory factory = BulletinFactory.of(this);
            if (!wasShown) {
                x93.t(R.string.OpexgramMainTabsShown, factory, R.raw.contact_check);
            } else {
                x93.t(R.string.OpexgramMainTabsHidden, factory, R.raw.chats_infotip);
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        if (!super.onFragmentCreate()) {
            return false;
        }
        getNotificationCenter().addObserver(this, NotificationCenter.appConfigUpdated);
        getNotificationCenter().addObserver(this, NotificationCenter.currentUserPremiumStatusChanged);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().removeObserver(this, NotificationCenter.appConfigUpdated);
        getNotificationCenter().removeObserver(this, NotificationCenter.currentUserPremiumStatusChanged);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean onLongClick(UItem item, View view, int position, float x, float y) {
        if (item.id == 1) {
            if (of4.h(28, 0, 28, -139949235115560L) != 28) {
                uf4.z(uf4.b(28, 0, 28), li7.a(-140022249559592L));
                uf4.e();
                if (this.a != null) {
                    this.a.a();
                }
                NotificationCenter.getGlobalInstance().postNotificationName(NotificationCenter.mainTabsAppearanceChanged);
                this.listView.adapter.update(true);
                return true;
            }
        }
        return false;
    }

    @Override
    public final void onResume() {
        super.onResume();
        if (this.listView != null) {
            this.listView.adapter.update(true);
        }
        if (this.a != null) {
            this.a.e(false);
        }
    }
}
