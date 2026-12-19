package org.telegram.ui.Opexgram;
import java.util.ArrayList;

public final class aw2 {
    public StringBuilder d;
    public String e;
    public String f;
    public char g;
    public StringBuilder h;
    public int a = 1;
    public final StringBuilder b = new StringBuilder();
    public final ArrayList c = new ArrayList();
    public boolean i = false;

    public final void a() {
        if (this.i) {
            String a = aq1.a(this.f);
            StringBuilder sb = this.h;
            String a2 = sb != null ? aq1.a(sb.toString()) : null;
            String str = this.e;
            zv2 zv2Var = new zv2();
            zv2Var.f = str;
            zv2Var.g = a;
            zv2Var.h = a2;
            this.c.add(zv2Var);
            this.d = null;
            this.i = false;
            this.e = null;
            this.f = null;
            this.h = null;
        }
    }
}
