package org.telegram.ui.Opexgram;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

public final class nv0 implements ap6 {
    public final /* synthetic */ byte a;
    public final ni3 b;

    public /* synthetic */ nv0(ni3 ni3Var, byte b) {
        this.a = b;
        this.b = ni3Var;
    }

    @Override // ap6
    public final zo6 create(fd2 fd2Var, kq6 kq6Var) {
        Class cls;
        Type[] actualTypeArguments;
        byte b = this.a;
        ni3 ni3Var = this.b;
        cls = Object.class;
        switch (b) {
            case 0:
                Type type = kq6Var.b;
                Class cls2 = kq6Var.a;
                if (!Collection.class.isAssignableFrom(cls2)) {
                    return null;
                }
                if (type instanceof WildcardType) {
                    type = ((WildcardType) type).getUpperBounds()[0];
                }
                nt7.a(Collection.class.isAssignableFrom(cls2));
                Type j = we1.j(type, cls2, we1.d(type, cls2, Collection.class), new HashMap());
                Type elementType = j instanceof ParameterizedType ? ((ParameterizedType) j).getActualTypeArguments()[0] : Object.class;
                zo6 b2 = fd2Var.b(new kq6(elementType));
                ni3Var.q(kq6Var);
                return new mv0(fd2Var, b2, elementType);
            default:
                Type type2 = kq6Var.b;
                Class cls3 = kq6Var.a;
                if (!Map.class.isAssignableFrom(cls3)) {
                    return null;
                }
                if (type2 == Properties.class) {
                    actualTypeArguments = new Type[]{String.class, String.class};
                } else {
                    if (type2 instanceof WildcardType) {
                        type2 = ((WildcardType) type2).getUpperBounds()[0];
                    }
                    nt7.a(Map.class.isAssignableFrom(cls3));
                    Type j2 = we1.j(type2, cls3, we1.d(type2, cls3, Map.class), new HashMap());
                    actualTypeArguments = j2 instanceof ParameterizedType ? ((ParameterizedType) j2).getActualTypeArguments() : new Type[]{cls, cls};
                }
                Type type3 = actualTypeArguments[0];
                zo6 b3 = (type3 == Boolean.TYPE || type3 == Boolean.class) ? iq6.c : fd2Var.b(new kq6(type3));
                zo6 b4 = fd2Var.b(new kq6(actualTypeArguments[1]));
                ni3Var.q(kq6Var);
                Type[] typeArr = actualTypeArguments;
                return new mv0(this, fd2Var, typeArr[0], b3, typeArr[1], b4);
        }
    }
}
