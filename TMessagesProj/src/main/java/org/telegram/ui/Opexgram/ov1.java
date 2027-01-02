package org.telegram.ui.Opexgram;
import java.io.File;
import java.util.ArrayList;
import java.util.Map;

public final class ov1 extends fr2 implements v32 {
    public static final ov1 c;
    public static final ov1 d;
    public static final ov1 e;
    public final /* synthetic */ byte b;

    static {
        int i = 1;
        c = new ov1(i, (byte) 0);
        d = new ov1(i, (byte) 1);
        e = new ov1(i, (byte) 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ov1(int i, byte b) {
        super(i);
        this.b = b;
    }

    @Override // v32
    public final Object invoke(Object obj) {
        try {
        String valueOf;
        int i;
        switch (this.b) {
            case 0:
                File file = (File) obj;
                file.getClass();
                String absolutePath = file.getCanonicalFile().getAbsolutePath();
                absolutePath.getClass();
                return new yv5(absolutePath);
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                Object value = entry.getValue();
                if (value instanceof byte[]) {
                    StringBuilder sb = new StringBuilder();
                    sb.append((CharSequence) "[");
                    int i2 = 0;
                    for (byte b : (byte[]) value) {
                        i2++;
                        if (i2 > 1) {
                            sb.append((CharSequence) ", ");
                        }
                        sb.append((CharSequence) String.valueOf((int) b));
                    }
                    sb.append((CharSequence) "]");
                    valueOf = sb.toString();
                } else {
                    valueOf = String.valueOf(entry.getValue());
                }
                return x93.k(((pz4) entry.getKey()).a, " = ", valueOf, new StringBuilder("  "));
            default:
                ArrayList arrayList = ((r97) obj).a;
                ArrayList arrayList2 = new ArrayList(qv0.c(arrayList));
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = arrayList.get(i3);
                    i3++;
                    n97 n97Var = (n97) obj2;
                    int i4 = n97Var.c;
                    if (i4 == 0) {
                        i = 0;
                    } else if (i4 != 1) {
                        i = 2;
                        if (i4 != 2) {
                            i = 3;
                            if (i4 != 3) {
                                i = 4;
                                if (i4 != 4) {
                                    f67.g(n97Var.c, "Unknown capability status: ");
                                    return null;
                                }
                            } else {
                                continue;
                            }
                        } else {
                            continue;
                        }
                    } else {
                        i = 1;
                    }
                    arrayList2.add(new eu6(n97Var.a, i, n97Var.b));
                }
                return arrayList2;
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}
}
