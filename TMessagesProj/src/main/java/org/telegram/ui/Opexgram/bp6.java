package org.telegram.ui.Opexgram;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.security.AccessController;
import java.util.HashMap;

public final class bp6 extends zo6 {
    public final /* synthetic */ byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public bp6(Class cls) {
        this.a = (byte) 1;
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
        try {
            for (Field field : (Field[]) AccessController.doPrivileged(new hq6(cls))) {
                Enum r5 = (Enum) field.get(null);
                String name = r5.name();
                String str = r5.toString();
                hr5 hr5Var = (hr5) field.getAnnotation(hr5.class);
                if (hr5Var != null) {
                    name = hr5Var.value();
                    for (String str2 : hr5Var.alternate()) {
                        ((HashMap) this.b).put(str2, r5);
                    }
                }
                ((HashMap) this.b).put(name, r5);
                ((HashMap) this.c).put(str, r5);
                ((HashMap) this.d).put(r5, name);
            }
        } catch (IllegalAccessException e) {
            gk3.d(e);
            throw null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0054, code lost:
    
        if ((r1 instanceof ma5) != false) goto L29;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.reflect.Type] */
    @Override // zo6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void write(cq2 cq2Var, Object obj) {
        zo6 a;
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                zo6 zo6Var = (zo6) this.c;
                Type r1 = (Type) obj2;
                Class<?> cls = (obj == null || !((r1 instanceof Class) || (r1 instanceof TypeVariable))) ? r1 : obj.getClass();
                if (cls != r1) {
                    zo6 b2 = ((fd2) this.b).b(new kq6(cls));
                    if (b2 instanceof ma5) {
                        zo6 zo6Var2 = zo6Var;
                        while ((zo6Var2 instanceof gr5) && (a = ((gr5) zo6Var2).a()) != zo6Var2) {
                            zo6Var2 = a;
                        }
                        break;
                    }
                    zo6Var = b2;
                }
                zo6Var.write(cq2Var, obj);
                break;
            default:
                Enum r5 = (Enum) obj;
                cq2Var.r(r5 == null ? null : (String) ((HashMap) obj2).get(r5));
                break;
        }
    }

    public bp6(fd2 fd2Var, zo6 zo6Var, Type type) {
        this.a = (byte) 0;
        this.b = fd2Var;
        this.c = zo6Var;
        this.d = type;
    }
}
