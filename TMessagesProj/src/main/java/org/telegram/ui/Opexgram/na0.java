package org.telegram.ui.Opexgram;
import android.os.Bundle;
import com.google.android.gms.cast.CastDevice;
import java.util.Arrays;
import java.util.Set;
import java.util.UUID;

public final class na0 implements te {
    public final CastDevice a;
    public final ur9 b;
    public final Bundle c;
    public final String d = UUID.randomUUID().toString();

    public /* synthetic */ na0(di diVar) {
        this.a = (CastDevice) diVar.b;
        this.b = (ur9) diVar.c;
        this.c = (Bundle) diVar.d;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0055, code lost:

        if (r3 == r1) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof na0)) {
            return false;
        }
        na0 na0Var = (na0) obj;
        if (rx8.a(this.a, na0Var.a)) {
            Bundle bundle = na0Var.c;
            Bundle bundle2 = this.c;
            if (bundle2 != null && bundle != null) {
                if (bundle2.size() == bundle.size()) {
                    Set<String> keySet = bundle2.keySet();
                    if (keySet.containsAll(bundle.keySet())) {
                        for (String str : keySet) {
                            if (!rx8.a(bundle2.get(str), bundle.get(str))) {
                                break;
                            }
                        }
                        if (rx8.a(this.d, na0Var.d)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.c, 0, this.d});
    }
}
