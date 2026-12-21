package org.telegram.ui.Opexgram;

public final class mr {
    public final String a;
    public final String b;

    public mr(String str, String str2) {
        this.a = str;
        if (str2 != null) {
            this.b = str2;
        } else {
            f67.j("Null version");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof mr)) {
            return false;
        }
        mr mrVar = (mr) obj;
        return this.a.equals(mrVar.a) && this.b.equals(mrVar.b);
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LibraryVersion{libraryName=");
        sb.append(this.a);
        sb.append(", version=");
        return w80.m(sb, this.b, "}");
    }
}
