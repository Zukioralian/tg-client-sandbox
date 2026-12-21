package org.telegram.ui.Opexgram;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;
import org.telegram.tgnet.ConnectionsManager;

public final class vw2 implements tm3, AdapterView.OnItemClickListener {
    public Context a;
    public LayoutInflater b;
    public zl3 c;
    public ExpandedMenuView d;
    public sm3 e;
    public uw2 f;

    public vw2(ContextWrapper contextWrapper) {
        this.a = contextWrapper;
        this.b = LayoutInflater.from(contextWrapper);
    }

    @Override // tm3
    public final boolean b(fa6 fa6Var) {
        boolean hasVisibleItems = fa6Var.hasVisibleItems();
        Context context = fa6Var.a;
        if (!hasVisibleItems) {
            return false;
        }
        am3 am3Var = new am3();
        am3Var.a = fa6Var;
        i8 i8Var = new i8(context, (byte) 0);
        v7 v7Var = (v7) i8Var.c;
        vw2 vw2Var = new vw2(v7Var.a);
        am3Var.c = vw2Var;
        vw2Var.e = am3Var;
        fa6Var.b(vw2Var, context);
        vw2 vw2Var2 = am3Var.c;
        uw2 uw2Var = vw2Var2.f;
        if (uw2Var == null) {
            uw2Var = new uw2(vw2Var2);
            vw2Var2.f = uw2Var;
        }
        v7Var.i = uw2Var;
        v7Var.j = am3Var;
        View view = fa6Var.o;
        if (view != null) {
            v7Var.e = view;
        } else {
            v7Var.c = fa6Var.n;
            v7Var.d = fa6Var.m;
        }
        v7Var.h = am3Var;
        j8 d = i8Var.d();
        am3Var.b = d;
        d.setOnDismissListener(am3Var);
        WindowManager.LayoutParams attributes = am3Var.b.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= ConnectionsManager.RequestFlagSmallDownload;
        am3Var.b.show();
        sm3 sm3Var = this.e;
        if (sm3Var == null) {
            return true;
        }
        sm3Var.K(fa6Var);
        return true;
    }

    @Override // tm3
    public final void c(zl3 zl3Var, boolean z) {
        sm3 sm3Var = this.e;
        if (sm3Var != null) {
            sm3Var.c(zl3Var, z);
        }
    }

    @Override // tm3
    public final boolean d() {
        return false;
    }

    @Override // tm3
    public final boolean f(em3 em3Var) {
        return false;
    }

    @Override // tm3
    public final void g(sm3 sm3Var) {
        throw null;
    }

    @Override // tm3
    public final boolean h(em3 em3Var) {
        return false;
    }

    @Override // tm3
    public final void i() {
        uw2 uw2Var = this.f;
        if (uw2Var != null) {
            uw2Var.notifyDataSetChanged();
        }
    }

    @Override // tm3
    public final void j(Context context, zl3 zl3Var) {
        if (this.a != null) {
            this.a = context;
            if (this.b == null) {
                this.b = LayoutInflater.from(context);
            }
        }
        this.c = zl3Var;
        uw2 uw2Var = this.f;
        if (uw2Var != null) {
            uw2Var.notifyDataSetChanged();
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        this.c.q(this.f.getItem(i), this, 0);
    }
}
