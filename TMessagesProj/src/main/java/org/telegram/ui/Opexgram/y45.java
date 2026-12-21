package org.telegram.ui.Opexgram;

public final class y45 implements jt6 {
    public final /* synthetic */ byte a;
    public boolean b = false;
    public boolean c = false;
    public zt1 d;
    public final m44 e;

    public /* synthetic */ y45(m44 m44Var, byte b) {
        this.a = b;
        this.e = m44Var;
    }

    @Override // jt6
    public final jt6 add(boolean z) {
        byte b = this.a;
        m44 m44Var = this.e;
        switch (b) {
            case 0:
                if (this.b) {
                    throw new mp1("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((w45) m44Var).b(this.d, z ? 1 : 0, this.c);
                return this;
            case 1:
                if (this.b) {
                    throw new mp1("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((nh7) m44Var).e(this.d, z ? 1 : 0, this.c);
                return this;
            case 2:
                if (this.b) {
                    throw new mp1("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((ei7) m44Var).e(this.d, z ? 1 : 0, this.c);
                return this;
            case 3:
                if (this.b) {
                    throw new mp1("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((ds7) m44Var).e(this.d, z ? 1 : 0, this.c);
                return this;
            default:
                if (this.b) {
                    throw new mp1("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((hu7) m44Var).e(this.d, z ? 1 : 0, this.c);
                return this;
        }
    }

    @Override // jt6
    public final jt6 b(String str) {
        byte b = this.a;
        m44 m44Var = this.e;
        switch (b) {
            case 0:
                if (this.b) {
                    throw new mp1("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((w45) m44Var).f(this.d, str, this.c);
                return this;
            case 1:
                if (this.b) {
                    throw new mp1("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((nh7) m44Var).b(this.d, str, this.c);
                return this;
            case 2:
                if (this.b) {
                    throw new mp1("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((ei7) m44Var).b(this.d, str, this.c);
                return this;
            case 3:
                if (this.b) {
                    throw new mp1("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((ds7) m44Var).b(this.d, str, this.c);
                return this;
            default:
                if (this.b) {
                    throw new mp1("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((hu7) m44Var).b(this.d, str, this.c);
                return this;
        }
    }
}
