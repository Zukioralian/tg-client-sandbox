package org.telegram.ui.Opexgram;

public final class ol7 implements hc0 {
    public final vn5 a;

    public ol7(vn5 vn5Var) {
        this.a = vn5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && ol7.class == obj.getClass() && this.a == ((ol7) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // hc0
    public final void onChannelClosed(mb0 mb0Var, int i, int i2) {
        vy8.i(mb0Var, "channel must not be null");
        ((r37) this.a.b).onChannelClosed((mc0) mb0Var, i, i2);
    }

    @Override // hc0
    public final void onChannelOpened(mb0 mb0Var) {
        vy8.i(mb0Var, "channel must not be null");
        ((r37) this.a.b).onChannelOpened((mc0) mb0Var);
    }

    @Override // hc0
    public final void onInputClosed(mb0 mb0Var, int i, int i2) {
        vy8.i(mb0Var, "channel must not be null");
        ((r37) this.a.b).onInputClosed((mc0) mb0Var, i, i2);
    }

    @Override // hc0
    public final void onOutputClosed(mb0 mb0Var, int i, int i2) {
        vy8.i(mb0Var, "channel must not be null");
        ((r37) this.a.b).onOutputClosed((mc0) mb0Var, i, i2);
    }
}
