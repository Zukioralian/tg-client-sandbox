package org.telegram.ui.Opexgram;
import java.util.Iterator;

public final class vi5 extends wi5 implements Iterator {
    public ui5 a;
    public boolean b = true;
    public final /* synthetic */ xi5 c;

    public vi5(xi5 xi5Var) {
        this.c = xi5Var;
    }

    @Override // wi5
    public final void a(ui5 ui5Var) {
        ui5 ui5Var2 = this.a;
        if (ui5Var == ui5Var2) {
            ui5 ui5Var3 = ui5Var2.d;
            this.a = ui5Var3;
            this.b = ui5Var3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.b) {
            return this.c.a != null;
        }
        ui5 ui5Var = this.a;
        return (ui5Var == null || ui5Var.c == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.b) {
            this.b = false;
            ui5 ui5Var = this.c.a;
            this.a = ui5Var;
            return ui5Var;
        }
        ui5 ui5Var2 = this.a;
        ui5 ui5Var3 = ui5Var2 != null ? ui5Var2.c : null;
        this.a = ui5Var3;
        return ui5Var3;
    }
}
