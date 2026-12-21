package org.telegram.ui.Opexgram;
import android.text.Layout;

public final class ho6 {
    public String a;
    public int b;
    public boolean c;
    public int d;
    public boolean e;
    public float k;
    public String l;
    public Layout.Alignment o;
    public Layout.Alignment p;
    public ge6 r;
    public String t;
    public String u;
    public String v;
    public int f = -1;
    public int g = -1;
    public int h = -1;
    public int i = -1;
    public int j = -1;
    public int m = -1;
    public int n = -1;
    public int q = -1;
    public float s = Float.MAX_VALUE;

    public final void a(ho6 ho6Var) {
        int i;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (ho6Var != null) {
            if (!this.c && ho6Var.c) {
                this.b = ho6Var.b;
                this.c = true;
            }
            if (this.h == -1) {
                this.h = ho6Var.h;
            }
            if (this.i == -1) {
                this.i = ho6Var.i;
            }
            if (this.a == null && (str = ho6Var.a) != null) {
                this.a = str;
            }
            if (this.f == -1) {
                this.f = ho6Var.f;
            }
            if (this.g == -1) {
                this.g = ho6Var.g;
            }
            if (this.n == -1) {
                this.n = ho6Var.n;
            }
            if (this.o == null && (alignment2 = ho6Var.o) != null) {
                this.o = alignment2;
            }
            if (this.p == null && (alignment = ho6Var.p) != null) {
                this.p = alignment;
            }
            if (this.q == -1) {
                this.q = ho6Var.q;
            }
            if (this.j == -1) {
                this.j = ho6Var.j;
                this.k = ho6Var.k;
            }
            if (this.r == null) {
                this.r = ho6Var.r;
            }
            if (this.s == Float.MAX_VALUE) {
                this.s = ho6Var.s;
            }
            if (this.t == null) {
                this.t = ho6Var.t;
            }
            if (this.u == null) {
                this.u = ho6Var.u;
            }
            if (this.v == null) {
                this.v = ho6Var.v;
            }
            if (!this.e && ho6Var.e) {
                this.d = ho6Var.d;
                this.e = true;
            }
            if (this.m != -1 || (i = ho6Var.m) == -1) {
                return;
            }
            this.m = i;
        }
    }
}
