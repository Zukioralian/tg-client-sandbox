package org.telegram.ui.Opexgram;

import android.app.Application;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;

public abstract class ak5 {
    public static final List a = pv0.b(Application.class, pj5.class);
    public static final List b = pv0.a(pj5.class);

    public static final Constructor a(List signature, Class modelClass) {
        signature.getClass();
        for (Constructor constructor : modelClass.getConstructors()) {
            List parameters = ui.h(constructor.getParameterTypes());
            if (signature.equals(parameters)) {
                return constructor;
            }
            if (signature.size() == parameters.size() && parameters.containsAll(signature)) {
                throw new UnsupportedOperationException("Class " + modelClass.getSimpleName()
                        + " must have parameters in the proper order: " + signature);
            }
        }
        return null;
    }

    public static final sw6 b(Class modelClass, Constructor constructor, Object... arguments) {
        try {
            return (sw6) constructor.newInstance(Arrays.copyOf(arguments, arguments.length));
        } catch (IllegalAccessException e) {
            fi5.d("Failed to access ", modelClass, e);
            return null;
        } catch (InstantiationException e) {
            throw new RuntimeException("A " + modelClass + " cannot be instantiated.", e);
        } catch (InvocationTargetException e) {
            le6.g("An exception happened in constructor of " + modelClass, e.getCause());
            return null;
        }
    }
}
