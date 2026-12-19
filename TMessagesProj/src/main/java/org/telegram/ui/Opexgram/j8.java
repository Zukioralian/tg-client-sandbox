package org.telegram.ui.Opexgram;
import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import androidx.core.widget.NestedScrollView;
import java.util.WeakHashMap;
import org.telegram.tgnet.ConnectionsManager;

public class j8 extends zf implements DialogInterface {
    public final y7 e;

    public j8(ContextThemeWrapper contextThemeWrapper, int i) {
        super(contextThemeWrapper, e(contextThemeWrapper, i));
        this.e = new y7(getContext(), this, getWindow());
    }

    public static int e(Context context, int i) {
        if (((i >>> 24) & 255) >= 1) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(2130968615, typedValue, true);
        return typedValue.resourceId;
    }

    @Override // zf, hy0, android.app.Dialog
    public void onCreate(Bundle bundle) {
        char c;
        ListAdapter listAdapter;
        View findViewById;
        super.onCreate(bundle);
        y7 y7Var = this.e;
        y7Var.b.setContentView(y7Var.u);
        Context context = y7Var.a;
        Window window = y7Var.c;
        View findViewById2 = window.findViewById(2131296592);
        View findViewById3 = findViewById2.findViewById(2131296723);
        View findViewById4 = findViewById2.findViewById(2131296404);
        View findViewById5 = findViewById2.findViewById(2131296355);
        ViewGroup viewGroup = (ViewGroup) findViewById2.findViewById(2131296408);
        View view = y7Var.f;
        if (view == null) {
            view = null;
        }
        boolean z = view != null;
        if (!z || !y7.a(view)) {
            window.setFlags(ConnectionsManager.RequestFlagSmallDownload, ConnectionsManager.RequestFlagSmallDownload);
        }
        if (z) {
            FrameLayout frameLayout = (FrameLayout) window.findViewById(2131296407);
            frameLayout.addView(view, new ViewGroup.LayoutParams(-1, -1));
            if (y7Var.g) {
                frameLayout.setPadding(0, 0, 0, 0);
            }
            if (y7Var.e != null) {
                ((LinearLayout.LayoutParams) ((dv2) viewGroup.getLayoutParams())).weight = 0.0f;
            }
        } else {
            viewGroup.setVisibility(8);
        }
        View findViewById6 = viewGroup.findViewById(2131296723);
        View findViewById7 = viewGroup.findViewById(2131296404);
        View findViewById8 = viewGroup.findViewById(2131296355);
        ViewGroup b = y7.b(findViewById6, findViewById3);
        ViewGroup b2 = y7.b(findViewById7, findViewById4);
        ViewGroup b3 = y7.b(findViewById8, findViewById5);
        NestedScrollView nestedScrollView = (NestedScrollView) window.findViewById(2131296632);
        y7Var.m = nestedScrollView;
        nestedScrollView.setFocusable(false);
        y7Var.m.setNestedScrollingEnabled(false);
        TextView textView = (TextView) b2.findViewById(R.id.message);
        y7Var.q = textView;
        if (textView != null) {
            textView.setVisibility(8);
            y7Var.m.removeView(y7Var.q);
            if (y7Var.e != null) {
                ViewGroup viewGroup2 = (ViewGroup) y7Var.m.getParent();
                int indexOfChild = viewGroup2.indexOfChild(y7Var.m);
                viewGroup2.removeViewAt(indexOfChild);
                viewGroup2.addView(y7Var.e, indexOfChild, new ViewGroup.LayoutParams(-1, -1));
            } else {
                b2.setVisibility(8);
            }
        }
        Button button = (Button) b3.findViewById(R.id.button1);
        y7Var.h = button;
        j4 j4Var = y7Var.A;
        button.setOnClickListener(j4Var);
        y7Var.h.setVisibility(8);
        Button button2 = (Button) b3.findViewById(R.id.button2);
        y7Var.i = button2;
        button2.setOnClickListener(j4Var);
        boolean isEmpty = TextUtils.isEmpty(y7Var.j);
        Button button3 = y7Var.i;
        if (isEmpty) {
            button3.setVisibility(8);
            c = 0;
        } else {
            button3.setText(y7Var.j);
            y7Var.i.setVisibility(0);
            c = 2;
        }
        Button button4 = (Button) b3.findViewById(R.id.button3);
        y7Var.l = button4;
        button4.setOnClickListener(j4Var);
        y7Var.l.setVisibility(8);
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(2130968613, typedValue, true);
        if (typedValue.data != 0) {
            if (c == 1) {
                Button button5 = y7Var.h;
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button5.getLayoutParams();
                layoutParams.gravity = 1;
                layoutParams.weight = 0.5f;
                button5.setLayoutParams(layoutParams);
            } else if (c == 2) {
                Button button6 = y7Var.i;
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) button6.getLayoutParams();
                layoutParams2.gravity = 1;
                layoutParams2.weight = 0.5f;
                button6.setLayoutParams(layoutParams2);
            }
        }
        if (c == 0) {
            b3.setVisibility(8);
        }
        if (y7Var.r != null) {
            b.addView(y7Var.r, 0, new ViewGroup.LayoutParams(-1, -2));
            window.findViewById(2131296717).setVisibility(8);
        } else {
            y7Var.o = (ImageView) window.findViewById(R.id.icon);
            if (TextUtils.isEmpty(y7Var.d) || !y7Var.y) {
                window.findViewById(2131296717).setVisibility(8);
                y7Var.o.setVisibility(8);
                b.setVisibility(8);
            } else {
                TextView textView2 = (TextView) window.findViewById(2131296334);
                y7Var.p = textView2;
                textView2.setText(y7Var.d);
                Drawable drawable = y7Var.n;
                if (drawable != null) {
                    y7Var.o.setImageDrawable(drawable);
                } else {
                    y7Var.p.setPadding(y7Var.o.getPaddingLeft(), y7Var.o.getPaddingTop(), y7Var.o.getPaddingRight(), y7Var.o.getPaddingBottom());
                    y7Var.o.setVisibility(8);
                }
            }
        }
        boolean z2 = viewGroup.getVisibility() != 8;
        int i = (b == null || b.getVisibility() == 8) ? 0 : 1;
        boolean z3 = b3.getVisibility() != 8;
        if (!z3 && (findViewById = b2.findViewById(2131296705)) != null) {
            findViewById.setVisibility(0);
        }
        if (i != 0) {
            NestedScrollView nestedScrollView2 = y7Var.m;
            if (nestedScrollView2 != null) {
                nestedScrollView2.setClipToPadding(true);
            }
            View findViewById9 = y7Var.e != null ? b.findViewById(2131296716) : null;
            if (findViewById9 != null) {
                findViewById9.setVisibility(0);
            }
        } else {
            View findViewById10 = b2.findViewById(2131296706);
            if (findViewById10 != null) {
                findViewById10.setVisibility(0);
            }
        }
        AlertController$RecycleListView alertController$RecycleListView = y7Var.e;
        if (alertController$RecycleListView != null) {
            alertController$RecycleListView.getClass();
            if (!z3 || i == 0) {
                alertController$RecycleListView.setPadding(alertController$RecycleListView.getPaddingLeft(), i != 0 ? alertController$RecycleListView.getPaddingTop() : alertController$RecycleListView.a, alertController$RecycleListView.getPaddingRight(), z3 ? alertController$RecycleListView.getPaddingBottom() : alertController$RecycleListView.b);
            }
        }
        if (!z2) {
            View view2 = y7Var.e;
            if (view2 == null) {
                view2 = y7Var.m;
            }
            if (view2 != null) {
                int i2 = z3 ? 2 : 0;
                View findViewById11 = window.findViewById(2131296631);
                View findViewById12 = window.findViewById(2131296630);
                WeakHashMap weakHashMap = mw6.a;
                fw6.b(view2, i | i2, 3);
                if (findViewById11 != null) {
                    b2.removeView(findViewById11);
                }
                if (findViewById12 != null) {
                    b2.removeView(findViewById12);
                }
            }
        }
        AlertController$RecycleListView alertController$RecycleListView2 = y7Var.e;
        if (alertController$RecycleListView2 == null || (listAdapter = y7Var.s) == null) {
            return;
        }
        alertController$RecycleListView2.setAdapter(listAdapter);
        int i3 = y7Var.t;
        if (i3 > -1) {
            alertController$RecycleListView2.setItemChecked(i3, true);
            alertController$RecycleListView2.setSelection(i3);
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.e.m;
        if (nestedScrollView == null || !nestedScrollView.executeKeyEvent(keyEvent)) {
            return super.onKeyDown(i, keyEvent);
        }
        return true;
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.e.m;
        if (nestedScrollView == null || !nestedScrollView.executeKeyEvent(keyEvent)) {
            return super.onKeyUp(i, keyEvent);
        }
        return true;
    }

    @Override // zf, android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        y7 y7Var = this.e;
        y7Var.d = charSequence;
        TextView textView = y7Var.p;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }
}
