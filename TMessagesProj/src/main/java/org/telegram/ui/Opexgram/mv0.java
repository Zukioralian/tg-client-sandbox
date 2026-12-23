package org.telegram.ui.Opexgram;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

public final class mv0 extends zo6 {
    public final /* synthetic */ byte a;
    public final Object b;

    public mv0(nv0 nv0Var, fd2 fd2Var, Type type, zo6 zo6Var, Type type2, zo6 zo6Var2) {
        this.a = (byte) 1;
        new bp6(fd2Var, zo6Var, type);
        this.b = new bp6(fd2Var, zo6Var2, type2);
    }

    @Override // zo6
    public final void write(cq2 cq2Var, Object obj) throws IOException {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                Collection collection = (Collection) obj;
                if (collection == null) {
                    cq2Var.i();
                    break;
                } else {
                    cq2Var.b();
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        ((bp6) obj2).write(cq2Var, it.next());
                    }
                    cq2Var.e();
                    break;
                }
            case 1:
                Map map = (Map) obj;
                bp6 bp6Var = (bp6) obj2;
                if (map == null) {
                    cq2Var.i();
                    break;
                } else {
                    cq2Var.c();
                    for (Object item : map.entrySet()) {
                        Map.Entry entry = (Map.Entry) item;
                        cq2Var.g(String.valueOf(entry.getKey()));
                        bp6Var.write(cq2Var, entry.getValue());
                    }
                    cq2Var.f();
                    break;
                }
            default:
                ((yp6) obj2).c.write(cq2Var, obj);
                break;
        }
    }

    public mv0(fd2 fd2Var, zo6 zo6Var, Type type) {
        this.a = (byte) 0;
        this.b = new bp6(fd2Var, zo6Var, type);
    }

    public mv0(yp6 yp6Var) {
        this.a = (byte) 2;
        this.b = yp6Var;
    }
}
