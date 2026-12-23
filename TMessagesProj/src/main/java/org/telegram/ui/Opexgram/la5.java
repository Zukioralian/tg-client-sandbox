package org.telegram.ui.Opexgram;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public final class la5 {
    public final String a;
    public final Field b;
    public final /* synthetic */ Method c;
    public final /* synthetic */ zo6 d;

    public la5(String str, Field field, Method method, zo6 zo6Var) {
        this.c = method;
        this.d = zo6Var;
        this.a = str;
        this.b = field;
        field.getName();
    }

    public final void a(cq2 cq2Var, Object obj) throws IOException, IllegalAccessException {
        Object obj2;
        Method method = this.c;
        if (method != null) {
            try {
                obj2 = method.invoke(obj, null);
            } catch (InvocationTargetException e) {
                throw new rp2(x93.j("Accessor ", ka5.d(method, false), " threw exception"), e.getCause());
            }
        } else {
            obj2 = this.b.get(obj);
        }
        if (obj2 == obj) {
            return;
        }
        cq2Var.g(this.a);
        this.d.write(cq2Var, obj2);
    }
}
