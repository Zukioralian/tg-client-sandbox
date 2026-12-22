package org.telegram.ui.Opexgram;
import java.util.List;
import org.telegram.messenger.MessageObject;

public final class jo4 {
    public final int[] a;
    public Runnable b;

    public jo4(List list, Runnable runnable) {
        this.a = new int[list.size()];
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                this.b = runnable;
                return;
            } else {
                iArr[i] = ((MessageObject) list.get(i)).getId();
                i++;
            }
        }
    }

    public final boolean a(List list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            int id = ((MessageObject) list.get(i)).getId();
            for (int i2 : this.a) {
                if (i2 == id) {
                    return true;
                }
            }
        }
        return false;
    }
}
