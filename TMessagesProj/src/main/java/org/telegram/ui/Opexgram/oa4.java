package org.telegram.ui.Opexgram;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.Cells.NotificationsCheckCell;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalFragment;
import org.telegram.ui.Components.UniversalRecyclerView;

public final class oa4 extends UniversalFragment {
    public static final zy c = new zy((byte) 24);
    public int a = 0;
    public ma4 b;

    @Override // org.telegram.ui.Components.UniversalFragment
    public final View createView(Context context) {
        FrameLayout frameLayout = (FrameLayout) super.createView(context);
        ma4 ma4Var = new ma4(context, ((BaseFragment) this).currentAccount, getResourceProvider());
        this.b = ma4Var;
        frameLayout.addView(ma4Var, LayoutHelper.createFrame(-1, 216, 48));
        this.listView.setSections();
        this.listView.setClipToPadding(true);
        this.listView.setPadding(0, AndroidUtilities.dp(216.0f), 0, 0);
        return frameLayout;
    }

    @Override // org.telegram.ui.Components.UniversalFragment
    public final void fillItems(ArrayList arrayList, UniversalAdapter universalAdapter) {
        final byte b = 1;
        UItem wrapSubtext = UItem.asButtonCheck(1, LocaleController.getString(R.string.OpexgramAvatarShapeEnabled), LocaleController.getString(R.string.OpexgramAvatarShapeEnabledInfo)).wrapSubtext();
        ga4.a();
        UItem checked = wrapSubtext.setChecked(ga4.f);
        zy zyVar = c;
        arrayList.add(checked.onBind(zyVar));
        ga4.a();
        if (!ga4.f) {
            arrayList.add(UItem.asShadow(-1, (CharSequence) null));
            return;
        }
        arrayList.add(UItem.asButtonCheck(4, LocaleController.getString(R.string.OpexgramAvatarShapeEverywhere), LocaleController.getString(R.string.OpexgramAvatarShapeEverywhereInfo)).wrapSubtext().setChecked(ga4.b()).onBind(zyVar));
        arrayList.add(UItem.asShadow(-1, (CharSequence) null));
        x93.s(R.string.OpexgramAvatarShapeKind, arrayList);
        int i = this.a;
        final byte b2 = 0;
        Utilities.Callback callback = new Utilities.Callback(this) { // from class: na4
            public final /* synthetic */ oa4 b;

            {
                this.b = this;
            }

            public final void run(Object obj) {
                byte b3 = b2;
                oa4 oa4Var = this.b;
                Integer num = (Integer) obj;
                switch (b3) {
                    case 0:
                        int intValue = num.intValue();
                        oa4Var.a = intValue;
                        ma4 ma4Var = oa4Var.b;
                        if (ma4Var != null) {
                            ma4Var.setKind(intValue);
                        }
                        UniversalRecyclerView universalRecyclerView = oa4Var.listView;
                        if (universalRecyclerView != null) {
                            universalRecyclerView.adapter.update(false);
                            break;
                        }
                        break;
                    default:
                        ga4.f(oa4Var.a, num.intValue());
                        ma4 ma4Var2 = oa4Var.b;
                        if (ma4Var2 != null) {
                            ma4Var2.b.g(true);
                            ma4Var2.invalidate();
                        }
                        UniversalRecyclerView universalRecyclerView2 = oa4Var.listView;
                        if (universalRecyclerView2 != null) {
                            universalRecyclerView2.adapter.update(false);
                            break;
                        }
                        break;
                }
            }
        };
        int i2 = ja4.a;
        UItem ofFactory = UItem.ofFactory(ja4.class);
        ofFactory.id = 3;
        ofFactory.intValue = i;
        ofFactory.intCallback = callback;
        arrayList.add(ofFactory);
        x93.s(R.string.OpexgramAvatarShapeChoose, arrayList);
        int g = ga4.g(this.a);
        Utilities.Callback callback2 = new Utilities.Callback(this) { // from class: na4
            public final /* synthetic */ oa4 b;

            {
                this.b = this;
            }

            public final void run(Object obj) {
                byte b3 = b;
                oa4 oa4Var = this.b;
                Integer num = (Integer) obj;
                switch (b3) {
                    case 0:
                        int intValue = num.intValue();
                        oa4Var.a = intValue;
                        ma4 ma4Var = oa4Var.b;
                        if (ma4Var != null) {
                            ma4Var.setKind(intValue);
                        }
                        UniversalRecyclerView universalRecyclerView = oa4Var.listView;
                        if (universalRecyclerView != null) {
                            universalRecyclerView.adapter.update(false);
                            break;
                        }
                        break;
                    default:
                        ga4.f(oa4Var.a, num.intValue());
                        ma4 ma4Var2 = oa4Var.b;
                        if (ma4Var2 != null) {
                            ma4Var2.b.g(true);
                            ma4Var2.invalidate();
                        }
                        UniversalRecyclerView universalRecyclerView2 = oa4Var.listView;
                        if (universalRecyclerView2 != null) {
                            universalRecyclerView2.adapter.update(false);
                            break;
                        }
                        break;
                }
            }
        };
        int i3 = da4.a;
        UItem ofFactory2 = UItem.ofFactory(da4.class);
        ofFactory2.id = 2;
        ofFactory2.intValue = g;
        ofFactory2.intCallback = callback2;
        arrayList.add(ofFactory2);
        w80.q(R.string.OpexgramAvatarShapeInfo, arrayList);
    }

    @Override // org.telegram.ui.Components.UniversalFragment
    public final CharSequence getTitle() {
        return LocaleController.getString(R.string.OpexgramAvatarShape);
    }

    @Override // org.telegram.ui.Components.UniversalFragment
    public final void onClick(UItem uItem, View view, int i, float f, float f2) {
        int i2 = uItem.id;
        if (i2 != 1) {
            if (i2 == 4) {
                ga4.e(!ga4.g);
                if (view instanceof NotificationsCheckCell) {
                    ((NotificationsCheckCell) view).setChecked(ga4.b());
                }
                if (getParentLayout() != null) {
                    getParentLayout().rebuildAllFragmentViews(false, false);
                    return;
                }
                return;
            }
            return;
        }
        ga4.a();
        ga4.d(!ga4.f);
        if (view instanceof NotificationsCheckCell) {
            ga4.a();
            ((NotificationsCheckCell) view).setChecked(ga4.f);
        }
        ma4 ma4Var = this.b;
        if (ma4Var != null) {
            ma4Var.b.g(true);
            ma4Var.invalidate();
        }
        UniversalRecyclerView universalRecyclerView = this.listView;
        if (universalRecyclerView != null) {
            universalRecyclerView.adapter.update(true);
        }
        if (getParentLayout() != null) {
            getParentLayout().rebuildAllFragmentViews(false, false);
        }
    }

    @Override // org.telegram.ui.Components.UniversalFragment
    public final boolean onLongClick(UItem uItem, View view, int i, float f, float f2) {
        return false;
    }
}
