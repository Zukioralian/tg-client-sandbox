package org.telegram.ui.Opexgram;
import java.util.Collections;
import java.util.ArrayList;
import java.util.List;

public final class tu4 {
    public final String a;
    public final long b;
    public final List c;
    public final List d;

    public tu4(String str, long j, ArrayList arrayList, List list) {
        this.a = str;
        this.b = j;
        this.c = Collections.unmodifiableList(arrayList);
        this.d = Collections.unmodifiableList(list);
    }
}
