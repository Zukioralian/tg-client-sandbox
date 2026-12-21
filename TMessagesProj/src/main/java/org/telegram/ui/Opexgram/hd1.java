package org.telegram.ui.Opexgram;

public final /* synthetic */ class hd1 implements db6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hd1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // db6
    public final Object get() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                try {
                    return (tk3) ((Class) obj).getConstructor(null).newInstance(null);
                } catch (Exception e) {
                    fi5.e(e);
                    return null;
                }
            case 1:
                return (dd1) obj;
            case 2:
                return (d63) obj;
            default:
                return (nd1) obj;
        }
    }
}
