package org.telegram.ui.Opexgram;

public final class tx0 implements j21 {
    public static final tx0 b = new tx0((byte) (0));
    public static final tx0 c = new tx0((byte) (1));
    public final /* synthetic */ byte a;

    public /* synthetic */ tx0(byte b2) {
        this.a = b2;
    }

    @Override // j21
    public final t21 getContext() {
        switch (this.a) {
            case 0:
                throw new IllegalStateException("This continuation is already complete");
            default:
                return zo1.a;
        }
    }

    @Override // j21
    public final void resumeWith(Object obj) {
        switch (this.a) {
            case 0:
                throw new IllegalStateException("This continuation is already complete");
            default:
                return;
        }
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                return "This continuation is already complete";
            default:
                return super.toString();
        }
    }

    private final void a(Object obj) {
    }
}
