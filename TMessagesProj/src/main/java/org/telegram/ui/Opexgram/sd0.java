package org.telegram.ui.Opexgram;

public final class sd0 extends td0 {
    public final Throwable a;

    public sd0(Throwable th) {
        this.a = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof sd0) {
            return em2.a(this.a, ((sd0) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        Throwable th = this.a;
        if (th != null) {
            return th.hashCode();
        }
        return 0;
    }

    @Override // td0
    public final String toString() {
        return "Closed(" + this.a + ')';
    }
}
