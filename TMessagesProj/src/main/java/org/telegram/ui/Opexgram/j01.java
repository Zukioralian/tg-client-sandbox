package org.telegram.ui.Opexgram;

public final class j01 implements g44 {
    public final /* synthetic */ byte a;
    public final String b;

    public /* synthetic */ j01(String str, byte b) {
        this.a = b;
        this.b = str;
    }

    @Override // g44
    public final Object J() {
        throw new rp2(this.b);
    }

    public final String toString() {
        switch (this.a) {
            case 1:
                return "<" + this.b + '>';
            default:
                return super.toString();
        }
    }
}
