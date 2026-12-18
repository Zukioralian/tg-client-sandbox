package org.telegram.ui.Opexgram;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.INavigationLayout;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalFragment;

import java.util.ArrayList;

public final class eo4 extends UniversalFragment {

    public static void g(View view) {
        view.invalidate();
        if (view instanceof ViewGroup) {
            ViewGroup group = (ViewGroup) view;
            for (int i = 0; i < group.getChildCount(); i++) {
                g(group.getChildAt(i));
            }
        }
    }

    @Override
    public View createView(Context context) {
        View view = super.createView(context);
        listView.setSections();
        return view;
    }

    public final void f() {
        uf4.e();
        if (listView != null) {
            listView.adapter.update(true);
            h(true);
        }
        INavigationLayout layout = getParentLayout();
        if (layout != null) {
            layout.rebuildAllFragmentViews(false, false);
        }
    }

    @Override
    protected void fillItems(ArrayList<UItem> items, UniversalAdapter adapter) {
        int style = uf4.M();
        items.add(UItem.asHeader(LocaleController.getString(R.string.OpexgramSliderStyle)));

        UItem styleItem = UItem.ofFactory(fo4.class);
        styleItem.id = 7;
        styleItem.intValue = style;
        styleItem.intCallback = val -> {
            uf4.D(val);
            f();
        };
        items.add(styleItem);

        items.add(UItem.asShadow(-2, LocaleController.getString(R.string.OpexgramSliderStyleInfo)));
        items.add(UItem.asHeader(LocaleController.getString(R.string.OpexgramSliderSizes)));

        items.add(j(1, R.string.OpexgramSliderTrackHeight, 2, 20, uf4.N(), g73.a[style],
                v -> v + " dp", uf4::C, true));
        items.add(j(2, R.string.OpexgramSliderHandleHeight, 12, 44, uf4.H(uf4.M()), g73.b[style],
                v -> v + " dp", uf4::B, true));
        items.add(j(3, R.string.OpexgramSliderHandleWidth, 2, 12, uf4.I(), g73.c[style],
                v -> v + " dp", uf4::A, false));
        items.add(j(4, R.string.OpexgramSliderGap, 0, 12, uf4.G(uf4.M()), g73.d[style],
                v -> v + " dp", uf4::z, false));
        items.add(j(5, R.string.OpexgramSliderStop, 0, 8, uf4.L(uf4.M()), g73.e[style],
                v -> v == 0 ? LocaleController.getString(R.string.Off) : v + " dp", uf4::E, false));

        items.add(UItem.asShadow(-1, LocaleController.getString(R.string.OpexgramSlidersInfo)));

        if (uf4.K()) {
            items.add(UItem.asButton(6, R.drawable.msg_reset, LocaleController.getString(R.string.OpexgramSlidersReset)).red());
            items.add(UItem.asShadow(null));
        }
    }

    @Override
    protected CharSequence getTitle() {
        return LocaleController.getString(R.string.OpexgramSliders);
    }

    public final void h(boolean requestLayout) {
        if (listView != null) {
            for (int i = 0; i < listView.getChildCount(); i++) {
                View child = listView.getChildAt(i);
                if (requestLayout) {
                    child.requestLayout();
                }
                g(child);
            }
        }
    }

    public final boolean i(Runnable runnable, boolean changed) {
        if (!changed) {
            return false;
        }
        runnable.run();
        f();
        return true;
    }

    public final UItem j(int id, int titleRes, int min, int max, int value, int defValue,
                           Utilities.CallbackReturn<Integer, CharSequence> formatter,
                           Utilities.Callback<Integer> setter, boolean requestLayout) {
        String title = LocaleController.getString(titleRes);
        boolean modified = value != defValue;
        return bo4.a(id, title, min, max, value, modified, formatter, v -> {
            setter.run(v);
            uf4.e();
            h(requestLayout);
        }, () -> {
            if (listView != null) {
                listView.adapter.update(true);
            }
            INavigationLayout layout = getParentLayout();
            if (layout != null) {
                layout.rebuildAllFragmentViews(false, false);
            }
        });
    }

    @Override
    protected void onClick(UItem item, View view, int position, float x, float y) {
        if (item.id != 6) {
            return;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext(), getResourceProvider());
        builder.setTitle(LocaleController.getString(R.string.OpexgramSlidersResetTitle));
        builder.setMessage(LocaleController.getString(R.string.OpexgramSlidersResetMessage));
        builder.setNegativeButton(LocaleController.getString(R.string.Cancel), null);
        builder.setPositiveButton(LocaleController.getString(R.string.Reset), (dialog, which) -> {
            uf4.x();
            f();
        });
        builder.makeRed(-1);
        builder.show();
    }

    @Override
    protected boolean onLongClick(UItem item, View view, int position, float x, float y) {
        int style = uf4.M();
        switch (item.id) {
            case 1:
                return i(() -> uf4.C(g73.a[style]), uf4.N() != g73.a[style]);
            case 2:
                return i(() -> uf4.B(g73.b[style]), uf4.H(uf4.M()) != g73.b[style]);
            case 3:
                return i(() -> uf4.A(g73.c[style]), uf4.I() != g73.c[style]);
            case 4:
                return i(() -> uf4.z(g73.d[style]), uf4.G(uf4.M()) != g73.d[style]);
            case 5:
                return i(() -> uf4.E(g73.e[style]), uf4.L(uf4.M()) != g73.e[style]);
            default:
                return false;
        }
    }
}
