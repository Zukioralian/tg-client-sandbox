package org.telegram.ui.Opexgram;
import java.io.PrintWriter;
import org.telegram.tgnet.ConnectionsManager;

public final class xy2 extends uy2 {
    public final qu2 a;
    public final wy2 b;

    public xy2(qu2 qu2Var, vw6 vw6Var) {
        this.a = qu2Var;
        this.b = (wy2) new k95(vw6Var, wy2.d).x(wy2.class);
    }

    public final void a(String str, PrintWriter printWriter) {
        wy2 wy2Var = this.b;
        if (wy2Var.b.c <= 0) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Loaders:");
        String str2 = str + "    ";
        int i = 0;
        while (true) {
            jx5 jx5Var = wy2Var.b;
            if (i >= jx5Var.c) {
                return;
            }
            vy2 vy2Var = (vy2) jx5Var.b[i];
            printWriter.print(str);
            printWriter.print("  #");
            printWriter.print(wy2Var.b.a[i]);
            printWriter.print(": ");
            printWriter.println(vy2Var.toString());
            printWriter.print(str2);
            printWriter.print("mId=");
            printWriter.print(0);
            printWriter.print(" mArgs=");
            printWriter.println((Object) null);
            printWriter.print(str2);
            printWriter.print("mLoader=");
            printWriter.println(vy2Var.l);
            md7 md7Var = vy2Var.l;
            String concat = str2.concat("  ");
            md7Var.getClass();
            printWriter.print(concat);
            printWriter.print("mId=");
            printWriter.print(0);
            printWriter.print(" mListener=");
            printWriter.println(md7Var.a);
            if (md7Var.b || md7Var.e) {
                printWriter.print(concat);
                printWriter.print("mStarted=");
                printWriter.print(md7Var.b);
                printWriter.print(" mContentChanged=");
                printWriter.print(md7Var.e);
                printWriter.print(" mProcessingChange=");
                printWriter.println(false);
            }
            if (md7Var.c || md7Var.d) {
                printWriter.print(concat);
                printWriter.print("mAbandoned=");
                printWriter.print(md7Var.c);
                printWriter.print(" mReset=");
                printWriter.println(md7Var.d);
            }
            if (md7Var.g != null) {
                printWriter.print(concat);
                printWriter.print("mTask=");
                printWriter.print(md7Var.g);
                printWriter.print(" waiting=");
                md7Var.g.getClass();
                printWriter.println(false);
            }
            if (md7Var.h != null) {
                printWriter.print(concat);
                printWriter.print("mCancellingTask=");
                printWriter.print(md7Var.h);
                printWriter.print(" waiting=");
                md7Var.h.getClass();
                printWriter.println(false);
            }
            if (vy2Var.n != null) {
                printWriter.print(str2);
                printWriter.print("mCallbacks=");
                printWriter.println(vy2Var.n);
                k50 k50Var = vy2Var.n;
                String concat2 = str2.concat("  ");
                k50Var.getClass();
                printWriter.print(concat2);
                printWriter.print("mDeliveredData=");
                printWriter.println(k50Var.b);
            }
            printWriter.print(str2);
            printWriter.print("mData=");
            md7 md7Var2 = vy2Var.l;
            Object obj = vy2Var.e;
            Object obj2 = obj != by2.k ? obj : null;
            md7Var2.getClass();
            StringBuilder sb = new StringBuilder(64);
            if (obj2 == null) {
                sb.append("null");
            } else {
                Class<?> cls = obj2.getClass();
                sb.append(cls.getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(cls)));
                sb.append("}");
            }
            printWriter.println(sb.toString());
            printWriter.print(str2);
            printWriter.print("mStarted=");
            printWriter.println(vy2Var.c > 0);
            i++;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(ConnectionsManager.RequestFlagNeedQuickAck);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        Class<?> cls = this.a.getClass();
        sb.append(cls.getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(cls)));
        sb.append("}}");
        return sb.toString();
    }
}
