package org.telegram.ui.Opexgram;
import android.view.View;
import androidx.appcompat.view.menu.ActionMenuItemView;

public final class m5 extends c12 {
    public final /* synthetic */ byte p = 0;
    public final /* synthetic */ View r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m5(ActionMenuItemView actionMenuItemView) {
        super(actionMenuItemView);
        this.r = actionMenuItemView;
    }

    @Override // c12
    public final xu5 b() {
        o5 o5Var;
        byte b = this.p;
        View view = this.r;
        switch (b) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                o5 o5Var2 = ((q5) view).d.E;
                if (o5Var2 != null) {
                    return o5Var2.a();
                }
                return null;
        }
    }

    @Override // c12
    public final boolean c() {
        xu5 b;
        byte b2 = this.p;
        View view = this.r;
        switch (b2) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                ((q5) view).d.l();
                break;
        }
        return true;
    }

    @Override // c12
    public final boolean d() {
        switch (this.p) {
            case 1:
                r5 r5Var = ((q5) this.r).d;
                if (r5Var.G != null) {
                    return false;
                }
                r5Var.e();
                return true;
            default:
                return super.d();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m5(q5 q5Var, q5 q5Var2) {
        super(q5Var2);
        this.r = q5Var;
    }
}
