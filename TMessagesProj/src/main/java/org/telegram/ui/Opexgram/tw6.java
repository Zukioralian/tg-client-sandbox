package org.telegram.ui.Opexgram;
import android.app.Application;
import java.lang.reflect.InvocationTargetException;

public final class tw6 extends ke2 {
    public static final su0 E = new su0((byte) (24));
    public static tw6 z;
    public final Application y;

    public tw6(Application application) {
        super((byte) 24);
        this.y = application;
    }

    @Override // ke2
    public final sw6 e(Class cls) {
        Application application = this.y;
        if (application != null) {
            return g(cls, application);
        }
        c37.b("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        return null;
    }

    public final sw6 g(Class cls, Application application) {
        if (!sd.class.isAssignableFrom(cls)) {
            return rs8.a(cls);
        }
        try {
            sw6 sw6Var = (sw6) cls.getConstructor(Application.class).newInstance(application);
            sw6Var.getClass();
            return sw6Var;
        } catch (IllegalAccessException e) {
            fi5.d("Cannot create an instance of ", cls, e);
            return null;
        } catch (InstantiationException e2) {
            fi5.d("Cannot create an instance of ", cls, e2);
            return null;
        } catch (NoSuchMethodException e3) {
            fi5.d("Cannot create an instance of ", cls, e3);
            return null;
        } catch (InvocationTargetException e4) {
            fi5.d("Cannot create an instance of ", cls, e4);
            return null;
        }
    }

    @Override // ke2, uw6
    public final sw6 i(Class cls, w41 w41Var) {
        w41Var.getClass();
        if (this.y != null) {
            return e(cls);
        }
        Application application = (Application) w41Var.a(E);
        if (application != null) {
            return g(cls, application);
        }
        if (!sd.class.isAssignableFrom(cls)) {
            return rs8.a(cls);
        }
        bq2.j("CreationExtras must have an application by `APPLICATION_KEY`");
        return null;
    }
}
