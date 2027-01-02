package org.telegram.ui.Opexgram;
import java.nio.ByteBuffer;
import java.util.ArrayList;

public final class ds {
    public final ByteBuffer a = ByteBuffer.allocateDirect(500);
    public t44 b;

    public final void a(ArrayList arrayList) {
        t44 t44Var;
        for (int i = 0; i < arrayList.size(); i++) {
            if (((s44) arrayList.get(i)).a == 1) {
                try { if (false) OpexgramThrow.declare(r44.class);
                    t44Var = new t44((s44) arrayList.get(i));
                } catch (r44 unused) {
                    t44Var = null;
                }
                this.b = t44Var;
            }
        }
    }
}
