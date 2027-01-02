package org.telegram.ui.Opexgram;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public final class i81 extends qb6 implements j42 {
    public Iterator a;
    public gu5 b;
    public Object c;
    public byte d;
    public /* synthetic */ Object e;
    public final /* synthetic */ List f;
    public final /* synthetic */ ArrayList h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i81(List list, ArrayList arrayList, j21 j21Var) {
        super(2, j21Var);
        this.f = list;
        this.h = arrayList;
    }

    @Override // ju
    public final j21 create(Object obj, j21 j21Var) {
        i81 i81Var = new i81(this.f, this.h, j21Var);
        i81Var.e = obj;
        return i81Var;
    }

    @Override // j42
    public final Object invoke(Object obj, Object obj2) {
        return ((i81) create(obj, (j21) obj2)).invokeSuspend(kr6.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0095 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0043  */
    @Override // ju
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Iterator it;
        List list;
        gu5 gu5Var;
        Iterator it2;
        Object obj2;
        byte b = this.d;
        c31 c31Var = c31.a;
        if (b == 0) {
            a09.b(obj);
            obj = this.e;
            it = this.f.iterator();
            list = this.h;
        } else if (b == 1) {
            obj2 = this.c;
            gu5 gu5Var2 = this.b;
            it2 = this.a;
            List list2 = (List) this.e;
            a09.b(obj);
            gu5Var = gu5Var2;
            list = list2;
            if (!((Boolean) obj).booleanValue()) {
                list.add(new h81(gu5Var, null, (byte) 0));
                this.e = list;
                this.a = it2;
                this.b = null;
                this.c = null;
                this.d = (byte) 2;
                obj = gu5Var.b.a(new ku5((SharedPreferences) gu5Var.e.a(), gu5Var.f), obj2, this);
                if (obj != c31Var) {
                    it = it2;
                }
                return c31Var;
            }
            obj = obj2;
            it = it2;
        } else {
            if (b != 2) {
                le6.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = this.a;
            list = (List) this.e;
            a09.b(obj);
        }
        if (!it.hasNext()) {
            gu5 gu5Var3 = (gu5) it.next();
            this.e = list;
            this.a = it;
            this.b = gu5Var3;
            this.c = obj;
            this.d = (byte) 1;
            Object a = gu5Var3.a(obj, this);
            if (a != c31Var) {
                Iterator it3 = it;
                obj2 = obj;
                obj = a;
                gu5Var = gu5Var3;
                it2 = it3;
                if (!((Boolean) obj).booleanValue()) {
                }
                if (!it.hasNext()) {
                    return obj;
                }
            }
            return c31Var;
        }

        return null;
        }
}
