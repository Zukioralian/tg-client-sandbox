package org.telegram.ui.Opexgram;
import java.util.concurrent.Callable;

public final class uu5 implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ uu5(tv3 tv3Var, kl2 kl2Var) {
        this.a = (byte) 1;
        this.b = tv3Var;
        this.c = kl2Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                return (wu5) ((OpexgramShortcutInfoCompatSaver) obj).b.get((String) obj2);
            default:
                int i = c99.a;
                dc9.k();
                int i2 = zb9.a;
                dc9.k();
                int i3 = c99.a;
                return ((tv3) obj2).b.e((kl2) obj);
        }
    }

    public uu5(OpexgramShortcutInfoCompatSaver shortcutInfoCompatSaverImpl, String str) {
        this.a = (byte) 0;
        this.c = shortcutInfoCompatSaverImpl;
        this.b = str;
    }
}
