package org.telegram.ui.Opexgram;
import java.util.ArrayList;
import java.util.Arrays;

public final class ax3 extends cx3 {
    public final long c;
    public final ArrayList d;
    public final ArrayList e;

    public ax3(int i, long j) {
        super(i, (byte) 0);
        this.c = j;
        this.d = new ArrayList();
        this.e = new ArrayList();
    }

    public final ax3 d(int i) {
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ax3 ax3Var = (ax3) arrayList.get(i2);
            if (ax3Var.b == i) {
                return ax3Var;
            }
        }
        return null;
    }

    public final bx3 e(int i) {
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            bx3 bx3Var = (bx3) arrayList.get(i2);
            if (bx3Var.b == i) {
                return bx3Var;
            }
        }
        return null;
    }

    @Override // cx3
    public final String toString() {
        return cx3.a(this.b) + " leaves: " + Arrays.toString(this.d.toArray()) + " containers: " + Arrays.toString(this.e.toArray());
    }
}
