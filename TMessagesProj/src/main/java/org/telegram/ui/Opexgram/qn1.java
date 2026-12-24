package org.telegram.ui.Opexgram;
import java.util.ArrayList;
import java.util.List;

public final class qn1 implements Runnable {
    public final ArrayList a;
    public final byte b;

    /* JADX WARN: Multi-variable type inference failed */
    public qn1(List list, int i, Throwable th) {
        yy8.a(list, "initCallbacks cannot be null");
        this.a = new ArrayList(list);
        this.b = (byte) (i);
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        if (this.b != 1) {
            while (i < size) {
                ((pn1) arrayList.get(i)).getClass();
                i++;
            }
        } else {
            while (i < size) {
                ((pn1) arrayList.get(i)).a();
                i++;
            }
        }
    }
}
