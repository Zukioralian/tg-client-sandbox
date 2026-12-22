package org.telegram.ui.Opexgram;
import java.util.Map;

public final class g63 implements f42 {
    public final /* synthetic */ i63 a;

    public g63(i63 i63Var) {
        this.a = i63Var;
    }

    @Override // f42
    public final Object apply(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        i63 i63Var = this.a;
        i63Var.getClass();
        entry.getClass();
        return new f63(entry, i63Var);
    }
}
