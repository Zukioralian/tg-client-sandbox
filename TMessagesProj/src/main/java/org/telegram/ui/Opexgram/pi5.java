package org.telegram.ui.Opexgram;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public final class pi5 extends k21 implements cz1 {
    public final cz1 a;
    public final t21 b;
    public final int c;
    public t21 d;
    public j21 e;

    public pi5(cz1 cz1Var, t21 t21Var) {
        super(tx0.c, zo1.a);
        this.a = cz1Var;
        this.b = t21Var;
        this.c = ((Number) t21Var.fold(0, new dw0((byte) 5))).intValue();
    }

    @Override // cz1
    public final Object c(Object obj, j21 j21Var) {
        try {
            Object d = d(j21Var, obj);
            return d == c31.a ? d : kr6.a;
        } catch (Throwable th) {
            this.d = new wk1(j21Var.getContext(), th);
            throw th;
        }
    }

    public final Object d(j21 j21Var, Object obj) {
        List list;
        Comparable comparable;
        String str;
        t21 context = j21Var.getContext();
        ns8.a(context);
        t21 t21Var = this.d;
        if (t21Var != context) {
            int i = 0;
            if (t21Var instanceof wk1) {
                String str2 = "\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((wk1) t21Var).b + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ";
                kv2 kv2Var = new kv2(str2);
                if (kv2Var.hasNext()) {
                    Object next = kv2Var.next();
                    if (kv2Var.hasNext()) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(next);
                        while (kv2Var.hasNext()) {
                            arrayList.add(kv2Var.next());
                        }
                        list = arrayList;
                    } else {
                        list = pv0.a(next);
                    }
                } else {
                    list = cp1.a;
                }
                List list2 = list;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : list2) {
                    if (!q96.c((String) obj2)) {
                        arrayList2.add(obj2);
                    }
                }
                ArrayList arrayList3 = new ArrayList(qv0.c(arrayList2));
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj3 = arrayList2.get(i2);
                    i2++;
                    String str3 = (String) obj3;
                    int length = str3.length();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= length) {
                            i3 = -1;
                            break;
                        }
                        char charAt = str3.charAt(i3);
                        if (!Character.isWhitespace(charAt) && !Character.isSpaceChar(charAt)) {
                            break;
                        }
                        i3++;
                    }
                    if (i3 == -1) {
                        i3 = str3.length();
                    }
                    arrayList3.add(Integer.valueOf(i3));
                }
                Iterator it = arrayList3.iterator();
                if (it.hasNext()) {
                    comparable = (Comparable) it.next();
                    while (it.hasNext()) {
                        Comparable comparable2 = (Comparable) it.next();
                        if (comparable.compareTo(comparable2) > 0) {
                            comparable = comparable2;
                        }
                    }
                } else {
                    comparable = null;
                }
                Integer num = (Integer) comparable;
                int intValue = num != null ? num.intValue() : 0;
                int length2 = str2.length();
                list.size();
                int size2 = list.size() - 1;
                ArrayList arrayList4 = new ArrayList();
                for (Object obj4 : list2) {
                    int i4 = i + 1;
                    if (i < 0) {
                        throw new ArithmeticException("Index overflow has happened.");
                    }
                    String str4 = (String) obj4;
                    if ((i == 0 || i == size2) && q96.c(str4)) {
                        str = null;
                    } else {
                        str4.getClass();
                        if (intValue < 0) {
                            eu4.g(nv1.j(intValue, "Requested character count ", " is less than zero."));
                            return null;
                        }
                        int length3 = str4.length();
                        if (intValue <= length3) {
                            length3 = intValue;
                        }
                        str = str4.substring(length3);
                    }
                    if (str != null) {
                        arrayList4.add(str);
                    }
                    i = i4;
                }
                StringBuilder sb = new StringBuilder(length2);
                ov0.d(arrayList4, sb, "\n", "", "", "...", null);
                throw new IllegalStateException(sb.toString().toString());
            }
            if (((Number) context.fold(0, new j42() { // from class: si5
                /* JADX WARN: Code restructure failed: missing block: B:26:0x002e, code lost:

                    if (r4 != null) goto L15;
                 */
                @Override // j42
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invoke(Object obj5, Object obj6) {
                    int intValue2 = ((Integer) obj5).intValue();
                    r21 r21Var = (r21) obj6;
                    s21 key = r21Var.getKey();
                    r21 r21Var2 = pi5.this.b.get(key);
                    if (key != ke2.c) {
                        if (r21Var != r21Var2) {
                            intValue2 = Integer.MIN_VALUE;
                        }
                        intValue2++;
                    } else {
                        io2 io2Var = (io2) r21Var2;
                        io2 io2Var2 = (io2) r21Var;
                        while (true) {
                            if (io2Var2 != null) {
                                if (io2Var2 == io2Var || !(io2Var2 instanceof mk5)) {
                                    break;
                                }
                                us0 us0Var = (us0) ak.a.getObjectVolatile((mk5) io2Var2, wo2.a);
                                io2Var2 = us0Var != null ? us0Var.getParent() : null;
                            } else {
                                io2Var2 = null;
                                break;
                            }
                        }
                        if (io2Var2 != io2Var) {
                            throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + io2Var2 + ", expected child of " + io2Var + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
                        }
                    }
                    return Integer.valueOf(intValue2);
                }
            })).intValue() != this.c) {
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.b + ",\n\t\tbut emission happened in " + context + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
            }
            this.d = context;
        }
        this.e = j21Var;
        l42 l42Var = ri5.a;
        cz1 cz1Var = this.a;
        cz1Var.getClass();
        Object a = l42Var.a(cz1Var, obj, this);
        if (!em2.a(a, c31.a)) {
            this.e = null;
        }
        return a;
    }

    @Override // ju, d31
    public final d31 getCallerFrame() {
        j21 j21Var = this.e;
        if (j21Var instanceof d31) {
            return (d31) j21Var;
        }
        return null;
    }

    @Override // k21, j21
    public final t21 getContext() {
        t21 t21Var = this.d;
        return t21Var == null ? zo1.a : t21Var;
    }

    @Override // ju
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // ju
    public final Object invokeSuspend(Object obj) {
        Throwable a = ne5.a(obj);
        if (a != null) {
            this.d = new wk1(getContext(), a);
        }
        j21 j21Var = this.e;
        if (j21Var != null) {
            j21Var.resumeWith(obj);
        }
        return c31.a;
    }
}
