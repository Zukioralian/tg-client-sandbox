package org.telegram.ui.Opexgram;

public final class oa7 extends cb7 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oa7(pa7 pa7Var, pa7 pa7Var2) {
        super(pa7Var2);
        this.c = pa7Var;
    }

    @Override // cb7
    public final void a() {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((pa7) obj).n(1);
                break;
            default:
                ((su) obj).a(new sz0(16, null, null));
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oa7(sa7 sa7Var, bb7 bb7Var, su suVar) {
        super(bb7Var);
        this.c = suVar;
    }
}
