package org.telegram.ui.Opexgram;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;

public class si implements ap6 {
    @Override
    public final zo6 create(fd2 gson, kq6 token) {
        Type type = token.b;
        Type component;
        if (type instanceof GenericArrayType) {
            component = ((GenericArrayType) type).getGenericComponentType();
        } else if (type instanceof Class && ((Class) type).isArray()) {
            component = ((Class) type).getComponentType();
        } else {
            return null;
        }
        zo6 adapter = gson.b(new kq6(component));
        return new ti(gson, adapter, we1.e(component));
    }
}
