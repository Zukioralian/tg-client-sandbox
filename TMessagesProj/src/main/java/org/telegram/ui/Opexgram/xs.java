package org.telegram.ui.Opexgram;
import android.util.Log;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

public final class xs implements j22 {
    public final ArrayList a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public boolean g;
    public String h;
    public int i;
    public CharSequence j;
    public int k;
    public CharSequence l;
    public ArrayList m;
    public ArrayList n;
    public boolean o;
    public final l22 p;
    public boolean q;
    public int r;

    public xs(l22 l22Var) {
        l22Var.D();
        a22 a22Var = l22Var.t;
        if (a22Var != null) {
            a22Var.b.getClassLoader();
        }
        this.a = new ArrayList();
        this.o = false;
        this.r = -1;
        this.p = l22Var;
    }

    @Override // j22
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        if (l22.G(2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.g) {
            return true;
        }
        l22 l22Var = this.p;
        ArrayList arrayList3 = l22Var.d;
        if (arrayList3 == null) {
            arrayList3 = new ArrayList();
            l22Var.d = arrayList3;
        }
        arrayList3.add(this);
        return true;
    }

    public final void b(w22 w22Var) {
        this.a.add(w22Var);
        w22Var.d = this.b;
        w22Var.e = this.c;
        w22Var.f = this.d;
        w22Var.g = this.e;
    }

    public final void c(int i) {
        if (this.g) {
            if (l22.G(2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i);
            }
            ArrayList arrayList = this.a;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                w22 w22Var = (w22) arrayList.get(i2);
                m12 m12Var = w22Var.b;
                if (m12Var != null) {
                    m12Var.mBackStackNesting += i;
                    if (l22.G(2)) {
                        Log.v("FragmentManager", "Bump nesting of " + w22Var.b + " to " + w22Var.b.mBackStackNesting);
                    }
                }
            }
        }
    }

    public final int d(boolean z) {
        if (this.q) {
            le6.f("commit already called");
            return 0;
        }
        if (l22.G(2)) {
            Log.v("FragmentManager", "Commit: " + this);
            PrintWriter printWriter = new PrintWriter(new v03());
            f("  ", printWriter, true);
            printWriter.close();
        }
        this.q = true;
        boolean z2 = this.g;
        l22 l22Var = this.p;
        if (z2) {
            this.r = l22Var.i.getAndIncrement();
        } else {
            this.r = -1;
        }
        l22Var.v(this, z);
        return this.r;
    }

    public final void e(int i, m12 m12Var, String str) {
        String str2 = m12Var.mPreviousWho;
        if (str2 != null) {
            v22.c(m12Var, str2);
        }
        Class<?> cls = m12Var.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str3 = m12Var.mTag;
            if (str3 != null && !str.equals(str3)) {
                StringBuilder sb = new StringBuilder("Can't change tag of fragment ");
                sb.append(m12Var);
                sb.append(": was ");
                le6.f(x93.k(m12Var.mTag, " now ", str, sb));
                return;
            }
            m12Var.mTag = str;
        }
        if (i != 0) {
            if (i == -1) {
                throw new IllegalArgumentException("Can't add fragment " + m12Var + " with tag " + str + " to container view with no id");
            }
            int i2 = m12Var.mFragmentId;
            if (i2 != 0 && i2 != i) {
                StringBuilder sb2 = new StringBuilder("Can't change container ID of fragment ");
                sb2.append(m12Var);
                int i3 = m12Var.mFragmentId;
                sb2.append(": was ");
                sb2.append(i3);
                sb2.append(" now ");
                sb2.append(i);
                throw new IllegalStateException(sb2.toString());
            }
            m12Var.mFragmentId = i;
            m12Var.mContainerId = i;
        }
        b(new w22(1, m12Var));
        m12Var.mFragmentManager = this.p;
    }

    public final void f(String str, PrintWriter printWriter, boolean z) {
        String str2;
        if (z) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.h);
            printWriter.print(" mIndex=");
            printWriter.print(this.r);
            printWriter.print(" mCommitted=");
            printWriter.println(this.q);
            if (this.f != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f));
            }
            if (this.b != 0 || this.c != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.b));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.c));
            }
            if (this.d != 0 || this.e != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.d));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.e));
            }
            if (this.i != 0 || this.j != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.i));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.j);
            }
            if (this.k != 0 || this.l != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.k));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.l);
            }
        }
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            w22 w22Var = (w22) arrayList.get(i);
            switch (w22Var.a) {
                case 0:
                    str2 = "NULL";
                    break;
                case 1:
                    str2 = "ADD";
                    break;
                case 2:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = "REMOVE";
                    break;
                case 4:
                    str2 = "HIDE";
                    break;
                case 5:
                    str2 = "SHOW";
                    break;
                case 6:
                    str2 = "DETACH";
                    break;
                case 7:
                    str2 = "ATTACH";
                    break;
                case 8:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + w22Var.a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(w22Var.b);
            if (z) {
                if (w22Var.d != 0 || w22Var.e != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(w22Var.d));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(w22Var.e));
                }
                if (w22Var.f != 0 || w22Var.g != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(w22Var.f));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(w22Var.g));
                }
            }
        }
    }

    public final void g(m12 m12Var) {
        l22 l22Var = m12Var.mFragmentManager;
        if (l22Var == null || l22Var == this.p) {
            b(new w22(3, m12Var));
            return;
        }
        throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + m12Var.toString() + " is already attached to a FragmentManager.");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(ConnectionsManager.RequestFlagNeedQuickAck);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.r >= 0) {
            sb.append(" #");
            sb.append(this.r);
        }
        if (this.h != null) {
            sb.append(" ");
            sb.append(this.h);
        }
        sb.append("}");
        return sb.toString();
    }
}
