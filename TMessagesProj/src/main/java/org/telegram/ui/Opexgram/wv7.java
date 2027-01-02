package org.telegram.ui.Opexgram;
import java.util.Collection;
import java.util.Iterator;

public abstract class wv7 {
    public static final Object a(te1[] te1VarArr, qb6 qb6Var) {
        if (te1VarArr.length == 0) {
            return cp1.a;
        }
        ss ssVar = new ss(te1VarArr);
        c90 c90Var = new c90(1, tr8.a(qb6Var));
        c90Var.s();
        int length = te1VarArr.length;
        qs[] qsVarArr = new qs[length];
        for (int i = 0; i < length; i++) {
            te1 te1Var = te1VarArr[i];
            te1Var.start();
            qs qsVar = new qs(ssVar, c90Var);
            qsVar.f = ns8.b(te1Var, true, qsVar);
            qsVarArr[i] = qsVar;
        }
        rs rsVar = new rs(qsVarArr);
        for (int i2 = 0; i2 < length; i2++) {
            qs qsVar2 = qsVarArr[i2];
            qsVar2.getClass();
            ak.a.putObjectVolatile(qsVar2, qs.l, rsVar);
        }
        if (c90Var.r() instanceof r14) {
            c90Var.v(rsVar);
        } else {
            rsVar.b();
        }
        return c90Var.q();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(Collection collection, k21 k21Var) {
        us usVar;
        int i;
        Iterator it = null;
        if (k21Var instanceof us) {
            usVar = (us) k21Var;
            int i2 = usVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                usVar.c = i2 - Integer.MIN_VALUE;
                Object obj = usVar.b;
                i = usVar.c;
                if (i != 0) {
                    a09.b(obj);
                    it = collection.iterator();
                } else {
                    if (i != 1) {
                        le6.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    it = usVar.a;
                    a09.b(obj);
                }
                while (it.hasNext()) {
                    io2 io2Var = (io2) it.next();
                    usVar.a = it;
                    usVar.c = 1;
                    Object join = io2Var.join(usVar);
                    c31 c31Var = c31.a;
                    if (join == c31Var) {
                        return c31Var;
                    }
                }
                return kr6.a;
            }
        }
        usVar = new us(k21Var);
        Object obj2 = usVar.b;
        i = usVar.c;
        if (i != 0) {
        }
        while (it.hasNext()) {
        }
        return kr6.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x004f -> B:10:0x0052). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object c(io2[] io2VarArr, k21 k21Var) {
        ts tsVar;
        int i;
        int i2;
        io2[] io2VarArr2;
        int length;
        if (k21Var instanceof ts) {
            tsVar = (ts) k21Var;
            int i3 = tsVar.e;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                tsVar.e = i3 - Integer.MIN_VALUE;
                Object obj = tsVar.d;
                i = tsVar.e;
                if (i != 0) {
                    a09.b(obj);
                    i2 = 0;
                    io2VarArr2 = io2VarArr;
                    length = io2VarArr.length;
                    if (i2 < length) {
                    }
                } else {
                    if (i != 1) {
                        le6.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    length = tsVar.c;
                    i2 = tsVar.b;
                    io2[] io2VarArr3 = (io2[]) tsVar.a;
                    a09.b(obj);
                    io2VarArr2 = io2VarArr3;
                    i2++;
                    if (i2 < length) {
                        io2 io2Var = io2VarArr2[i2];
                        tsVar.a = io2VarArr2;
                        tsVar.b = i2;
                        tsVar.c = length;
                        tsVar.e = 1;
                        Object join = io2Var.join(tsVar);
                        c31 c31Var = c31.a;
                        if (join == c31Var) {
                            return c31Var;
                        }
                        i2++;
                        if (i2 < length) {
                            return kr6.a;
                        }
                    }
                }
            }
        }
        tsVar = new ts(k21Var);
        Object obj2 = tsVar.d;
        i = tsVar.e;
        if (i != 0) {
        }

        return null;
}
}
