package org.telegram.ui.Opexgram;
import android.util.Log;
import java.util.HashMap;
import java.util.Iterator;

public final class o22 extends sw6 {
    public static final do9 h = new do9();
    public final boolean e;
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public boolean f = false;
    public boolean g = false;

    public o22(boolean z) {
        this.e = z;
    }

    @Override // sw6
    public final void b() {
        if (l22.G(3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f = true;
    }

    public final void c(m12 m12Var) {
        if (l22.G(3)) {
            Log.d("FragmentManager", "Clearing non-config state for " + m12Var);
        }
        d(m12Var.mWho);
    }

    public final void d(String str) {
        HashMap hashMap = this.c;
        o22 o22Var = (o22) hashMap.get(str);
        if (o22Var != null) {
            o22Var.b();
            hashMap.remove(str);
        }
        HashMap hashMap2 = this.d;
        vw6 vw6Var = (vw6) hashMap2.get(str);
        if (vw6Var != null) {
            vw6Var.a();
            hashMap2.remove(str);
        }
    }

    public final void e(m12 m12Var) {
        if (this.g) {
            if (l22.G(2)) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
            }
        } else {
            if (this.b.remove(m12Var.mWho) == null || !l22.G(2)) {
                return;
            }
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + m12Var);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || o22.class != obj.getClass()) {
            return false;
        }
        o22 o22Var = (o22) obj;
        return this.b.equals(o22Var.b) && this.c.equals(o22Var.c) && this.d.equals(o22Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + (this.b.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator it = this.b.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator it2 = this.c.keySet().iterator();
        while (it2.hasNext()) {
            sb.append((String) it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator it3 = this.d.keySet().iterator();
        while (it3.hasNext()) {
            sb.append((String) it3.next());
            if (it3.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }
}
