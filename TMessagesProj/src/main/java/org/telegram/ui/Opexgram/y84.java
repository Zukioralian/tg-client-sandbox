package org.telegram.ui.Opexgram;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.BottomSheet;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.BottomSheetWithRecyclerListView;
import org.telegram.ui.Components.CubicBezierInterpolator;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Stories.recorder.ButtonWithCounterView;

public abstract class y84 extends BottomSheetWithRecyclerListView {
    public final BaseFragment a;
    public final y74 b;
    public UniversalAdapter c;
    public final FrameLayout d;
    public final View e;
    public Boolean f;
    public int h;
    public boolean l;
    public eh4 n;

    /* JADX WARN: Multi-variable type inference failed */
    public y84(BaseFragment baseFragment, boolean z) {
        super(baseFragment.getContext(), baseFragment, z, false, false, baseFragment.getResourceProvider());
        this.a = baseFragment;
        this.topPadding = 0.35f;
        fixNavigationBar();
        Context context = getContext();
        this.b = new y74(context, ((BottomSheet) this).resourcesProvider);
        RecyclerView recyclerView = this.recyclerListView;
        int i = ((BottomSheet) this).backgroundPaddingLeft;
        recyclerView.setPadding(i, 0, i, 0);
        this.recyclerListView.setOnItemClickListener(new rq2(this, (byte) 6));
        this.recyclerListView.addOnScrollListener(new h73(this, (byte) 1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        frameLayout.setBackgroundColor(getThemedColor(Theme.key_dialogBackground));
        View view = new View(context);
        this.e = view;
        view.setBackgroundColor(getThemedColor(Theme.key_dialogShadowLine));
        view.setAlpha(0.0f);
        frameLayout.addView(view, LayoutHelper.createFrame(-1.0f, AndroidUtilities.getShadowHeight() / AndroidUtilities.dpf2(1.0f), 55));
        frameLayout.addOnLayoutChangeListener(new ne0(this, (byte) 8));
        FrameLayout.LayoutParams createFrame = LayoutHelper.createFrame(-1, -2, 87);
        int i2 = createFrame.leftMargin;
        int i3 = ((BottomSheet) this).backgroundPaddingLeft;
        createFrame.leftMargin = i2 + i3;
        createFrame.rightMargin += i3;
        ((BottomSheet) this).containerView.addView(frameLayout, createFrame);
        setOnHideListener(new b8(this, (byte) 17));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.ui.Components.BottomSheetWithRecyclerListView
    public final RecyclerListView.SelectionAdapter createAdapter(RecyclerListView recyclerListView) {
        UniversalAdapter universalAdapter = new UniversalAdapter(recyclerListView, getContext(), ((BottomSheet) this).currentAccount, 0, true, new be2(this, (byte) 14), ((BottomSheet) this).resourcesProvider);
        this.c = universalAdapter;
        return universalAdapter;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l0() {
        View buttonWithCounterView = new ButtonWithCounterView(getContext(), ((BottomSheet) this).resourcesProvider);
        buttonWithCounterView.setText(LocaleController.getString(R.string.Close), false);
        buttonWithCounterView.setOnClickListener(new d44(this, (byte) 3));
        this.d.addView(buttonWithCounterView, LayoutHelper.createFrame(-1, 48.0f, 87, 16.0f, 16.0f, 16.0f, 16.0f));
    }

    public abstract void m0(ArrayList arrayList);

    public abstract void n0();

    public final void p0(boolean z) {
        UniversalAdapter universalAdapter;
        if (!this.l || (universalAdapter = this.c) == null) {
            return;
        }
        universalAdapter.update(z);
        final byte b = 1;
        this.recyclerListView.post(new Runnable(this) { // from class: x84
            public final /* synthetic */ y84 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                y84 y84Var = this.b;
                switch (b2) {
                    case 0:
                        y84Var.p0(false);
                        break;
                    default:
                        y84Var.s0();
                        break;
                }
            }
        });
    }

    public final void q0() {
        RecyclerView.Adapter adapter = this.recyclerListView.getAdapter();
        if (adapter == null || adapter.getItemCount() <= 0) {
            return;
        }
        this.recyclerListView.smoothScrollToPosition(adapter.getItemCount() - 1);
    }

    public final void r0(int i, View view) {
        eh4 eh4Var = this.n;
        if (eh4Var == null) {
            return;
        }
        if (view == null) {
            eh4Var.c(false);
        } else {
            eh4Var.b(i, view);
        }
        this.n = null;
    }

    public final void s0() {
        boolean canScrollVertically = this.recyclerListView.canScrollVertically(1);
        Boolean bool = this.f;
        if (bool == null || bool.booleanValue() != canScrollVertically) {
            this.f = Boolean.valueOf(canScrollVertically);
            View view = this.e;
            view.animate().cancel();
            x93.y(view.animate().alpha(canScrollVertically ? 1.0f : 0.0f), CubicBezierInterpolator.EASE_OUT_QUINT, 320L);
        }
    }

    public void o0(UItem uItem) {
    }
}
