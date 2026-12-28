package org.telegram.ui.Opexgram;

public final /* synthetic */ class va1 implements lx2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uv6 b;

    public va1(uv6 value) {
        this.a = 1;
        this.b = value;
    }

    public /* synthetic */ va1(wc wcVar, uv6 uv6Var) {
        this.a = 0;
        this.b = uv6Var;
    }

    public final void invoke(Object obj) {
        switch (this.a) {
            case 0:
                uv6 uv6Var = this.b;
                ((xc) obj).m(uv6Var);
                int i = uv6Var.a;
                break;
            default:
                ((xx4) obj).onVideoSizeChanged(this.b);
                break;
        }
    }
}
