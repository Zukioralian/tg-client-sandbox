package org.telegram.ui.Opexgram;
import android.database.ContentObserver;

public final class yr9 extends ContentObserver {
    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        qr9.e.set(true);
    }
    public yr9(android.os.Handler handler) {
        super(handler);
    }

}
