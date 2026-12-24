package org.telegram.ui.Opexgram;
import android.util.Log;
import java.util.logging.Level;
import java.util.logging.Logger;

public final class fd extends x03 {
    public final /* synthetic */ byte a;
    public Object b;

    fd(byte b) {
        this.a = b;
    }

    @Override // x03
    public final void b(String str) {
        switch (this.a) {
            case 0:
                Log.d("isoparser", ((String) this.b) + ":" + str);
                break;
            default:
                ((Logger) this.b).log(Level.FINE, str);
                break;
        }
    }
}
