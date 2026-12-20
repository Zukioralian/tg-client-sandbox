package org.telegram.ui.Opexgram;
import java.util.Collections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

public final class o21 implements Iterable {
    public final Object a = new Object();
    public final HashMap b = new HashMap();
    public Set c = Collections.EMPTY_SET;
    public List d = Collections.EMPTY_LIST;

    public final int g(gl1 gl1Var) {
        int intValue;
        synchronized (this.a) {
            intValue = this.b.containsKey(gl1Var) ? ((Integer) this.b.get(gl1Var)).intValue() : 0;
        }
        return intValue;
    }

    public final void i(gl1 gl1Var) {
        synchronized (this.a) {
            Integer num = (Integer) this.b.get(gl1Var);
            if (num == null) {
                return;
            }
            ArrayList arrayList = new ArrayList(this.d);
            arrayList.remove(gl1Var);
            this.d = Collections.unmodifiableList(arrayList);
            int intValue = num.intValue();
            HashMap hashMap = this.b;
            if (intValue == 1) {
                hashMap.remove(gl1Var);
                HashSet hashSet = new HashSet(this.c);
                hashSet.remove(gl1Var);
                this.c = Collections.unmodifiableSet(hashSet);
            } else {
                hashMap.put(gl1Var, Integer.valueOf(num.intValue() - 1));
            }
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        Iterator it;
        synchronized (this.a) {
            it = this.d.iterator();
        }
        return it;
    }
}
