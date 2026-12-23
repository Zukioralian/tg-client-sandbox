package org.telegram.ui.Opexgram;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

public final class h62 {
    public final List a;
    public final boolean b;

    public h62(List list, boolean z) {
        this.a = list;
        this.b = z;
        if (list.isEmpty()) {
            bq2.j("credentialOptions should not be empty");
            throw null;
        }
        if (list.size() > 1) {
            List list2 = list;
            int i = 0;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    if ((((d51) it.next()) instanceof j62) && (i = i + 1) < 0) {
                        throw new ArithmeticException("Count overflow has happened.");
                    }
                }
            }
            if (i > 0 && i != this.a.size()) {
                bq2.j("Digital Credential Option cannot be used with other credential option.");
                throw null;
            }
            for (Object value : this.a) {
                d51 option = (d51) value;
            }
        }
    }
}
