package org.telegram.ui.Opexgram;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;
import org.telegram.tgnet.ConnectionsManager;

public abstract class m6 {
    public Random a = new Random();
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public ArrayList e = new ArrayList();
    public final transient HashMap f = new HashMap();
    public final HashMap g = new HashMap();
    public final Bundle h = new Bundle();

    public final boolean a(int i, int i2, Intent intent) {
        e6 e6Var;
        String str = (String) this.b.get(Integer.valueOf(i));
        if (str == null) {
            return false;
        }
        k6 k6Var = (k6) this.f.get(str);
        if (k6Var == null || (e6Var = k6Var.a) == null || !this.e.contains(str)) {
            this.g.remove(str);
            this.h.putParcelable(str, new d6(i2, intent));
            return true;
        }
        e6Var.e(k6Var.b.c(i2, intent));
        this.e.remove(str);
        return true;
    }

    public abstract void b(int i, f6 f6Var, Object obj);

    public final j6 c(String str, f6 f6Var, e6 e6Var) {
        d(str);
        this.f.put(str, new k6(f6Var, e6Var));
        HashMap hashMap = this.g;
        if (hashMap.containsKey(str)) {
            Object obj = hashMap.get(str);
            hashMap.remove(str);
            e6Var.e(obj);
        }
        Bundle bundle = this.h;
        d6 d6Var = (d6) bundle.getParcelable(str);
        if (d6Var != null) {
            bundle.remove(str);
            e6Var.e(f6Var.c(d6Var.a, d6Var.b));
        }
        return new j6(this, str, f6Var, (byte) 1);
    }

    public final void d(String str) {
        HashMap hashMap = this.c;
        if (((Integer) hashMap.get(str)) != null) {
            return;
        }
        int nextInt = this.a.nextInt(2147418112);
        while (true) {
            int i = nextInt + ConnectionsManager.RequestFlagFailOnServerErrorsExceptFloodWait;
            Integer valueOf = Integer.valueOf(i);
            HashMap hashMap2 = this.b;
            if (!hashMap2.containsKey(valueOf)) {
                hashMap2.put(Integer.valueOf(i), str);
                hashMap.put(str, Integer.valueOf(i));
                return;
            }
            nextInt = this.a.nextInt(2147418112);
        }
    }

    public final void e(String str) {
        Integer num;
        if (!this.e.contains(str) && (num = (Integer) this.c.remove(str)) != null) {
            this.b.remove(num);
        }
        this.f.remove(str);
        HashMap hashMap = this.g;
        if (hashMap.containsKey(str)) {
            StringBuilder m = yz4.m("Dropping pending result for request ", str, ": ");
            m.append(hashMap.get(str));
            Log.w("ActivityResultRegistry", m.toString());
            hashMap.remove(str);
        }
        Bundle bundle = this.h;
        if (bundle.containsKey(str)) {
            StringBuilder m2 = yz4.m("Dropping pending result for request ", str, ": ");
            m2.append((Object) bundle.getParcelable(str));
            Log.w("ActivityResultRegistry", m2.toString());
            bundle.remove(str);
        }
        HashMap hashMap2 = this.d;
        l6 l6Var = (l6) hashMap2.get(str);
        if (l6Var != null) {
            ArrayList arrayList = l6Var.b;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                l6Var.a.b((nu2) obj);
            }
            arrayList.clear();
            hashMap2.remove(str);
        }
    }
}
