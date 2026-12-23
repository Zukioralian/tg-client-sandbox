package org.telegram.ui.Opexgram;
import android.os.Parcel;

public final class um7 extends o87 {
    public final pr5 b;
    public final Class c;

    public um7(pr5 pr5Var) {
        super("com.google.android.gms.cast.framework.ISessionManagerListener", (byte) 4);
        this.b = pr5Var;
        this.c = sa0.class;
    }

    // These merged-base methods are absent from this DEX subclass; dispatch uses d().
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
        Class cls = this.c;
        pr5 pr5Var = this.b;
        switch (i) {
            case 1:
                p44 p44Var = new p44(pr5Var);
                parcel2.writeNoException();
                wp7.d(parcel2, p44Var);
                return true;
            case 2:
                xh2 r = p44.r(parcel.readStrongBinder());
                wp7.b(parcel);
                jr5 jr5Var = (jr5) p44.s(r);
                if (cls.isInstance(jr5Var) && pr5Var != null) {
                    pr5Var.onSessionStarting((jr5) cls.cast(jr5Var));
                }
                parcel2.writeNoException();
                return true;
            case 3:
                xh2 r2 = p44.r(parcel.readStrongBinder());
                String readString = parcel.readString();
                wp7.b(parcel);
                jr5 jr5Var2 = (jr5) p44.s(r2);
                if (cls.isInstance(jr5Var2) && pr5Var != null) {
                    pr5Var.onSessionStarted((jr5) cls.cast(jr5Var2), readString);
                }
                parcel2.writeNoException();
                return true;
            case 4:
                xh2 r3 = p44.r(parcel.readStrongBinder());
                int readInt = parcel.readInt();
                wp7.b(parcel);
                jr5 jr5Var3 = (jr5) p44.s(r3);
                if (cls.isInstance(jr5Var3) && pr5Var != null) {
                    pr5Var.onSessionStartFailed((jr5) cls.cast(jr5Var3), readInt);
                }
                parcel2.writeNoException();
                return true;
            case 5:
                xh2 r4 = p44.r(parcel.readStrongBinder());
                wp7.b(parcel);
                jr5 jr5Var4 = (jr5) p44.s(r4);
                if (cls.isInstance(jr5Var4) && pr5Var != null) {
                    pr5Var.onSessionEnding((jr5) cls.cast(jr5Var4));
                }
                parcel2.writeNoException();
                return true;
            case 6:
                xh2 r5 = p44.r(parcel.readStrongBinder());
                int readInt2 = parcel.readInt();
                wp7.b(parcel);
                jr5 jr5Var5 = (jr5) p44.s(r5);
                if (cls.isInstance(jr5Var5) && pr5Var != null) {
                    pr5Var.onSessionEnded((jr5) cls.cast(jr5Var5), readInt2);
                }
                parcel2.writeNoException();
                return true;
            case 7:
                xh2 r6 = p44.r(parcel.readStrongBinder());
                String readString2 = parcel.readString();
                wp7.b(parcel);
                jr5 jr5Var6 = (jr5) p44.s(r6);
                if (cls.isInstance(jr5Var6) && pr5Var != null) {
                    pr5Var.onSessionResuming((jr5) cls.cast(jr5Var6), readString2);
                }
                parcel2.writeNoException();
                return true;
            case 8:
                xh2 r7 = p44.r(parcel.readStrongBinder());
                int i2 = wp7.a;
                boolean z = parcel.readInt() != 0;
                wp7.b(parcel);
                jr5 jr5Var7 = (jr5) p44.s(r7);
                if (cls.isInstance(jr5Var7) && pr5Var != null) {
                    pr5Var.onSessionResumed((jr5) cls.cast(jr5Var7), z);
                }
                parcel2.writeNoException();
                return true;
            case 9:
                xh2 r8 = p44.r(parcel.readStrongBinder());
                int readInt3 = parcel.readInt();
                wp7.b(parcel);
                jr5 jr5Var8 = (jr5) p44.s(r8);
                if (cls.isInstance(jr5Var8) && pr5Var != null) {
                    pr5Var.onSessionResumeFailed((jr5) cls.cast(jr5Var8), readInt3);
                }
                parcel2.writeNoException();
                return true;
            case 10:
                xh2 r9 = p44.r(parcel.readStrongBinder());
                int readInt4 = parcel.readInt();
                wp7.b(parcel);
                jr5 jr5Var9 = (jr5) p44.s(r9);
                if (cls.isInstance(jr5Var9) && pr5Var != null) {
                    pr5Var.onSessionSuspended((jr5) cls.cast(jr5Var9), readInt4);
                }
                parcel2.writeNoException();
                return true;
            case 11:
                parcel2.writeNoException();
                parcel2.writeInt(12451000);
                return true;
            default:
                return false;
        }
    }
}
