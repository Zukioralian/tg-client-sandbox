package org.telegram.ui.Opexgram;

public final class er extends iu0 {
    public final br a;

    public er(br brVar) {
        this.a = brVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof iu0)) {
            return false;
        }
        iu0 iu0Var = (iu0) obj;
        Object obj2 = hu0.a;
        if (obj2.equals(obj2)) {
            return this.a.equals(((er) iu0Var).a);
        }
        return false;
    }

    public final int hashCode() {
        return ((hu0.a.hashCode() ^ 1000003) * 1000003) ^ this.a.hashCode();
    }

    public final String toString() {
        return "ClientInfo{clientType=" + hu0.a + ", androidClientInfo=" + this.a + "}";
    }
}
