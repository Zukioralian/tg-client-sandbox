package org.telegram.ui.Opexgram;

public final class wm {
    public boolean a = false;
    public boolean b = false;
    public boolean c = false;

    public final xm a() {
        if (this.a || !(this.b || this.c)) {
            return new xm(this);
        }
        le6.f("Secondary offload attribute fields are true but primary isFormatSupported is false");
        return null;
    }
}
