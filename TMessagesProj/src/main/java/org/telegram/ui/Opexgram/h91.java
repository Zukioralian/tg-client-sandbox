package org.telegram.ui.Opexgram;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

public final class h91 extends qb6 implements j42 {
    public final /* synthetic */ byte a;
    public /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h91(Object obj, j21 j21Var, byte b) {
        super(2, j21Var);
        this.a = b;
        this.c = obj;
    }

    @Override // ju
    public final j21 create(Object obj, j21 j21Var) {
        byte b = this.a;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                h91 h91Var = new h91((h56) obj2, j21Var, (byte) 0);
                h91Var.b = obj;
                return h91Var;
            case 1:
                h91 h91Var2 = new h91((v32) obj2, j21Var, (byte) 1);
                h91Var2.b = obj;
                return h91Var2;
            default:
                h91 h91Var3 = new h91((Set) obj2, j21Var, (byte) 2);
                h91Var3.b = obj;
                return h91Var3;
        }
    }

    @Override // j42
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        kr6 kr6Var = kr6.a;
        switch (b) {
            case 0:
                return ((h91) create((h56) obj, (j21) obj2)).invokeSuspend(kr6Var);
            case 1:
                ((h91) create((by3) obj, (j21) obj2)).invokeSuspend(kr6Var);
                return kr6Var;
            default:
                return ((h91) create((by3) obj, (j21) obj2)).invokeSuspend(kr6Var);
        }
    }

    @Override // ju
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                a09.b(obj);
                h56 h56Var = (h56) this.b;
                return Boolean.valueOf((h56Var instanceof u71) && h56Var.a <= ((h56) obj2).a);
            case 1:
                a09.b(obj);
                ((v32) obj2).invoke((by3) this.b);
                return kr6.a;
            default:
                a09.b(obj);
                Set keySet = ((by3) this.b).a().keySet();
                ArrayList arrayList = new ArrayList(qv0.c(keySet));
                Iterator it = keySet.iterator();
                while (it.hasNext()) {
                    arrayList.add(((pz4) it.next()).a);
                }
                Set set = (Set) obj2;
                if (set != iu5.a) {
                    if (!set.isEmpty()) {
                        Iterator it2 = set.iterator();
                        while (it2.hasNext()) {
                            if (!arrayList.contains((String) it2.next())) {
                            }
                        }
                    }
                    r1 = false;
                }
                return Boolean.valueOf(r1);
        }
    }
}
