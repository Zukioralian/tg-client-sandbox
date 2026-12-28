package org.telegram.ui.Opexgram;
import android.os.Bundle;
import java.util.HashMap;

public abstract class x41 {
    protected x41() {
        super();
    }
    public Object a;

    public x41(byte b) {
        switch (b) {
            case 2:
                this.a = new HashMap();
                break;
            default:
                this.a = new Object();
                break;
        }
    }

    // Only the HashMap branch of the merged DEX class implements the cache contract.
    public abstract static class Cache extends x41 {
        protected Cache() {
            super((byte) 2);
        }

        public abstract Object a(Object obj);

        public final Object b(Object obj) {
            synchronized (((HashMap) this.a)) {
                if (((HashMap) this.a).containsKey(obj)) {
                    return ((HashMap) this.a).get(obj);
                }
                Object a = a(obj);
                ((HashMap) this.a).put(obj, a);
                return a;
            }
        }
    }

    public void c() {
        synchronized (this.a) {
        }
    }

    public final void d() {
        synchronized (this) {
        }
    }

    public final void e() {
        synchronized (this) {
        }
        d();
    }

    public final void f() {
        synchronized (this) {
        }
    }

    public x41(String str, Bundle bundle) {
        bundle.getClass();
        this.a = bundle;
    }

    public x41(q47 q47Var, String str, do9 do9Var) {
        this.a = q47Var;
    }

    public x41(fm6 fm6Var) {
        this.a = fm6Var;
    }
}
