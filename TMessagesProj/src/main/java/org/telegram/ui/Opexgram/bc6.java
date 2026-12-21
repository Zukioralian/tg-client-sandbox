package org.telegram.ui.Opexgram;
import android.os.Message;
import java.util.ArrayList;

public final class bc6 {
    public Message a;

    public final void a() {
        this.a = null;
        ArrayList arrayList = cc6.b;
        synchronized (arrayList) {
            if (arrayList.size() < 50) {
                arrayList.add(this);
            }
        }
    }

    public final void b() {
        Message message = this.a;
        message.getClass();
        message.sendToTarget();
        a();
    }
}
