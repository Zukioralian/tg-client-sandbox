package org.telegram.ui.Opexgram;
import java.util.Collections;
import java.util.List;

public abstract class xf2 implements rw1 {
    public final String a;
    public final List b;
    public final boolean c;

    public xf2(String str, List list, boolean z) {
        this.a = str;
        this.b = Collections.unmodifiableList(list);
        this.c = z;
    }
}
