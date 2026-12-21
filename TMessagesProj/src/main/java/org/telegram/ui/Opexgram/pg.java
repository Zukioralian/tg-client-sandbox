package org.telegram.ui.Opexgram;

public final class pg extends c12 {
    public final /* synthetic */ yg p;
    public final /* synthetic */ bh r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pg(bh bhVar, bh bhVar2, yg ygVar) {
        super(bhVar2);
        this.r = bhVar;
        this.p = ygVar;
    }

    @Override // c12
    public final xu5 b() {
        return this.p;
    }

    @Override // c12
    public final boolean c() {
        bh bhVar = this.r;
        if (bhVar.getInternalPopup().a()) {
            return true;
        }
        bhVar.f.m(sg.b(bhVar), sg.a(bhVar));
        return true;
    }
}
