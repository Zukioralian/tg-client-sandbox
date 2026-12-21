package org.telegram.ui.Opexgram;

public final class em1 extends ry1 {
    public final /* synthetic */ sy1 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public em1(sy1 sy1Var) {
        super("FloatValueHolder");
        this.a = sy1Var;
    }

    @Override // ry1
    public final float getValue(Object obj) {
        return this.a.a;
    }

    @Override // ry1
    public final void setValue(Object obj, float f) {
        this.a.a = f;
    }
}
