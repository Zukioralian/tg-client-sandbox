package org.telegram.ui.Opexgram;
import java.util.ArrayList;

public abstract class a57 extends Thread {
    public final q47 a;
    public final uf6 b;

    public a57(String str, q47 q47Var, uf6 uf6Var) {
        super(str);
        this.a = q47Var;
        this.b = uf6Var;
    }

    public abstract void a();

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        ax1 ax1Var = this.a.d;
        int i = 0;
        uf6 uf6Var = this.b;
        if (ax1Var != null) {
            ArrayList arrayList = (ArrayList) ax1Var.p();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                r47 r47Var = (r47) obj;
                try {
                    r47Var.onThreadStarted((q47) ax1Var.b, uf6Var, this);
                } catch (Throwable th) {
                    ax1Var.c(r47Var, th);
                }
            }
        }
        a();
        if (ax1Var != null) {
            ArrayList arrayList2 = (ArrayList) ax1Var.p();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                r47 r47Var2 = (r47) obj2;
                try {
                    r47Var2.onThreadStopping((q47) ax1Var.b, uf6Var, this);
                } catch (Throwable th2) {
                    ax1Var.c(r47Var2, th2);
                }
            }
        }
    }
}
