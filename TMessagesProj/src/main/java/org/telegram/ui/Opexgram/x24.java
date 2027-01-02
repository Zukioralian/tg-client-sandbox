package org.telegram.ui.Opexgram;
import android.app.Notification;
import android.os.Parcel;

public final class x24 {
    public final String a;
    public final int b;
    public final String c;
    public final Notification d;

    public x24(String str, int i, String str2, Notification notification) {
        this.a = str;
        this.b = i;
        this.c = str2;
        this.d = notification;
    }

    public final void a(wh2 wh2Var) {
        try {
        String str = this.a;
        int i = this.b;
        String str2 = this.c;
        uh2 uh2Var = (uh2) wh2Var;
        uh2Var.getClass();
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(wh2.g);
            obtain.writeString(str);
            obtain.writeInt(i);
            obtain.writeString(str2);
            Notification notification = this.d;
            if (notification != null) {
                obtain.writeInt(1);
                notification.writeToParcel(obtain, 0);
            } else {
                obtain.writeInt(0);
            }
            uh2Var.a.transact(1, obtain, null, 1);
        } finally {
            obtain.recycle();
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public final String toString() {
        StringBuilder sb = new StringBuilder("NotifyTask[packageName:");
        sb.append(this.a);
        sb.append(", id:");
        sb.append(this.b);
        sb.append(", tag:");
        return w80.m(sb, this.c, "]");
    }
}
