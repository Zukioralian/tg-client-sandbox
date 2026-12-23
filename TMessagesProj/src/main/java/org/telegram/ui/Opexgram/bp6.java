package org.telegram.ui.Opexgram;
import java.io.IOException;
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

    @Override // zo6
    public final void write(cq2 writer, Object value) throws IOException {
        byte role = this.a;
        Object declared = this.d;
        if (role == 0) {
            zo6 adapter = (zo6) this.c;
            Type declaredType = (Type) declared;
            Type runtimeType = value != null && (declaredType instanceof Class || declaredType instanceof TypeVariable)
                    ? value.getClass() : declaredType;
            if (runtimeType != declaredType) {
                zo6 runtimeAdapter = ((fd2) this.b).b(new kq6(runtimeType));
                if (runtimeAdapter instanceof ma5) {
                    zo6 delegate = adapter;
                    while (delegate instanceof gr5) {
                        zo6 next = ((gr5) delegate).a();
                        if (next == delegate) {
                            break;
                        }
                        delegate = next;
                    }
                    if (delegate instanceof ma5) {
                        adapter = runtimeAdapter;
                    }
                } else {
                    adapter = runtimeAdapter;
                }
            }
            adapter.write(writer, value);
        } else {
            Enum enumValue = (Enum) value;
            writer.r(enumValue == null ? null : (String) ((HashMap) declared).get(enumValue));
        }
    }

    public bp6(fd2 fd2Var, zo6 zo6Var, Type type) {
        this.a = (byte) 0;
        this.b = fd2Var;
        this.c = zo6Var;
        this.d = type;
    }
}
