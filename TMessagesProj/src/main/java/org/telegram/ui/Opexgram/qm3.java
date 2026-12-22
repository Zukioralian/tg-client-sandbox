package org.telegram.ui.Opexgram;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;

public final class qm3 extends pl1 {
    public final byte t;
    public final byte v;
    public dm3 w;
    public em3 x;

    public qm3(Context context, boolean z) {
        super(context, z);
        if (1 == pm3.a(context.getResources().getConfiguration())) {
            this.t = (byte) 21;
            this.v = (byte) 22;
        } else {
            this.t = (byte) 22;
            this.v = (byte) 21;
        }
    }

    @Override // pl1, android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        wl3 wl3Var;
        int i;
        int pointToPosition;
        int i2;
        if (this.w != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                i = headerViewListAdapter.getHeadersCount();
                wl3Var = (wl3) headerViewListAdapter.getWrappedAdapter();
            } else {
                wl3Var = (wl3) adapter;
                i = 0;
            }
            em3 item = (motionEvent.getAction() == 10 || (pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i2 = pointToPosition - i) < 0 || i2 >= wl3Var.getCount()) ? null : wl3Var.getItem(i2);
            em3 em3Var = this.x;
            if (em3Var != item) {
                zl3 zl3Var = wl3Var.a;
                if (em3Var != null) {
                    this.w.g(zl3Var, em3Var);
                }
                this.x = item;
                if (item != null) {
                    this.w.k(zl3Var, item);
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
        if (listMenuItemView != null) {
            if (i == this.t) {
                if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                    performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
                }
                return true;
            }
            if (i == this.v) {
                setSelection(-1);
                ListAdapter adapter = getAdapter();
                (adapter instanceof HeaderViewListAdapter ? (wl3) ((HeaderViewListAdapter) adapter).getWrappedAdapter() : (wl3) adapter).a.c(false);
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    public void setHoverListener(dm3 dm3Var) {
        this.w = dm3Var;
    }

    @Override // pl1, android.widget.AbsListView
    public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}
