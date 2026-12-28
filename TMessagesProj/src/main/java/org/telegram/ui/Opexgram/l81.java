package org.telegram.ui.Opexgram;

import org.telegram.ui.DataSettingsActivity;

public final class l81 implements Runnable {
    public final byte a;
    public final DataSettingsActivity b;

    public l81(DataSettingsActivity owner, byte kind) {
        this.a = kind;
        this.b = owner;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                DataSettingsActivity.h(this.b);
                break;
            case 1:
                DataSettingsActivity.g(this.b);
                break;
            default:
                DataSettingsActivity.e(this.b);
        }
    }
}
