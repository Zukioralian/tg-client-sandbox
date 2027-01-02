package org.telegram.ui.Opexgram;

public abstract class rs8 {
    public static sw6 a(Class cls) {
        try {
        try {
            Object newInstance = cls.getDeclaredConstructor(null).newInstance(null);
            newInstance.getClass();
            return (sw6) newInstance;
        } catch (IllegalAccessException e) {
            fi5.d("Cannot create an instance of ", cls, e);
            return null;
        } catch (InstantiationException e2) {
            fi5.d("Cannot create an instance of ", cls, e2);
            return null;
        } catch (NoSuchMethodException e3) {
            fi5.d("Cannot create an instance of ", cls, e3);
            return null;
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}
}
