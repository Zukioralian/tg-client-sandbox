package org.telegram.ui.Opexgram;
import android.os.IBinder;
import android.os.IInterface;
import java.lang.reflect.Field;

public final class p44 extends o87 implements xh2 {
    public final Object b;

    @Override
    public boolean b(int code, android.os.Parcel data, android.os.Parcel reply) {
        throw new AbstractMethodError();
    }

    @Override
    public boolean c(int code, android.os.Parcel data, android.os.Parcel reply) {
        throw new AbstractMethodError();
    }

    @Override
    public boolean e(android.os.Parcel data, int flags) {
        throw new AbstractMethodError();
    }

    public p44(Object obj) {
        super("com.google.android.gms.dynamic.IObjectWrapper", (byte) 6);
        this.b = obj;
    }

    @Override
    public void n(com.google.android.gms.common.api.Status status, pk2 callback) {
        throw new AbstractMethodError();
    }

    @Override
    public void f(com.google.android.gms.common.api.Status status, qq1 callback) {
        throw new AbstractMethodError();
    }

    public static xh2 r(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamic.IObjectWrapper");
        return queryLocalInterface instanceof xh2 ? (xh2) queryLocalInterface : new fl7(iBinder, "com.google.android.gms.dynamic.IObjectWrapper", (byte) 4);
    }

    public static Object s(xh2 xh2Var) {
        if (xh2Var instanceof p44) {
            return ((p44) xh2Var).b;
        }
        IBinder asBinder = xh2Var.asBinder();
        Field[] declaredFields = asBinder.getClass().getDeclaredFields();
        Field field = null;
        int i = 0;
        for (Field field2 : declaredFields) {
            if (!field2.isSynthetic()) {
                i++;
                field = field2;
            }
        }
        if (i != 1) {
            int length = declaredFields.length;
            bq2.j(xu0.r(length, "Unexpected number of IObjectWrapper declared fields: ", new StringBuilder(String.valueOf(length).length() + 53)));
            return null;
        }
        vy8.h(field);
        if (field.isAccessible()) {
            bq2.j("IObjectWrapper declared field not private!");
            return null;
        }
        field.setAccessible(true);
        try {
            return field.get(asBinder);
        } catch (IllegalAccessException e) {
            throw new IllegalArgumentException("Could not access the field in remoteBinder.", e);
        } catch (NullPointerException e2) {
            throw new IllegalArgumentException("Binder object is null.", e2);
        }
    }
}
