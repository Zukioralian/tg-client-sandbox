package org.telegram.ui.Opexgram;

public final class gr {
    public final Integer a;
    public final Object b;
    public final o05 c;
    public final ur d;

    public gr(Integer num, Object obj, o05 o05Var, ur urVar) {
        this.a = num;
        if (obj == null) {
            f67.j("Null payload");
            throw null;
        }
        this.b = obj;
        this.c = o05Var;
        this.d = urVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof gr)) {
            return false;
        }
        gr grVar = (gr) obj;
        Integer num = grVar.a;
        Integer num2 = this.a;
        if (num2 == null) {
            if (num != null) {
                return false;
            }
        } else if (!num2.equals(num)) {
            return false;
        }
        if (!this.b.equals(grVar.b) || !this.c.equals(grVar.c)) {
            return false;
        }
        ur urVar = grVar.d;
        ur urVar2 = this.d;
        return urVar2 == null ? urVar == null : urVar2.equals(urVar);
    }

    public final int hashCode() {
        Integer num = this.a;
        int hashCode = ((((((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003;
        ur urVar = this.d;
        return hashCode ^ (urVar != null ? urVar.hashCode() : 0);
    }

    public final String toString() {
        return "Event{code=" + this.a + ", payload=" + this.b + ", priority=" + this.c + ", productData=" + this.d + "}";
    }
}
