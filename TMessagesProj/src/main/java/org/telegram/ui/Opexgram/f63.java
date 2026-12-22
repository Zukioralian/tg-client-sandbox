package org.telegram.ui.Opexgram;
import java.util.Map;

public final class f63 extends j2 {
    public final /* synthetic */ Map.Entry b;
    public final /* synthetic */ i63 c;

    public f63(Map.Entry entry, i63 i63Var) {
        super((byte) 0, false);
        this.b = entry;
        this.c = i63Var;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.b.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        Map.Entry entry = this.b;
        return this.c.b(entry.getKey(), entry.getValue());
    }
}
