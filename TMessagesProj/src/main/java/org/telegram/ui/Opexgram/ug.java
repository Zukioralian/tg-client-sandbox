package org.telegram.ui.Opexgram;
import androidx.appcompat.app.AlertController;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.widget.ListAdapter;
import androidx.appcompat.app.AlertController.RecycleListView;

public final class ug implements ah, DialogInterface.OnClickListener {
    public j8 a;
    public vg b;
    public CharSequence c;
    public final /* synthetic */ bh d;

    public ug(bh bhVar) {
        this.d = bhVar;
    }

    @Override // ah
    public final boolean a() {
        j8 j8Var = this.a;
        if (j8Var != null) {
            return j8Var.isShowing();
        }
        return false;
    }

    @Override // ah
    public final int b() {
        return 0;
    }

    @Override // ah
    public final void c(int i) {
        Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
    }

    @Override // ah
    public final CharSequence d() {
        return this.c;
    }

    @Override // ah
    public final void dismiss() {
        j8 j8Var = this.a;
        if (j8Var != null) {
            j8Var.dismiss();
            this.a = null;
        }
    }

    @Override // ah
    public final Drawable f() {
        return null;
    }

    @Override // ah
    public final void h(CharSequence charSequence) {
        this.c = charSequence;
    }

    @Override // ah
    public final void i(Drawable drawable) {
        Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
    }

    @Override // ah
    public final void j(int i) {
        Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
    }

    @Override // ah
    public final void l(int i) {
        Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
    }

    @Override // ah
    public final void m(int i, int i2) {
        if (this.b == null) {
            return;
        }
        bh bhVar = this.d;
        i8 i8Var = new i8(bhVar.getPopupContext(), (byte) 0);
        v7 v7Var = (v7) i8Var.c;
        CharSequence charSequence = this.c;
        if (charSequence != null) {
            v7Var.d = charSequence;
        }
        vg vgVar = this.b;
        int selectedItemPosition = bhVar.getSelectedItemPosition();
        v7Var.i = vgVar;
        v7Var.j = this;
        v7Var.m = selectedItemPosition;
        v7Var.l = true;
        j8 d = i8Var.d();
        this.a = d;
        AlertController.RecycleListView alertController$RecycleListView = d.e.e;
        sg.d(alertController$RecycleListView, i);
        sg.c(alertController$RecycleListView, i2);
        this.a.show();
    }

    @Override // ah
    public final int n() {
        return 0;
    }

    @Override // ah
    public final void o(ListAdapter listAdapter) {
        this.b = (vg) listAdapter;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        bh bhVar = this.d;
        bhVar.setSelection(i);
        if (bhVar.getOnItemClickListener() != null) {
            bhVar.performItemClick(null, i, this.b.getItemId(i));
        }
        dismiss();
    }
}
