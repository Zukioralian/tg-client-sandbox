package org.telegram.ui.Opexgram;
import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;

public final class sa7 implements Runnable {
    public final /* synthetic */ va7 a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ va7 c;
    public final Object d;

    public /* synthetic */ sa7(va7 va7Var, Object obj, byte b) {
        this.b = b;
        this.c = va7Var;
        this.a = va7Var;
        this.d = obj;
    }

    public final void a() {
        zu5 zu5Var;
        Set set;
        byte b = this.b;
        int i = 0;
        Object obj = this.d;
        va7 va7Var = this.c;
        switch (b) {
            case 0:
                k82 k82Var = va7Var.d;
                wa7 wa7Var = va7Var.a.e;
                Context context = va7Var.c;
                by5 by5Var = new by5(k82Var);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                HashMap hashMap = (HashMap) obj;
                for (Object key : hashMap.keySet()) {
                    f82 f82Var = (f82) key;
                    if (!f82Var.v() || ((qa7) hashMap.get(f82Var)).c) {
                        arrayList2.add(f82Var);
                    } else {
                        arrayList.add(f82Var);
                    }
                }
                int i2 = -1;
                if (arrayList.isEmpty()) {
                    int size = arrayList2.size();
                    while (i < size) {
                        i2 = by5Var.h(context, (f82) arrayList2.get(i));
                        i++;
                        if (i2 == 0) {
                        }
                    }
                } else {
                    int size2 = arrayList.size();
                    while (i < size2) {
                        i2 = by5Var.h(context, (f82) arrayList.get(i));
                        i++;
                        if (i2 != 0) {
                        }
                    }
                }
                if (i2 != 0) {
                    wa7Var.sendMessage(wa7Var.obtainMessage(1, new ra7(this, va7Var, new sz0(i2, null, null))));
                    break;
                } else {
                    if (va7Var.t && (zu5Var = va7Var.r) != null) {
                        zu5Var.a(new tu(zu5Var));
                    }
                    for (Object key : hashMap.keySet()) {
                        f82 f82Var2 = (f82) key;
                        su suVar = (su) hashMap.get(f82Var2);
                        if (!f82Var2.v() || by5Var.h(context, f82Var2) == 0) {
                            f82Var2.a(suVar);
                        } else {
                            wa7Var.sendMessage(wa7Var.obtainMessage(1, new oa7(this, va7Var, suVar)));
                        }
                    }
                    break;
                }
                break;
            default:
                db7 db7Var = va7Var.a;
                ya7 ya7Var = db7Var.o;
                ny0 ny0Var = va7Var.z;
                if (ny0Var == null) {
                    set = Collections.EMPTY_SET;
                } else {
                    HashSet hashSet = new HashSet((Set) ny0Var.a);
                    Map map = (Map) ny0Var.c;
                    for (Object key : map.keySet()) {
                        ve veVar = (ve) key;
                        if (!db7Var.i.containsKey(veVar.b)) {
                            map.get(veVar).getClass();
                            be4.c();
                            break;
                        }
                    }
                    set = hashSet;
                }
                ya7Var.x = set;
                ArrayList arrayList3 = (ArrayList) obj;
                int size3 = arrayList3.size();
                while (i < size3) {
                    ((f82) arrayList3.get(i)).j(va7Var.w, db7Var.o.x);
                    i++;
                }
                break;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        va7 va7Var = this.a;
        ReentrantLock reentrantLock = va7Var.b;
        reentrantLock.lock();
        try {
            try {
                if (!Thread.interrupted()) {
                    a();
                }
            } catch (RuntimeException e) {
                wa7 wa7Var = va7Var.a.e;
                wa7Var.sendMessage(wa7Var.obtainMessage(2, e));
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
