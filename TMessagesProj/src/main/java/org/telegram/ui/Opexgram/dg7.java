package org.telegram.ui.Opexgram;
import android.content.Context;
import android.os.Looper;
import android.os.Parcel;
import android.util.Log;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public final class dg7 extends o87 {
    public static final y03 d = new y03("AppVisibilityProxy", null);
    public static final boolean e = true;
    public final Set b;
    public byte c;

    public dg7() {
        super("com.google.android.gms.cast.framework.IAppVisibilityListener", (byte) 4);
        this.b = Collections.synchronizedSet(new HashSet());
        this.c = e ? (byte) 1 : (byte) 0;
    }

    @Override
    public boolean b(int code, Parcel data, Parcel reply) {
        throw new AbstractMethodError();
    }

    @Override
    public boolean c(int code, Parcel data, Parcel reply) {
        throw new AbstractMethodError();
    }

    @Override
    public boolean e(Parcel data, int code) {
        throw new AbstractMethodError();
    }

    @Override
    public void f(com.google.android.gms.common.api.Status status, qq1 result) {
        throw new AbstractMethodError();
    }

    @Override
    public void n(com.google.android.gms.common.api.Status status, pk2 result) {
        throw new AbstractMethodError();
    }

    @Override // o87
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            p44 p44Var = new p44(this);
            parcel2.writeNoException();
            wp7.d(parcel2, p44Var);
            return true;
        }
        Set set = this.b;
        y03 y03Var = d;
        byte b = 0;
        if (i == 2) {
            Log.i(y03Var.a, y03Var.d("onAppEnteredForeground", new Object[0]));
            this.c = (byte) 1;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((dk7) it.next()).a.m();
            }
            parcel2.writeNoException();
            return true;
        }
        if (i != 3) {
            if (i != 4) {
                return false;
            }
            parcel2.writeNoException();
            parcel2.writeInt(12451000);
            return true;
        }
        Log.i(y03Var.a, y03Var.d("onAppEnteredBackground", new Object[0]));
        this.c = (byte) 2;
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            gk7 gk7Var = ((dk7) it2.next()).a;
            gk7.f.b("Stopping RouteDiscovery.", new Object[0]);
            gk7Var.c.clear();
            if (Looper.myLooper() == Looper.getMainLooper()) {
                by5 by5Var = gk7Var.e;
                eh3 eh3Var = (eh3) by5Var.c;
                if (eh3Var == null) {
                    eh3Var = eh3.d((Context) by5Var.b);
                    by5Var.c = eh3Var;
                }
                eh3Var.h(gk7Var);
            } else {
                new ya5(Looper.getMainLooper(), (byte) 3).post(new kj7(gk7Var, b));
            }
        }
        parcel2.writeNoException();
        return true;
    }
}
