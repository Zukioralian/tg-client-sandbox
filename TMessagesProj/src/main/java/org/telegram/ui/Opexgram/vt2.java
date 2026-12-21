package org.telegram.ui.Opexgram;
import java.util.logging.Logger;

public final class vt2 {
    public final String a;
    public final Object b;
    public volatile Object c;

    public vt2(Class cls, byte b) {
        switch (b) {
            case 2:
                this.b = new y70();
                this.a = cls.getName();
                break;
            default:
                this.b = new Object();
                this.a = cls.getName();
                break;
        }
    }

    public final Logger a() {
        Logger logger = (Logger) this.c;
        if (logger != null) {
            return logger;
        }
        synchronized (this.b) {
            Logger logger2 = (Logger) this.c;
            if (logger2 != null) {
                return logger2;
            }
            Logger logger3 = Logger.getLogger(this.a);
            this.c = logger3;
            return logger3;
        }
    }

    public final Logger b() {
        Logger logger = (Logger) this.c;
        if (logger != null) {
            return logger;
        }
        synchronized (((y70) this.b)) {
            Logger logger2 = (Logger) this.c;
            if (logger2 != null) {
                return logger2;
            }
            Logger logger3 = Logger.getLogger(this.a);
            this.c = logger3;
            return logger3;
        }
    }

    public vt2(String str, j53 j53Var, v32 v32Var, b31 b31Var) {
        this.a = str;
        this.b = new Object();
    }
}
