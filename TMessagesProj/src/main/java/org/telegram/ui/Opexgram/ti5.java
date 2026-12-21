package org.telegram.ui.Opexgram;
import java.util.Iterator;

public final class ti5 extends wi5 implements Iterator {
    public ui5 a;
    public ui5 b;
    public final /* synthetic */ byte c;

    public ti5(ui5 ui5Var, ui5 ui5Var2, byte b) {
        this.c = b;
        this.a = ui5Var2;
        this.b = ui5Var;
    }

    @Override // wi5
    public final void a(ui5 ui5Var) {
        ui5 ui5Var2;
        ui5 ui5Var3 = this.a;
        ui5 ui5Var4 = null;
        if (ui5Var3 == ui5Var && ui5Var == this.b) {
            this.b = null;
            this.a = null;
            ui5Var3 = null;
        }
        ui5 ui5Var5 = ui5Var3;
        if (ui5Var3 == ui5Var) {
            switch (this.c) {
                case 0:
                    ui5Var2 = ui5Var3.d;
                    break;
                default:
                    ui5Var2 = ui5Var3.c;
                    break;
            }
            ui5Var5 = ui5Var2;
            this.a = ui5Var5;
        }
        ui5 ui5Var6 = this.b;
        if (ui5Var6 == ui5Var) {
            if (ui5Var6 != ui5Var5 && ui5Var5 != null) {
                ui5Var4 = b(ui5Var6);
            }
            this.b = ui5Var4;
        }
    }

    public final ui5 b(ui5 ui5Var) {
        switch (this.c) {
            case 0:
                return ui5Var.c;
            default:
                return ui5Var.d;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        ui5 ui5Var = this.b;
        ui5 ui5Var2 = this.a;
        this.b = (ui5Var == ui5Var2 || ui5Var2 == null) ? null : b(ui5Var);
        return ui5Var;
    }
}
