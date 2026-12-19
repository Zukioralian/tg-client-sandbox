package org.telegram.ui.Opexgram;
import java.util.DesugarCollections;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public final class zx0 {
    public final String a;
    public final Set b;
    public final Set c;
    public final boolean d;
    public final boolean e;
    public final jy0 f;
    public final Set g;

    /* JADX WARN: Multi-variable type inference failed */
    public zx0(String str, Set set, Set set2, int i, int i2, jy0 jy0Var, Set set3) {
        this.a = str;
        this.b = DesugarCollections.unmodifiableSet(set);
        this.c = DesugarCollections.unmodifiableSet(set2);
        this.d = i;
        this.e = i2;
        this.f = jy0Var;
        this.g = DesugarCollections.unmodifiableSet(set3);
    }

    public static yx0 a(p65 p65Var) {
        return new yx0(p65Var, new p65[0]);
    }

    public static yx0 b(Class cls) {
        return new yx0(cls, new Class[0]);
    }

    public static zx0 c(Object obj, Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(p65.a(cls));
        for (Class cls2 : clsArr) {
            xy8.a(cls2, "Null interface");
            hashSet.add(p65.a(cls2));
        }
        return new zx0(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new xx0(obj, (byte) 0), hashSet3);
    }

    public final String toString() {
        return "Component<" + Arrays.toString(this.b.toArray()) + ">{" + (this.d ? 1 : 0) + ", type=" + (this.e ? 1 : 0) + ", deps=" + Arrays.toString(this.c.toArray()) + "}";
    }
}
