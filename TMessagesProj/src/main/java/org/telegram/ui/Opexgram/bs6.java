package org.telegram.ui.Opexgram;

import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.lang.reflect.Method;

/** Allocates instances without invoking their constructors. */
public abstract class bs6 {
    public static final bs6 a = createAllocator();

    public Object a(Class<?> type) {
        throw new UnsupportedOperationException("Cannot allocate " + type
                + ". Usage of JDK sun.misc.Unsafe is enabled, but it could not be used. Make sure your runtime is configured correctly.");
    }

    private static bs6 createAllocator() {
        try {
            Class<?> unsafeClass = Class.forName("sun.misc.Unsafe");
            java.lang.reflect.Field field = unsafeClass.getDeclaredField("theUnsafe");
            field.setAccessible(true);
            Object unsafe = field.get(null);
            Method allocate = unsafeClass.getMethod("allocateInstance", Class.class);
            return new bs6() {
                @Override
                public Object a(Class<?> type) {
                    String reason = ni3.f(type);
                    if (reason != null) {
                        gk3.d("UnsafeAllocator is used for non-instantiable type: " + reason);
                        return null;
                    }
                    try {
                        return allocate.invoke(unsafe, type);
                    } catch (ReflectiveOperationException e) {
                        throw new RuntimeException(e);
                    }
                }
            };
        } catch (Exception ignored) {
            try {
                Method constructorIdMethod = ObjectStreamClass.class.getDeclaredMethod("getConstructorId", Class.class);
                constructorIdMethod.setAccessible(true);
                int constructorId = ((Integer) constructorIdMethod.invoke(null, Object.class)).intValue();
                Method newInstance = ObjectStreamClass.class.getDeclaredMethod("newInstance", Class.class, Integer.TYPE);
                newInstance.setAccessible(true);
                return new bs6() {
                    @Override
                    public Object a(Class<?> type) {
                        String reason = ni3.f(type);
                        if (reason != null) {
                            gk3.d("UnsafeAllocator is used for non-instantiable type: " + reason);
                            return null;
                        }
                        try {
                            return newInstance.invoke(null, type, Integer.valueOf(constructorId));
                        } catch (ReflectiveOperationException e) {
                            throw new RuntimeException(e);
                        }
                    }
                };
            } catch (Exception ignoredAgain) {
                try {
                    Method newInstance = ObjectInputStream.class.getDeclaredMethod("newInstance", Class.class, Class.class);
                    newInstance.setAccessible(true);
                    return new bs6() {
                        @Override
                        public Object a(Class<?> type) {
                            String reason = ni3.f(type);
                            if (reason != null) {
                                gk3.d("UnsafeAllocator is used for non-instantiable type: " + reason);
                                return null;
                            }
                            try {
                                return newInstance.invoke(null, type, Object.class);
                            } catch (ReflectiveOperationException e) {
                                throw new RuntimeException(e);
                            }
                        }
                    };
                } catch (Exception ignoredThird) {
                    return new bs6() { };
                }
            }
        }
    }
}
