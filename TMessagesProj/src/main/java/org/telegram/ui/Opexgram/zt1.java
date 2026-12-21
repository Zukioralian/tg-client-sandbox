package org.telegram.ui.Opexgram;
import java.lang.annotation.Annotation;
import java.util.Collections;
import java.util.Map;

public final class zt1 {
    public final String a;
    public final Map b;

    public zt1(String str, Map map) {
        this.a = str;
        this.b = map;
    }

    public static pr1 a(String str) {
        return new pr1((Object) str, (byte) 1);
    }

    public static zt1 c(String str) {
        return new zt1(str, Collections.EMPTY_MAP);
    }

    public final Annotation b(Class cls) {
        return (Annotation) this.b.get(cls);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zt1)) {
            return false;
        }
        zt1 zt1Var = (zt1) obj;
        return this.a.equals(zt1Var.a) && this.b.equals(zt1Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "FieldDescriptor{name=" + this.a + ", properties=" + this.b.values() + "}";
    }
}
