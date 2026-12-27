package org.telegram.ui.Opexgram;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public abstract class s28 {
    public static void a(ArrayList arrayList) {
        HashMap hashMap = new HashMap(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            zx0 zx0Var = (zx0) obj;
            f71 f71Var = new f71(zx0Var);
            for (Object provided : zx0Var.b) {
                p65 p65Var = (p65) provided;
                boolean z = zx0Var.e;
                g71 g71Var = new g71(p65Var, z);
                if (!hashMap.containsKey(g71Var)) {
                    hashMap.put(g71Var, new HashSet());
                }
                Set set = (Set) hashMap.get(g71Var);
                if (!set.isEmpty() && !z) {
                    throw new IllegalArgumentException("Multiple components provide " + p65Var + ".");
                }
                set.add(f71Var);
            }
        }
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            for (Object node : (Set) it.next()) {
                f71 f71Var2 = (f71) node;
                for (Object dependency : f71Var2.a.c) {
                    nf1 nf1Var = (nf1) dependency;
                    if (!nf1Var.c) {
                        Set<f71> set2 = (Set) hashMap.get(new g71(nf1Var.a, nf1Var.b == 2));
                        if (set2 != null) {
                            for (f71 f71Var3 : set2) {
                                f71Var2.b.add(f71Var3);
                                f71Var3.c.add(f71Var2);
                            }
                        }
                    }
                }
            }
        }
        HashSet hashSet = new HashSet();
        Iterator it2 = hashMap.values().iterator();
        while (it2.hasNext()) {
            hashSet.addAll((Set) it2.next());
        }
        HashSet hashSet2 = new HashSet();
        Iterator it3 = hashSet.iterator();
        while (it3.hasNext()) {
            f71 f71Var4 = (f71) it3.next();
            if (f71Var4.c.isEmpty()) {
                hashSet2.add(f71Var4);
            }
        }
        while (!hashSet2.isEmpty()) {
            f71 f71Var5 = (f71) hashSet2.iterator().next();
            hashSet2.remove(f71Var5);
            i++;
            Iterator it4 = f71Var5.b.iterator();
            while (it4.hasNext()) {
                f71 f71Var6 = (f71) it4.next();
                f71Var6.c.remove(f71Var5);
                if (f71Var6.c.isEmpty()) {
                    hashSet2.add(f71Var6);
                }
            }
        }
        if (i == arrayList.size()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it5 = hashSet.iterator();
        while (it5.hasNext()) {
            f71 f71Var7 = (f71) it5.next();
            if (!f71Var7.c.isEmpty() && !f71Var7.b.isEmpty()) {
                arrayList2.add(f71Var7.a);
            }
        }
        throw new of1("Dependency cycle detected: " + Arrays.toString(arrayList2.toArray()));
    }
}
